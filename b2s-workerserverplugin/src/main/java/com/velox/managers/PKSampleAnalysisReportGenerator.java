/**
 * Created: 2026-11-20 10:57
 * Agent type: Grok 4.7
 * Modified: 2026-11-20 16:09
 * Agent type: Grok 4.7
 */
/*
 * Copyright (C) 2005 - Sapio Sciences <support@sapiosciences.com>
 * ====================================================================
 * This software is the property of Sapio Sciences.
 * ====================================================================
 */
package com.velox.managers;

import com.velox.api.clientcallback.DataRecordSelectionCriteria;
import com.velox.api.clientcallback.ReadFileDialogCriteria;
import com.velox.api.datatype.DataTypeDefinition;
import com.velox.api.datarecord.DataRecordManager;
import com.velox.api.datamgmtserver.DataMgmtServer;
import com.velox.api.datatype.TemporaryDataType;
import com.velox.api.datatype.fielddefinition.VeloxFieldDefinition;
import com.velox.api.exception.recoverability.serverexception.UserRequestedCancelServerException;
import com.velox.api.servermanager.DataTypeManager;
import com.velox.api.reportbuilder.entries.RbEntry;
import com.velox.api.reportbuilder.entries.RbStaticTextEntry;
import com.velox.api.reportbuilder.shared.RbInterfaceContext;
import com.velox.api.reportbuilder.shared.RbInterfaceCriteria;
import com.velox.api.reportbuilder.shared.RbInterfaceResponse;
import com.velox.api.reportbuilder.shared.RbTemplate;
import com.velox.api.user.User;
import com.velox.api.user.UserInfo;
import com.velox.api.user.VeloxUserManager;
import com.velox.api.util.ClientCallbackOperations;
import com.velox.recordmodels.C_InterAssayLevelResultModel;
import com.velox.recordmodels.C_PKReportModel;
import com.velox.recordmodels.C_PKReportSignerConfigModel;
import com.velox.recordmodels.C_PKReportStudyTypeConfigModel;
import com.velox.recordmodels.C_SponsorAddressModel;
import com.velox.recordmodels.C_SponsorContactModel;
import com.velox.recordmodels.DirectoryModel;
import com.velox.recordmodels.ProjectModel;
import com.velox.recordmodels.SBA_AssayAnalyteModel;
import com.velox.recordmodels.SBA_AssayRunControlResultModel;
import com.velox.recordmodels.SBA_AssayRunResultModel;
import com.velox.recordmodels.SBA_AssayRunSampleResultModel;
import com.velox.recordmodels.SBA_MasterAssayModel;
import com.velox.recordmodels.SBA_MasterAssayQCModel;
import com.velox.recordmodels.SBA_MasterAssayRunModel;
import com.velox.recordmodels.SBA_MasterAssayStandardModel;
import com.velox.recordmodels.SampleModel;
import com.velox.recordmodels.LinearRegressionParameterModel;
import com.velox.recordmodels.LogisticRegressionParameterModel;
import com.velox.recordmodels.QuadraticRegressionParameterModel;
import com.velox.recordmodels.RequestModel;
import com.velox.recordmodels.SampleReceiptModel;
import com.velox.recordmodels.StudyModel;
import com.velox.sapio.commons.exemplar.context.ExemplarContext;
import com.velox.sapio.commons.exemplar.definition.datatype.DataTypeHelper;
import com.velox.sapio.commons.exemplar.definition.form.FormBuilder;
import com.velox.sapio.commons.exemplar.recordmodel.attachment.AttachmentData;
import com.velox.sapio.commons.exemplar.recordmodel.main.RecordModelManager;
import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModel;
import com.velox.sapio.commons.exemplar.recordmodel.relationship.Child;
import com.velox.sapio.commons.exemplar.recordmodel.relationship.Children;
import com.velox.sapio.commons.exemplar.recordmodel.relationship.Parent;
import com.velox.sapio.commons.exemplar.recordmodel.relationship.RecordModelRelationshipManager;
import com.velox.sapio.commons.exemplar.recordmodel.relationship.RelationshipPath;
import com.velox.sapio.commons.exemplar.recordmodel.util.RecordModelUtil;
import com.velox.sapio.commons.utils.StreamingUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.slf4j.Logger;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.rmi.RemoteException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Builds the PK Sample Analysis Report for a Study (B2S1-136 and 258 to 267): picks the Assay, asks for the
 * report details and appendices, fills the Report Builder template, shows the preview and saves the PDF on a
 * C_PKReport at Draft. Shared by the standard and client signature Generate buttons (B2S1-269), which differ
 * only in the template they pass in.
 */
public class PKSampleAnalysisReportGenerator {

    /** Groups that see the Generate buttons on the Study form (B2S1-136 section 2). */
    public static final Set<String> ALLOWED_GROUPS = Set.of(
            "Principal Investigator",
            "Tech Writer",
            "B2S Admin",
            "Sapio Admin");

    /** C_PKReport C_Status values (B2S1-136). */
    private static final String STATUS_DRAFT = "Draft";
    private static final String STATUS_RELEASED = "Released";

    /** Report details prompt fields (B2S1-136 section 3, step 1). Temporary form only; saved on C_PKReport. */
    private static final String DETAIL_REPORT_NUMBER = "ReportNumber";
    private static final String DETAIL_REPORT_DATE = "ReportDate";
    private static final String DETAIL_SUMMARY_OF_CHANGES = "SummaryOfChanges";
    private static final String DETAIL_QA_AUDIT_DATES = "QAAuditDates";

    /** Appendices the user uploads before the report is filled, in report order (B2S1-136). */
    private static final List<String> APPENDIX_LABELS = List.of(
            "Appendix 1: Test Method",
            "Appendix 2: Sample Analysis Plan",
            "Appendix 3: Validation Report");

    /** C_BlindingStatus value that prints the unblinded wording (B2S1-258). */
    private static final String UNBLINDED = "Unblinded";

    /** [[RPT][NAME]] placeholders filled by this generator. */
    private static final String RPT_MANAGEMENT_NAME = "MANAGEMENT_NAME";
    private static final String RPT_MANAGEMENT_TITLE = "MANAGEMENT_TITLE";
    private static final String RPT_UNBLINDED_LINE = "UNBLINDED_LINE";
    private static final String RPT_UNBLINDED_FOOTER = "UNBLINDED_FOOTER";
    private static final String RPT_GLP_TEST_FACILITY_BLOCK = "GLP_TEST_FACILITY_BLOCK";
    private static final String RPT_SITE_LABEL = "SITE_LABEL";
    private static final String RPT_GLP_FROM_TEST_FACILITY = "GLP_FROM_TEST_FACILITY";
    /** B2S1-136 [[RPT][NAME]] placeholders: report details, generated signature section and status banner. */
    private static final String RPT_REPORT_NUMBER = "REPORT_NUMBER";
    private static final String RPT_REPORT_DATE = "REPORT_DATE";
    private static final String RPT_QA_AUDIT_DATES = "QA_AUDIT_DATES";
    private static final String RPT_SIGNATURE_BLOCKS = "SIGNATURE_BLOCKS";
    private static final String RPT_STATUS_BANNER = "STATUS_BANNER";
    private static final String DRAFT_BANNER = "DRAFT";

    /** B2S1-265: control result parents and their level name fields (same as B2S1-222). */
    private static final String MASTER_ASSAY_STANDARD = SBA_MasterAssayStandardModel.DATA_TYPE_NAME;
    private static final String MASTER_ASSAY_QC = SBA_MasterAssayQCModel.DATA_TYPE_NAME;
    private static final String STANDARD_NAME_FIELD = SBA_MasterAssayStandardModel.SBA___STANDARD_NAME;
    private static final String QC_NAME_FIELD = SBA_MasterAssayQCModel.SBA___QC_NAME;
    /** C_InterAssayLevelResult.C_ControlType values written by B2S1-222. */
    private static final String CONTROL_TYPE_STANDARD = "Standard";
    private static final String CONTROL_TYPE_QC = "QC";
    /** Runs that count, same rule as B2S1-222: Analysis runs that were not rejected. */
    private static final String ASSAY_RUN_TYPE_ANALYSIS = "Analysis";
    private static final String RUN_RESULT_REJECT = "Reject";
    /** Caption text used to find each generated table in the template. */
    private static final String TABLE_1_CAPTION = "Table 1:";
    private static final String TABLE_2_CAPTION = "Table 2:";
    private static final String TABLE_3_CAPTION = "Table 3:";
    private static final String TABLE_4_CAPTION = "Table 4:";
    private static final String TABLE_5_CAPTION = "Table 5:";
    private static final String TABLE_6_CAPTION = "Table 6:";
    private static final String TABLE_7_CAPTION = "Table 7:";
    private static final String TABLE_8_CAPTION = "Table 8:";
    /** Data record rows go before the first template row holding one of these (Table 8's and Table 1's summary rows). */
    private static final List<String> SUMMARY_ROW_MARKERS = List.of("Samples Passing", "Total number of samples received");
    /** B2S1-264 Table 1 summary row placeholders. */
    private static final String RPT_PRIMARY_RECEIVED = "PRIMARY_RECEIVED";
    private static final String RPT_BACKUP_RECEIVED = "BACKUP_RECEIVED";
    private static final String RPT_PRIMARY_ANALYZED = "PRIMARY_ANALYZED";
    private static final String RPT_BACKUP_ANALYZED = "BACKUP_ANALYZED";
    /** Sample C_AnalysisSampleType: "Primary" counts as Primary; any value starting "Backup" counts as Backup (B2S1-264). */
    private static final String ANALYSIS_SAMPLE_TYPE_PRIMARY = "Primary";
    private static final String ANALYSIS_SAMPLE_TYPE_BACKUP_PREFIX = "Backup";
    /** Table 4 R² for logistic (4-PL / 5-PL) fits (Sherri, 21 Oct). */
    private static final String NOT_APPLICABLE = "N/A";
    /** C_ReanalysisReason value that marks an ISR result (B2S1-267). */
    private static final String REANALYSIS_REASON_ISR = "ISR";
    /** [[RPT][NAME]] placeholders in the Table 8 summary rows. */
    private static final String RPT_ISR_N_OF_N = "ISR_N_OF_N";
    private static final String RPT_ISR_PCT_PASS = "ISR_PCT_PASS";
    /** B2S1-260 [[RPT][NAME]] placeholders in Section 3. */
    private static final String RPT_CURVE_FIT_MODEL = "CURVE_FIT_MODEL";
    private static final String RPT_REGRESSION_SOFTWARE = "REGRESSION_SOFTWARE";
    private static final String RPT_VALIDATION_REPORT_NUMBER = "VALIDATION_REPORT_NUMBER";
    private static final String RPT_INSTRUMENT = "INSTRUMENT";
    /** B2S1-261 [[RPT][NAME]] placeholders in Section 4. */
    private static final String RPT_SAMPLES_RECEIVED = "SAMPLES_RECEIVED";
    private static final String RPT_RECEIPT_CONDITION_TEXT = "RECEIPT_CONDITION_TEXT";
    private static final String RPT_LAST_ANALYSIS_DATE = "LAST_ANALYSIS_DATE";
    private static final String RPT_SHIPMENT_COUNT = "SHIPMENT_COUNT";
    private static final String RPT_STORAGE_CONDITION = "STORAGE_CONDITION";
    private static final String RPT_STORAGE_LOCATION = "STORAGE_LOCATION";
    private static final String RPT_STORAGE_DEVIATIONS_TEXT = "STORAGE_DEVIATIONS_TEXT";
    private static final String RPT_EARLIEST_COLLECTION_DATE = "EARLIEST_COLLECTION_DATE";
    private static final String RPT_MAX_STORAGE_DAYS = "MAX_STORAGE_DAYS";
    private static final String RPT_BEBA_SUBJECT_TEXT = "BEBA_SUBJECT_TEXT";
    /** B2S1-261 default until B2S settle the storage deviation scope; the PI edits it (Rob, 3 Dec). */
    private static final String DEFAULT_STORAGE_DEVIATIONS_TEXT =
            "No storage deviations occurred between first sample receipt and last analysis.";
    private static final String BEBA_SUBJECT_TEXT = " Subject IDs are listed in Table 1.";
    private static final String RECEIPT_DAMAGED_CONTAINER = "Damaged Container";
    private static final long MILLIS_PER_DAY = 24L * 60 * 60 * 1000;
    /** B2S1-261: Sample Receipt → C_ReceiptCondition value → wording in the receipt sentence, in this order. */
    private static final Map<String, String> RECEIPT_CONDITION_WORDING = new LinkedHashMap<>();
    static {
        RECEIPT_CONDITION_WORDING.put("Dry Ice Present", "frozen on dry ice");
        RECEIPT_CONDITION_WORDING.put("Frozen", "frozen");
        RECEIPT_CONDITION_WORDING.put("Cold Pack/Wet Ice", "on wet ice");
        RECEIPT_CONDITION_WORDING.put("Ambient", "at ambient temperature");
    }
    private static final String RPT_MRD = "MRD";
    private static final String RPT_STD_LOWEST = "STD_LOWEST";
    private static final String RPT_STD_HIGHEST = "STD_HIGHEST";
    private static final String RPT_QC_CONCENTRATIONS = "QC_CONCENTRATIONS";
    private static final String RPT_QC_LEVELS_AND_CONCENTRATIONS = "QC_LEVELS_AND_CONCENTRATIONS";
    /** 3.2 acceptance criteria lines for the Calibration Curve – Quantitative Range and Quality Controls rows. */
    private static final String RPT_STD_ACCEPTANCE_CRITERIA = "STD_ACCEPTANCE_CRITERIA";
    private static final String RPT_QC_ACCEPTANCE_CRITERIA = "QC_ACCEPTANCE_CRITERIA";
    /** A Standard or QC whose DataRecordName contains this text (case ignored) is the LLOQ / ULOQ level. */
    private static final String LLOQ_MARKER = "LLOQ";
    private static final String ULOQ_MARKER = "ULOQ";
    /** 3.2 Regression Software default; the PI edits it in the preview for current studies (Rob, 18 Nov). */
    private static final String DEFAULT_REGRESSION_SOFTWARE = "Sapio";
    /**
     * B2S1-260 values with no source yet (ticket gaps, B2S1-186, 26.10) or entered by the PI.
     * AC 6: a pre-filled value with no data shows as a visible blank.
     */
    private static final List<String> RPT_BLANK_SECTION_3 = List.of(
            "WEIGHTING", "REFERENCE_STANDARD", "ANCHOR_CONCENTRATIONS",
            "INSTRUMENT_MODEL", "SAPIO_VERSION",
            "REAGENT_NAME", "REAGENT_VENDOR", "REAGENT_PART_LOT", "REAGENT_EXPIRY");
    /** Pick list of Dose Route definitions for the Table 7 footnote, entries like "SC: Subcutaneous" (B2S1-266). */
    private static final String DOSE_ROUTE_DEFINITIONS_PICKLIST = "Report \u2013 Dose Route Definitions";
    /** Text before the Reasons For Reassay list in the Table 7 footnote. The term definitions sit before it. */
    private static final String REASONS_FOR_REASSAY = "Reasons For Reassay";
    private static final String BLQ = "BLQ";
    private static final String ALQ = "ALQ";
    private static final String LLOQ = "LLOQ";
    private static final String ULOQ = "ULOQ";
    /** SBA_AssayDetectionQuality values for out-of-range results (B2S1-266). */
    private static final String DETECTION_QUALITY_BQL = "BQL";
    private static final String DETECTION_QUALITY_AQL = "AQL";

    private static final String TABLE_STYLE = "border-collapse: collapse; table-layout: fixed; word-break: break-word;"
            + " overflow-wrap: anywhere; text-align: center;";
    private static final String HEAD_CELL = "border: 1px solid #000; font-weight: bold; padding: 2pt;";
    private static final String BODY_CELL = "border: 1px solid #000; padding: 2pt;";

    private static final DateTimeFormatter REPORT_DATE = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    /** [[DataType][Field]], with any spaces inside the brackets. */
    private static final Pattern FIELD_MACRO = Pattern.compile(
            "\\[\\[\\s*([A-Za-z_][A-Za-z0-9_]*)\\s*\\]\\s*\\[\\s*([A-Za-z_][A-Za-z0-9_]*)\\s*\\]\\]");

    private final ExemplarContext exemplarContext;
    private final User user;
    private final DataMgmtServer dataMgmtServer;
    private final DataRecordManager dataRecordManager;
    private final ClientCallbackOperations clientCallback;
    private final RecordModelManager recMan;
    private final RecordModelRelationshipManager relationshipMan;
    private final Logger logger;

    /** The calling plugin passes its own dataRecordManager and clientCallback. */
    public PKSampleAnalysisReportGenerator(ExemplarContext exemplarContext, DataRecordManager dataRecordManager,
            ClientCallbackOperations clientCallback) {
        this.exemplarContext = exemplarContext;
        this.user = exemplarContext.getUser();
        this.dataMgmtServer = exemplarContext.getDataMgmtServer();
        this.dataRecordManager = dataRecordManager;
        this.clientCallback = clientCallback;
        this.recMan = exemplarContext.getInstance(RecordModelManager.class);
        this.relationshipMan = recMan.getRelationshipManager();
        this.logger = exemplarContext.getLogger();
    }

    /** True when the user's current group may generate the PK report. */
    public static boolean isAllowedGroup(User user) throws RemoteException {
        return user.getUserGroup() != null && ALLOWED_GROUPS.contains(user.getUserGroup().getGroupName());
    }

    /**
     * Generates the report for this Study from the named Report Builder template.
     * Returns false when the user cancels or the report could not be built; the reason has been shown.
     */
    public boolean generate(StudyModel study, String templateName) throws Throwable {
        SBA_MasterAssayModel assay = selectMasterAssay(study);
        if (assay == null) {
            return false;
        }
        // GLP / BE-BA wording and the signing steps come from PK Report Study Type Config (B2S1-136)
        PKReportConfigHelper configHelper = new PKReportConfigHelper(exemplarContext, dataRecordManager);
        C_PKReportStudyTypeConfigModel studyTypeConfig = configHelper.categoryFor(study.getStudyType());
        if (studyTypeConfig == null) {
            clientCallback.displayError(PKReportConfigHelper.notSetUpMessage(study.getStudyType()));
            return false;
        }
        boolean glp = PKReportConfigHelper.SOP_CATEGORY_GLP.equals(studyTypeConfig.getC_SOPCategory());
        boolean beBa = Boolean.TRUE.equals(studyTypeConfig.getC_IsBEBA());
        List<C_PKReportSignerConfigModel> signingSteps = configHelper.signingSteps(studyTypeConfig.getC_SOPCategory());

        relationshipMan.loadPath(List.of(study), RelationshipPath.child(C_PKReportModel.class));
        C_PKReportModel lastReleased = lastReleasedReport(study, assay.getRecordId());
        ReportDetails details = promptReportDetails(lastReleased == null ? null : lastReleased.getC_ReportNumber());
        if (details == null) {
            return false;
        }
        List<Appendix> appendices = uploadAppendices();
        relationshipMan.loadPath(List.of(assay), RelationshipPath.child(SBA_AssayAnalyteModel.class));
        // Missing records do not stop the report: their placeholders are filled with blanks.
        SBA_AssayAnalyteModel analyte = firstChild(assay, SBA_AssayAnalyteModel.class);
        // A path cannot branch, so each chain is its own bulk load. All of them finish before any relationship is read.
        relationshipMan.loadPath(List.of(study), RelationshipPath.parent(ProjectModel.class)
                .parent(DirectoryModel.class).child(C_SponsorAddressModel.class));
        relationshipMan.loadPath(List.of(study), RelationshipPath.parent(ProjectModel.class)
                .child(C_SponsorContactModel.class));
        ProjectModel project = study.get(Parent.ofType(ProjectModel.class));
        DirectoryModel directory = project == null ? null : project.get(Parent.ofType(DirectoryModel.class));
        C_SponsorAddressModel address = directory == null ? null : firstChild(directory, C_SponsorAddressModel.class);
        C_SponsorContactModel contact = project == null ? null : firstChild(project, C_SponsorContactModel.class);

        RbTemplate template = dataMgmtServer.getRbTemplateManager(user).getRbTemplate(templateName, user);
        if (template == null) {
            clientCallback.displayError("Report template \"" + templateName + "\" was not found.");
            return false;
        }
        // [[RPT][NAME]] values are inserted as HTML, so plain text is escaped here.
        Map<String, String> rptValues = new HashMap<>();
        // Signers are chosen at Route for Signature, so there is no management signatory at Generate (B2S1-136)
        rptValues.put(RPT_MANAGEMENT_NAME, "");
        rptValues.put(RPT_REPORT_NUMBER, escapeHtml(details.reportNumber()));
        rptValues.put(RPT_REPORT_DATE, details.reportDate() == null ? ""
                : REPORT_DATE.format(Instant.ofEpochMilli(details.reportDate()).atZone(ZoneId.systemDefault())));
        rptValues.put(RPT_QA_AUDIT_DATES, multiLineHtml(details.qaAuditDates()));
        rptValues.put(RPT_SIGNATURE_BLOCKS, signatureBlocks(signingSteps));
        rptValues.put(RPT_STATUS_BANNER, DRAFT_BANNER);
        boolean unblinded = UNBLINDED.equals(study.getC_BlindingStatus());
        rptValues.put(RPT_UNBLINDED_LINE, unblinded ? "DATA IS UNBLINDED" : "");
        rptValues.put(RPT_UNBLINDED_FOOTER, unblinded ? "CONFIDENTIAL - UNBLINDED" : "CONFIDENTIAL");
        rptValues.put(RPT_SITE_LABEL, glp ? "Test Site" : "Bioanalytical Site");
        rptValues.put(RPT_MANAGEMENT_TITLE, glp ? "Test Site Management" : "B2S Management");
        rptValues.put(RPT_GLP_TEST_FACILITY_BLOCK, glp ? testFacilityBlock(study.getC_TestFacility()) : "");
        // B2S1-259: " from [Test Facility]" for GLP studies. C_TestFacility is pasted as entered; blank means no text.
        String testFacility = study.getC_TestFacility();
        rptValues.put(RPT_GLP_FROM_TEST_FACILITY,
                glp && StringUtils.isNotBlank(testFacility) ? " from " + escapeHtml(testFacility.trim()) : "");
        // Tables 3, 5, 6 and 7 share one set of run loads. They go in before fillTemplate so the macros
        // in the new Table 3 and 5 headings are filled with the rest.
        RunData runData = loadRunData(assay);
        String analyteName = analyte == null ? null : analyte.getSBA_AnalyteName();
        Map<String, String> tablesToReplace = new LinkedHashMap<>();
        Map<String, String> rowsToAdd = new LinkedHashMap<>();
        Map<String, String> footnoteTerms = new LinkedHashMap<>();
        buildControlTables(assay, analyte, runData, analyteName, tablesToReplace, rptValues);
        buildSampleTableRows(runData, assay, analyte, rowsToAdd, footnoteTerms, rptValues);
        Map<String, List<String>> repeatedRows = new LinkedHashMap<>();
        buildMethodsValues(assay, runData, rptValues, repeatedRows);
        // B2S1-264 build note 5: Section 4 and Table 1 read the same Study samples, loaded once
        List<SampleModel> studySamples = loadStudySamples(study);
        buildReceiptValues(studySamples, assay, runData, beBa, rptValues);
        buildStudySamplesRows(studySamples, runData, rowsToAdd, rptValues);
        buildRunTables(assay, runData, beBa, tablesToReplace, rowsToAdd);
        applyTables(template, tablesToReplace, rowsToAdd, footnoteTerms, repeatedRows);
        fillTemplate(template, study, project, directory, address, contact, assay, analyte, rptValues);

        for (RbEntry entry : template.getEntryList()) {
            entry.setReadOnly(false);
        }
        // Builder booleans start false and replace the context defaults, so each edit has to be turned on here.
        RbInterfaceContext report = RbInterfaceContext.builder()
                .report(template)
                .isReadOnly(false)
                .isMainToolbarPluginsEnabled(true)
                .isToolKitGrabbersEnabled(true)
                .isNewPageGrabberEnabled(true)
                .isFormViewGrabberEnabled(true)
                .isTableViewGrabberEnabled(true)
                .isImageGrabberEnabled(true)
                .isDashboardGrabberEnabled(true)
                .isPluginGrabbersEnabled(true)
                .isStaticTextGrabberEnabled(true)
                .isPageNumberGrabberEnabled(true)
                .isDateGrabberEnabled(true)
                .isEditRecordDataEnabled(true)
                .isModifyPageSizeEnabled(true)
                .isModifyPageMarginsEnabled(true)
                .isSectionsResizable(true)
                .isSectionsDraggable(true)
                .isSectionsConfigModifiable(true)
                .isSectionsStyleModifiable(true)
                .isPagesStyleModifiable(true)
                .isTemplateCreatedEntriesRemovable(true)
                .isTemplateCreatedSectionsRemovable(true)
                .isSectionsAddable(true)
                .isPagesAddable(true)
                // Download stays disabled until the report is Released (B2S1-136 section 4, item 6)
                .isDisableDownloadPdfButton(true)
                .build();
        RbInterfaceCriteria criteria = RbInterfaceCriteria.builder().rbInterfaceContext(report).build();
        RbInterfaceResponse response;
        try {
            response = clientCallback.showReportBuilder(criteria, user);
        } catch (UserRequestedCancelServerException cancel) {
            return false;
        }
        if (response == null || response.getRbInterfaceContext() == null
                || response.getRbInterfaceContext().getRbTemplate() == null) {
            return false;
        }
        byte[] pdf = clientCallback.getReportBuilderPdf(response.getRbInterfaceContext(), user);
        if (pdf == null || pdf.length == 0) {
            clientCallback.displayError("The PK report could not be generated as a PDF.");
            return false;
        }
        byte[] reportWithAppendices;
        try {
            reportWithAppendices = appendPdfs(pdf, appendices);
        } catch (IOException e) {
            clientCallback.displayError("The appendices could not be added to the PK report: " + e.getMessage());
            return false;
        }

        C_PKReportModel pkReport = study.add(Child.ofType(C_PKReportModel.class));
        pkReport.setC_Assay(assay.getRecordId());
        pkReport.setC_ReportVersion(lastReleased == null || lastReleased.getC_ReportVersion() == null
                ? 1 : lastReleased.getC_ReportVersion() + 1);
        pkReport.setC_Status(STATUS_DRAFT);
        pkReport.setC_ReportNumber(details.reportNumber());
        pkReport.setC_ReportDate(details.reportDate());
        pkReport.setC_SummaryOfChanges(details.summaryOfChanges());
        pkReport.setC_QAAuditDates(details.qaAuditDates());
        pkReport.setFilePath(StringUtils.defaultIfBlank(study.getDataRecordName(), "Study") + "_PK_Report.pdf");
        pkReport.set(AttachmentData.bytes(reportWithAppendices));
        recMan.storeAndCommit("Generate PK Report");
        return true;
    }

    /**
     * The Released C_PKReport with the highest version for this Study and Master Assay, or null.
     * A new report is that version + 1 (or 1), and its Report Number is prefilled from it (B2S1-136).
     */
    private static C_PKReportModel lastReleasedReport(StudyModel study, Long assayRecordId) {
        C_PKReportModel latest = null;
        for (C_PKReportModel report : study.get(Children.ofType(C_PKReportModel.class))) {
            if (assayRecordId == null || !assayRecordId.equals(report.getC_Assay())
                    || !STATUS_RELEASED.equals(report.getC_Status()) || report.getC_ReportVersion() == null) {
                continue;
            }
            if (latest == null || report.getC_ReportVersion() > latest.getC_ReportVersion()) {
                latest = report;
            }
        }
        return latest;
    }

    /** The values entered in the report details prompt. */
    private record ReportDetails(String reportNumber, Long reportDate, String summaryOfChanges, String qaAuditDates) {
    }

    /**
     * B2S1-136 section 3, step 1: Report Number, Report Date (default today), Summary of Changes (optional)
     * and QA Audit Dates, asked before the report is rendered. Cancel returns null.
     */
    private ReportDetails promptReportDetails(String reportNumberPrefill) throws Throwable {
        FormBuilder formBuilder = new FormBuilder();
        formBuilder.addField(VeloxFieldDefinition.stringFieldBuilder()
                .dataFieldName(DETAIL_REPORT_NUMBER)
                .displayName("Report Number")
                .required(true)
                .editable(true)
                .defaultValue(reportNumberPrefill)
                .build());
        formBuilder.addField(VeloxFieldDefinition.dateFieldBuilder()
                .dataFieldName(DETAIL_REPORT_DATE)
                .displayName("Report Date")
                .required(true)
                .editable(true)
                // The date builder takes its default as text; @today is the same default C_ReportDate uses
                .defaultValue("@today")
                .build());
        formBuilder.addField(VeloxFieldDefinition.stringFieldBuilder()
                .dataFieldName(DETAIL_SUMMARY_OF_CHANGES)
                .displayName("Summary of Changes")
                .required(false)
                .editable(true)
                .build());
        formBuilder.addField(VeloxFieldDefinition.stringFieldBuilder()
                .dataFieldName(DETAIL_QA_AUDIT_DATES)
                .displayName("QA Audit Dates")
                .required(false)
                .editable(true)
                .numLines(4)
                .build());
        Map<String, Object> entered;
        try {
            entered = clientCallback.showFieldEntryDialog("Report Details",
                    "Enter the details for this PK report.", formBuilder.getTemporaryDataType(), user);
        } catch (UserRequestedCancelServerException cancel) {
            return null;
        }
        if (entered == null) {
            return null;
        }
        Object rawDate = entered.get(DETAIL_REPORT_DATE);
        return new ReportDetails(
                trimmedOrNull(entered.get(DETAIL_REPORT_NUMBER)),
                rawDate instanceof Number date ? date.longValue() : null,
                trimmedOrNull(entered.get(DETAIL_SUMMARY_OF_CHANGES)),
                trimmedOrNull(entered.get(DETAIL_QA_AUDIT_DATES)));
    }

    private static String trimmedOrNull(Object value) {
        return value == null ? null : StringUtils.trimToNull(value.toString());
    }

    /** Escaped text with its line breaks kept as {@code <br>}. Blank gives an empty string. */
    private static String multiLineHtml(String value) {
        return escapeHtml(value).replace("\r\n", "\n").replace("\n", "<br>");
    }

    /**
     * B2S1-136 section 3, step 7: one block per signing step for the Study Type's SOP category, in Signature Order.
     * Unsigned blocks print the role and a blank line. No steps gives an empty string.
     */
    private static String signatureBlocks(List<C_PKReportSignerConfigModel> steps) {
        StringBuilder html = new StringBuilder();
        for (C_PKReportSignerConfigModel step : steps) {
            html.append("<table style=\"width:100%;border-collapse:collapse;table-layout:fixed;word-break:break-word;")
                    .append("overflow-wrap:anywhere;margin:0 0 24pt 0;\"><tr>")
                    .append("<td style=\"width:65%;border-top:1px solid #000;padding-top:2pt;\">")
                    .append(escapeHtml(step.getC_SignerRole()))
                    .append("</td><td style=\"width:5%;\"></td>")
                    .append("<td style=\"width:30%;border-top:1px solid #000;padding-top:2pt;vertical-align:top;\">Date</td>")
                    .append("</tr></table>");
        }
        return html.toString();
    }

    /** The title page Test Facility block for GLP studies, as written in the spec. Line breaks in the field are kept. */
    private static String testFacilityBlock(String testFacility) {
        String lines = escapeHtml(StringUtils.defaultString(testFacility)).replace("\r\n", "\n").replace("\n", "<br>");
        return "<div style=\"margin:0 0 14pt 0;\"><b>Test Facility</b>:<br>" + lines + "</div>";
    }

    /** One uploaded appendix file. */
    private record Appendix(String label, String fileName, byte[] bytes) {
    }

    /**
     * Asks the user to upload each appendix in APPENDIX_LABELS order.
     * Every upload is optional: cancelling the dialog skips that appendix and moves on to the next.
     * A file that cannot be read or is not a PDF is reported to the user and skipped.
     */
    private List<Appendix> uploadAppendices() throws Throwable {
        List<Appendix> appendices = new ArrayList<>(APPENDIX_LABELS.size());
        for (String label : APPENDIX_LABELS) {
            String filePath;
            try {
                filePath = clientCallback.showFileDialog(ReadFileDialogCriteria.builder()
                        .title("Upload " + label + " (PDF, optional)")
                        .extension("pdf")
                        .showCameraButton(false)
                        .showImageEditor(false)
                        .build());
            } catch (UserRequestedCancelServerException skipped) {
                continue;
            }
            if (StringUtils.isBlank(filePath) || clientCallback.isAborted()) {
                continue;
            }
            byte[] fileBytes = StreamingUtil.readBytesFromUser(filePath, exemplarContext);
            if (fileBytes == null || fileBytes.length == 0) {
                clientCallback.displayError("Could not read the file uploaded for " + label + ". It will be left out.");
                continue;
            }
            String fileName = new File(filePath).getName();
            if (!isPdf(fileName, fileBytes)) {
                clientCallback.displayError(label + " must be a PDF file. \"" + fileName + "\" is not a PDF, so it will be left out.");
                continue;
            }
            appendices.add(new Appendix(label, fileName, fileBytes));
        }
        return appendices;
    }

    /**
     * Returns one PDF: the filled report's pages, then each appendix's pages in list order.
     * With no appendices the report PDF is returned unchanged.
     * The report and the appendices are copied as they are; nothing inside them is changed.
     */
    private static byte[] appendPdfs(byte[] reportPdf, List<Appendix> appendices) throws IOException {
        if (appendices.isEmpty()) {
            return reportPdf;
        }
        PDFMergerUtility merger = new PDFMergerUtility();
        merger.addSource(new RandomAccessReadBuffer(reportPdf));
        for (Appendix appendix : appendices) {
            merger.addSource(new RandomAccessReadBuffer(appendix.bytes()));
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        merger.setDestinationStream(out);
        merger.mergeDocuments(IOUtils.createMemoryOnlyStreamCache());
        return out.toByteArray();
    }

    /** A PDF has a .pdf name and starts with the "%PDF" header. */
    private static boolean isPdf(String fileName, byte[] bytes) {
        return StringUtils.endsWithIgnoreCase(fileName, ".pdf")
                && bytes.length >= 4 && bytes[0] == '%' && bytes[1] == 'P' && bytes[2] == 'D' && bytes[3] == 'F';
    }

    /**
     * Loads the Study's Master Assays in one path. A single assay is used as-is.
     * Several assays open a single-select record dialog. Cancel or a missing assay returns null.
     */
    private SBA_MasterAssayModel selectMasterAssay(StudyModel study) throws Throwable {
        relationshipMan.loadPath(List.of(study), RelationshipPath.child(SBA_MasterAssayModel.class));
        List<SBA_MasterAssayModel> assays = new ArrayList<>(study.get(Children.ofType(SBA_MasterAssayModel.class)));
        if (assays.isEmpty()) {
            clientCallback.displayError("This Study has no Master Assay, so the report cannot be filled in.");
            return null;
        }
        if (assays.size() == 1) {
            return assays.get(0);
        }

        DataTypeDefinition definition = exemplarContext.getInstance(DataTypeManager.class)
                .getDataTypeDefinition(SBA_MasterAssayModel.DATA_TYPE_NAME);
        if (definition == null) {
            clientCallback.displayError("The Master Assay data type could not be retrieved.");
            return null;
        }
        TemporaryDataType tempType = definition.getTemporaryDataType(user);
        String assayLabel = exemplarContext.getInstance(DataTypeHelper.class).getDisplayName(SBA_MasterAssayModel.DATA_TYPE_NAME);
        List<Map<String, Object>> selection = clientCallback.showDataRecordSelectionDialog(
                "Select the " + assayLabel + " for this report.",
                DataRecordSelectionCriteria.builder()
                        .temporaryDataType(tempType)
                        .multiSelect(false)
                        .records(RecordModelUtil.getClonedFieldsList(assays))
                        .build(),
                user);
        if (selection == null || selection.isEmpty() || clientCallback.isAborted()) {
            return null;
        }
        Object rawId = selection.get(0).get(SBA_MasterAssayModel.RECORD_ID);
        if (!(rawId instanceof Number)) {
            clientCallback.displayError("The selected Master Assay could not be retrieved.");
            return null;
        }
        Map<Long, SBA_MasterAssayModel> assaysById =
                RecordModelUtil.mapRecordsByFieldValue(assays, SBA_MasterAssayModel.RECORD_ID);
        SBA_MasterAssayModel selected = assaysById.get(((Number) rawId).longValue());
        if (selected == null) {
            clientCallback.displayError("The selected Master Assay could not be retrieved.");
        }
        return selected;
    }

    /** One Standard or QC level: a column of Table 3 or Table 5. */
    private record Level(long parentRecordId, String name, Double nominal) {
    }

    /** One accepted plate, with its control results grouped by the record ID of their Standard or QC. */
    private record AcceptedPlate(String plateId, Map<Long, List<SBA_AssayRunControlResultModel>> controlsByLevel) {
    }

    /** The Master Assay's runs and their children, loaded once for Tables 3, 5, 6 and 7. */
    private record RunData(List<SBA_MasterAssayRunModel> runs, List<SBA_MasterAssayRunModel> countedRuns) {
    }

    /**
     * Loads everything Tables 3, 5, 6 and 7 read from the runs, one bulk call per data type:
     * runs, B2S1-222 inter-assay results, plate results and sample results (all runs), and control results
     * (counted runs only). Standard, QC and Sample parents are loaded where their filtered lists are built.
     */
    private RunData loadRunData(SBA_MasterAssayModel assay) throws Throwable {
        relationshipMan.loadChildren(assay, SBA_MasterAssayRunModel.class);
        relationshipMan.loadChildren(assay, C_InterAssayLevelResultModel.class);
        List<SBA_MasterAssayRunModel> runs = new ArrayList<>(assay.get(Children.ofType(SBA_MasterAssayRunModel.class)));
        // Runs that count, same rule as B2S1-222: Analysis runs that were not rejected
        List<SBA_MasterAssayRunModel> countedRuns = new ArrayList<>();
        for (SBA_MasterAssayRunModel run : runs) {
            if (ASSAY_RUN_TYPE_ANALYSIS.equals(run.getSBA_AssayRunType())
                    && !RUN_RESULT_REJECT.equals(run.getSBA_RunResult())) {
                countedRuns.add(run);
            }
        }
        if (!runs.isEmpty()) {
            relationshipMan.loadChildren(runs, SBA_AssayRunResultModel.class);
            relationshipMan.loadChildren(runs, SBA_AssayRunSampleResultModel.class);
        }
        if (!countedRuns.isEmpty()) {
            relationshipMan.loadChildren(countedRuns, SBA_AssayRunControlResultModel.class);
        }
        return new RunData(runs, countedRuns);
    }

    /**
     * B2S1-265: builds the Table 3 (Standards) and Table 5 (QC) grids with one column per level and
     * one row per accepted plate on a counted run, followed by the B2S1-222 statistics.
     * Loads the Standard and QC parents of the control results used (2 calls).
     * Missing records leave blank cells. Nothing here stops the report.
     */
    private void buildControlTables(SBA_MasterAssayModel assay, SBA_AssayAnalyteModel analyte, RunData runData,
            String analyteName, Map<String, String> tablesToReplace, Map<String, String> rptValues) throws Throwable {
        // Accepted plates (SBA_AcceptOrReject = Accept) and the control results for this analyte with the same Plate ID on the same run.
        Map<String, List<SBA_AssayRunControlResultModel>> controlsByPlate = new LinkedHashMap<>();
        List<SBA_AssayRunControlResultModel> controls = new ArrayList<>();
        for (SBA_MasterAssayRunModel run : runData.countedRuns()) {
            Map<String, List<SBA_AssayRunControlResultModel>> runControlsByPlate = new HashMap<>();
            for (SBA_AssayRunControlResultModel control : run.get(Children.ofType(SBA_AssayRunControlResultModel.class))) {
                if (!isReportAnalyte(analyteName, control.getSBA_AnalyteName())) {
                    continue;
                }
                runControlsByPlate.computeIfAbsent(StringUtils.defaultString(control.getSBA_PlateId()),
                        ignored -> new ArrayList<>()).add(control);
            }
            Set<String> seenPlates = new HashSet<>();
            for (SBA_AssayRunResultModel plate : run.get(Children.ofType(SBA_AssayRunResultModel.class))) {
                String plateId = plate.getSBA_PlateId();
                if (!MasterAssayRunApprovalHelper.ACCEPT.equals(plate.getSBA_AcceptOrReject())
                        || StringUtils.isBlank(plateId) || !seenPlates.add(plateId)) {
                    continue;
                }
                List<SBA_AssayRunControlResultModel> plateControls = runControlsByPlate.getOrDefault(plateId, List.of());
                controlsByPlate.computeIfAbsent(plateId, ignored -> new ArrayList<>()).addAll(plateControls);
                controls.addAll(plateControls);
            }
        }
        if (!controls.isEmpty()) {
            relationshipMan.loadParents(controls, MASTER_ASSAY_STANDARD);
            relationshipMan.loadParents(controls, MASTER_ASSAY_QC);
        }

        // Group each plate's controls under their Standard or QC, and collect the levels.
        Map<Long, Level> standardLevels = new HashMap<>();
        Map<Long, Level> qcLevels = new HashMap<>();
        // The Standard and QC records themselves, for the 3.2 acceptance limits (B2S1-260)
        Map<Long, RecordModel> standardParents = new LinkedHashMap<>();
        Map<Long, RecordModel> qcParents = new LinkedHashMap<>();
        List<AcceptedPlate> plates = new ArrayList<>();
        for (Map.Entry<String, List<SBA_AssayRunControlResultModel>> entry : controlsByPlate.entrySet()) {
            Map<Long, List<SBA_AssayRunControlResultModel>> byLevel = new HashMap<>();
            for (SBA_AssayRunControlResultModel control : entry.getValue()) {
                RecordModel parent = control.get(Parent.ofType(MASTER_ASSAY_STANDARD));
                Map<Long, Level> levels = standardLevels;
                String nameField = STANDARD_NAME_FIELD;
                if (parent == null) {
                    parent = control.get(Parent.ofType(MASTER_ASSAY_QC));
                    levels = qcLevels;
                    nameField = QC_NAME_FIELD;
                }
                if (parent == null) {
                    continue;
                }
                long parentId = parent.getRecordId();
                (levels == qcLevels ? qcParents : standardParents).putIfAbsent(parentId, parent);
                Level level = levels.get(parentId);
                if (level == null || (level.nominal() == null && control.getSBA_TheoreticalValue() != null)) {
                    levels.put(parentId, new Level(parentId,
                            StringUtils.defaultString((String) parent.getField(nameField)), control.getSBA_TheoreticalValue()));
                }
                byLevel.computeIfAbsent(parentId, ignored -> new ArrayList<>()).add(control);
            }
            plates.add(new AcceptedPlate(entry.getKey(), byLevel));
        }
        plates.sort(Comparator.comparing(AcceptedPlate::plateId));

        // Statistics from B2S1-222, keyed by control type and level name.
        Map<String, C_InterAssayLevelResultModel> statsByLevel = new HashMap<>();
        for (C_InterAssayLevelResultModel stats : assay.get(Children.ofType(C_InterAssayLevelResultModel.class))) {
            if (stats.getC_AnalyteName() != null && !isReportAnalyte(analyteName, stats.getC_AnalyteName())) {
                continue;
            }
            statsByLevel.putIfAbsent(stats.getC_ControlType() + "|" + stats.getC_Level(), stats);
        }

        List<Level> standards = new ArrayList<>(standardLevels.values());
        standards.sort(Comparator.comparing(Level::name));
        List<Level> qcs = new ArrayList<>(qcLevels.values());
        qcs.sort(Comparator.<Level, Double>comparing(Level::nominal, Comparator.nullsLast(Comparator.reverseOrder()))
                .thenComparing(Level::name));

        tablesToReplace.put(TABLE_3_CAPTION, buildStandardsTable(standards, plates, statsByLevel));
        tablesToReplace.put(TABLE_5_CAPTION, buildQcTable(qcs, plates, statsByLevel));

        // B2S1-260 Sections 3.2, 3.4 and 3.5: method-level nominals (Rob, 3 Dec)
        Map<String, Double> standardNominals = methodNominals(CONTROL_TYPE_STANDARD, standards, statsByLevel);
        Map<String, Double> qcNominals = methodNominals(CONTROL_TYPE_QC, qcs, statsByLevel);
        // 3.4 working range: leave out zero blanks and anchor points (Rob, 4 Dec). Until the 26.10 anchor flag exists,
        // anchors are the standards outside the Analyte's LLOQ–ULOQ range.
        Double analyteLloq = analyte == null ? null : analyte.getSBA_LLOQ();
        Double analyteUloq = analyte == null ? null : analyte.getSBA_ULOQ();
        List<Double> standardValues = new ArrayList<>();
        for (Double nominal : standardNominals.values()) {
            if (nominal > 0
                    && (analyteLloq == null || nominal >= analyteLloq)
                    && (analyteUloq == null || nominal <= analyteUloq)) {
                standardValues.add(nominal);
            }
        }
        rptValues.put(RPT_STD_LOWEST, standardValues.isEmpty() ? "" : displayValue("", standardValues.get(0)));
        rptValues.put(RPT_STD_HIGHEST,
                standardValues.isEmpty() ? "" : displayValue("", standardValues.get(standardValues.size() - 1)));
        List<String> qcConcentrations = new ArrayList<>();
        List<String> qcLevelLabels = new ArrayList<>();
        for (Map.Entry<String, Double> qc : qcNominals.entrySet()) {
            qcConcentrations.add(displayValue("", qc.getValue()));
            qcLevelLabels.add(escapeHtml(qc.getKey()) + ": " + displayValue("", qc.getValue()));
        }
        String unit = escapeHtml(StringUtils.trimToEmpty(assay.getSBA_ConcentrationUnits()));
        rptValues.put(RPT_QC_CONCENTRATIONS, String.join(", ", qcConcentrations));
        rptValues.put(RPT_QC_LEVELS_AND_CONCENTRATIONS,
                qcLevelLabels.isEmpty() ? "" : String.join(", ", qcLevelLabels) + (unit.isEmpty() ? "" : " " + unit));

        // B2S1-260 3.2 acceptance criteria (Lindsey, 3 Dec): each level's own CV / Max Bias %, CV falling back to
        // the Assay's Max QC CV% (or Max STD CV% for standards); LLOQ / ULOQ shown separately when they differ.
        rptValues.put(RPT_STD_ACCEPTANCE_CRITERIA, acceptanceText(standardParents.values(),
                SBA_MasterAssayStandardModel.SBA___CVPERCENT_LIMIT, SBA_MasterAssayStandardModel.SBA___FLAG_PCT_DIFF,
                SBA_MasterAssayStandardModel.DATA_RECORD_NAME, assay.getSBA_CVOfSTD(),
                "lower limit of quantitation (LLOQ)", "upper limit of quantitation (ULOQ)",
                "lower limit of quantitation (LLOQ) and upper limit of quantitation (ULOQ)"));
        rptValues.put(RPT_QC_ACCEPTANCE_CRITERIA, acceptanceText(qcParents.values(),
                SBA_MasterAssayQCModel.SBA___CVPERCENT_LIMIT, SBA_MasterAssayQCModel.SBA___FLAG_PCT_DIFF,
                SBA_MasterAssayQCModel.DATA_RECORD_NAME, assay.getSBA_CVOfQC(),
                "LLOQ", "ULOQ", "LLOQ and ULOQ"));
        // A QC set with no LLOQ / ULOQ level by name falls back to the general limits; log it so it isn't silent (Rob, 4 Dec)
        logMissingEndLevels(assay, qcParents.values(), SBA_MasterAssayQCModel.DATA_RECORD_NAME);
    }

    /** Logs when none of the QC levels' names contain LLOQ, or none contain ULOQ (case ignored). */
    private void logMissingEndLevels(SBA_MasterAssayModel assay, java.util.Collection<RecordModel> qcLevels,
            String nameField) {
        if (qcLevels.isEmpty()) {
            return;
        }
        boolean hasLloq = false;
        boolean hasUloq = false;
        for (RecordModel level : qcLevels) {
            String name = StringUtils.defaultString((String) level.getField(nameField));
            hasLloq |= StringUtils.containsIgnoreCase(name, LLOQ_MARKER);
            hasUloq |= StringUtils.containsIgnoreCase(name, ULOQ_MARKER);
        }
        if (!hasLloq || !hasUloq) {
            logger.info("PK report: Master Assay " + assay.getRecordId() + " has no QC level named "
                    + (!hasLloq && !hasUloq ? "LLOQ or ULOQ" : !hasLloq ? "LLOQ" : "ULOQ")
                    + "; its acceptance limits are reported with the other QC levels.");
        }
    }

    /** One level's acceptance limits. Either can be null (not set). */
    private record AcceptanceLimits(Double bias, Double cv) {
    }

    /**
     * B2S1-260 3.2 acceptance lines, in the template's layout: "± [bias]% Bias and ≤ [CV]% CV" for the other levels,
     * then the LLOQ / ULOQ levels (DataRecordName contains LLOQ / ULOQ) on their own line when their limits differ.
     * CV is the level's own limit, else the Assay fallback; bias is the level's own Max Bias % only.
     * Where levels disagree, the most common limits are used. Lines are joined with {@code <br>}.
     */
    private static String acceptanceText(java.util.Collection<RecordModel> levels, String cvField, String biasField,
            String nameField, Double cvFallback, String lloqLabel, String uloqLabel, String bothLabel) {
        List<AcceptanceLimits> other = new ArrayList<>();
        List<AcceptanceLimits> lloq = new ArrayList<>();
        List<AcceptanceLimits> uloq = new ArrayList<>();
        for (RecordModel level : levels) {
            Double cv = toDouble(level.getField(cvField));
            AcceptanceLimits limits = new AcceptanceLimits(toDouble(level.getField(biasField)), cv != null ? cv : cvFallback);
            String name = StringUtils.defaultString((String) level.getField(nameField));
            if (StringUtils.containsIgnoreCase(name, LLOQ_MARKER)) {
                lloq.add(limits);
            } else if (StringUtils.containsIgnoreCase(name, ULOQ_MARKER)) {
                uloq.add(limits);
            } else {
                other.add(limits);
            }
        }
        AcceptanceLimits common = mostCommon(other);
        AcceptanceLimits low = mostCommon(lloq);
        AcceptanceLimits high = mostCommon(uloq);
        List<String> lines = new ArrayList<>();
        if (common != null) {
            lines.add(limitsText(common));
        }
        boolean lowDiffers = low != null && !low.equals(common);
        boolean highDiffers = high != null && !high.equals(common);
        if (lowDiffers && highDiffers && low.equals(high)) {
            lines.add(limitsText(low) + " at " + bothLabel);
        } else {
            if (lowDiffers) {
                lines.add(limitsText(low) + " at " + lloqLabel);
            }
            if (highDiffers) {
                lines.add(limitsText(high) + " at " + uloqLabel);
            }
        }
        lines.removeIf(line -> line.isEmpty() || line.startsWith(" at "));
        return String.join("<br>", lines);
    }

    /** "± 20.0% Bias and ≤ 20.0% CV"; a part with no limit is left out. */
    private static String limitsText(AcceptanceLimits limits) {
        List<String> parts = new ArrayList<>();
        if (limits.bias() != null) {
            parts.add("&plusmn; " + formatOneDecimal(limits.bias()) + "% Bias");
        }
        if (limits.cv() != null) {
            parts.add("&le; " + formatOneDecimal(limits.cv()) + "% CV");
        }
        return String.join(" and ", parts);
    }

    /** The limits shared by the most levels (first seen wins a tie). Null when there are none. */
    private static AcceptanceLimits mostCommon(List<AcceptanceLimits> limits) {
        Map<AcceptanceLimits, Integer> counts = new LinkedHashMap<>();
        for (AcceptanceLimits limit : limits) {
            counts.merge(limit, 1, Integer::sum);
        }
        AcceptanceLimits best = null;
        int bestCount = 0;
        for (Map.Entry<AcceptanceLimits, Integer> count : counts.entrySet()) {
            if (count.getValue() > bestCount) {
                best = count.getKey();
                bestCount = count.getValue();
            }
        }
        return best;
    }

    private static Double toDouble(Object value) {
        return value instanceof Number number ? number.doubleValue() : null;
    }

    /**
     * Level name → method-level nominal for one control type, lowest first (B2S1-260, Rob 3 Dec):
     * C_InterAssayLevelResult.C_NominalConcentration, falling back to the runs' SBA_TheoreticalValue for a level
     * with no inter-assay result. Levels with no nominal are left out.
     */
    private static Map<String, Double> methodNominals(String controlType, List<Level> runLevels,
            Map<String, C_InterAssayLevelResultModel> statsByLevel) {
        Map<String, Double> nominals = new HashMap<>();
        for (C_InterAssayLevelResultModel stats : statsByLevel.values()) {
            if (controlType.equals(stats.getC_ControlType()) && stats.getC_Level() != null
                    && stats.getC_NominalConcentration() != null) {
                nominals.put(stats.getC_Level(), stats.getC_NominalConcentration());
            }
        }
        for (Level level : runLevels) {
            if (level.nominal() != null) {
                nominals.putIfAbsent(level.name(), level.nominal());
            }
        }
        List<Map.Entry<String, Double>> sorted = new ArrayList<>(nominals.entrySet());
        sorted.sort(Map.Entry.comparingByValue());
        Map<String, Double> ordered = new LinkedHashMap<>();
        for (Map.Entry<String, Double> entry : sorted) {
            ordered.put(entry.getKey(), entry.getValue());
        }
        return ordered;
    }

    /** True when the result is for the report's analyte. With no analyte name every result counts. */
    private static boolean isReportAnalyte(String analyteName, String resultAnalyteName) {
        return StringUtils.isBlank(analyteName) || analyteName.equals(resultAnalyteName);
    }

    /** Table 3: one row per accepted plate. A deactivated standard is marked "*". */
    private static String buildStandardsTable(List<Level> levels, List<AcceptedPlate> plates,
            Map<String, C_InterAssayLevelResultModel> statsByLevel) {
        List<List<String>> rows = new ArrayList<>();
        for (AcceptedPlate plate : plates) {
            List<String> row = new ArrayList<>();
            row.add(escapeHtml(plate.plateId()));
            for (Level level : levels) {
                List<String> values = new ArrayList<>();
                for (SBA_AssayRunControlResultModel control
                        : plate.controlsByLevel().getOrDefault(level.parentRecordId(), List.of())) {
                    String value = displayValue("", control.getSBA_MeanConcentration());
                    values.add(Boolean.FALSE.equals(control.getSBA_IsActive()) ? value + "*" : value);
                }
                row.add(String.join("<br>", values));
            }
            rows.add(row);
        }
        List<List<String>> summary = statsRows(levels, CONTROL_TYPE_STANDARD, statsByLevel, "% Bias (Mean):", false);
        return levelTable("100%", "16%", "Concentration ([[SBA_MasterAssay][SBA_ConcentrationUnits]])",
                levels, rows, summary);
    }

    /**
     * Table 5: one row per QC set on each accepted plate. There is no field naming the set, so the
     * plate's results at each level are taken in record order: the first of each level make row 1, and so on.
     */
    private static String buildQcTable(List<Level> levels, List<AcceptedPlate> plates,
            Map<String, C_InterAssayLevelResultModel> statsByLevel) {
        List<List<String>> rows = new ArrayList<>();
        for (AcceptedPlate plate : plates) {
            int sets = 0;
            Map<Long, List<SBA_AssayRunControlResultModel>> ordered = new HashMap<>();
            for (Level level : levels) {
                List<SBA_AssayRunControlResultModel> results =
                        new ArrayList<>(plate.controlsByLevel().getOrDefault(level.parentRecordId(), List.of()));
                results.sort(Comparator.comparing(RecordModel::getRecordId));
                ordered.put(level.parentRecordId(), results);
                sets = Math.max(sets, results.size());
            }
            for (int set = 0; set < sets; set++) {
                List<String> row = new ArrayList<>();
                row.add(escapeHtml(plate.plateId()));
                for (Level level : levels) {
                    List<SBA_AssayRunControlResultModel> results = ordered.get(level.parentRecordId());
                    row.add(set < results.size() ? displayValue("", results.get(set).getSBA_MeanConcentration()) : "");
                }
                rows.add(row);
            }
        }
        List<List<String>> summary = statsRows(levels, CONTROL_TYPE_QC, statsByLevel, "% Bias:", true);
        return levelTable("80%", "25%",
                "[[SBA_AssayAnalyte][SBA_AnalyteName]] Concentration ([[SBA_MasterAssay][SBA_ConcentrationUnits]])",
                levels, rows, summary);
    }

    /** n, Mean, % CV and % Bias rows (and % TE = |% Bias| + % CV when asked), each starting with its label. */
    private static List<List<String>> statsRows(List<Level> levels, String controlType,
            Map<String, C_InterAssayLevelResultModel> statsByLevel, String biasLabel, boolean withTotalError) {
        List<String> n = new ArrayList<>(List.of("n:"));
        List<String> mean = new ArrayList<>(List.of("Mean:"));
        List<String> cv = new ArrayList<>(List.of("% CV:"));
        List<String> bias = new ArrayList<>(List.of(biasLabel));
        List<String> totalError = new ArrayList<>(List.of("% TE:"));
        for (Level level : levels) {
            C_InterAssayLevelResultModel stats = statsByLevel.get(controlType + "|" + level.name());
            Double levelCv = stats == null ? null : stats.getC_PercentCV();
            Double levelBias = stats == null ? null : stats.getC_PercentBias();
            n.add(stats == null ? "" : displayValue("", stats.getC_N()));
            mean.add(stats == null ? "" : displayValue("", stats.getC_Mean()));
            cv.add(displayValue("", levelCv));
            bias.add(displayValue("", levelBias));
            totalError.add(levelCv == null || levelBias == null ? "" : displayValue("", Math.abs(levelBias) + levelCv));
        }
        return withTotalError ? List.of(n, mean, cv, bias, totalError) : List.of(n, mean, cv, bias);
    }

    /**
     * Plate ID column, a group heading over one column per level (name, then nominal), the plate rows,
     * then the label + value summary rows. With no levels one blank column is kept so the table still renders.
     */
    private static String levelTable(String tableWidth, String plateWidth, String groupHeading, List<Level> levels,
            List<List<String>> rows, List<List<String>> summary) {
        int columns = Math.max(levels.size(), 1);
        StringBuilder html = new StringBuilder("<table style=\"width: ").append(tableWidth).append("; ")
                .append(TABLE_STYLE).append("\">\n<tbody>\n<tr>\n")
                .append("<td style=\"width: ").append(plateWidth).append("; ").append(HEAD_CELL)
                .append("\" rowspan=\"2\">Plate ID</td>\n")
                .append("<td style=\"").append(HEAD_CELL).append("\" colspan=\"").append(columns).append("\">")
                .append(groupHeading).append("</td>\n</tr>\n<tr>\n");
        for (int i = 0; i < columns; i++) {
            String heading = i < levels.size()
                    ? escapeHtml(levels.get(i).name()) + "<br>" + displayValue("", levels.get(i).nominal())
                    : "";
            html.append("<td style=\"").append(HEAD_CELL).append("\">").append(heading).append("</td>\n");
        }
        html.append("</tr>\n");
        for (List<String> row : rows) {
            appendRow(html, row, columns, false);
        }
        for (List<String> row : summary) {
            appendRow(html, row, columns, true);
        }
        return html.append("</tbody>\n</table>").toString();
    }

    /** First cell is the row label (bold for summary rows); missing value cells are left blank. */
    private static void appendRow(StringBuilder html, List<String> row, int columns, boolean boldLabel) {
        html.append("<tr>\n");
        for (int i = 0; i <= columns; i++) {
            String style = i == 0 && boldLabel ? HEAD_CELL : BODY_CELL;
            html.append("<td style=\"").append(style).append("\">")
                    .append(i < row.size() ? row.get(i) : "").append("</td>\n");
        }
        html.append("</tr>\n");
    }

    /** One sample result, the run it is on, and whether that run was rejected (Run Result = Reject). */
    private record SampleRunResult(SBA_AssayRunSampleResultModel result, SBA_MasterAssayRunModel run, boolean rejected) {
    }

    /** One Sample and its results for the report's analyte under this Master Assay. */
    private record SampleResults(SampleModel sample, List<SampleRunResult> results) {
    }

    /**
     * B2S1-266 / B2S1-267: builds the Table 6 (Sample Analysis Results), Table 7 (Sample Repeat Analysis) and
     * Table 8 (Incurred Sample Reanalysis) data record rows from the runs' sample results, plus the Table 8 n/N and
     * Percent Passing values. Loads the Sample parents of the results used (1 call).
     * Notes are left blank and Time Point shows the number (no pre-dose rule yet).
     */
    private void buildSampleTableRows(RunData runData, SBA_MasterAssayModel assay, SBA_AssayAnalyteModel analyte,
            Map<String, String> rowsToAdd, Map<String, String> footnoteTerms, Map<String, String> rptValues)
            throws Throwable {
        String analyteName = analyte == null ? null : analyte.getSBA_AnalyteName();
        // B2S1-267 limits: Pass/Fail against the analyte's ISR difference limit, "*" against the assay's study-sample %CV limit
        Double isrDiffLimit = analyte == null ? null : analyte.getSBA_IsrDiffPercentLimit();
        Double cvLimit = assay.getSBA_CVOfUnknownSample();
        List<SampleRunResult> runResults = new ArrayList<>();
        List<SBA_AssayRunSampleResultModel> results = new ArrayList<>();
        for (SBA_MasterAssayRunModel run : runData.runs()) {
            boolean rejected = RUN_RESULT_REJECT.equals(run.getSBA_RunResult());
            for (SBA_AssayRunSampleResultModel result : run.get(Children.ofType(SBA_AssayRunSampleResultModel.class))) {
                if (isReportAnalyte(analyteName, result.getSBA_AnalyteName())) {
                    runResults.add(new SampleRunResult(result, run, rejected));
                    results.add(result);
                }
            }
        }
        // No early return: the Table 7 footnote and Table 8 n/N values are still set when there are no results
        if (!results.isEmpty()) {
            relationshipMan.loadParents(results, SampleModel.class);
        }

        Map<Long, SampleResults> resultsBySample = new LinkedHashMap<>();
        for (SampleRunResult entry : runResults) {
            SampleModel sample = entry.result().get(Parent.ofType(SampleModel.class));
            if (sample == null) {
                continue;
            }
            resultsBySample.computeIfAbsent(sample.getRecordId(),
                            ignored -> new SampleResults(sample, new ArrayList<>()))
                    .results().add(entry);
        }
        List<SampleResults> samples = new ArrayList<>(resultsBySample.values());
        samples.sort(Comparator
                .comparing((SampleResults s) -> s.sample().getPatientID(), Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparing(s -> s.sample().getTimePoint(), Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparing(s -> s.sample().getSampleId(), Comparator.nullsLast(Comparator.naturalOrder())));

        StringBuilder table6 = new StringBuilder();
        StringBuilder table7 = new StringBuilder();
        // What Table 7 shows, for its footnote (B2S1-266, rules from Rob 2 Dec)
        Set<String> table7Values = new HashSet<>();
        Set<String> table7Reasons = new HashSet<>();
        Set<String> table7DoseRoutes = new HashSet<>();
        StringBuilder table8 = new StringBuilder();
        int isrPassing = 0;
        int isrEvaluable = 0;
        for (SampleResults sampleResults : samples) {
            SampleModel sample = sampleResults.sample();
            SBA_AssayRunSampleResultModel reportable = null;
            for (SampleRunResult entry : sampleResults.results()) {
                if (Boolean.TRUE.equals(entry.result().getC_IsReportable())) {
                    reportable = entry.result();
                    break;
                }
            }
            String subjectId = escapeHtml(sample.getPatientID());
            String studyDay = displayValue("", sample.getC_StudyDay());
            String timePoint = displayValue("", sample.getTimePoint());

            // Table 6: Subject ID, Sample ID, Plate ID, Study Day, Time Point (hr), Concentration, Notes
            appendBodyRow(table6, List.of(
                    subjectId,
                    escapeHtml(sample.getSampleId()),
                    reportable == null ? "" : escapeHtml(reportable.getSBA_PlateId()),
                    studyDay,
                    timePoint,
                    reportableText(reportable),
                    ""));

            // Table 8 (B2S1-267): one data record row per ISR result (C_ReanalysisReason = ISR), not on a rejected run,
            // paired with the sample's reportable non-ISR result as the original.
            SBA_AssayRunSampleResultModel original =
                    reportable != null && !REANALYSIS_REASON_ISR.equals(reportable.getC_ReanalysisReason()) ? reportable : null;
            SampleRunResult originalEntry = null;
            for (SampleRunResult entry : sampleResults.results()) {
                if (entry.result() == original) {
                    originalEntry = entry;
                }
            }
            for (SampleRunResult entry : sampleResults.results()) {
                if (entry.rejected() || !REANALYSIS_REASON_ISR.equals(entry.result().getC_ReanalysisReason())) {
                    continue;
                }
                SBA_AssayRunSampleResultModel isr = entry.result();
                Double isrCv = isr.getSBA_SignalCV();
                boolean excluded = isrCv != null && cvLimit != null && isrCv > cvLimit;
                Double pctDiff = original == null ? null : isrPercentDiff(original, isr);
                String passFail = "";
                if (excluded) {
                    passFail = "Excluded";
                } else if (pctDiff != null && isrDiffLimit != null) {
                    boolean pass = Math.abs(pctDiff) <= isrDiffLimit;
                    passFail = pass ? "Pass" : "Fail";
                    isrEvaluable++;
                    if (pass) {
                        isrPassing++;
                    }
                }
                // Subject, Dose Route, Study Day, Hour Nominal, Original Run ID, Original Result, ISR Run ID,
                // ISR Result, %Diff, Pass/Fail
                appendBodyRow(table8, List.of(
                        subjectId,
                        escapeHtml(StringUtils.trimToEmpty(sample.getC_DoseRoute())),
                        studyDay,
                        timePoint,
                        originalEntry == null ? "" : escapeHtml(originalEntry.run().getSBA_RunId()),
                        original == null ? "" : resultText(original),
                        escapeHtml(entry.run().getSBA_RunId()),
                        resultText(isr) + (excluded ? "*" : ""),
                        pctDiff == null ? "" : formatOneDecimal(pctDiff),
                        passFail));
            }

            // Table 7: samples tested more than once, not counting results on rejected runs (same as B2S1-232).
            List<SampleRunResult> tested = new ArrayList<>();
            for (SampleRunResult entry : sampleResults.results()) {
                if (!entry.rejected()) {
                    tested.add(entry);
                }
            }
            if (tested.size() < 2) {
                continue;
            }
            tested.sort(Comparator.comparing(entry -> entry.result().getRecordId()));
            SampleRunResult firstTest = tested.get(0);
            SampleRunResult reanalysis = tested.get(tested.size() - 1);
            for (SampleRunResult entry : tested) {
                if (entry != firstTest && entry.result() == reportable) {
                    reanalysis = entry;
                }
            }
            String originalConc = resultText(firstTest.result());
            String reanalysisConc = resultText(reanalysis.result());
            String reportedConc = reportableText(reportable);
            String reason = StringUtils.defaultString(firstTest.result().getC_ReanalysisReason());
            String doseRoute = StringUtils.trimToEmpty(sample.getC_DoseRoute());
            table7Values.addAll(List.of(originalConc, reanalysisConc, reportedConc));
            table7Reasons.add(reason);
            if (!doseRoute.isEmpty()) {
                table7DoseRoutes.add(doseRoute);
            }
            // Subject, Dose Route, Study Day, Hour Nominal, Original Conc., Original Run ID, Reason for Reanalysis,
            // Reanalysis Conc., Reanalysis Run ID, Reported Conc.
            appendBodyRow(table7, List.of(
                    subjectId,
                    escapeHtml(doseRoute),
                    studyDay,
                    timePoint,
                    originalConc,
                    escapeHtml(firstTest.run().getSBA_RunId()),
                    escapeHtml(reason),
                    reanalysisConc,
                    escapeHtml(reanalysis.run().getSBA_RunId()),
                    reportedConc));
        }

        rowsToAdd.put(TABLE_6_CAPTION, table6.toString());
        rowsToAdd.put(TABLE_7_CAPTION, table7.toString());
        footnoteTerms.put(TABLE_7_CAPTION, table7FootnoteTerms(table7Values, table7Reasons, table7DoseRoutes));
        rowsToAdd.put(TABLE_8_CAPTION, table8.toString());
        // Excluded rows are left out of n/N, so N is the number of evaluable ISR samples (B2S1-267)
        rptValues.put(RPT_ISR_N_OF_N, isrEvaluable == 0 ? "" : isrPassing + "/" + isrEvaluable);
        rptValues.put(RPT_ISR_PCT_PASS,
                isrEvaluable == 0 ? "" : formatOneDecimal(100.0 * isrPassing / isrEvaluable) + "%");
    }

    /**
     * B2S1-267: (ISR - original) / mean of the two x 100, from Mean Concentration. Null when either result is out of
     * range (BLQ / ALQ), has no concentration, or the mean is 0.
     */
    private static Double isrPercentDiff(SBA_AssayRunSampleResultModel original, SBA_AssayRunSampleResultModel isr) {
        if (outOfRangeText(original) != null || outOfRangeText(isr) != null) {
            return null;
        }
        Double originalConc = original.getSBA_MeanConcentration();
        Double isrConc = isr.getSBA_MeanConcentration();
        if (originalConc == null || isrConc == null) {
            return null;
        }
        double mean = (originalConc + isrConc) / 2.0;
        return mean == 0 ? null : (isrConc - originalConc) / mean * 100.0;
    }

    private static String formatOneDecimal(double value) {
        return String.format(java.util.Locale.ROOT, "%.1f", value);
    }

    /**
     * The Table 7 term definitions, in alphabetical order, for the terms the table shows (B2S1-266, Rob 2 Dec):
     * BLQ / ALQ when a result shows them; LLOQ with BLQ or a reason that mentions LLOQ; ULOQ with ALQ or a reason
     * that mentions ULOQ; one line per Dose Route in the table, from the Report \u2013 Dose Route Definitions pick list.
     * The [[...]] placeholders are filled by fillTemplate. An empty string means no terms.
     */
    private String table7FootnoteTerms(Set<String> values, Set<String> reasons, Set<String> doseRoutes)
            throws Throwable {
        boolean hasBlq = values.contains(BLQ);
        boolean hasAlq = values.contains(ALQ);
        boolean reasonsMentionLloq = false;
        boolean reasonsMentionUloq = false;
        for (String reason : reasons) {
            reasonsMentionLloq |= reason.contains(LLOQ);
            reasonsMentionUloq |= reason.contains(ULOQ);
        }
        Map<String, String> definitions = new TreeMap<>();
        if (hasAlq) {
            definitions.put(ALQ, "ALQ: Above limit of quantitation");
        }
        if (hasBlq) {
            definitions.put(BLQ, "BLQ: Below limit of quantitation");
        }
        if (hasBlq || reasonsMentionLloq) {
            definitions.put(LLOQ, "LLOQ: Lower limit of quantitation ([[SBA_AssayAnalyte][SBA_LLOQ]] "
                    + "[[SBA_MasterAssay][SBA_ConcentrationUnits]])");
        }
        if (hasAlq || reasonsMentionUloq) {
            definitions.put(ULOQ, "ULOQ: Upper limit of quantitation ([[SBA_AssayAnalyte][SBA_ULOQ]] "
                    + "[[SBA_MasterAssay][SBA_ConcentrationUnits]])");
        }
        if (!doseRoutes.isEmpty()) {
            // Entries are "SC: Subcutaneous". A route with no entry, or a missing pick list, adds no line.
            var config = dataMgmtServer.getPickListManager(user).getPickListConfig(DOSE_ROUTE_DEFINITIONS_PICKLIST);
            List<String> entries = config == null ? null : config.getEntryList();
            if (entries != null) {
                for (String entry : entries) {
                    String route = StringUtils.trimToEmpty(StringUtils.substringBefore(entry, ":"));
                    if (doseRoutes.contains(route)) {
                        definitions.put(route, escapeHtml(entry.trim()));
                    }
                }
            }
        }
        return String.join("; ", definitions.values());
    }

    /** The reported value: BLQ / ALQ from Detection Status, otherwise C_ReportableResult. No reportable result is blank. */
    private static String reportableText(SBA_AssayRunSampleResultModel reportable) {
        if (reportable == null) {
            return "";
        }
        String outOfRange = outOfRangeText(reportable);
        return outOfRange != null ? outOfRange : escapeHtml(reportable.getC_ReportableResult());
    }

    /** A single result for Table 7: BLQ / ALQ from Detection Status, otherwise its Mean Concentration. */
    private static String resultText(SBA_AssayRunSampleResultModel result) {
        String outOfRange = outOfRangeText(result);
        return outOfRange != null ? outOfRange : displayValue("", result.getSBA_MeanConcentration());
    }

    /** Detection Status BQL / AQL shown with B2S's terms BLQ / ALQ (D-97). Null when in range. */
    private static String outOfRangeText(SBA_AssayRunSampleResultModel result) {
        String detection = result.getSBA_AssayDetectionQuality();
        if (DETECTION_QUALITY_BQL.equals(detection)) {
            return BLQ;
        }
        if (DETECTION_QUALITY_AQL.equals(detection)) {
            return ALQ;
        }
        return null;
    }

    private static void appendBodyRow(StringBuilder html, List<String> cells) {
        html.append("<tr>\n");
        for (String cell : cells) {
            html.append("<td style=\"").append(BODY_CELL).append("\">").append(cell).append("</td>\n");
        }
        html.append("</tr>\n");
    }

    /**
     * B2S1-260 Section 3 values from the runs already loaded (no extra database calls):
     * 3.2 Curve Fit Model = distinct SBA_CurveFitModelName on accepted plates of counted runs, comma-separated;
     * 3.2 Regression Software defaults to Sapio; Validation Study ID is entered by the PI (blank);
     * 3.6 one Equipment data record row per distinct SBA_Instrument on counted runs.
     * Values with no source are blank (AC 6).
     */
    private static void buildMethodsValues(SBA_MasterAssayModel assay, RunData runData, Map<String, String> rptValues,
            Map<String, List<String>> repeatedRows) {
        Set<String> curveFitModels = new LinkedHashSet<>();
        Set<String> instruments = new LinkedHashSet<>();
        for (SBA_MasterAssayRunModel run : runData.countedRuns()) {
            if (StringUtils.isNotBlank(run.getSBA_Instrument())) {
                instruments.add(run.getSBA_Instrument().trim());
            }
            for (SBA_AssayRunResultModel plate : run.get(Children.ofType(SBA_AssayRunResultModel.class))) {
                if (MasterAssayRunApprovalHelper.ACCEPT.equals(plate.getSBA_AcceptOrReject())
                        && StringUtils.isNotBlank(plate.getSBA_CurveFitModelName())) {
                    curveFitModels.add(plate.getSBA_CurveFitModelName().trim());
                }
            }
        }
        rptValues.put(RPT_CURVE_FIT_MODEL, escapeHtml(String.join(", ", curveFitModels)));
        rptValues.put(RPT_REGRESSION_SOFTWARE, DEFAULT_REGRESSION_SOFTWARE);
        // 3.2 MRD: SBA_MasterAssay.C_MRD, entered by the PI (Rob, 3 Dec)
        rptValues.put(RPT_MRD, escapeHtml(assay.getC_MRD()));
        rptValues.put(RPT_VALIDATION_REPORT_NUMBER, "");
        for (String name : RPT_BLANK_SECTION_3) {
            rptValues.put(name, "");
        }
        List<String> instrumentCells = new ArrayList<>();
        for (String instrument : instruments) {
            instrumentCells.add(escapeHtml(instrument));
        }
        repeatedRows.put(rptMacro(RPT_INSTRUMENT), instrumentCells);
    }

    /**
     * B2S1-261 Section 4 values, from the Study samples loaded by loadStudySamples (no extra loads).
     * Samples received = Samples under the Study. Receipt condition = the distinct C_ReceiptCondition values,
     * worded as in the ticket; with more than one, each is listed and the sentence refers to Table 1.
     * "Damaged Container" (and any value not in the ticket's list) is not written into the sentence.
     * Last analysis date = latest SBA_DateCompleted on the Master Assay's runs.
     */
    private void buildReceiptValues(List<SampleModel> samples, SBA_MasterAssayModel assay, RunData runData,
            boolean beBa, Map<String, String> rptValues) throws Throwable {
        rptValues.put(RPT_SAMPLES_RECEIVED, String.valueOf(samples.size()));

        // Receipt conditions, shipments (distinct Received Dates, Rob 3 Dec) and the receipts the PI is warned about
        Set<String> conditions = new HashSet<>();
        Set<String> receivedDates = new LinkedHashSet<>();
        List<SampleModel> receivedSamples = new ArrayList<>();
        List<String> receiptWarnings = new ArrayList<>();
        for (SampleModel sample : samples) {
            List<SampleReceiptModel> receipts = new ArrayList<>(sample.get(Children.ofType(SampleReceiptModel.class)));
            if (!receipts.isEmpty()) {
                receivedSamples.add(sample);
            }
            for (SampleReceiptModel receipt : receipts) {
                String condition = StringUtils.trimToNull(receipt.getC_ReceiptCondition());
                if (condition != null) {
                    conditions.add(condition);
                }
                String receivedOn = displayValue("Date", receipt.getReceivedDate());
                if (!receivedOn.isEmpty()) {
                    receivedDates.add(receivedOn);
                }
                boolean damaged = RECEIPT_DAMAGED_CONTAINER.equals(condition);
                boolean excursion = Boolean.TRUE.equals(receipt.getC_TemperatureExcursion());
                if (damaged || excursion) {
                    receiptWarnings.add(StringUtils.defaultIfBlank(sample.getSampleId(), "(no Sample ID)")
                            + (receivedOn.isEmpty() ? "" : ", received " + receivedOn) + ": "
                            + (damaged && excursion ? "Damaged Container and Temperature Excursion"
                                    : damaged ? "Damaged Container" : "Temperature Excursion"));
                }
            }
        }
        rptValues.put(RPT_SHIPMENT_COUNT, String.valueOf(receivedDates.size()));
        // Popup at Generate, before the report renders; nothing is added to the report text (Rob, 3 Dec)
        if (!receiptWarnings.isEmpty()) {
            clientCallback.displayWarning("These sample receipts need a look before the report is written "
                    + "(record them in 6.2 Deviations if needed):\n" + String.join("\n", receiptWarnings));
        }
        List<String> wording = new ArrayList<>();
        for (Map.Entry<String, String> condition : RECEIPT_CONDITION_WORDING.entrySet()) {
            if (conditions.contains(condition.getKey())) {
                wording.add(condition.getValue());
            }
        }
        String receiptText = joinWithAnd(wording);
        if (wording.size() > 1) {
            receiptText += " (see Table 1: Study Samples)";
        }
        rptValues.put(RPT_RECEIPT_CONDITION_TEXT, receiptText);

        Long lastAnalysis = null;
        for (SBA_MasterAssayRunModel run : runData.runs()) {
            Long completed = run.getSBA_DateCompleted();
            if (completed != null && (lastAnalysis == null || completed > lastAnalysis)) {
                lastAnalysis = completed;
            }
        }
        rptValues.put(RPT_LAST_ANALYSIS_DATE, displayValue("Date", lastAnalysis));

        // Storage condition: the Submission Requests' Storage Temp; location: the received samples' storage unit (Rob, 3 Dec)
        Set<String> storageTemps = new LinkedHashSet<>();
        for (SampleModel sample : samples) {
            RequestModel request = sample.get(Parent.ofType(RequestModel.class));
            if (request != null && request.getC_StorageTemp() != null) {
                storageTemps.add(displayValue("", request.getC_StorageTemp()) + "&deg;C");
            }
        }
        rptValues.put(RPT_STORAGE_CONDITION, joinWithAnd(new ArrayList<>(storageTemps)));
        Set<String> storageLocations = new LinkedHashSet<>();
        for (SampleModel sample : receivedSamples) {
            if (StringUtils.isNotBlank(sample.getStorageUnitPath())) {
                storageLocations.add(escapeHtml(sample.getStorageUnitPath().trim()));
            }
        }
        rptValues.put(RPT_STORAGE_LOCATION, joinWithAnd(new ArrayList<>(storageLocations)));
        rptValues.put(RPT_STORAGE_DEVIATIONS_TEXT, DEFAULT_STORAGE_DEVIATIONS_TEXT);

        // Stability sentence: earliest Sample.CollectionDate; max storage = longest (last analysis - collection).
        // Over the Assay's C_LTSDays it is flagged in the preview for the writer to rewrite (Rob, 3 Dec).
        Long earliestCollection = null;
        Long maxStorageDays = null;
        for (SampleModel sample : samples) {
            Long collected = sample.getCollectionDate();
            if (collected == null || collected <= 0) {
                continue;
            }
            if (earliestCollection == null || collected < earliestCollection) {
                earliestCollection = collected;
            }
            if (lastAnalysis != null) {
                long days = (lastAnalysis - collected) / MILLIS_PER_DAY;
                if (maxStorageDays == null || days > maxStorageDays) {
                    maxStorageDays = days;
                }
            }
        }
        rptValues.put(RPT_EARLIEST_COLLECTION_DATE, displayValue("Date", earliestCollection));
        Integer ltsDays = assay.getC_LTSDays();
        String storageDays = maxStorageDays == null ? "" : String.valueOf(maxStorageDays);
        if (maxStorageDays != null && ltsDays != null && maxStorageDays > ltsDays) {
            storageDays = "<span style=\"color:#C00000;font-weight:bold;\">" + storageDays
                    + " (exceeds the " + ltsDays + "-day LTS)</span>";
        }
        rptValues.put(RPT_MAX_STORAGE_DAYS, storageDays);

        // BA/BE studies point the reader to Table 1 for subject IDs (Rob, 3 Dec)
        rptValues.put(RPT_BEBA_SUBJECT_TEXT, beBa ? BEBA_SUBJECT_TEXT : "");
    }

    /**
     * The Study's direct Sample children, with their Sample Receipts and Submission Request parents (B2S1-264
     * build note 5). Shared by Section 4 and Table 1. Never all descendants: below a Study they include aliquots,
     * pools and samples from other Studies. Two loads: Study → Sample → Sample Receipt, and the Request parents.
     */
    private List<SampleModel> loadStudySamples(StudyModel study) throws Throwable {
        relationshipMan.loadPath(List.of(study),
                RelationshipPath.child(SampleModel.class).child(SampleReceiptModel.class));
        List<SampleModel> samples = new ArrayList<>(study.get(Children.ofType(SampleModel.class)));
        if (!samples.isEmpty()) {
            relationshipMan.loadParents(samples, RequestModel.class);
        }
        return samples;
    }

    /** One Table 1 row: the receipt conditions on that Received Date and the samples counted under it. */
    private record Shipment(Set<String> conditions, List<SampleModel> samples) {
    }

    /**
     * B2S1-264 Table 1: one data record row per distinct Received Date, oldest first, added above the template's
     * total rows. A sample with receipts on more than one date is counted once, under its earliest date.
     * Primary / Backup come from Sample C_AnalysisSampleType; blank or other values are not counted.
     * Analyzed = samples with a result on a run of this Assay that is not rejected (1 load: the results' Samples).
     */
    private void buildStudySamplesRows(List<SampleModel> samples, RunData runData, Map<String, String> rowsToAdd,
            Map<String, String> rptValues) throws Throwable {
        TreeMap<LocalDate, Shipment> shipments = new TreeMap<>();
        for (SampleModel sample : samples) {
            LocalDate earliest = null;
            for (SampleReceiptModel receipt : sample.get(Children.ofType(SampleReceiptModel.class))) {
                LocalDate receivedOn = toLocalDate(receipt.getReceivedDate());
                if (receivedOn == null) {
                    continue;
                }
                Shipment shipment = shipments.computeIfAbsent(receivedOn,
                        ignored -> new Shipment(new TreeSet<>(), new ArrayList<>()));
                String condition = StringUtils.trimToNull(receipt.getC_ReceiptCondition());
                if (condition != null) {
                    shipment.conditions().add(condition);
                }
                if (earliest == null || receivedOn.isBefore(earliest)) {
                    earliest = receivedOn;
                }
            }
            if (earliest != null) {
                shipments.get(earliest).samples().add(sample);
            }
        }

        List<SBA_AssayRunSampleResultModel> resultsOnKeptRuns = new ArrayList<>();
        for (SBA_MasterAssayRunModel run : runData.runs()) {
            if (!RUN_RESULT_REJECT.equals(run.getSBA_RunResult())) {
                resultsOnKeptRuns.addAll(run.get(Children.ofType(SBA_AssayRunSampleResultModel.class)));
            }
        }
        Set<Long> analyzedSampleIds = new HashSet<>();
        if (!resultsOnKeptRuns.isEmpty()) {
            relationshipMan.loadParents(resultsOnKeptRuns, SampleModel.class);
            for (SBA_AssayRunSampleResultModel result : resultsOnKeptRuns) {
                SampleModel sample = result.get(Parent.ofType(SampleModel.class));
                if (sample != null) {
                    analyzedSampleIds.add(sample.getRecordId());
                }
            }
        }

        // index 0 = Primary, 1 = Backup
        int[] receivedTotals = new int[2];
        int[] analyzedTotals = new int[2];
        StringBuilder rows = new StringBuilder();
        for (Map.Entry<LocalDate, Shipment> entry : shipments.entrySet()) {
            Set<String> storageTemps = new TreeSet<>();
            Set<String> storageLocations = new TreeSet<>();
            int[] counts = new int[2];
            for (SampleModel sample : entry.getValue().samples()) {
                RequestModel request = sample.get(Parent.ofType(RequestModel.class));
                if (request != null && request.getC_StorageTemp() != null) {
                    storageTemps.add(displayValue("", request.getC_StorageTemp()) + "&deg;C");
                }
                if (StringUtils.isNotBlank(sample.getStorageUnitPath())) {
                    storageLocations.add(escapeHtml(sample.getStorageUnitPath().trim()));
                }
                int column = sampleTypeColumn(sample.getC_AnalysisSampleType());
                if (column < 0) {
                    continue;
                }
                counts[column]++;
                receivedTotals[column]++;
                if (analyzedSampleIds.contains(sample.getRecordId())) {
                    analyzedTotals[column]++;
                }
            }
            appendBodyRow(rows, List.of(
                    REPORT_DATE.format(entry.getKey()),
                    escapeHtml(String.join(", ", entry.getValue().conditions())),
                    String.join(", ", storageTemps),
                    String.join(", ", storageLocations),
                    String.valueOf(counts[0]),
                    String.valueOf(counts[1])));
        }
        rowsToAdd.put(TABLE_1_CAPTION, rows.toString());
        rptValues.put(RPT_PRIMARY_RECEIVED, String.valueOf(receivedTotals[0]));
        rptValues.put(RPT_BACKUP_RECEIVED, String.valueOf(receivedTotals[1]));
        rptValues.put(RPT_PRIMARY_ANALYZED, String.valueOf(analyzedTotals[0]));
        rptValues.put(RPT_BACKUP_ANALYZED, String.valueOf(analyzedTotals[1]));
    }

    /** 0 for Primary, 1 for any Backup, -1 for blank or anything else (not counted). */
    private static int sampleTypeColumn(String analysisSampleType) {
        String type = StringUtils.trimToEmpty(analysisSampleType);
        if (ANALYSIS_SAMPLE_TYPE_PRIMARY.equalsIgnoreCase(type)) {
            return 0;
        }
        return StringUtils.startsWithIgnoreCase(type, ANALYSIS_SAMPLE_TYPE_BACKUP_PREFIX) ? 1 : -1;
    }

    /** The calendar day of a date field, or null when it is blank. */
    private static LocalDate toLocalDate(Long millis) {
        return millis == null || millis <= 0 ? null : Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault()).toLocalDate();
    }

    /** One plate (Assay Run Result) and the run it is on. */
    private record RunPlate(SBA_MasterAssayRunModel run, SBA_AssayRunResultModel plate) {
    }

    /**
     * B2S1-264 Tables 2 and 4 from the runs and plates loadRunData already loaded.
     * Table 2: one row per plate on Analysis runs, accepted and rejected, generated as a whole table so the
     * Plate Reader ID column is only there for BE/BA studies. Table 4: one row per accepted plate on counted runs
     * (Analysis, not rejected; ISR included), added under the template headings. 3 loads: the plates'
     * Logistic, Linear and Quadratic Regression Parameters.
     */
    private void buildRunTables(SBA_MasterAssayModel assay, RunData runData, boolean beBa,
            Map<String, String> tablesToReplace, Map<String, String> rowsToAdd) throws Throwable {
        List<RunPlate> plates = new ArrayList<>();
        for (SBA_MasterAssayRunModel run : runData.runs()) {
            if (!ASSAY_RUN_TYPE_ANALYSIS.equals(run.getSBA_AssayRunType())) {
                continue;
            }
            for (SBA_AssayRunResultModel plate : run.get(Children.ofType(SBA_AssayRunResultModel.class))) {
                plates.add(new RunPlate(run, plate));
            }
        }
        // Date Completed, then Run ID, then Plate ID
        plates.sort(Comparator.comparing((RunPlate p) -> p.run().getSBA_DateCompleted(),
                        Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparing(p -> StringUtils.defaultString(p.run().getSBA_RunId()))
                .thenComparing(p -> StringUtils.defaultString(p.plate().getSBA_PlateId())));
        tablesToReplace.put(TABLE_2_CAPTION, runSummaryTable(assay.getSBA_AssayDescription(), plates, beBa));

        Set<SBA_MasterAssayRunModel> countedRuns = new HashSet<>(runData.countedRuns());
        List<RunPlate> acceptedPlates = new ArrayList<>();
        for (RunPlate runPlate : plates) {
            if (countedRuns.contains(runPlate.run())
                    && MasterAssayRunApprovalHelper.ACCEPT.equals(runPlate.plate().getSBA_AcceptOrReject())) {
                acceptedPlates.add(runPlate);
            }
        }
        if (acceptedPlates.isEmpty()) {
            return;
        }
        List<SBA_AssayRunResultModel> plateRecords = new ArrayList<>();
        for (RunPlate runPlate : acceptedPlates) {
            plateRecords.add(runPlate.plate());
        }
        relationshipMan.loadChildren(plateRecords, LogisticRegressionParameterModel.class);
        relationshipMan.loadChildren(plateRecords, LinearRegressionParameterModel.class);
        relationshipMan.loadChildren(plateRecords, QuadraticRegressionParameterModel.class);
        StringBuilder rows = new StringBuilder();
        for (RunPlate runPlate : acceptedPlates) {
            SBA_AssayRunResultModel plate = runPlate.plate();
            LogisticRegressionParameterModel logistic = firstChild(plate, LogisticRegressionParameterModel.class);
            LinearRegressionParameterModel linear = firstChild(plate, LinearRegressionParameterModel.class);
            QuadraticRegressionParameterModel quadratic = firstChild(plate, QuadraticRegressionParameterModel.class);
            // R² only for linear and quadratic fits; N/A for 4-PL / 5-PL (Sherri, 21 Oct)
            Double rSquared = linear != null ? linear.getSBA_RSquared()
                    : quadratic != null ? quadratic.getSBA_RSquared() : null;
            appendBodyRow(rows, List.of(
                    escapeHtml(runPlate.run().getSBA_RunId()),
                    escapeHtml(plate.getSBA_PlateId()),
                    logistic == null ? "" : displayValue("", logistic.getLogisticTop()),
                    logistic == null ? "" : displayValue("", logistic.getLogisticSlope()),
                    logistic == null ? "" : displayValue("", logistic.getLogisticICEC50()),
                    logistic == null ? "" : displayValue("", logistic.getLogisticBottom()),
                    // g is blank on a 4-PL fit
                    logistic == null ? "" : displayValue("", logistic.getLogisticAsymmetry()),
                    rSquared == null ? NOT_APPLICABLE : displayValue("", rSquared)));
        }
        rowsToAdd.put(TABLE_4_CAPTION, rows.toString());
    }

    /**
     * Table 2 as a whole table, in the template's column order. Plate Reader ID (Assay Run SBA_Instrument) only for
     * BE/BA studies. Status is Reject when the run's Run Result is Reject, otherwise the plate's Accept/Reject;
     * Notes (Failure Reason; Manual Rejection Reason) only on rejected rows.
     */
    private String runSummaryTable(String assayDescription, List<RunPlate> plates, boolean beBa) throws Throwable {
        List<String> headings = beBa
                ? List.of("Assay Date", "Plate ID", "Run ID", "Analyst", "Assay Description", "Plate Reader ID",
                        "Status (Accept/Reject)", "Notes")
                : List.of("Assay Date", "Plate ID", "Run ID", "Analyst", "Assay Description",
                        "Status (Accept/Reject)", "Notes");
        List<String> widths = beBa
                ? List.of("12%", "12%", "11%", "8%", "18%", "11%", "9%", "19%")
                : List.of("13%", "14%", "12%", "9%", "23%", "9%", "20%");
        StringBuilder html = new StringBuilder("<table style=\"width: 100%; ").append(TABLE_STYLE)
                .append("\">\n<tbody>\n<tr>\n");
        for (int i = 0; i < headings.size(); i++) {
            html.append("<td style=\"width: ").append(widths.get(i)).append("; ").append(HEAD_CELL).append("\">")
                    .append(headings.get(i)).append("</td>\n");
        }
        html.append("</tr>\n");
        VeloxUserManager userManager = dataMgmtServer.getVeloxUserManager(user);
        Map<String, String> initialsByUsername = new HashMap<>();
        String description = escapeHtml(assayDescription);
        for (RunPlate runPlate : plates) {
            SBA_MasterAssayRunModel run = runPlate.run();
            SBA_AssayRunResultModel plate = runPlate.plate();
            String status = RUN_RESULT_REJECT.equals(run.getSBA_RunResult())
                    ? RUN_RESULT_REJECT : StringUtils.defaultString(plate.getSBA_AcceptOrReject());
            List<String> notes = new ArrayList<>();
            if (RUN_RESULT_REJECT.equals(status)) {
                if (StringUtils.isNotBlank(plate.getSBA_FailureReason())) {
                    notes.add(plate.getSBA_FailureReason().trim());
                }
                if (StringUtils.isNotBlank(plate.getSBA_ManualRejectionReason())) {
                    notes.add(plate.getSBA_ManualRejectionReason().trim());
                }
            }
            List<String> cells = new ArrayList<>();
            cells.add(displayValue("Date", run.getSBA_DateCompleted()));
            cells.add(escapeHtml(plate.getSBA_PlateId()));
            cells.add(escapeHtml(run.getSBA_RunId()));
            cells.add(analystInitials(run.getSBA_CompletedBy(), userManager, initialsByUsername));
            cells.add(description);
            if (beBa) {
                cells.add(escapeHtml(run.getSBA_Instrument()));
            }
            cells.add(escapeHtml(status));
            cells.add(escapeHtml(String.join("; ", notes)));
            appendBodyRow(html, cells);
        }
        return html.append("</tbody>\n</table>").toString();
    }

    /**
     * Initials from the Completed By user's first and last name; the username when the name is blank.
     * One user lookup per distinct analyst.
     */
    private String analystInitials(String username, VeloxUserManager userManager, Map<String, String> cache)
            throws Throwable {
        if (StringUtils.isBlank(username)) {
            return "";
        }
        String key = username.trim();
        String cached = cache.get(key);
        if (cached != null) {
            return cached;
        }
        UserInfo info = userManager.getUserInfo(user, key);
        String initials = info == null ? "" : initial(info.getFirstName()) + initial(info.getLastName());
        String value = escapeHtml(initials.isEmpty() ? key : initials);
        cache.put(key, value);
        return value;
    }

    private static String initial(String name) {
        String trimmed = StringUtils.trimToEmpty(name);
        return trimmed.isEmpty() ? "" : trimmed.substring(0, 1).toUpperCase();
    }

    /** "a", "a and b", "a, b and c". */
    private static String joinWithAnd(List<String> items) {
        if (items.size() <= 1) {
            return items.isEmpty() ? "" : items.get(0);
        }
        return String.join(", ", items.subList(0, items.size() - 1)) + " and " + items.get(items.size() - 1);
    }

    private static String rptMacro(String name) {
        return "[[RPT][" + name + "]]";
    }

    /**
     * Repeats the template {@code <tr>} holding the marker once per value, with the marker replaced by that value.
     * The row's other placeholders are kept for fillTemplate. With no values the marker is blanked, so the row
     * shows as a visible blank (B2S1-260 AC 6). Without the marker the HTML is unchanged.
     */
    private static String repeatTemplateRow(String html, String marker, List<String> values) {
        int markerAt = html.indexOf(marker);
        int rowStart = markerAt < 0 ? -1 : html.lastIndexOf("<tr", markerAt);
        int rowEnd = rowStart < 0 ? -1 : html.indexOf("</tr>", markerAt);
        if (rowEnd < 0) {
            return html;
        }
        rowEnd += "</tr>".length();
        String row = html.substring(rowStart, rowEnd);
        StringBuilder rows = new StringBuilder();
        for (String value : values.isEmpty() ? List.of("") : values) {
            rows.append(row.replace(marker, value));
        }
        return html.substring(0, rowStart) + rows + html.substring(rowEnd);
    }

    /**
     * One pass over the template: swaps whole tables (Tables 3 and 5), adds data record rows to existing tables
     * (Tables 6, 7 and 8, above any summary rows) and fills the Table 7 footnote terms. Both are found by the first table after their caption text.
     */
    private static void applyTables(RbTemplate template, Map<String, String> tablesToReplace,
            Map<String, String> rowsToAdd, Map<String, String> footnoteTerms, Map<String, List<String>> repeatedRows) {
        for (RbEntry entry : template.getEntryList()) {
            if (!(entry instanceof RbStaticTextEntry text) || !text.hasStaticHtml()) {
                continue;
            }
            String html = text.getStaticHtml();
            for (Map.Entry<String, String> table : tablesToReplace.entrySet()) {
                int[] bounds = findTableAfter(html, table.getKey());
                if (bounds != null) {
                    html = html.substring(0, bounds[0]) + table.getValue() + html.substring(bounds[1]);
                }
            }
            for (Map.Entry<String, String> rows : rowsToAdd.entrySet()) {
                int[] bounds = findTableAfter(html, rows.getKey());
                if (bounds == null || rows.getValue().isEmpty()) {
                    continue;
                }
                int tableEnd = bounds[1] - "</table>".length();
                int tbodyEnd = html.lastIndexOf("</tbody>", tableEnd);
                int insertAt = tbodyEnd > bounds[0] ? tbodyEnd : tableEnd;
                // Tables with summary rows (Tables 1 and 8) get their data record rows above the first summary row
                int markerAt = -1;
                for (String marker : SUMMARY_ROW_MARKERS) {
                    int at = html.indexOf(marker, bounds[0]);
                    if (at >= 0 && at < tableEnd && (markerAt < 0 || at < markerAt)) {
                        markerAt = at;
                    }
                }
                if (markerAt >= 0) {
                    int rowStart = html.lastIndexOf("<tr", markerAt);
                    if (rowStart > bounds[0]) {
                        insertAt = rowStart;
                    }
                }
                html = html.substring(0, insertAt) + rows.getValue() + html.substring(insertAt);
            }
            for (Map.Entry<String, String> terms : footnoteTerms.entrySet()) {
                html = replaceFootnoteTerms(html, terms.getKey(), terms.getValue());
            }
            for (Map.Entry<String, List<String>> repeat : repeatedRows.entrySet()) {
                html = repeatTemplateRow(html, repeat.getKey(), repeat.getValue());
            }
            text.setStaticHtml(html);
        }
    }

    /**
     * Replaces the term definitions in the footnote {@code <div>} straight after the table: everything before the
     * {@code <br>} that comes before "Reasons For Reassay" (or the whole footnote when that text is missing).
     * The Reasons For Reassay list is left as the template has it. Without the caption or footnote the HTML is unchanged.
     */
    private static String replaceFootnoteTerms(String html, String caption, String terms) {
        int[] bounds = findTableAfter(html, caption);
        int divStart = bounds == null ? -1 : html.indexOf("<div", bounds[1]);
        int contentStart = divStart < 0 ? -1 : html.indexOf('>', divStart) + 1;
        int divEnd = contentStart <= 0 ? -1 : html.indexOf("</div>", contentStart);
        if (divEnd < 0) {
            return html;
        }
        int reasonsAt = html.indexOf(REASONS_FOR_REASSAY, contentStart);
        int termsEnd = divEnd;
        if (reasonsAt >= 0 && reasonsAt < divEnd) {
            int breakAt = html.lastIndexOf("<br>", reasonsAt);
            if (breakAt < contentStart) {
                return html;
            }
            termsEnd = breakAt;
            // No terms: drop the line break too, so the reasons start the footnote
            if (terms.isEmpty()) {
                termsEnd = breakAt + "<br>".length();
            }
        }
        return html.substring(0, contentStart) + terms + html.substring(termsEnd);
    }

    /** Start of the first {@code <table} after the caption text, and the index just past its {@code </table>}. Null if not found. */
    private static int[] findTableAfter(String html, String caption) {
        int captionAt = html.indexOf(caption);
        int start = captionAt < 0 ? -1 : html.indexOf("<table", captionAt);
        int end = start < 0 ? -1 : html.indexOf("</table>", start);
        return end < 0 ? null : new int[] {start, end + "</table>".length()};
    }

    /** The loaded child list is already in memory. The first entry is used when more than one is present. */
    private static <T extends RecordModel> T firstChild(RecordModel parent, Class<T> childType) {
        for (T child : parent.get(Children.ofType(childType))) {
            return child;
        }
        return null;
    }

    /**
     * Replaces [[DataType][Field]] (escaped) and the [[RPT][NAME]] values in rptValues (already HTML) in every static-text entry,
     * including the header and footer.
     * A data type or field that is not on one of the loaded records is left unchanged.
     */
    private static void fillTemplate(RbTemplate template, StudyModel study, ProjectModel project,
            DirectoryModel directory, C_SponsorAddressModel address, C_SponsorContactModel contact,
            SBA_MasterAssayModel assay, SBA_AssayAnalyteModel analyte, Map<String, String> rptValues) {
        // A null record is kept in the map so its placeholders are blanked instead of left in the report.
        Map<String, RecordModel> recordsByType = new HashMap<>();
        recordsByType.put(StudyModel.DATA_TYPE_NAME, study);
        recordsByType.put(ProjectModel.DATA_TYPE_NAME, project);
        recordsByType.put(DirectoryModel.DATA_TYPE_NAME, directory);
        recordsByType.put(C_SponsorAddressModel.DATA_TYPE_NAME, address);
        recordsByType.put(C_SponsorContactModel.DATA_TYPE_NAME, contact);
        recordsByType.put(SBA_MasterAssayModel.DATA_TYPE_NAME, assay);
        recordsByType.put(SBA_AssayAnalyteModel.DATA_TYPE_NAME, analyte);
        for (RbEntry entry : template.getEntryList()) {
            if (!(entry instanceof RbStaticTextEntry text) || !text.hasStaticHtml()) {
                continue;
            }
            text.setStaticHtml(applyMacros(text.getStaticHtml(), recordsByType, rptValues));
        }
    }

    private static String applyMacros(String html, Map<String, RecordModel> recordsByType,
            Map<String, String> rptValues) {
        Matcher matcher = FIELD_MACRO.matcher(html);
        StringBuilder out = new StringBuilder();
        while (matcher.find()) {
            String value = "RPT".equals(matcher.group(1))
                    ? rptValues.get(matcher.group(2))
                    : escapeOrNull(valueFor(recordsByType, matcher.group(1), matcher.group(2)));
            matcher.appendReplacement(out, Matcher.quoteReplacement(value == null ? matcher.group(0) : value));
        }
        matcher.appendTail(out);
        return out.toString();
    }

    /**
     * Null means leave the macro in place (a data type this report does not load).
     * An empty string means the field is blank or the record was not found.
     */
    private static String valueFor(Map<String, RecordModel> recordsByType, String typeName, String fieldName) {
        if (!recordsByType.containsKey(typeName)) {
            return null;
        }
        RecordModel record = recordsByType.get(typeName);
        if (record == null) {
            return "";
        }
        Map<String, Object> fields = record.getFields();
        if (fields == null || !fields.containsKey(fieldName)) {
            return null;
        }
        return displayValue(fieldName, fields.get(fieldName));
    }

    private static String displayValue(String fieldName, Object value) {
        if (value == null) {
            return "";
        }
        if (value instanceof Number && isDateField(fieldName)) {
            long millis = ((Number) value).longValue();
            if (millis <= 0) {
                return "";
            }
            return REPORT_DATE.format(Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault()));
        }
        if (value instanceof Double || value instanceof Float) {
            double number = ((Number) value).doubleValue();
            if (Double.isNaN(number) || Double.isInfinite(number)) {
                return "";
            }
            if (number == Math.rint(number)) {
                return String.valueOf((long) number);
            }
            return String.valueOf(number);
        }
        return String.valueOf(value);
    }

    private static boolean isDateField(String fieldName) {
        return fieldName != null && fieldName.contains("Date");
    }

    private static String escapeOrNull(String value) {
        return value == null ? null : escapeHtml(value);
    }

    private static String escapeHtml(String value) {
        return StringUtils.defaultString(value)
                .replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}

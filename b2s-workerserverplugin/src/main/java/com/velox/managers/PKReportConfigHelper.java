/*
 * Copyright (C) 2005 - Sapio Sciences <support@sapiosciences.com>
 * ====================================================================
 * This software is the property of Sapio Sciences.
 * ====================================================================
 */
package com.velox.managers;

import com.velox.api.datarecord.DataRecord;
import com.velox.api.datarecord.DataRecordManager;
import com.velox.api.user.User;
import com.velox.recordmodels.C_PKReportSignerConfigModel;
import com.velox.recordmodels.C_PKReportStudyTypeConfigModel;
import com.velox.sapio.commons.exemplar.context.ExemplarContext;
import com.velox.sapio.commons.exemplar.recordmodel.main.RecordModelManager;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * The one place that reads the PK report config (B2S1-136): PK Report Study Type Config and PK Report Signer Config.
 * Used by Generate (wording), Route for Signature, Sign and Release.
 */
public class PKReportConfigHelper {

    /** C_SOPCategory value whose studies get the GLP wording. */
    public static final String SOP_CATEGORY_GLP = "GLP";

    private final User user;
    private final DataRecordManager dataRecordManager;
    private final RecordModelManager recMan;

    /** The calling plugin passes its own dataRecordManager, the same one its queryDataRecords calls use. */
    public PKReportConfigHelper(ExemplarContext exemplarContext, DataRecordManager dataRecordManager) {
        this.user = exemplarContext.getUser();
        this.dataRecordManager = dataRecordManager;
        this.recMan = exemplarContext.getInstance(RecordModelManager.class);
    }

    /** Message shown when a Study Type has no config row, or more than one. */
    public static String notSetUpMessage(String studyType) {
        return "Study Type " + StringUtils.defaultIfBlank(studyType, "(blank)")
                + " is not set up for the PK report; ask an admin.";
    }

    /**
     * The PK Report Study Type Config row for this Study Type. Null when there is no row or more than one
     * (the pick list identifier can't be unique, so this checks).
     */
    public C_PKReportStudyTypeConfigModel categoryFor(String studyType) throws Throwable {
        if (StringUtils.isBlank(studyType)) {
            return null;
        }
        List<DataRecord> records = dataRecordManager.queryDataRecords(C_PKReportStudyTypeConfigModel.DATA_TYPE_NAME,
                C_PKReportStudyTypeConfigModel.C___STUDY_TYPE, List.of(studyType), user);
        if (records == null || records.size() != 1) {
            return null;
        }
        return recMan.getInstanceManager().addExistingRecordOfType(records.get(0), C_PKReportStudyTypeConfigModel.class);
    }

    /** The PK Report Signer Config steps for this SOP category, sorted by Signature Order. */
    public List<C_PKReportSignerConfigModel> signingSteps(String sopCategory) throws Throwable {
        if (StringUtils.isBlank(sopCategory)) {
            return new ArrayList<>();
        }
        List<DataRecord> records = dataRecordManager.queryDataRecords(C_PKReportSignerConfigModel.DATA_TYPE_NAME,
                C_PKReportSignerConfigModel.C___SOPCATEGORY, List.of(sopCategory), user);
        if (records == null || records.isEmpty()) {
            return new ArrayList<>();
        }
        List<C_PKReportSignerConfigModel> steps = new ArrayList<>(
                recMan.getInstanceManager().addExistingRecordsOfType(records, C_PKReportSignerConfigModel.class));
        steps.sort(Comparator.comparing(C_PKReportSignerConfigModel::getC_SignatureOrder,
                Comparator.nullsLast(Comparator.naturalOrder())));
        return steps;
    }

    /**
     * Checks there is exactly one Release Step and that it has the highest Signature Order.
     * Returns the problems for the admin message; empty means the steps are fine.
     */
    public static List<String> validateSteps(List<C_PKReportSignerConfigModel> steps) {
        List<String> problems = new ArrayList<>();
        if (steps == null || steps.isEmpty()) {
            problems.add("No signing steps are set up for this SOP Category.");
            return problems;
        }
        int highestOrder = Integer.MIN_VALUE;
        for (C_PKReportSignerConfigModel step : steps) {
            if (step.getC_SignatureOrder() == null) {
                problems.add("Signer Role " + step.getC_SignerRole() + " has no Signature Order.");
            } else {
                highestOrder = Math.max(highestOrder, step.getC_SignatureOrder());
            }
        }
        List<C_PKReportSignerConfigModel> releaseSteps = new ArrayList<>();
        for (C_PKReportSignerConfigModel step : steps) {
            if (Boolean.TRUE.equals(step.getC_IsReleaseStep())) {
                releaseSteps.add(step);
            }
        }
        if (releaseSteps.size() != 1) {
            problems.add("There must be exactly one Release Step; found " + releaseSteps.size() + ".");
        } else {
            Integer releaseOrder = releaseSteps.get(0).getC_SignatureOrder();
            boolean shared = false;
            for (C_PKReportSignerConfigModel step : steps) {
                if (step != releaseSteps.get(0) && releaseOrder != null && releaseOrder.equals(step.getC_SignatureOrder())) {
                    shared = true;
                }
            }
            if (releaseOrder == null || releaseOrder != highestOrder || shared) {
                problems.add("The Release Step must have the highest Signature Order.");
            }
        }
        return problems;
    }
}

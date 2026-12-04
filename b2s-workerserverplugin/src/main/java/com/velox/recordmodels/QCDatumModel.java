/*
 * Copyright (C) 2005 - Sapio Sciences <support@sapiosciences.com>
 * ====================================================================
 * This software is the property of Sapio Sciences.
 * ====================================================================
 */
package com.velox.recordmodels;

import com.velox.sapio.commons.exemplar.recordmodel.annotation.ExemplarDataTypeModel;
import com.velox.sapio.commons.exemplar.recordmodel.record.AbstractRecordModelWrapper;
import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModel;
import com.velox.util.time.DateRange;
/**
 * Automatically generated class for: Instrument Datum
 */
@ExemplarDataTypeModel(dataTypeName="QCDatum")
public class QCDatumModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "QCDatum";

	/**
	 * <b>Data Field Name</b>: ABI2700Result.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String ABI_2700_RESULT_CREATED_BY = "ABI2700Result.CreatedBy";

	/**
	 * <b>Data Field Name</b>: ABI2700Result.Ct<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct<br/>
	 * <br/>
	 * <b>Description</b>: The Ct for this result
	 */
	public static final String ABI_2700_RESULT_CT = "ABI2700Result.Ct";

	/**
	 * <b>Data Field Name</b>: ABI2700Result.CtSD<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct SD<br/>
	 * <br/>
	 * <b>Description</b>: The Ct standard deviation for this result
	 */
	public static final String ABI_2700_RESULT_CT_SD = "ABI2700Result.CtSD";

	/**
	 * <b>Data Field Name</b>: ABI2700Result.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String ABI_2700_RESULT_DATA_RECORD_NAME = "ABI2700Result.DataRecordName";

	/**
	 * <b>Data Field Name</b>: ABI2700Result.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String ABI_2700_RESULT_DATE_CREATED = "ABI2700Result.DateCreated";

	/**
	 * <b>Data Field Name</b>: ABI2700Result.Detector<br/>
	 * <br/>
	 * <b>Display Name</b>: Detector<br/>
	 * <br/>
	 * <b>Description</b>: The Detector for this result
	 */
	public static final String ABI_2700_RESULT_DETECTOR = "ABI2700Result.Detector";

	/**
	 * <b>Data Field Name</b>: ABI2700Result.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String ABI_2700_RESULT_RECORD_ID = "ABI2700Result.RecordId";

	/**
	 * <b>Data Field Name</b>: ABI2700Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String ABI_2700_RESULT_RELATED_PARENT_RECORD_ID = "ABI2700Result.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: ABI2700Result.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String ABI_2700_RESULT_VELOX_LAST_MODIFIED_BY = "ABI2700Result.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: ABI2700Result.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String ABI_2700_RESULT_VELOX_LAST_MODIFIED_DATE = "ABI2700Result.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: AlignedMigrationTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Aligned Migration Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ALIGNED_MIGRATION_TIME = "AlignedMigrationTime";

	/**
	 * <b>Data Field Name</b>: Attachments<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Files<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ATTACHMENTS = "Attachments";

	/**
	 * <b>Data Field Name</b>: BioAnalyzerResult.Area<br/>
	 * <br/>
	 * <b>Display Name</b>: Area<br/>
	 * <br/>
	 * <b>Description</b>: The area measurement for the sample
	 */
	public static final String BIO_ANALYZER_RESULT_AREA = "BioAnalyzerResult.Area";

	/**
	 * <b>Data Field Name</b>: BioAnalyzerResult.AvgBPSize<br/>
	 * <br/>
	 * <b>Display Name</b>: Avg BP Size<br/>
	 * <br/>
	 * <b>Description</b>: The average basepair size
	 */
	public static final String BIO_ANALYZER_RESULT_AVG_BPSIZE = "BioAnalyzerResult.AvgBPSize";

	/**
	 * <b>Data Field Name</b>: BioAnalyzerResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String BIO_ANALYZER_RESULT_CREATED_BY = "BioAnalyzerResult.CreatedBy";

	/**
	 * <b>Data Field Name</b>: BioAnalyzerResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String BIO_ANALYZER_RESULT_DATA_RECORD_NAME = "BioAnalyzerResult.DataRecordName";

	/**
	 * <b>Data Field Name</b>: BioAnalyzerResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String BIO_ANALYZER_RESULT_DATE_CREATED = "BioAnalyzerResult.DateCreated";

	/**
	 * <b>Data Field Name</b>: BioAnalyzerResult.Molarity<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity<br/>
	 * <br/>
	 * <b>Description</b>: The molarity for this sample.
	 */
	public static final String BIO_ANALYZER_RESULT_MOLARITY = "BioAnalyzerResult.Molarity";

	/**
	 * <b>Data Field Name</b>: BioAnalyzerResult.MolarityUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity Units<br/>
	 * <br/>
	 * <b>Description</b>: The unit of measure for the molarity
	 */
	public static final String BIO_ANALYZER_RESULT_MOLARITY_UNITS = "BioAnalyzerResult.MolarityUnits";

	/**
	 * <b>Data Field Name</b>: BioAnalyzerResult.PeakRegionIdentifier<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak/Region Identifier<br/>
	 * <br/>
	 * <b>Description</b>: The Peak or Region from which this datum was pulled from
	 */
	public static final String BIO_ANALYZER_RESULT_PEAK_REGION_IDENTIFIER = "BioAnalyzerResult.PeakRegionIdentifier";

	/**
	 * <b>Data Field Name</b>: BioAnalyzerResult.PeakValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak Value<br/>
	 * <br/>
	 * <b>Description</b>: The peak value for this sample
	 */
	public static final String BIO_ANALYZER_RESULT_PEAK_VALUE = "BioAnalyzerResult.PeakValue";

	/**
	 * <b>Data Field Name</b>: BioAnalyzerResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String BIO_ANALYZER_RESULT_RECORD_ID = "BioAnalyzerResult.RecordId";

	/**
	 * <b>Data Field Name</b>: BioAnalyzerResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String BIO_ANALYZER_RESULT_RELATED_PARENT_RECORD_ID = "BioAnalyzerResult.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: BioAnalyzerResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String BIO_ANALYZER_RESULT_VELOX_LAST_MODIFIED_BY = "BioAnalyzerResult.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: BioAnalyzerResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String BIO_ANALYZER_RESULT_VELOX_LAST_MODIFIED_DATE = "BioAnalyzerResult.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: BioRadResult.BiologicalSetName<br/>
	 * <br/>
	 * <b>Display Name</b>: Biological Set Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String BIO_RAD_RESULT_BIOLOGICAL_SET_NAME = "BioRadResult.BiologicalSetName";

	/**
	 * <b>Data Field Name</b>: BioRadResult.Content<br/>
	 * <br/>
	 * <b>Display Name</b>: Content<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String BIO_RAD_RESULT_CONTENT = "BioRadResult.Content";

	/**
	 * <b>Data Field Name</b>: BioRadResult.Cq<br/>
	 * <br/>
	 * <b>Display Name</b>: Cq<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String BIO_RAD_RESULT_CQ = "BioRadResult.Cq";

	/**
	 * <b>Data Field Name</b>: BioRadResult.CqMean<br/>
	 * <br/>
	 * <b>Display Name</b>: Cq Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String BIO_RAD_RESULT_CQ_MEAN = "BioRadResult.CqMean";

	/**
	 * <b>Data Field Name</b>: BioRadResult.CqStdDev<br/>
	 * <br/>
	 * <b>Display Name</b>: Cq Std Dev<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String BIO_RAD_RESULT_CQ_STD_DEV = "BioRadResult.CqStdDev";

	/**
	 * <b>Data Field Name</b>: BioRadResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String BIO_RAD_RESULT_CREATED_BY = "BioRadResult.CreatedBy";

	/**
	 * <b>Data Field Name</b>: BioRadResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String BIO_RAD_RESULT_DATA_RECORD_NAME = "BioRadResult.DataRecordName";

	/**
	 * <b>Data Field Name</b>: BioRadResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String BIO_RAD_RESULT_DATE_CREATED = "BioRadResult.DateCreated";

	/**
	 * <b>Data Field Name</b>: BioRadResult.Fluor<br/>
	 * <br/>
	 * <b>Display Name</b>: Fluor<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String BIO_RAD_RESULT_FLUOR = "BioRadResult.Fluor";

	/**
	 * <b>Data Field Name</b>: BioRadResult.LogStartingQuantity<br/>
	 * <br/>
	 * <b>Display Name</b>: Log Starting Quantity<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String BIO_RAD_RESULT_LOG_STARTING_QUANTITY = "BioRadResult.LogStartingQuantity";

	/**
	 * <b>Data Field Name</b>: BioRadResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String BIO_RAD_RESULT_RECORD_ID = "BioRadResult.RecordId";

	/**
	 * <b>Data Field Name</b>: BioRadResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String BIO_RAD_RESULT_RELATED_PARENT_RECORD_ID = "BioRadResult.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: BioRadResult.SQMean<br/>
	 * <br/>
	 * <b>Display Name</b>: SQ Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String BIO_RAD_RESULT_SQMEAN = "BioRadResult.SQMean";

	/**
	 * <b>Data Field Name</b>: BioRadResult.SQStdDev<br/>
	 * <br/>
	 * <b>Display Name</b>: SQ Std. Dev<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String BIO_RAD_RESULT_SQSTD_DEV = "BioRadResult.SQStdDev";

	/**
	 * <b>Data Field Name</b>: BioRadResult.SetPoint<br/>
	 * <br/>
	 * <b>Display Name</b>: Set Point<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String BIO_RAD_RESULT_SET_POINT = "BioRadResult.SetPoint";

	/**
	 * <b>Data Field Name</b>: BioRadResult.Target<br/>
	 * <br/>
	 * <b>Display Name</b>: Target<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String BIO_RAD_RESULT_TARGET = "BioRadResult.Target";

	/**
	 * <b>Data Field Name</b>: BioRadResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String BIO_RAD_RESULT_VELOX_LAST_MODIFIED_BY = "BioRadResult.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: BioRadResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String BIO_RAD_RESULT_VELOX_LAST_MODIFIED_DATE = "BioRadResult.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: BioRadResult.WellNote<br/>
	 * <br/>
	 * <b>Display Name</b>: Well Note<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String BIO_RAD_RESULT_WELL_NOTE = "BioRadResult.WellNote";

	/**
	 * <b>Data Field Name</b>: BioSpecResult.A260230<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/230<br/>
	 * <br/>
	 * <b>Description</b>: The A260/230 result from the BioSpec instrument
	 */
	public static final String BIO_SPEC_RESULT_A_260230 = "BioSpecResult.A260230";

	/**
	 * <b>Data Field Name</b>: BioSpecResult.A260280<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/280<br/>
	 * <br/>
	 * <b>Description</b>: The A260/280 result from the BioSpec instrument
	 */
	public static final String BIO_SPEC_RESULT_A_260280 = "BioSpecResult.A260280";

	/**
	 * <b>Data Field Name</b>: BioSpecResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String BIO_SPEC_RESULT_CREATED_BY = "BioSpecResult.CreatedBy";

	/**
	 * <b>Data Field Name</b>: BioSpecResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String BIO_SPEC_RESULT_DATA_RECORD_NAME = "BioSpecResult.DataRecordName";

	/**
	 * <b>Data Field Name</b>: BioSpecResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String BIO_SPEC_RESULT_DATE_CREATED = "BioSpecResult.DateCreated";

	/**
	 * <b>Data Field Name</b>: BioSpecResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String BIO_SPEC_RESULT_RECORD_ID = "BioSpecResult.RecordId";

	/**
	 * <b>Data Field Name</b>: BioSpecResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String BIO_SPEC_RESULT_RELATED_PARENT_RECORD_ID = "BioSpecResult.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: BioSpecResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String BIO_SPEC_RESULT_VELOX_LAST_MODIFIED_BY = "BioSpecResult.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: BioSpecResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String BIO_SPEC_RESULT_VELOX_LAST_MODIFIED_DATE = "BioSpecResult.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: C_SynergyH1Result.C_Absorbance450<br/>
	 * <br/>
	 * <b>Display Name</b>: Absorbance at 450 nm<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___SYNERGY_H_1_RESULT_C___ABSORBANCE_450 = "C_SynergyH1Result.C_Absorbance450";

	/**
	 * <b>Data Field Name</b>: C_SynergyH1Result.C_Absorbance630<br/>
	 * <br/>
	 * <b>Display Name</b>: Absorbance at 630 nm<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___SYNERGY_H_1_RESULT_C___ABSORBANCE_630 = "C_SynergyH1Result.C_Absorbance630";

	/**
	 * <b>Data Field Name</b>: C_SynergyH1Result.C_AbsorbanceDelta<br/>
	 * <br/>
	 * <b>Display Name</b>: Delta<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___SYNERGY_H_1_RESULT_C___ABSORBANCE_DELTA = "C_SynergyH1Result.C_AbsorbanceDelta";

	/**
	 * <b>Data Field Name</b>: C_SynergyH1Result.C_Overflow<br/>
	 * <br/>
	 * <b>Display Name</b>: Overflow<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___SYNERGY_H_1_RESULT_C___OVERFLOW = "C_SynergyH1Result.C_Overflow";

	/**
	 * <b>Data Field Name</b>: C_SynergyH1Result.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String C___SYNERGY_H_1_RESULT_CREATED_BY = "C_SynergyH1Result.CreatedBy";

	/**
	 * <b>Data Field Name</b>: C_SynergyH1Result.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String C___SYNERGY_H_1_RESULT_DATA_RECORD_NAME = "C_SynergyH1Result.DataRecordName";

	/**
	 * <b>Data Field Name</b>: C_SynergyH1Result.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String C___SYNERGY_H_1_RESULT_DATE_CREATED = "C_SynergyH1Result.DateCreated";

	/**
	 * <b>Data Field Name</b>: C_SynergyH1Result.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String C___SYNERGY_H_1_RESULT_RECORD_ID = "C_SynergyH1Result.RecordId";

	/**
	 * <b>Data Field Name</b>: C_SynergyH1Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String C___SYNERGY_H_1_RESULT_RELATED_PARENT_RECORD_ID = "C_SynergyH1Result.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: C_SynergyH1Result.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String C___SYNERGY_H_1_RESULT_VELOX_LAST_MODIFIED_BY = "C_SynergyH1Result.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: C_SynergyH1Result.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String C___SYNERGY_H_1_RESULT_VELOX_LAST_MODIFIED_DATE = "C_SynergyH1Result.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: CalculatedConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calculated Concentration<br/>
	 * <br/>
	 * <b>Description</b>: The calculated concentration level for this sample, typically based on the dilution factor.
	 */
	public static final String CALCULATED_CONCENTRATION = "CalculatedConcentration";

	/**
	 * <b>Data Field Name</b>: CalculatedMolarity<br/>
	 * <br/>
	 * <b>Display Name</b>: Calculated Molarity<br/>
	 * <br/>
	 * <b>Description</b>: The calculated molarity for this sample, typically based on the dilution factor.
	 */
	public static final String CALCULATED_MOLARITY = "CalculatedMolarity";

	/**
	 * <b>Data Field Name</b>: ColPosition<br/>
	 * <br/>
	 * <b>Display Name</b>: Column Position<br/>
	 * <br/>
	 * <b>Description</b>: Column position of the sample on a plate
	 */
	public static final String COL_POSITION = "ColPosition";

	/**
	 * <b>Data Field Name</b>: Color<br/>
	 * <br/>
	 * <b>Display Name</b>: Color<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String COLOR = "Color";

	/**
	 * <b>Data Field Name</b>: Concentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Concentration<br/>
	 * <br/>
	 * <b>Description</b>: The concentration level for this sample
	 */
	public static final String CONCENTRATION = "Concentration";

	/**
	 * <b>Data Field Name</b>: ConcentrationUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Concentration Units<br/>
	 * <br/>
	 * <b>Description</b>: The unit of measure for the concentration.
	 */
	public static final String CONCENTRATION_UNITS = "ConcentrationUnits";

	/**
	 * <b>Data Field Name</b>: CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String CREATED_BY = "CreatedBy";

	/**
	 * <b>Data Field Name</b>: DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String DATA_RECORD_NAME = "DataRecordName";

	/**
	 * <b>Data Field Name</b>: DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String DATE_CREATED = "DateCreated";

	/**
	 * <b>Data Field Name</b>: DateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Date : Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DATE_TIME = "DateTime";

	/**
	 * <b>Data Field Name</b>: DatumType<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Type<br/>
	 * <br/>
	 * <b>Description</b>: The type of the experiment that was run to generate this record.
	 */
	public static final String DATUM_TYPE = "DatumType";

	/**
	 * <b>Data Field Name</b>: DropSenseA260Result.A260230<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/230<br/>
	 * <br/>
	 * <b>Description</b>: The A260/230 result from the DropSense instrument
	 */
	public static final String DROP_SENSE_A_260_RESULT_A_260230 = "DropSenseA260Result.A260230";

	/**
	 * <b>Data Field Name</b>: DropSenseA260Result.A260280<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/280<br/>
	 * <br/>
	 * <b>Description</b>: The A260/280 result from the DropSense instrument
	 */
	public static final String DROP_SENSE_A_260_RESULT_A_260280 = "DropSenseA260Result.A260280";

	/**
	 * <b>Data Field Name</b>: DropSenseA260Result.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String DROP_SENSE_A_260_RESULT_CREATED_BY = "DropSenseA260Result.CreatedBy";

	/**
	 * <b>Data Field Name</b>: DropSenseA260Result.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String DROP_SENSE_A_260_RESULT_DATA_RECORD_NAME = "DropSenseA260Result.DataRecordName";

	/**
	 * <b>Data Field Name</b>: DropSenseA260Result.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String DROP_SENSE_A_260_RESULT_DATE_CREATED = "DropSenseA260Result.DateCreated";

	/**
	 * <b>Data Field Name</b>: DropSenseA260Result.DilutionFactor<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution Factor<br/>
	 * <br/>
	 * <b>Description</b>: The dilution factor of this sample.
	 */
	public static final String DROP_SENSE_A_260_RESULT_DILUTION_FACTOR = "DropSenseA260Result.DilutionFactor";

	/**
	 * <b>Data Field Name</b>: DropSenseA260Result.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String DROP_SENSE_A_260_RESULT_RECORD_ID = "DropSenseA260Result.RecordId";

	/**
	 * <b>Data Field Name</b>: DropSenseA260Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String DROP_SENSE_A_260_RESULT_RELATED_PARENT_RECORD_ID = "DropSenseA260Result.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: DropSenseA260Result.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String DROP_SENSE_A_260_RESULT_VELOX_LAST_MODIFIED_BY = "DropSenseA260Result.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: DropSenseA260Result.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String DROP_SENSE_A_260_RESULT_VELOX_LAST_MODIFIED_DATE = "DropSenseA260Result.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: DropSenseA280Result.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String DROP_SENSE_A_280_RESULT_CREATED_BY = "DropSenseA280Result.CreatedBy";

	/**
	 * <b>Data Field Name</b>: DropSenseA280Result.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String DROP_SENSE_A_280_RESULT_DATA_RECORD_NAME = "DropSenseA280Result.DataRecordName";

	/**
	 * <b>Data Field Name</b>: DropSenseA280Result.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String DROP_SENSE_A_280_RESULT_DATE_CREATED = "DropSenseA280Result.DateCreated";

	/**
	 * <b>Data Field Name</b>: DropSenseA280Result.ExtinctionCoefficient<br/>
	 * <br/>
	 * <b>Display Name</b>: E1%<br/>
	 * <br/>
	 * <b>Description</b>: This is also known as the E1% value used in calculating of the concentration.
	 */
	public static final String DROP_SENSE_A_280_RESULT_EXTINCTION_COEFFICIENT = "DropSenseA280Result.ExtinctionCoefficient";

	/**
	 * <b>Data Field Name</b>: DropSenseA280Result.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String DROP_SENSE_A_280_RESULT_RECORD_ID = "DropSenseA280Result.RecordId";

	/**
	 * <b>Data Field Name</b>: DropSenseA280Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String DROP_SENSE_A_280_RESULT_RELATED_PARENT_RECORD_ID = "DropSenseA280Result.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: DropSenseA280Result.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String DROP_SENSE_A_280_RESULT_VELOX_LAST_MODIFIED_BY = "DropSenseA280Result.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: DropSenseA280Result.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String DROP_SENSE_A_280_RESULT_VELOX_LAST_MODIFIED_DATE = "DropSenseA280Result.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.AcqMethodSet<br/>
	 * <br/>
	 * <b>Display Name</b>: ACQUITY Method Set<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_ACQ_METHOD_SET = "EmpowerLCChannel.AcqMethodSet";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.AcqSWVersion<br/>
	 * <br/>
	 * <b>Display Name</b>: ACQUITY Software Version<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_ACQ_SWVERSION = "EmpowerLCChannel.AcqSWVersion";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.Altered<br/>
	 * <br/>
	 * <b>Display Name</b>: Altered<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_ALTERED = "EmpowerLCChannel.Altered";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.AutoAdditions<br/>
	 * <br/>
	 * <b>Display Name</b>: Auto Additions<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_AUTO_ADDITIONS = "EmpowerLCChannel.AutoAdditions";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.Channel<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_CHANNEL = "EmpowerLCChannel.Channel";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.ChannelDescription<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel Description<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_CHANNEL_DESCRIPTION = "EmpowerLCChannel.ChannelDescription";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.ChannelId<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_CHANNEL_ID = "EmpowerLCChannel.ChannelId";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.ChannelStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_CHANNEL_STATUS = "EmpowerLCChannel.ChannelStatus";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.ChannelType<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_CHANNEL_TYPE = "EmpowerLCChannel.ChannelType";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.Comments<br/>
	 * <br/>
	 * <b>Display Name</b>: Comments<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_COMMENTS = "EmpowerLCChannel.Comments";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String EMPOWER_LCCHANNEL_CREATED_BY = "EmpowerLCChannel.CreatedBy";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.DataEnd<br/>
	 * <br/>
	 * <b>Display Name</b>: Data End<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_DATA_END = "EmpowerLCChannel.DataEnd";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String EMPOWER_LCCHANNEL_DATA_RECORD_NAME = "EmpowerLCChannel.DataRecordName";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.DataStart<br/>
	 * <br/>
	 * <b>Display Name</b>: Data Start<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_DATA_START = "EmpowerLCChannel.DataStart";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.DateAcquired<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Acquired<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_DATE_ACQUIRED = "EmpowerLCChannel.DateAcquired";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String EMPOWER_LCCHANNEL_DATE_CREATED = "EmpowerLCChannel.DateCreated";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.DetUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Det Units<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_DET_UNITS = "EmpowerLCChannel.DetUnits";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.Dilution<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_DILUTION = "EmpowerLCChannel.Dilution";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.ECordMaxPressure<br/>
	 * <br/>
	 * <b>Display Name</b>: E-Cord Max Pressure<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_ECORD_MAX_PRESSURE = "EmpowerLCChannel.ECordMaxPressure";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.ECordMaxTemperature<br/>
	 * <br/>
	 * <b>Display Name</b>: E-Cord Max Temperature<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_ECORD_MAX_TEMPERATURE = "EmpowerLCChannel.ECordMaxTemperature";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.ECordName<br/>
	 * <br/>
	 * <b>Display Name</b>: E-Cord Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_ECORD_NAME = "EmpowerLCChannel.ECordName";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.ECordSerialNumber<br/>
	 * <br/>
	 * <b>Display Name</b>: E-Cord Serial Number<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_ECORD_SERIAL_NUMBER = "EmpowerLCChannel.ECordSerialNumber";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.EmpowerSampleType<br/>
	 * <br/>
	 * <b>Display Name</b>: Empower Sample Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_EMPOWER_SAMPLE_TYPE = "EmpowerLCChannel.EmpowerSampleType";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.Injection<br/>
	 * <br/>
	 * <b>Display Name</b>: Injection<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_INJECTION = "EmpowerLCChannel.Injection";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.InjectionId<br/>
	 * <br/>
	 * <b>Display Name</b>: Injection ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_INJECTION_ID = "EmpowerLCChannel.InjectionId";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.InjectionStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Injection Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_INJECTION_STATUS = "EmpowerLCChannel.InjectionStatus";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.InjectionVolume<br/>
	 * <br/>
	 * <b>Display Name</b>: Injection Volume<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_INJECTION_VOLUME = "EmpowerLCChannel.InjectionVolume";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.InstrumentMethodId<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Method ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_INSTRUMENT_METHOD_ID = "EmpowerLCChannel.InstrumentMethodId";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.InstrumentMethodName<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Method Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_INSTRUMENT_METHOD_NAME = "EmpowerLCChannel.InstrumentMethodName";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.Label<br/>
	 * <br/>
	 * <b>Display Name</b>: Label<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_LABEL = "EmpowerLCChannel.Label";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.LineLevel<br/>
	 * <br/>
	 * <b>Display Name</b>: Level<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_LINE_LEVEL = "EmpowerLCChannel.LineLevel";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.NumECordInjections<br/>
	 * <br/>
	 * <b>Display Name</b>: # E-Cord Injections<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_NUM_ECORD_INJECTIONS = "EmpowerLCChannel.NumECordInjections";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.NumECordSamples<br/>
	 * <br/>
	 * <b>Display Name</b>: # E-Cord Samples<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_NUM_ECORD_SAMPLES = "EmpowerLCChannel.NumECordSamples";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.NumResultsStored<br/>
	 * <br/>
	 * <b>Display Name</b>: # Results Stored<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_NUM_RESULTS_STORED = "EmpowerLCChannel.NumResultsStored";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.ProcessingLocked<br/>
	 * <br/>
	 * <b>Display Name</b>: Processing Locked<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_PROCESSING_LOCKED = "EmpowerLCChannel.ProcessingLocked";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String EMPOWER_LCCHANNEL_RECORD_ID = "EmpowerLCChannel.RecordId";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String EMPOWER_LCCHANNEL_RELATED_PARENT_RECORD_ID = "EmpowerLCChannel.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.Runtime<br/>
	 * <br/>
	 * <b>Display Name</b>: Runtime<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_RUNTIME = "EmpowerLCChannel.Runtime";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.SampleSetSideLink<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Set<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_SAMPLE_SET_SIDE_LINK = "EmpowerLCChannel.SampleSetSideLink";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.SampleWeight<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Weight<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_SAMPLE_WEIGHT = "EmpowerLCChannel.SampleWeight";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.SamplingRate<br/>
	 * <br/>
	 * <b>Display Name</b>: Sampling Rate<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_SAMPLING_RATE = "EmpowerLCChannel.SamplingRate";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.StaticImageSideLink<br/>
	 * <br/>
	 * <b>Display Name</b>: Static Image<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_STATIC_IMAGE_SIDE_LINK = "EmpowerLCChannel.StaticImageSideLink";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.SystemComments<br/>
	 * <br/>
	 * <b>Display Name</b>: System Comments<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_SYSTEM_COMMENTS = "EmpowerLCChannel.SystemComments";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.SystemCreateDate<br/>
	 * <br/>
	 * <b>Display Name</b>: System Create Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_SYSTEM_CREATE_DATE = "EmpowerLCChannel.SystemCreateDate";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.SystemName<br/>
	 * <br/>
	 * <b>Display Name</b>: System Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_SYSTEM_NAME = "EmpowerLCChannel.SystemName";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String EMPOWER_LCCHANNEL_VELOX_LAST_MODIFIED_BY = "EmpowerLCChannel.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String EMPOWER_LCCHANNEL_VELOX_LAST_MODIFIED_DATE = "EmpowerLCChannel.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: EmpowerLCChannel.Vial<br/>
	 * <br/>
	 * <b>Display Name</b>: Vial<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EMPOWER_LCCHANNEL_VIAL = "EmpowerLCChannel.Vial";

	/**
	 * <b>Data Field Name</b>: EntryId<br/>
	 * <br/>
	 * <b>Display Name</b>: Entry Id<br/>
	 * <br/>
	 * <b>Description</b>: Id of the experiment entry this datum belongs to.
	 */
	public static final String ENTRY_ID = "EntryId";

	/**
	 * <b>Data Field Name</b>: ExperimentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Experiment Record ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EXPERIMENT_RECORD_ID = "ExperimentRecordId";

	/**
	 * <b>Data Field Name</b>: FermentationResult.AGIT<br/>
	 * <br/>
	 * <b>Display Name</b>: Agitation (rpm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FERMENTATION_RESULT_AGIT = "FermentationResult.AGIT";

	/**
	 * <b>Data Field Name</b>: FermentationResult.AIR<br/>
	 * <br/>
	 * <b>Display Name</b>: AIR (lpm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FERMENTATION_RESULT_AIR = "FermentationResult.AIR";

	/**
	 * <b>Data Field Name</b>: FermentationResult.CER<br/>
	 * <br/>
	 * <b>Display Name</b>: Carbon Dioxide Evolution Rate (mmol/L-hr)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FERMENTATION_RESULT_CER = "FermentationResult.CER";

	/**
	 * <b>Data Field Name</b>: FermentationResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String FERMENTATION_RESULT_CREATED_BY = "FermentationResult.CreatedBy";

	/**
	 * <b>Data Field Name</b>: FermentationResult.DO1<br/>
	 * <br/>
	 * <b>Display Name</b>: Dissolved Oxygen (%)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FERMENTATION_RESULT_DO_1 = "FermentationResult.DO1";

	/**
	 * <b>Data Field Name</b>: FermentationResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String FERMENTATION_RESULT_DATA_RECORD_NAME = "FermentationResult.DataRecordName";

	/**
	 * <b>Data Field Name</b>: FermentationResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String FERMENTATION_RESULT_DATE_CREATED = "FermentationResult.DateCreated";

	/**
	 * <b>Data Field Name</b>: FermentationResult.LH<br/>
	 * <br/>
	 * <b>Display Name</b>: Log Hour<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FERMENTATION_RESULT_LH = "FermentationResult.LH";

	/**
	 * <b>Data Field Name</b>: FermentationResult.O2<br/>
	 * <br/>
	 * <b>Display Name</b>: Oxygen (lpm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FERMENTATION_RESULT_O_2 = "FermentationResult.O2";

	/**
	 * <b>Data Field Name</b>: FermentationResult.OUR<br/>
	 * <br/>
	 * <b>Display Name</b>: Oxygen Uptake Rate (mmol/L-hr)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FERMENTATION_RESULT_OUR = "FermentationResult.OUR";

	/**
	 * <b>Data Field Name</b>: FermentationResult.PH<br/>
	 * <br/>
	 * <b>Display Name</b>: PH<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FERMENTATION_RESULT_PH = "FermentationResult.PH";

	/**
	 * <b>Data Field Name</b>: FermentationResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String FERMENTATION_RESULT_RECORD_ID = "FermentationResult.RecordId";

	/**
	 * <b>Data Field Name</b>: FermentationResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String FERMENTATION_RESULT_RELATED_PARENT_RECORD_ID = "FermentationResult.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: FermentationResult.TOTFLOW<br/>
	 * <br/>
	 * <b>Display Name</b>: Total Flow (lpm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FERMENTATION_RESULT_TOTFLOW = "FermentationResult.TOTFLOW";

	/**
	 * <b>Data Field Name</b>: FermentationResult.Temperature<br/>
	 * <br/>
	 * <b>Display Name</b>: Temperature (C)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FERMENTATION_RESULT_TEMPERATURE = "FermentationResult.Temperature";

	/**
	 * <b>Data Field Name</b>: FermentationResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String FERMENTATION_RESULT_VELOX_LAST_MODIFIED_BY = "FermentationResult.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: FermentationResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String FERMENTATION_RESULT_VELOX_LAST_MODIFIED_DATE = "FermentationResult.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: FileSourceDirectory<br/>
	 * <br/>
	 * <b>Display Name</b>: File Source Directory<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FILE_SOURCE_DIRECTORY = "FileSourceDirectory";

	/**
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.AvgBPSize<br/>
	 * <br/>
	 * <b>Display Name</b>: Avg BP Size<br/>
	 * <br/>
	 * <b>Description</b>: The average basepair size
	 */
	public static final String FRAGMENT_ANALYZER_RESULT_AVG_BPSIZE = "FragmentAnalyzerResult.AvgBPSize";

	/**
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String FRAGMENT_ANALYZER_RESULT_CREATED_BY = "FragmentAnalyzerResult.CreatedBy";

	/**
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String FRAGMENT_ANALYZER_RESULT_DATA_RECORD_NAME = "FragmentAnalyzerResult.DataRecordName";

	/**
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String FRAGMENT_ANALYZER_RESULT_DATE_CREATED = "FragmentAnalyzerResult.DateCreated";

	/**
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.Molarity<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity<br/>
	 * <br/>
	 * <b>Description</b>: The molarity for this sample.
	 */
	public static final String FRAGMENT_ANALYZER_RESULT_MOLARITY = "FragmentAnalyzerResult.Molarity";

	/**
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.MolarityUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity Units<br/>
	 * <br/>
	 * <b>Description</b>: The unit of measure for the molarity
	 */
	public static final String FRAGMENT_ANALYZER_RESULT_MOLARITY_UNITS = "FragmentAnalyzerResult.MolarityUnits";

	/**
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.PeakRegionIdentifier<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak/Region Identifier<br/>
	 * <br/>
	 * <b>Description</b>: The Peak or Region from which this datum was pulled from
	 */
	public static final String FRAGMENT_ANALYZER_RESULT_PEAK_REGION_IDENTIFIER = "FragmentAnalyzerResult.PeakRegionIdentifier";

	/**
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String FRAGMENT_ANALYZER_RESULT_RECORD_ID = "FragmentAnalyzerResult.RecordId";

	/**
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String FRAGMENT_ANALYZER_RESULT_RELATED_PARENT_RECORD_ID = "FragmentAnalyzerResult.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String FRAGMENT_ANALYZER_RESULT_VELOX_LAST_MODIFIED_BY = "FragmentAnalyzerResult.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String FRAGMENT_ANALYZER_RESULT_VELOX_LAST_MODIFIED_DATE = "FragmentAnalyzerResult.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: FromTime<br/>
	 * <br/>
	 * <b>Display Name</b>: From<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FROM_TIME = "FromTime";

	/**
	 * <b>Data Field Name</b>: GeneExpressed<br/>
	 * <br/>
	 * <b>Display Name</b>: Gene Expressed<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String GENE_EXPRESSED = "GeneExpressed";

	/**
	 * <b>Data Field Name</b>: GeneExpressionValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Gene Expression Value<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String GENE_EXPRESSION_VALUE = "GeneExpressionValue";

	/**
	 * <b>Data Field Name</b>: InstrumentName<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Name<br/>
	 * <br/>
	 * <b>Description</b>: The instrument name for the QC datum as it is being created. Note if the instrument name is changed for the instrument, this will not be reflected here.
This can be blank, in case the QC was wrong manually without an instrument.
	 */
	public static final String INSTRUMENT_NAME = "InstrumentName";

	/**
	 * <b>Data Field Name</b>: IsControl<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Control?<br/>
	 * <br/>
	 * <b>Description</b>: Denotes if this sample represents a control sample or not.
	 */
	public static final String IS_CONTROL = "IsControl";

	/**
	 * <b>Data Field Name</b>: LCMSResult.AccuracyPercent<br/>
	 * <br/>
	 * <b>Display Name</b>: Accuracy %<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LCMSRESULT_ACCURACY_PERCENT = "LCMSResult.AccuracyPercent";

	/**
	 * <b>Data Field Name</b>: LCMSResult.AnalyteISArea<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte/IS Area<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LCMSRESULT_ANALYTE_ISAREA = "LCMSResult.AnalyteISArea";

	/**
	 * <b>Data Field Name</b>: LCMSResult.Area<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Peak Area (counts)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LCMSRESULT_AREA = "LCMSResult.Area";

	/**
	 * <b>Data Field Name</b>: LCMSResult.CalculatedConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calculated Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LCMSRESULT_CALCULATED_CONCENTRATION = "LCMSResult.CalculatedConcentration";

	/**
	 * <b>Data Field Name</b>: LCMSResult.CompoundName<br/>
	 * <br/>
	 * <b>Display Name</b>: Compound Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LCMSRESULT_COMPOUND_NAME = "LCMSResult.CompoundName";

	/**
	 * <b>Data Field Name</b>: LCMSResult.Concentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Concentration (uM)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LCMSRESULT_CONCENTRATION = "LCMSResult.Concentration";

	/**
	 * <b>Data Field Name</b>: LCMSResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String LCMSRESULT_CREATED_BY = "LCMSResult.CreatedBy";

	/**
	 * <b>Data Field Name</b>: LCMSResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String LCMSRESULT_DATA_RECORD_NAME = "LCMSResult.DataRecordName";

	/**
	 * <b>Data Field Name</b>: LCMSResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String LCMSRESULT_DATE_CREATED = "LCMSResult.DateCreated";

	/**
	 * <b>Data Field Name</b>: LCMSResult.DilutionFactor<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution Factor<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LCMSRESULT_DILUTION_FACTOR = "LCMSResult.DilutionFactor";

	/**
	 * <b>Data Field Name</b>: LCMSResult.FileType<br/>
	 * <br/>
	 * <b>Display Name</b>: File Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LCMSRESULT_FILE_TYPE = "LCMSResult.FileType";

	/**
	 * <b>Data Field Name</b>: LCMSResult.Filename<br/>
	 * <br/>
	 * <b>Display Name</b>: Filename<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LCMSRESULT_FILENAME = "LCMSResult.Filename";

	/**
	 * <b>Data Field Name</b>: LCMSResult.Height<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Peak Height (cps)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LCMSRESULT_HEIGHT = "LCMSResult.Height";

	/**
	 * <b>Data Field Name</b>: LCMSResult.ISArea<br/>
	 * <br/>
	 * <b>Display Name</b>: IS Peak Area (counts)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LCMSRESULT_ISAREA = "LCMSResult.ISArea";

	/**
	 * <b>Data Field Name</b>: LCMSResult.ISHeight<br/>
	 * <br/>
	 * <b>Display Name</b>: IS Peak Height (cps)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LCMSRESULT_ISHEIGHT = "LCMSResult.ISHeight";

	/**
	 * <b>Data Field Name</b>: LCMSResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String LCMSRESULT_RECORD_ID = "LCMSResult.RecordId";

	/**
	 * <b>Data Field Name</b>: LCMSResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String LCMSRESULT_RELATED_PARENT_RECORD_ID = "LCMSResult.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: LCMSResult.SampleType<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LCMSRESULT_SAMPLE_TYPE = "LCMSResult.SampleType";

	/**
	 * <b>Data Field Name</b>: LCMSResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String LCMSRESULT_VELOX_LAST_MODIFIED_BY = "LCMSResult.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: LCMSResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String LCMSRESULT_VELOX_LAST_MODIFIED_DATE = "LCMSResult.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: MapToSample<br/>
	 * <br/>
	 * <b>Display Name</b>: Map to Sample<br/>
	 * <br/>
	 * <b>Description</b>: Map this record's values to the sample instead of another datum record for the same sample. Only one record per sample should have this set to true.
	 */
	public static final String MAP_TO_SAMPLE = "MapToSample";

	/**
	 * <b>Data Field Name</b>: MsdResult.Algorithm<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_ALGORITHM = "MsdResult.Algorithm";

	/**
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcAsymFactor<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. AsymmetryFactor<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_ALGORITHM_PARAM_CALC_ASYM_FACTOR = "MsdResult.AlgorithmParamCalcAsymFactor";

	/**
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcBottom<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Bottom<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_ALGORITHM_PARAM_CALC_BOTTOM = "MsdResult.AlgorithmParamCalcBottom";

	/**
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcHillSlope<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. HillSlope<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_ALGORITHM_PARAM_CALC_HILL_SLOPE = "MsdResult.AlgorithmParamCalcHillSlope";

	/**
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcMidPoint<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. MidPoint<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_ALGORITHM_PARAM_CALC_MID_POINT = "MsdResult.AlgorithmParamCalcMidPoint";

	/**
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcTop<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Top<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_ALGORITHM_PARAM_CALC_TOP = "MsdResult.AlgorithmParamCalcTop";

	/**
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcYInt<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Y intercept<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_ALGORITHM_PARAM_CALC_YINT = "MsdResult.AlgorithmParamCalcYInt";

	/**
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParameterWeighting<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Weighting<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_ALGORITHM_PARAMETER_WEIGHTING = "MsdResult.AlgorithmParameterWeighting";

	/**
	 * <b>Data Field Name</b>: MsdResult.Assay<br/>
	 * <br/>
	 * <b>Display Name</b>: Assay<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_ASSAY = "MsdResult.Assay";

	/**
	 * <b>Data Field Name</b>: MsdResult.BackFitCurve<br/>
	 * <br/>
	 * <b>Display Name</b>: Back Fit Curve<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_BACK_FIT_CURVE = "MsdResult.BackFitCurve";

	/**
	 * <b>Data Field Name</b>: MsdResult.CV<br/>
	 * <br/>
	 * <b>Display Name</b>: CV<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_CV = "MsdResult.CV";

	/**
	 * <b>Data Field Name</b>: MsdResult.CalcConcCV<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Conc. CV<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_CALC_CONC_CV = "MsdResult.CalcConcCV";

	/**
	 * <b>Data Field Name</b>: MsdResult.CalcConcMean<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Conc. Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_CALC_CONC_MEAN = "MsdResult.CalcConcMean";

	/**
	 * <b>Data Field Name</b>: MsdResult.CalcConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_CALC_CONCENTRATION = "MsdResult.CalcConcentration";

	/**
	 * <b>Data Field Name</b>: MsdResult.Concentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_CONCENTRATION = "MsdResult.Concentration";

	/**
	 * <b>Data Field Name</b>: MsdResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String MSD_RESULT_CREATED_BY = "MsdResult.CreatedBy";

	/**
	 * <b>Data Field Name</b>: MsdResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String MSD_RESULT_DATA_RECORD_NAME = "MsdResult.DataRecordName";

	/**
	 * <b>Data Field Name</b>: MsdResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String MSD_RESULT_DATE_CREATED = "MsdResult.DateCreated";

	/**
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsBotOfRangeParam<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Bottom of Range Parameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_DETECTION_LIMITS_BOT_OF_RANGE_PARAM = "MsdResult.DetectionLimitsBotOfRangeParam";

	/**
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsBotOfRangeType<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Bottom of Range Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_DETECTION_LIMITS_BOT_OF_RANGE_TYPE = "MsdResult.DetectionLimitsBotOfRangeType";

	/**
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsCalcHigh<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Calc. High<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_DETECTION_LIMITS_CALC_HIGH = "MsdResult.DetectionLimitsCalcHigh";

	/**
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsCalcLow<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Calc. Low<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_DETECTION_LIMITS_CALC_LOW = "MsdResult.DetectionLimitsCalcLow";

	/**
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsTopOfRangeParam<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Top of Range Parameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_DETECTION_LIMITS_TOP_OF_RANGE_PARAM = "MsdResult.DetectionLimitsTopOfRangeParam";

	/**
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsTopOfRangeType<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Top of Range Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_DETECTION_LIMITS_TOP_OF_RANGE_TYPE = "MsdResult.DetectionLimitsTopOfRangeType";

	/**
	 * <b>Data Field Name</b>: MsdResult.DetectionRange<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Range<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_DETECTION_RANGE = "MsdResult.DetectionRange";

	/**
	 * <b>Data Field Name</b>: MsdResult.Dilution<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_DILUTION = "MsdResult.Dilution";

	/**
	 * <b>Data Field Name</b>: MsdResult.Excluded<br/>
	 * <br/>
	 * <b>Display Name</b>: Excluded<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_EXCLUDED = "MsdResult.Excluded";

	/**
	 * <b>Data Field Name</b>: MsdResult.FitStatisticRSquared<br/>
	 * <br/>
	 * <b>Display Name</b>: Fit Statistic: R Squared<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_FIT_STATISTIC_RSQUARED = "MsdResult.FitStatisticRSquared";

	/**
	 * <b>Data Field Name</b>: MsdResult.Mean<br/>
	 * <br/>
	 * <b>Display Name</b>: Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_MEAN = "MsdResult.Mean";

	/**
	 * <b>Data Field Name</b>: MsdResult.PercentRecovery<br/>
	 * <br/>
	 * <b>Display Name</b>: % Recovery<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_PERCENT_RECOVERY = "MsdResult.PercentRecovery";

	/**
	 * <b>Data Field Name</b>: MsdResult.PercentRecoveryMean<br/>
	 * <br/>
	 * <b>Display Name</b>: % Recovery Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_PERCENT_RECOVERY_MEAN = "MsdResult.PercentRecoveryMean";

	/**
	 * <b>Data Field Name</b>: MsdResult.PlateName<br/>
	 * <br/>
	 * <b>Display Name</b>: Plate Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_PLATE_NAME = "MsdResult.PlateName";

	/**
	 * <b>Data Field Name</b>: MsdResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String MSD_RESULT_RECORD_ID = "MsdResult.RecordId";

	/**
	 * <b>Data Field Name</b>: MsdResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String MSD_RESULT_RELATED_PARENT_RECORD_ID = "MsdResult.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: MsdResult.Sample<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_SAMPLE = "MsdResult.Sample";

	/**
	 * <b>Data Field Name</b>: MsdResult.SampleDescription<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Description<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_SAMPLE_DESCRIPTION = "MsdResult.SampleDescription";

	/**
	 * <b>Data Field Name</b>: MsdResult.SampleGroup<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Group<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_SAMPLE_GROUP = "MsdResult.SampleGroup";

	/**
	 * <b>Data Field Name</b>: MsdResult.SignalValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Signal<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_SIGNAL_VALUE = "MsdResult.SignalValue";

	/**
	 * <b>Data Field Name</b>: MsdResult.Spot<br/>
	 * <br/>
	 * <b>Display Name</b>: Spot<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_SPOT = "MsdResult.Spot";

	/**
	 * <b>Data Field Name</b>: MsdResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String MSD_RESULT_VELOX_LAST_MODIFIED_BY = "MsdResult.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: MsdResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String MSD_RESULT_VELOX_LAST_MODIFIED_DATE = "MsdResult.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: MsdResult.Well<br/>
	 * <br/>
	 * <b>Display Name</b>: Well<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MSD_RESULT_WELL = "MsdResult.Well";

	/**
	 * <b>Data Field Name</b>: NanodropResult.A260<br/>
	 * <br/>
	 * <b>Display Name</b>: A260<br/>
	 * <br/>
	 * <b>Description</b>: The A260 result from the Nanodrop instrument
	 */
	public static final String NANODROP_RESULT_A_260 = "NanodropResult.A260";

	/**
	 * <b>Data Field Name</b>: NanodropResult.A260230<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/230<br/>
	 * <br/>
	 * <b>Description</b>: The A260/230 result from the Nanodrop instrument
	 */
	public static final String NANODROP_RESULT_A_260230 = "NanodropResult.A260230";

	/**
	 * <b>Data Field Name</b>: NanodropResult.A260280<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/280<br/>
	 * <br/>
	 * <b>Description</b>: The A260/280 result from the Nanodrop instrument
	 */
	public static final String NANODROP_RESULT_A_260280 = "NanodropResult.A260280";

	/**
	 * <b>Data Field Name</b>: NanodropResult.A280<br/>
	 * <br/>
	 * <b>Display Name</b>: A280<br/>
	 * <br/>
	 * <b>Description</b>: The A280 result from the Nanodrop instrument
	 */
	public static final String NANODROP_RESULT_A_280 = "NanodropResult.A280";

	/**
	 * <b>Data Field Name</b>: NanodropResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String NANODROP_RESULT_CREATED_BY = "NanodropResult.CreatedBy";

	/**
	 * <b>Data Field Name</b>: NanodropResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String NANODROP_RESULT_DATA_RECORD_NAME = "NanodropResult.DataRecordName";

	/**
	 * <b>Data Field Name</b>: NanodropResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String NANODROP_RESULT_DATE_CREATED = "NanodropResult.DateCreated";

	/**
	 * <b>Data Field Name</b>: NanodropResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String NANODROP_RESULT_RECORD_ID = "NanodropResult.RecordId";

	/**
	 * <b>Data Field Name</b>: NanodropResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String NANODROP_RESULT_RELATED_PARENT_RECORD_ID = "NanodropResult.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: NanodropResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String NANODROP_RESULT_VELOX_LAST_MODIFIED_BY = "NanodropResult.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: NanodropResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String NANODROP_RESULT_VELOX_LAST_MODIFIED_DATE = "NanodropResult.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: Observations<br/>
	 * <br/>
	 * <b>Display Name</b>: Observations<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String OBSERVATIONS = "Observations";

	/**
	 * <b>Data Field Name</b>: OtherSampleId<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Name<br/>
	 * <br/>
	 * <b>Description</b>: The Sample Name of the Sample record for which the data was loaded.
	 */
	public static final String OTHER_SAMPLE_ID = "OtherSampleId";

	/**
	 * <b>Data Field Name</b>: OverrideExplanation<br/>
	 * <br/>
	 * <b>Display Name</b>: Override Explanation<br/>
	 * <br/>
	 * <b>Description</b>: The reason for overriding the quality control status.
	 */
	public static final String OVERRIDE_EXPLANATION = "OverrideExplanation";

	/**
	 * <b>Data Field Name</b>: OverrideUser<br/>
	 * <br/>
	 * <b>Display Name</b>: Override User<br/>
	 * <br/>
	 * <b>Description</b>: The user who authorized the override.
	 */
	public static final String OVERRIDE_USER = "OverrideUser";

	/**
	 * <b>Data Field Name</b>: Pathlength<br/>
	 * <br/>
	 * <b>Display Name</b>: Pathlength (mm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String PATHLENGTH = "Pathlength";

	/**
	 * <b>Data Field Name</b>: PercentOfTotal<br/>
	 * <br/>
	 * <b>Display Name</b>: % Of Total<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String PERCENT_OF_TOTAL = "PercentOfTotal";

	/**
	 * <b>Data Field Name</b>: PlateID<br/>
	 * <br/>
	 * <b>Display Name</b>: Plate ID<br/>
	 * <br/>
	 * <b>Description</b>: Plate ID of the plate the sample is on
	 */
	public static final String PLATE_ID = "PlateID";

	/**
	 * <b>Data Field Name</b>: Position<br/>
	 * <br/>
	 * <b>Display Name</b>: Position<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String POSITION = "Position";

	/**
	 * <b>Data Field Name</b>: QCStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: QC Status<br/>
	 * <br/>
	 * <b>Description</b>: The pass or fail status indicated by the results on this record.
	 */
	public static final String QCSTATUS = "QCStatus";

	/**
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String QUANT_STUDIO_GENOTYPING_DATUM_CREATED_BY = "QuantStudioGenotypingDatum.CreatedBy";

	/**
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String QUANT_STUDIO_GENOTYPING_DATUM_DATA_RECORD_NAME = "QuantStudioGenotypingDatum.DataRecordName";

	/**
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String QUANT_STUDIO_GENOTYPING_DATUM_DATE_CREATED = "QuantStudioGenotypingDatum.DateCreated";

	/**
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.GeneCall<br/>
	 * <br/>
	 * <b>Display Name</b>: Call<br/>
	 * <br/>
	 * <b>Description</b>: QuantStudio Genotyping
	 */
	public static final String QUANT_STUDIO_GENOTYPING_DATUM_GENE_CALL = "QuantStudioGenotypingDatum.GeneCall";

	/**
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.GeneSymbol<br/>
	 * <br/>
	 * <b>Display Name</b>: Gene Symbol<br/>
	 * <br/>
	 * <b>Description</b>: QuantStudio Genotyping
	 */
	public static final String QUANT_STUDIO_GENOTYPING_DATUM_GENE_SYMBOL = "QuantStudioGenotypingDatum.GeneSymbol";

	/**
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.NCBISNPReference<br/>
	 * <br/>
	 * <b>Display Name</b>: NCBI SNP Reference<br/>
	 * <br/>
	 * <b>Description</b>: QuantStudio Genotyping
	 */
	public static final String QUANT_STUDIO_GENOTYPING_DATUM_NCBISNPREFERENCE = "QuantStudioGenotypingDatum.NCBISNPReference";

	/**
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String QUANT_STUDIO_GENOTYPING_DATUM_RECORD_ID = "QuantStudioGenotypingDatum.RecordId";

	/**
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String QUANT_STUDIO_GENOTYPING_DATUM_RELATED_PARENT_RECORD_ID = "QuantStudioGenotypingDatum.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String QUANT_STUDIO_GENOTYPING_DATUM_VELOX_LAST_MODIFIED_BY = "QuantStudioGenotypingDatum.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String QUANT_STUDIO_GENOTYPING_DATUM_VELOX_LAST_MODIFIED_DATE = "QuantStudioGenotypingDatum.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: RIN<br/>
	 * <br/>
	 * <b>Display Name</b>: RIN<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String RIN = "RIN";

	/**
	 * <b>Data Field Name</b>: RawDataValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Raw Reading<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String RAW_DATA_VALUE = "RawDataValue";

	/**
	 * <b>Data Field Name</b>: RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String RECORD_ID = "RecordId";

	/**
	 * <b>Data Field Name</b>: RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Related Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String RELATED_PARENT_RECORD_ID = "RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: RowPosition<br/>
	 * <br/>
	 * <b>Display Name</b>: Row Position<br/>
	 * <br/>
	 * <b>Description</b>: Row position of the sample on a plate
	 */
	public static final String ROW_POSITION = "RowPosition";

	/**
	 * <b>Data Field Name</b>: SCIEXResult.AnalytePeakArea<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Peak Area (counts)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SCIEXRESULT_ANALYTE_PEAK_AREA = "SCIEXResult.AnalytePeakArea";

	/**
	 * <b>Data Field Name</b>: SCIEXResult.AnalytePeakName<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Peak Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SCIEXRESULT_ANALYTE_PEAK_NAME = "SCIEXResult.AnalytePeakName";

	/**
	 * <b>Data Field Name</b>: SCIEXResult.CalculatedConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calculated Concentration (uM)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SCIEXRESULT_CALCULATED_CONCENTRATION = "SCIEXResult.CalculatedConcentration";

	/**
	 * <b>Data Field Name</b>: SCIEXResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String SCIEXRESULT_CREATED_BY = "SCIEXResult.CreatedBy";

	/**
	 * <b>Data Field Name</b>: SCIEXResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String SCIEXRESULT_DATA_RECORD_NAME = "SCIEXResult.DataRecordName";

	/**
	 * <b>Data Field Name</b>: SCIEXResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String SCIEXRESULT_DATE_CREATED = "SCIEXResult.DateCreated";

	/**
	 * <b>Data Field Name</b>: SCIEXResult.ISPeakArea<br/>
	 * <br/>
	 * <b>Display Name</b>: IS Peak Area (counts)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SCIEXRESULT_ISPEAK_AREA = "SCIEXResult.ISPeakArea";

	/**
	 * <b>Data Field Name</b>: SCIEXResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String SCIEXRESULT_RECORD_ID = "SCIEXResult.RecordId";

	/**
	 * <b>Data Field Name</b>: SCIEXResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String SCIEXRESULT_RELATED_PARENT_RECORD_ID = "SCIEXResult.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: SCIEXResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String SCIEXRESULT_VELOX_LAST_MODIFIED_BY = "SCIEXResult.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: SCIEXResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String SCIEXRESULT_VELOX_LAST_MODIFIED_DATE = "SCIEXResult.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: SampleFinalQCStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Final QC Status<br/>
	 * <br/>
	 * <b>Description</b>: The overall pass or fail status used for the sample.  DO NOT SET WITH DEFAULT VALUE
	 */
	public static final String SAMPLE_FINAL_QCSTATUS = "SampleFinalQCStatus";

	/**
	 * <b>Data Field Name</b>: SampleId<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample ID<br/>
	 * <br/>
	 * <b>Description</b>: The Sample ID of the Sample record for which the data was loaded.
	 */
	public static final String SAMPLE_ID = "SampleId";

	/**
	 * <b>Data Field Name</b>: SiriusWeigherResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String SIRIUS_WEIGHER_RESULT_CREATED_BY = "SiriusWeigherResult.CreatedBy";

	/**
	 * <b>Data Field Name</b>: SiriusWeigherResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String SIRIUS_WEIGHER_RESULT_DATA_RECORD_NAME = "SiriusWeigherResult.DataRecordName";

	/**
	 * <b>Data Field Name</b>: SiriusWeigherResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String SIRIUS_WEIGHER_RESULT_DATE_CREATED = "SiriusWeigherResult.DateCreated";

	/**
	 * <b>Data Field Name</b>: SiriusWeigherResult.GrossWeight<br/>
	 * <br/>
	 * <b>Display Name</b>: Gross Weight<br/>
	 * <br/>
	 * <b>Description</b>: The gross weight result for the sirius instrument
	 */
	public static final String SIRIUS_WEIGHER_RESULT_GROSS_WEIGHT = "SiriusWeigherResult.GrossWeight";

	/**
	 * <b>Data Field Name</b>: SiriusWeigherResult.NetWeight<br/>
	 * <br/>
	 * <b>Display Name</b>: Net Weight<br/>
	 * <br/>
	 * <b>Description</b>: The net weight result for the sirius instrument
	 */
	public static final String SIRIUS_WEIGHER_RESULT_NET_WEIGHT = "SiriusWeigherResult.NetWeight";

	/**
	 * <b>Data Field Name</b>: SiriusWeigherResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String SIRIUS_WEIGHER_RESULT_RECORD_ID = "SiriusWeigherResult.RecordId";

	/**
	 * <b>Data Field Name</b>: SiriusWeigherResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String SIRIUS_WEIGHER_RESULT_RELATED_PARENT_RECORD_ID = "SiriusWeigherResult.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: SiriusWeigherResult.TareWeight<br/>
	 * <br/>
	 * <b>Display Name</b>: Tare Weight<br/>
	 * <br/>
	 * <b>Description</b>: The tare weight result for the sirius instrument
	 */
	public static final String SIRIUS_WEIGHER_RESULT_TARE_WEIGHT = "SiriusWeigherResult.TareWeight";

	/**
	 * <b>Data Field Name</b>: SiriusWeigherResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String SIRIUS_WEIGHER_RESULT_VELOX_LAST_MODIFIED_BY = "SiriusWeigherResult.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: SiriusWeigherResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String SIRIUS_WEIGHER_RESULT_VELOX_LAST_MODIFIED_DATE = "SiriusWeigherResult.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: SizeDistribution<br/>
	 * <br/>
	 * <b>Display Name</b>: Size Distribution<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SIZE_DISTRIBUTION = "SizeDistribution";

	/**
	 * <b>Data Field Name</b>: TableEntryName<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak/Region Identifier<br/>
	 * <br/>
	 * <b>Description</b>: The Peak or Region from which this datum was pulled from.
	 */
	public static final String TABLE_ENTRY_NAME = "TableEntryName";

	/**
	 * <b>Data Field Name</b>: TapeStationResult.Area<br/>
	 * <br/>
	 * <b>Display Name</b>: Area<br/>
	 * <br/>
	 * <b>Description</b>: The area measurement for the sample
	 */
	public static final String TAPE_STATION_RESULT_AREA = "TapeStationResult.Area";

	/**
	 * <b>Data Field Name</b>: TapeStationResult.AvgBPSize<br/>
	 * <br/>
	 * <b>Display Name</b>: Avg BP Size<br/>
	 * <br/>
	 * <b>Description</b>: The average basepair size
	 */
	public static final String TAPE_STATION_RESULT_AVG_BPSIZE = "TapeStationResult.AvgBPSize";

	/**
	 * <b>Data Field Name</b>: TapeStationResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String TAPE_STATION_RESULT_CREATED_BY = "TapeStationResult.CreatedBy";

	/**
	 * <b>Data Field Name</b>: TapeStationResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String TAPE_STATION_RESULT_DATA_RECORD_NAME = "TapeStationResult.DataRecordName";

	/**
	 * <b>Data Field Name</b>: TapeStationResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String TAPE_STATION_RESULT_DATE_CREATED = "TapeStationResult.DateCreated";

	/**
	 * <b>Data Field Name</b>: TapeStationResult.Molarity<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity<br/>
	 * <br/>
	 * <b>Description</b>: The molarity for this sample.
	 */
	public static final String TAPE_STATION_RESULT_MOLARITY = "TapeStationResult.Molarity";

	/**
	 * <b>Data Field Name</b>: TapeStationResult.MolarityUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity Units<br/>
	 * <br/>
	 * <b>Description</b>: The unit of measure for the molarity
	 */
	public static final String TAPE_STATION_RESULT_MOLARITY_UNITS = "TapeStationResult.MolarityUnits";

	/**
	 * <b>Data Field Name</b>: TapeStationResult.PeakRegionIdentifier<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak/Region Identifier<br/>
	 * <br/>
	 * <b>Description</b>: The Peak or Region from which this datum was pulled from
	 */
	public static final String TAPE_STATION_RESULT_PEAK_REGION_IDENTIFIER = "TapeStationResult.PeakRegionIdentifier";

	/**
	 * <b>Data Field Name</b>: TapeStationResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String TAPE_STATION_RESULT_RECORD_ID = "TapeStationResult.RecordId";

	/**
	 * <b>Data Field Name</b>: TapeStationResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String TAPE_STATION_RESULT_RELATED_PARENT_RECORD_ID = "TapeStationResult.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: TapeStationResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String TAPE_STATION_RESULT_VELOX_LAST_MODIFIED_BY = "TapeStationResult.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: TapeStationResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String TAPE_STATION_RESULT_VELOX_LAST_MODIFIED_DATE = "TapeStationResult.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: TimeCorrectedArea<br/>
	 * <br/>
	 * <b>Display Name</b>: Time Corrected Area<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String TIME_CORRECTED_AREA = "TimeCorrectedArea";

	/**
	 * <b>Data Field Name</b>: ToTime<br/>
	 * <br/>
	 * <b>Display Name</b>: To<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String TO_TIME = "ToTime";

	/**
	 * <b>Data Field Name</b>: VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String VELOX_LAST_MODIFIED_BY = "VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String VELOX_LAST_MODIFIED_DATE = "VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: ViCellResult.AspirateCycles<br/>
	 * <br/>
	 * <b>Display Name</b>: Aspirate Cycles<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_ASPIRATE_CYCLES = "ViCellResult.AspirateCycles";

	/**
	 * <b>Data Field Name</b>: ViCellResult.AvgBg<br/>
	 * <br/>
	 * <b>Display Name</b>: Average BG Intensity<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_AVG_BG = "ViCellResult.AvgBg";

	/**
	 * <b>Data Field Name</b>: ViCellResult.AvgCellsImg<br/>
	 * <br/>
	 * <b>Display Name</b>: Average Cells/Image<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_AVG_CELLS_IMG = "ViCellResult.AvgCellsImg";

	/**
	 * <b>Data Field Name</b>: ViCellResult.AvgCirc<br/>
	 * <br/>
	 * <b>Display Name</b>: Average Circularity<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_AVG_CIRC = "ViCellResult.AvgCirc";

	/**
	 * <b>Data Field Name</b>: ViCellResult.AvgDiam<br/>
	 * <br/>
	 * <b>Display Name</b>: Average Diameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_AVG_DIAM = "ViCellResult.AvgDiam";

	/**
	 * <b>Data Field Name</b>: ViCellResult.CellType<br/>
	 * <br/>
	 * <b>Display Name</b>: Cell Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_CELL_TYPE = "ViCellResult.CellType";

	/**
	 * <b>Data Field Name</b>: ViCellResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String VI_CELL_RESULT_CREATED_BY = "ViCellResult.CreatedBy";

	/**
	 * <b>Data Field Name</b>: ViCellResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String VI_CELL_RESULT_DATA_RECORD_NAME = "ViCellResult.DataRecordName";

	/**
	 * <b>Data Field Name</b>: ViCellResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String VI_CELL_RESULT_DATE_CREATED = "ViCellResult.DateCreated";

	/**
	 * <b>Data Field Name</b>: ViCellResult.DateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_DATE_TIME = "ViCellResult.DateTime";

	/**
	 * <b>Data Field Name</b>: ViCellResult.FileName<br/>
	 * <br/>
	 * <b>Display Name</b>: File Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_FILE_NAME = "ViCellResult.FileName";

	/**
	 * <b>Data Field Name</b>: ViCellResult.Imgs<br/>
	 * <br/>
	 * <b>Display Name</b>: Images<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_IMGS = "ViCellResult.Imgs";

	/**
	 * <b>Data Field Name</b>: ViCellResult.MaxDiam<br/>
	 * <br/>
	 * <b>Display Name</b>: Maxium Diameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_MAX_DIAM = "ViCellResult.MaxDiam";

	/**
	 * <b>Data Field Name</b>: ViCellResult.MinCir<br/>
	 * <br/>
	 * <b>Display Name</b>: Minimum Circularity<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_MIN_CIR = "ViCellResult.MinCir";

	/**
	 * <b>Data Field Name</b>: ViCellResult.MinDiam<br/>
	 * <br/>
	 * <b>Display Name</b>: Minimum Diameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_MIN_DIAM = "ViCellResult.MinDiam";

	/**
	 * <b>Data Field Name</b>: ViCellResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String VI_CELL_RESULT_RECORD_ID = "ViCellResult.RecordId";

	/**
	 * <b>Data Field Name</b>: ViCellResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String VI_CELL_RESULT_RELATED_PARENT_RECORD_ID = "ViCellResult.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: ViCellResult.TotalCells<br/>
	 * <br/>
	 * <b>Display Name</b>: Total Cells<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_TOTAL_CELLS = "ViCellResult.TotalCells";

	/**
	 * <b>Data Field Name</b>: ViCellResult.TotalCellsMl<br/>
	 * <br/>
	 * <b>Display Name</b>: Total Cells/mL<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_TOTAL_CELLS_ML = "ViCellResult.TotalCellsMl";

	/**
	 * <b>Data Field Name</b>: ViCellResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String VI_CELL_RESULT_VELOX_LAST_MODIFIED_BY = "ViCellResult.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: ViCellResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String VI_CELL_RESULT_VELOX_LAST_MODIFIED_DATE = "ViCellResult.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: ViCellResult.Viability<br/>
	 * <br/>
	 * <b>Display Name</b>: % Viability<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_VIABILITY = "ViCellResult.Viability";

	/**
	 * <b>Data Field Name</b>: ViCellResult.ViableCells<br/>
	 * <br/>
	 * <b>Display Name</b>: Viable Cells<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_VIABLE_CELLS = "ViCellResult.ViableCells";

	/**
	 * <b>Data Field Name</b>: ViCellResult.ViableCellsMl<br/>
	 * <br/>
	 * <b>Display Name</b>: Viable Cells/mL<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VI_CELL_RESULT_VIABLE_CELLS_ML = "ViCellResult.ViableCellsMl";

	/**
	 * <b>Data Field Name</b>: ViiA7Result.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String VII_A_7_RESULT_CREATED_BY = "ViiA7Result.CreatedBy";

	/**
	 * <b>Data Field Name</b>: ViiA7Result.Ct<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct<br/>
	 * <br/>
	 * <b>Description</b>: The Ct value for this result
	 */
	public static final String VII_A_7_RESULT_CT = "ViiA7Result.Ct";

	/**
	 * <b>Data Field Name</b>: ViiA7Result.CtMean<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct Mean<br/>
	 * <br/>
	 * <b>Description</b>: The Ct mean value for this result
	 */
	public static final String VII_A_7_RESULT_CT_MEAN = "ViiA7Result.CtMean";

	/**
	 * <b>Data Field Name</b>: ViiA7Result.CtSD<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct SD<br/>
	 * <br/>
	 * <b>Description</b>: The Ct SD value for this result
	 */
	public static final String VII_A_7_RESULT_CT_SD = "ViiA7Result.CtSD";

	/**
	 * <b>Data Field Name</b>: ViiA7Result.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String VII_A_7_RESULT_DATA_RECORD_NAME = "ViiA7Result.DataRecordName";

	/**
	 * <b>Data Field Name</b>: ViiA7Result.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String VII_A_7_RESULT_DATE_CREATED = "ViiA7Result.DateCreated";

	/**
	 * <b>Data Field Name</b>: ViiA7Result.Quantity<br/>
	 * <br/>
	 * <b>Display Name</b>: Quantity<br/>
	 * <br/>
	 * <b>Description</b>: The quantity value for this result
	 */
	public static final String VII_A_7_RESULT_QUANTITY = "ViiA7Result.Quantity";

	/**
	 * <b>Data Field Name</b>: ViiA7Result.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String VII_A_7_RESULT_RECORD_ID = "ViiA7Result.RecordId";

	/**
	 * <b>Data Field Name</b>: ViiA7Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String VII_A_7_RESULT_RELATED_PARENT_RECORD_ID = "ViiA7Result.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: ViiA7Result.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String VII_A_7_RESULT_VELOX_LAST_MODIFIED_BY = "ViiA7Result.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: ViiA7Result.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String VII_A_7_RESULT_VELOX_LAST_MODIFIED_DATE = "ViiA7Result.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: WellPosition<br/>
	 * <br/>
	 * <b>Display Name</b>: Well Position<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String WELL_POSITION = "WellPosition";

	/**
	 * <b>Data Field Name</b>: nCounterResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String N_COUNTER_RESULT_CREATED_BY = "nCounterResult.CreatedBy";

	/**
	 * <b>Data Field Name</b>: nCounterResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String N_COUNTER_RESULT_DATA_RECORD_NAME = "nCounterResult.DataRecordName";

	/**
	 * <b>Data Field Name</b>: nCounterResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String N_COUNTER_RESULT_DATE_CREATED = "nCounterResult.DateCreated";

	/**
	 * <b>Data Field Name</b>: nCounterResult.ProbeCount<br/>
	 * <br/>
	 * <b>Display Name</b>: Probe Count<br/>
	 * <br/>
	 * <b>Description</b>: The probe count result from the nCounter instrument
	 */
	public static final String N_COUNTER_RESULT_PROBE_COUNT = "nCounterResult.ProbeCount";

	/**
	 * <b>Data Field Name</b>: nCounterResult.ProbeName<br/>
	 * <br/>
	 * <b>Display Name</b>: Probe Name<br/>
	 * <br/>
	 * <b>Description</b>: The probe name result from the nCounter instrument
	 */
	public static final String N_COUNTER_RESULT_PROBE_NAME = "nCounterResult.ProbeName";

	/**
	 * <b>Data Field Name</b>: nCounterResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String N_COUNTER_RESULT_RECORD_ID = "nCounterResult.RecordId";

	/**
	 * <b>Data Field Name</b>: nCounterResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String N_COUNTER_RESULT_RELATED_PARENT_RECORD_ID = "nCounterResult.RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: nCounterResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String N_COUNTER_RESULT_VELOX_LAST_MODIFIED_BY = "nCounterResult.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: nCounterResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String N_COUNTER_RESULT_VELOX_LAST_MODIFIED_DATE = "nCounterResult.VeloxLastModifiedDate";

	protected QCDatumModel(RecordModel backingModel) {
		super(backingModel);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ABI_2700_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "ABI2700Result.CreatedBy" field
	 */
	public String getABI2700ResultCreatedBy() {
		return getField(ABI_2700_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ABI_2700_RESULT_CT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.Ct<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct<br/>
	 * <br/>
	 * <b>Description</b>: The Ct for this result
	 * 
	 * @return the value stored on the "ABI2700Result.Ct" field
	 */
	public Double getABI2700ResultCt() {
		return getField(ABI_2700_RESULT_CT);
	}
	
	/**
	 * Sets the value stored on the {@link #ABI_2700_RESULT_CT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.Ct<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct<br/>
	 * <br/>
	 * <b>Description</b>: The Ct for this result
	 * 
	 * @param value The value to set on the "ABI2700Result.Ct" field
	 */
	public void setABI2700ResultCt(Double value) {
		setField(ABI_2700_RESULT_CT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ABI_2700_RESULT_CT_SD} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.CtSD<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct SD<br/>
	 * <br/>
	 * <b>Description</b>: The Ct standard deviation for this result
	 * 
	 * @return the value stored on the "ABI2700Result.CtSD" field
	 */
	public Double getABI2700ResultCtSD() {
		return getField(ABI_2700_RESULT_CT_SD);
	}
	
	/**
	 * Sets the value stored on the {@link #ABI_2700_RESULT_CT_SD} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.CtSD<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct SD<br/>
	 * <br/>
	 * <b>Description</b>: The Ct standard deviation for this result
	 * 
	 * @param value The value to set on the "ABI2700Result.CtSD" field
	 */
	public void setABI2700ResultCtSD(Double value) {
		setField(ABI_2700_RESULT_CT_SD, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ABI_2700_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "ABI2700Result.DataRecordName" field
	 */
	public String getABI2700ResultDataRecordName() {
		return getField(ABI_2700_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ABI_2700_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "ABI2700Result.DateCreated" field
	 */
	public Long getABI2700ResultDateCreated() {
		return getField(ABI_2700_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ABI_2700_RESULT_DETECTOR} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.Detector<br/>
	 * <br/>
	 * <b>Display Name</b>: Detector<br/>
	 * <br/>
	 * <b>Description</b>: The Detector for this result
	 * 
	 * @return the value stored on the "ABI2700Result.Detector" field
	 */
	public String getABI2700ResultDetector() {
		return getField(ABI_2700_RESULT_DETECTOR);
	}
	
	/**
	 * Sets the value stored on the {@link #ABI_2700_RESULT_DETECTOR} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.Detector<br/>
	 * <br/>
	 * <b>Display Name</b>: Detector<br/>
	 * <br/>
	 * <b>Description</b>: The Detector for this result
	 * 
	 * @param value The value to set on the "ABI2700Result.Detector" field
	 */
	public void setABI2700ResultDetector(String value) {
		setField(ABI_2700_RESULT_DETECTOR, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ABI_2700_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "ABI2700Result.RecordId" field
	 */
	public Long getABI2700ResultRecordId() {
		return getField(ABI_2700_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ABI_2700_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "ABI2700Result.RelatedParentRecordId" field
	 */
	public Long getABI2700ResultRelatedParentRecordId() {
		return getField(ABI_2700_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #ABI_2700_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "ABI2700Result.RelatedParentRecordId" field
	 */
	public void setABI2700ResultRelatedParentRecordId(Long value) {
		setField(ABI_2700_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ABI_2700_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "ABI2700Result.VeloxLastModifiedBy" field
	 */
	public String getABI2700ResultVeloxLastModifiedBy() {
		return getField(ABI_2700_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ABI_2700_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ABI2700Result.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "ABI2700Result.VeloxLastModifiedDate" field
	 */
	public Long getABI2700ResultVeloxLastModifiedDate() {
		return getField(ABI_2700_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ALIGNED_MIGRATION_TIME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlignedMigrationTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Aligned Migration Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "AlignedMigrationTime" field
	 */
	public Double getAlignedMigrationTime() {
		return getField(ALIGNED_MIGRATION_TIME);
	}
	
	/**
	 * Sets the value stored on the {@link #ALIGNED_MIGRATION_TIME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlignedMigrationTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Aligned Migration Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "AlignedMigrationTime" field
	 */
	public void setAlignedMigrationTime(Double value) {
		setField(ALIGNED_MIGRATION_TIME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ATTACHMENTS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Attachments<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Files<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Attachments" field
	 */
	public String getAttachments() {
		return getField(ATTACHMENTS);
	}
	
	/**
	 * Sets the value stored on the {@link #ATTACHMENTS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Attachments<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Files<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Attachments" field
	 */
	public void setAttachments(String value) {
		setField(ATTACHMENTS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_ANALYZER_RESULT_AREA} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.Area<br/>
	 * <br/>
	 * <b>Display Name</b>: Area<br/>
	 * <br/>
	 * <b>Description</b>: The area measurement for the sample
	 * 
	 * @return the value stored on the "BioAnalyzerResult.Area" field
	 */
	public Double getBioAnalyzerResultArea() {
		return getField(BIO_ANALYZER_RESULT_AREA);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_ANALYZER_RESULT_AREA} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.Area<br/>
	 * <br/>
	 * <b>Display Name</b>: Area<br/>
	 * <br/>
	 * <b>Description</b>: The area measurement for the sample
	 * 
	 * @param value The value to set on the "BioAnalyzerResult.Area" field
	 */
	public void setBioAnalyzerResultArea(Double value) {
		setField(BIO_ANALYZER_RESULT_AREA, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_ANALYZER_RESULT_AVG_BPSIZE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.AvgBPSize<br/>
	 * <br/>
	 * <b>Display Name</b>: Avg BP Size<br/>
	 * <br/>
	 * <b>Description</b>: The average basepair size
	 * 
	 * @return the value stored on the "BioAnalyzerResult.AvgBPSize" field
	 */
	public Double getBioAnalyzerResultAvgBPSize() {
		return getField(BIO_ANALYZER_RESULT_AVG_BPSIZE);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_ANALYZER_RESULT_AVG_BPSIZE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.AvgBPSize<br/>
	 * <br/>
	 * <b>Display Name</b>: Avg BP Size<br/>
	 * <br/>
	 * <b>Description</b>: The average basepair size
	 * 
	 * @param value The value to set on the "BioAnalyzerResult.AvgBPSize" field
	 */
	public void setBioAnalyzerResultAvgBPSize(Double value) {
		setField(BIO_ANALYZER_RESULT_AVG_BPSIZE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_ANALYZER_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "BioAnalyzerResult.CreatedBy" field
	 */
	public String getBioAnalyzerResultCreatedBy() {
		return getField(BIO_ANALYZER_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_ANALYZER_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "BioAnalyzerResult.DataRecordName" field
	 */
	public String getBioAnalyzerResultDataRecordName() {
		return getField(BIO_ANALYZER_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_ANALYZER_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "BioAnalyzerResult.DateCreated" field
	 */
	public Long getBioAnalyzerResultDateCreated() {
		return getField(BIO_ANALYZER_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_ANALYZER_RESULT_MOLARITY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.Molarity<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity<br/>
	 * <br/>
	 * <b>Description</b>: The molarity for this sample.
	 * 
	 * @return the value stored on the "BioAnalyzerResult.Molarity" field
	 */
	public Double getBioAnalyzerResultMolarity() {
		return getField(BIO_ANALYZER_RESULT_MOLARITY);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_ANALYZER_RESULT_MOLARITY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.Molarity<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity<br/>
	 * <br/>
	 * <b>Description</b>: The molarity for this sample.
	 * 
	 * @param value The value to set on the "BioAnalyzerResult.Molarity" field
	 */
	public void setBioAnalyzerResultMolarity(Double value) {
		setField(BIO_ANALYZER_RESULT_MOLARITY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_ANALYZER_RESULT_MOLARITY_UNITS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.MolarityUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity Units<br/>
	 * <br/>
	 * <b>Description</b>: The unit of measure for the molarity
	 * 
	 * @return the value stored on the "BioAnalyzerResult.MolarityUnits" field
	 */
	public String getBioAnalyzerResultMolarityUnits() {
		return getField(BIO_ANALYZER_RESULT_MOLARITY_UNITS);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_ANALYZER_RESULT_MOLARITY_UNITS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.MolarityUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity Units<br/>
	 * <br/>
	 * <b>Description</b>: The unit of measure for the molarity
	 * 
	 * @param value The value to set on the "BioAnalyzerResult.MolarityUnits" field
	 */
	public void setBioAnalyzerResultMolarityUnits(String value) {
		setField(BIO_ANALYZER_RESULT_MOLARITY_UNITS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_ANALYZER_RESULT_PEAK_REGION_IDENTIFIER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.PeakRegionIdentifier<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak/Region Identifier<br/>
	 * <br/>
	 * <b>Description</b>: The Peak or Region from which this datum was pulled from
	 * 
	 * @return the value stored on the "BioAnalyzerResult.PeakRegionIdentifier" field
	 */
	public String getBioAnalyzerResultPeakRegionIdentifier() {
		return getField(BIO_ANALYZER_RESULT_PEAK_REGION_IDENTIFIER);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_ANALYZER_RESULT_PEAK_REGION_IDENTIFIER} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.PeakRegionIdentifier<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak/Region Identifier<br/>
	 * <br/>
	 * <b>Description</b>: The Peak or Region from which this datum was pulled from
	 * 
	 * @param value The value to set on the "BioAnalyzerResult.PeakRegionIdentifier" field
	 */
	public void setBioAnalyzerResultPeakRegionIdentifier(String value) {
		setField(BIO_ANALYZER_RESULT_PEAK_REGION_IDENTIFIER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_ANALYZER_RESULT_PEAK_VALUE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.PeakValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak Value<br/>
	 * <br/>
	 * <b>Description</b>: The peak value for this sample
	 * 
	 * @return the value stored on the "BioAnalyzerResult.PeakValue" field
	 */
	public Double getBioAnalyzerResultPeakValue() {
		return getField(BIO_ANALYZER_RESULT_PEAK_VALUE);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_ANALYZER_RESULT_PEAK_VALUE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.PeakValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak Value<br/>
	 * <br/>
	 * <b>Description</b>: The peak value for this sample
	 * 
	 * @param value The value to set on the "BioAnalyzerResult.PeakValue" field
	 */
	public void setBioAnalyzerResultPeakValue(Double value) {
		setField(BIO_ANALYZER_RESULT_PEAK_VALUE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_ANALYZER_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "BioAnalyzerResult.RecordId" field
	 */
	public Long getBioAnalyzerResultRecordId() {
		return getField(BIO_ANALYZER_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_ANALYZER_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "BioAnalyzerResult.RelatedParentRecordId" field
	 */
	public Long getBioAnalyzerResultRelatedParentRecordId() {
		return getField(BIO_ANALYZER_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_ANALYZER_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "BioAnalyzerResult.RelatedParentRecordId" field
	 */
	public void setBioAnalyzerResultRelatedParentRecordId(Long value) {
		setField(BIO_ANALYZER_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_ANALYZER_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "BioAnalyzerResult.VeloxLastModifiedBy" field
	 */
	public String getBioAnalyzerResultVeloxLastModifiedBy() {
		return getField(BIO_ANALYZER_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_ANALYZER_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioAnalyzerResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "BioAnalyzerResult.VeloxLastModifiedDate" field
	 */
	public Long getBioAnalyzerResultVeloxLastModifiedDate() {
		return getField(BIO_ANALYZER_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_BIOLOGICAL_SET_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.BiologicalSetName<br/>
	 * <br/>
	 * <b>Display Name</b>: Biological Set Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "BioRadResult.BiologicalSetName" field
	 */
	public String getBioRadResultBiologicalSetName() {
		return getField(BIO_RAD_RESULT_BIOLOGICAL_SET_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_RAD_RESULT_BIOLOGICAL_SET_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.BiologicalSetName<br/>
	 * <br/>
	 * <b>Display Name</b>: Biological Set Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "BioRadResult.BiologicalSetName" field
	 */
	public void setBioRadResultBiologicalSetName(String value) {
		setField(BIO_RAD_RESULT_BIOLOGICAL_SET_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_CONTENT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.Content<br/>
	 * <br/>
	 * <b>Display Name</b>: Content<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "BioRadResult.Content" field
	 */
	public String getBioRadResultContent() {
		return getField(BIO_RAD_RESULT_CONTENT);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_RAD_RESULT_CONTENT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.Content<br/>
	 * <br/>
	 * <b>Display Name</b>: Content<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "BioRadResult.Content" field
	 */
	public void setBioRadResultContent(String value) {
		setField(BIO_RAD_RESULT_CONTENT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_CQ} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.Cq<br/>
	 * <br/>
	 * <b>Display Name</b>: Cq<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "BioRadResult.Cq" field
	 */
	public Double getBioRadResultCq() {
		return getField(BIO_RAD_RESULT_CQ);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_RAD_RESULT_CQ} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.Cq<br/>
	 * <br/>
	 * <b>Display Name</b>: Cq<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "BioRadResult.Cq" field
	 */
	public void setBioRadResultCq(Double value) {
		setField(BIO_RAD_RESULT_CQ, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_CQ_MEAN} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.CqMean<br/>
	 * <br/>
	 * <b>Display Name</b>: Cq Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "BioRadResult.CqMean" field
	 */
	public Double getBioRadResultCqMean() {
		return getField(BIO_RAD_RESULT_CQ_MEAN);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_RAD_RESULT_CQ_MEAN} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.CqMean<br/>
	 * <br/>
	 * <b>Display Name</b>: Cq Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "BioRadResult.CqMean" field
	 */
	public void setBioRadResultCqMean(Double value) {
		setField(BIO_RAD_RESULT_CQ_MEAN, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_CQ_STD_DEV} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.CqStdDev<br/>
	 * <br/>
	 * <b>Display Name</b>: Cq Std Dev<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "BioRadResult.CqStdDev" field
	 */
	public Double getBioRadResultCqStdDev() {
		return getField(BIO_RAD_RESULT_CQ_STD_DEV);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_RAD_RESULT_CQ_STD_DEV} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.CqStdDev<br/>
	 * <br/>
	 * <b>Display Name</b>: Cq Std Dev<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "BioRadResult.CqStdDev" field
	 */
	public void setBioRadResultCqStdDev(Double value) {
		setField(BIO_RAD_RESULT_CQ_STD_DEV, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "BioRadResult.CreatedBy" field
	 */
	public String getBioRadResultCreatedBy() {
		return getField(BIO_RAD_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "BioRadResult.DataRecordName" field
	 */
	public String getBioRadResultDataRecordName() {
		return getField(BIO_RAD_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "BioRadResult.DateCreated" field
	 */
	public Long getBioRadResultDateCreated() {
		return getField(BIO_RAD_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_FLUOR} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.Fluor<br/>
	 * <br/>
	 * <b>Display Name</b>: Fluor<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "BioRadResult.Fluor" field
	 */
	public String getBioRadResultFluor() {
		return getField(BIO_RAD_RESULT_FLUOR);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_RAD_RESULT_FLUOR} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.Fluor<br/>
	 * <br/>
	 * <b>Display Name</b>: Fluor<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "BioRadResult.Fluor" field
	 */
	public void setBioRadResultFluor(String value) {
		setField(BIO_RAD_RESULT_FLUOR, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_LOG_STARTING_QUANTITY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.LogStartingQuantity<br/>
	 * <br/>
	 * <b>Display Name</b>: Log Starting Quantity<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "BioRadResult.LogStartingQuantity" field
	 */
	public Double getBioRadResultLogStartingQuantity() {
		return getField(BIO_RAD_RESULT_LOG_STARTING_QUANTITY);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_RAD_RESULT_LOG_STARTING_QUANTITY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.LogStartingQuantity<br/>
	 * <br/>
	 * <b>Display Name</b>: Log Starting Quantity<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "BioRadResult.LogStartingQuantity" field
	 */
	public void setBioRadResultLogStartingQuantity(Double value) {
		setField(BIO_RAD_RESULT_LOG_STARTING_QUANTITY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "BioRadResult.RecordId" field
	 */
	public Long getBioRadResultRecordId() {
		return getField(BIO_RAD_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "BioRadResult.RelatedParentRecordId" field
	 */
	public Long getBioRadResultRelatedParentRecordId() {
		return getField(BIO_RAD_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_RAD_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "BioRadResult.RelatedParentRecordId" field
	 */
	public void setBioRadResultRelatedParentRecordId(Long value) {
		setField(BIO_RAD_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_SQMEAN} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.SQMean<br/>
	 * <br/>
	 * <b>Display Name</b>: SQ Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "BioRadResult.SQMean" field
	 */
	public Double getBioRadResultSQMean() {
		return getField(BIO_RAD_RESULT_SQMEAN);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_RAD_RESULT_SQMEAN} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.SQMean<br/>
	 * <br/>
	 * <b>Display Name</b>: SQ Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "BioRadResult.SQMean" field
	 */
	public void setBioRadResultSQMean(Double value) {
		setField(BIO_RAD_RESULT_SQMEAN, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_SQSTD_DEV} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.SQStdDev<br/>
	 * <br/>
	 * <b>Display Name</b>: SQ Std. Dev<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "BioRadResult.SQStdDev" field
	 */
	public Double getBioRadResultSQStdDev() {
		return getField(BIO_RAD_RESULT_SQSTD_DEV);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_RAD_RESULT_SQSTD_DEV} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.SQStdDev<br/>
	 * <br/>
	 * <b>Display Name</b>: SQ Std. Dev<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "BioRadResult.SQStdDev" field
	 */
	public void setBioRadResultSQStdDev(Double value) {
		setField(BIO_RAD_RESULT_SQSTD_DEV, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_SET_POINT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.SetPoint<br/>
	 * <br/>
	 * <b>Display Name</b>: Set Point<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "BioRadResult.SetPoint" field
	 */
	public Double getBioRadResultSetPoint() {
		return getField(BIO_RAD_RESULT_SET_POINT);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_RAD_RESULT_SET_POINT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.SetPoint<br/>
	 * <br/>
	 * <b>Display Name</b>: Set Point<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "BioRadResult.SetPoint" field
	 */
	public void setBioRadResultSetPoint(Double value) {
		setField(BIO_RAD_RESULT_SET_POINT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_TARGET} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.Target<br/>
	 * <br/>
	 * <b>Display Name</b>: Target<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "BioRadResult.Target" field
	 */
	public String getBioRadResultTarget() {
		return getField(BIO_RAD_RESULT_TARGET);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_RAD_RESULT_TARGET} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.Target<br/>
	 * <br/>
	 * <b>Display Name</b>: Target<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "BioRadResult.Target" field
	 */
	public void setBioRadResultTarget(String value) {
		setField(BIO_RAD_RESULT_TARGET, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "BioRadResult.VeloxLastModifiedBy" field
	 */
	public String getBioRadResultVeloxLastModifiedBy() {
		return getField(BIO_RAD_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "BioRadResult.VeloxLastModifiedDate" field
	 */
	public Long getBioRadResultVeloxLastModifiedDate() {
		return getField(BIO_RAD_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_RAD_RESULT_WELL_NOTE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.WellNote<br/>
	 * <br/>
	 * <b>Display Name</b>: Well Note<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "BioRadResult.WellNote" field
	 */
	public String getBioRadResultWellNote() {
		return getField(BIO_RAD_RESULT_WELL_NOTE);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_RAD_RESULT_WELL_NOTE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioRadResult.WellNote<br/>
	 * <br/>
	 * <b>Display Name</b>: Well Note<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "BioRadResult.WellNote" field
	 */
	public void setBioRadResultWellNote(String value) {
		setField(BIO_RAD_RESULT_WELL_NOTE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_SPEC_RESULT_A_260230} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioSpecResult.A260230<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/230<br/>
	 * <br/>
	 * <b>Description</b>: The A260/230 result from the BioSpec instrument
	 * 
	 * @return the value stored on the "BioSpecResult.A260230" field
	 */
	public Double getBioSpecResultA260230() {
		return getField(BIO_SPEC_RESULT_A_260230);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_SPEC_RESULT_A_260230} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioSpecResult.A260230<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/230<br/>
	 * <br/>
	 * <b>Description</b>: The A260/230 result from the BioSpec instrument
	 * 
	 * @param value The value to set on the "BioSpecResult.A260230" field
	 */
	public void setBioSpecResultA260230(Double value) {
		setField(BIO_SPEC_RESULT_A_260230, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_SPEC_RESULT_A_260280} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioSpecResult.A260280<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/280<br/>
	 * <br/>
	 * <b>Description</b>: The A260/280 result from the BioSpec instrument
	 * 
	 * @return the value stored on the "BioSpecResult.A260280" field
	 */
	public Double getBioSpecResultA260280() {
		return getField(BIO_SPEC_RESULT_A_260280);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_SPEC_RESULT_A_260280} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioSpecResult.A260280<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/280<br/>
	 * <br/>
	 * <b>Description</b>: The A260/280 result from the BioSpec instrument
	 * 
	 * @param value The value to set on the "BioSpecResult.A260280" field
	 */
	public void setBioSpecResultA260280(Double value) {
		setField(BIO_SPEC_RESULT_A_260280, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_SPEC_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioSpecResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "BioSpecResult.CreatedBy" field
	 */
	public String getBioSpecResultCreatedBy() {
		return getField(BIO_SPEC_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_SPEC_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioSpecResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "BioSpecResult.DataRecordName" field
	 */
	public String getBioSpecResultDataRecordName() {
		return getField(BIO_SPEC_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_SPEC_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioSpecResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "BioSpecResult.DateCreated" field
	 */
	public Long getBioSpecResultDateCreated() {
		return getField(BIO_SPEC_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_SPEC_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioSpecResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "BioSpecResult.RecordId" field
	 */
	public Long getBioSpecResultRecordId() {
		return getField(BIO_SPEC_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_SPEC_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioSpecResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "BioSpecResult.RelatedParentRecordId" field
	 */
	public Long getBioSpecResultRelatedParentRecordId() {
		return getField(BIO_SPEC_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #BIO_SPEC_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioSpecResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "BioSpecResult.RelatedParentRecordId" field
	 */
	public void setBioSpecResultRelatedParentRecordId(Long value) {
		setField(BIO_SPEC_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_SPEC_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioSpecResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "BioSpecResult.VeloxLastModifiedBy" field
	 */
	public String getBioSpecResultVeloxLastModifiedBy() {
		return getField(BIO_SPEC_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BIO_SPEC_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BioSpecResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "BioSpecResult.VeloxLastModifiedDate" field
	 */
	public Long getBioSpecResultVeloxLastModifiedDate() {
		return getField(BIO_SPEC_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SYNERGY_H_1_RESULT_C___ABSORBANCE_450} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.C_Absorbance450<br/>
	 * <br/>
	 * <b>Display Name</b>: Absorbance at 450 nm<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_SynergyH1Result.C_Absorbance450" field
	 */
	public Double getC_SynergyH1ResultC_Absorbance450() {
		return getField(C___SYNERGY_H_1_RESULT_C___ABSORBANCE_450);
	}
	
	/**
	 * Sets the value stored on the {@link #C___SYNERGY_H_1_RESULT_C___ABSORBANCE_450} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.C_Absorbance450<br/>
	 * <br/>
	 * <b>Display Name</b>: Absorbance at 450 nm<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_SynergyH1Result.C_Absorbance450" field
	 */
	public void setC_SynergyH1ResultC_Absorbance450(Double value) {
		setField(C___SYNERGY_H_1_RESULT_C___ABSORBANCE_450, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SYNERGY_H_1_RESULT_C___ABSORBANCE_630} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.C_Absorbance630<br/>
	 * <br/>
	 * <b>Display Name</b>: Absorbance at 630 nm<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_SynergyH1Result.C_Absorbance630" field
	 */
	public Double getC_SynergyH1ResultC_Absorbance630() {
		return getField(C___SYNERGY_H_1_RESULT_C___ABSORBANCE_630);
	}
	
	/**
	 * Sets the value stored on the {@link #C___SYNERGY_H_1_RESULT_C___ABSORBANCE_630} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.C_Absorbance630<br/>
	 * <br/>
	 * <b>Display Name</b>: Absorbance at 630 nm<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_SynergyH1Result.C_Absorbance630" field
	 */
	public void setC_SynergyH1ResultC_Absorbance630(Double value) {
		setField(C___SYNERGY_H_1_RESULT_C___ABSORBANCE_630, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SYNERGY_H_1_RESULT_C___ABSORBANCE_DELTA} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.C_AbsorbanceDelta<br/>
	 * <br/>
	 * <b>Display Name</b>: Delta<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_SynergyH1Result.C_AbsorbanceDelta" field
	 */
	public Double getC_SynergyH1ResultC_AbsorbanceDelta() {
		return getField(C___SYNERGY_H_1_RESULT_C___ABSORBANCE_DELTA);
	}
	
	/**
	 * Sets the value stored on the {@link #C___SYNERGY_H_1_RESULT_C___ABSORBANCE_DELTA} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.C_AbsorbanceDelta<br/>
	 * <br/>
	 * <b>Display Name</b>: Delta<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_SynergyH1Result.C_AbsorbanceDelta" field
	 */
	public void setC_SynergyH1ResultC_AbsorbanceDelta(Double value) {
		setField(C___SYNERGY_H_1_RESULT_C___ABSORBANCE_DELTA, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SYNERGY_H_1_RESULT_C___OVERFLOW} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.C_Overflow<br/>
	 * <br/>
	 * <b>Display Name</b>: Overflow<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_SynergyH1Result.C_Overflow" field
	 */
	public Boolean getC_SynergyH1ResultC_Overflow() {
		return getField(C___SYNERGY_H_1_RESULT_C___OVERFLOW);
	}
	
	/**
	 * Sets the value stored on the {@link #C___SYNERGY_H_1_RESULT_C___OVERFLOW} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.C_Overflow<br/>
	 * <br/>
	 * <b>Display Name</b>: Overflow<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_SynergyH1Result.C_Overflow" field
	 */
	public void setC_SynergyH1ResultC_Overflow(Boolean value) {
		setField(C___SYNERGY_H_1_RESULT_C___OVERFLOW, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SYNERGY_H_1_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "C_SynergyH1Result.CreatedBy" field
	 */
	public String getC_SynergyH1ResultCreatedBy() {
		return getField(C___SYNERGY_H_1_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SYNERGY_H_1_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "C_SynergyH1Result.DataRecordName" field
	 */
	public String getC_SynergyH1ResultDataRecordName() {
		return getField(C___SYNERGY_H_1_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SYNERGY_H_1_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "C_SynergyH1Result.DateCreated" field
	 */
	public Long getC_SynergyH1ResultDateCreated() {
		return getField(C___SYNERGY_H_1_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SYNERGY_H_1_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "C_SynergyH1Result.RecordId" field
	 */
	public Long getC_SynergyH1ResultRecordId() {
		return getField(C___SYNERGY_H_1_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SYNERGY_H_1_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "C_SynergyH1Result.RelatedParentRecordId" field
	 */
	public Long getC_SynergyH1ResultRelatedParentRecordId() {
		return getField(C___SYNERGY_H_1_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #C___SYNERGY_H_1_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "C_SynergyH1Result.RelatedParentRecordId" field
	 */
	public void setC_SynergyH1ResultRelatedParentRecordId(Long value) {
		setField(C___SYNERGY_H_1_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SYNERGY_H_1_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "C_SynergyH1Result.VeloxLastModifiedBy" field
	 */
	public String getC_SynergyH1ResultVeloxLastModifiedBy() {
		return getField(C___SYNERGY_H_1_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SYNERGY_H_1_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SynergyH1Result.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "C_SynergyH1Result.VeloxLastModifiedDate" field
	 */
	public Long getC_SynergyH1ResultVeloxLastModifiedDate() {
		return getField(C___SYNERGY_H_1_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #CALCULATED_CONCENTRATION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CalculatedConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calculated Concentration<br/>
	 * <br/>
	 * <b>Description</b>: The calculated concentration level for this sample, typically based on the dilution factor.
	 * 
	 * @return the value stored on the "CalculatedConcentration" field
	 */
	public Double getCalculatedConcentration() {
		return getField(CALCULATED_CONCENTRATION);
	}
	
	/**
	 * Sets the value stored on the {@link #CALCULATED_CONCENTRATION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CalculatedConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calculated Concentration<br/>
	 * <br/>
	 * <b>Description</b>: The calculated concentration level for this sample, typically based on the dilution factor.
	 * 
	 * @param value The value to set on the "CalculatedConcentration" field
	 */
	public void setCalculatedConcentration(Double value) {
		setField(CALCULATED_CONCENTRATION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #CALCULATED_MOLARITY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CalculatedMolarity<br/>
	 * <br/>
	 * <b>Display Name</b>: Calculated Molarity<br/>
	 * <br/>
	 * <b>Description</b>: The calculated molarity for this sample, typically based on the dilution factor.
	 * 
	 * @return the value stored on the "CalculatedMolarity" field
	 */
	public Double getCalculatedMolarity() {
		return getField(CALCULATED_MOLARITY);
	}
	
	/**
	 * Sets the value stored on the {@link #CALCULATED_MOLARITY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CalculatedMolarity<br/>
	 * <br/>
	 * <b>Display Name</b>: Calculated Molarity<br/>
	 * <br/>
	 * <b>Description</b>: The calculated molarity for this sample, typically based on the dilution factor.
	 * 
	 * @param value The value to set on the "CalculatedMolarity" field
	 */
	public void setCalculatedMolarity(Double value) {
		setField(CALCULATED_MOLARITY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #COL_POSITION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ColPosition<br/>
	 * <br/>
	 * <b>Display Name</b>: Column Position<br/>
	 * <br/>
	 * <b>Description</b>: Column position of the sample on a plate
	 * 
	 * @return the value stored on the "ColPosition" field
	 */
	public String getColPosition() {
		return getField(COL_POSITION);
	}
	
	/**
	 * Sets the value stored on the {@link #COL_POSITION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ColPosition<br/>
	 * <br/>
	 * <b>Display Name</b>: Column Position<br/>
	 * <br/>
	 * <b>Description</b>: Column position of the sample on a plate
	 * 
	 * @param value The value to set on the "ColPosition" field
	 */
	public void setColPosition(String value) {
		setField(COL_POSITION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #COLOR} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Color<br/>
	 * <br/>
	 * <b>Display Name</b>: Color<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Color" field
	 */
	public Long getColor() {
		return getField(COLOR);
	}
	
	/**
	 * Sets the value stored on the {@link #COLOR} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Color<br/>
	 * <br/>
	 * <b>Display Name</b>: Color<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Color" field
	 */
	public void setColor(Long value) {
		setField(COLOR, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #CONCENTRATION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Concentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Concentration<br/>
	 * <br/>
	 * <b>Description</b>: The concentration level for this sample
	 * 
	 * @return the value stored on the "Concentration" field
	 */
	public Double getConcentration() {
		return getField(CONCENTRATION);
	}
	
	/**
	 * Sets the value stored on the {@link #CONCENTRATION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Concentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Concentration<br/>
	 * <br/>
	 * <b>Description</b>: The concentration level for this sample
	 * 
	 * @param value The value to set on the "Concentration" field
	 */
	public void setConcentration(Double value) {
		setField(CONCENTRATION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #CONCENTRATION_UNITS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ConcentrationUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Concentration Units<br/>
	 * <br/>
	 * <b>Description</b>: The unit of measure for the concentration.
	 * 
	 * @return the value stored on the "ConcentrationUnits" field
	 */
	public String getConcentrationUnits() {
		return getField(CONCENTRATION_UNITS);
	}
	
	/**
	 * Sets the value stored on the {@link #CONCENTRATION_UNITS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ConcentrationUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Concentration Units<br/>
	 * <br/>
	 * <b>Description</b>: The unit of measure for the concentration.
	 * 
	 * @param value The value to set on the "ConcentrationUnits" field
	 */
	public void setConcentrationUnits(String value) {
		setField(CONCENTRATION_UNITS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "CreatedBy" field
	 */
	public String getCreatedBy() {
		return getField(CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "DataRecordName" field
	 */
	public String getDataRecordName() {
		return getField(DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "DateCreated" field
	 */
	public Long getDateCreated() {
		return getField(DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DATE_TIME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Date : Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "DateTime" field
	 */
	public Long getDateTime() {
		return getField(DATE_TIME);
	}
	
	/**
	 * Sets the value stored on the {@link #DATE_TIME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Date : Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "DateTime" field
	 */
	public void setDateTime(Long value) {
		setField(DATE_TIME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DATUM_TYPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DatumType<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Type<br/>
	 * <br/>
	 * <b>Description</b>: The type of the experiment that was run to generate this record.
	 * 
	 * @return the value stored on the "DatumType" field
	 */
	public String getDatumType() {
		return getField(DATUM_TYPE);
	}
	
	/**
	 * Sets the value stored on the {@link #DATUM_TYPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DatumType<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Type<br/>
	 * <br/>
	 * <b>Description</b>: The type of the experiment that was run to generate this record.
	 * 
	 * @param value The value to set on the "DatumType" field
	 */
	public void setDatumType(String value) {
		setField(DATUM_TYPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_260_RESULT_A_260230} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.A260230<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/230<br/>
	 * <br/>
	 * <b>Description</b>: The A260/230 result from the DropSense instrument
	 * 
	 * @return the value stored on the "DropSenseA260Result.A260230" field
	 */
	public Double getDropSenseA260ResultA260230() {
		return getField(DROP_SENSE_A_260_RESULT_A_260230);
	}
	
	/**
	 * Sets the value stored on the {@link #DROP_SENSE_A_260_RESULT_A_260230} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.A260230<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/230<br/>
	 * <br/>
	 * <b>Description</b>: The A260/230 result from the DropSense instrument
	 * 
	 * @param value The value to set on the "DropSenseA260Result.A260230" field
	 */
	public void setDropSenseA260ResultA260230(Double value) {
		setField(DROP_SENSE_A_260_RESULT_A_260230, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_260_RESULT_A_260280} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.A260280<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/280<br/>
	 * <br/>
	 * <b>Description</b>: The A260/280 result from the DropSense instrument
	 * 
	 * @return the value stored on the "DropSenseA260Result.A260280" field
	 */
	public Double getDropSenseA260ResultA260280() {
		return getField(DROP_SENSE_A_260_RESULT_A_260280);
	}
	
	/**
	 * Sets the value stored on the {@link #DROP_SENSE_A_260_RESULT_A_260280} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.A260280<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/280<br/>
	 * <br/>
	 * <b>Description</b>: The A260/280 result from the DropSense instrument
	 * 
	 * @param value The value to set on the "DropSenseA260Result.A260280" field
	 */
	public void setDropSenseA260ResultA260280(Double value) {
		setField(DROP_SENSE_A_260_RESULT_A_260280, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_260_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "DropSenseA260Result.CreatedBy" field
	 */
	public String getDropSenseA260ResultCreatedBy() {
		return getField(DROP_SENSE_A_260_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_260_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "DropSenseA260Result.DataRecordName" field
	 */
	public String getDropSenseA260ResultDataRecordName() {
		return getField(DROP_SENSE_A_260_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_260_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "DropSenseA260Result.DateCreated" field
	 */
	public Long getDropSenseA260ResultDateCreated() {
		return getField(DROP_SENSE_A_260_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_260_RESULT_DILUTION_FACTOR} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.DilutionFactor<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution Factor<br/>
	 * <br/>
	 * <b>Description</b>: The dilution factor of this sample.
	 * 
	 * @return the value stored on the "DropSenseA260Result.DilutionFactor" field
	 */
	public Double getDropSenseA260ResultDilutionFactor() {
		return getField(DROP_SENSE_A_260_RESULT_DILUTION_FACTOR);
	}
	
	/**
	 * Sets the value stored on the {@link #DROP_SENSE_A_260_RESULT_DILUTION_FACTOR} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.DilutionFactor<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution Factor<br/>
	 * <br/>
	 * <b>Description</b>: The dilution factor of this sample.
	 * 
	 * @param value The value to set on the "DropSenseA260Result.DilutionFactor" field
	 */
	public void setDropSenseA260ResultDilutionFactor(Double value) {
		setField(DROP_SENSE_A_260_RESULT_DILUTION_FACTOR, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_260_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "DropSenseA260Result.RecordId" field
	 */
	public Long getDropSenseA260ResultRecordId() {
		return getField(DROP_SENSE_A_260_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_260_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "DropSenseA260Result.RelatedParentRecordId" field
	 */
	public Long getDropSenseA260ResultRelatedParentRecordId() {
		return getField(DROP_SENSE_A_260_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #DROP_SENSE_A_260_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "DropSenseA260Result.RelatedParentRecordId" field
	 */
	public void setDropSenseA260ResultRelatedParentRecordId(Long value) {
		setField(DROP_SENSE_A_260_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_260_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "DropSenseA260Result.VeloxLastModifiedBy" field
	 */
	public String getDropSenseA260ResultVeloxLastModifiedBy() {
		return getField(DROP_SENSE_A_260_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_260_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA260Result.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "DropSenseA260Result.VeloxLastModifiedDate" field
	 */
	public Long getDropSenseA260ResultVeloxLastModifiedDate() {
		return getField(DROP_SENSE_A_260_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_280_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA280Result.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "DropSenseA280Result.CreatedBy" field
	 */
	public String getDropSenseA280ResultCreatedBy() {
		return getField(DROP_SENSE_A_280_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_280_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA280Result.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "DropSenseA280Result.DataRecordName" field
	 */
	public String getDropSenseA280ResultDataRecordName() {
		return getField(DROP_SENSE_A_280_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_280_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA280Result.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "DropSenseA280Result.DateCreated" field
	 */
	public Long getDropSenseA280ResultDateCreated() {
		return getField(DROP_SENSE_A_280_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_280_RESULT_EXTINCTION_COEFFICIENT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA280Result.ExtinctionCoefficient<br/>
	 * <br/>
	 * <b>Display Name</b>: E1%<br/>
	 * <br/>
	 * <b>Description</b>: This is also known as the E1% value used in calculating of the concentration.
	 * 
	 * @return the value stored on the "DropSenseA280Result.ExtinctionCoefficient" field
	 */
	public Double getDropSenseA280ResultExtinctionCoefficient() {
		return getField(DROP_SENSE_A_280_RESULT_EXTINCTION_COEFFICIENT);
	}
	
	/**
	 * Sets the value stored on the {@link #DROP_SENSE_A_280_RESULT_EXTINCTION_COEFFICIENT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA280Result.ExtinctionCoefficient<br/>
	 * <br/>
	 * <b>Display Name</b>: E1%<br/>
	 * <br/>
	 * <b>Description</b>: This is also known as the E1% value used in calculating of the concentration.
	 * 
	 * @param value The value to set on the "DropSenseA280Result.ExtinctionCoefficient" field
	 */
	public void setDropSenseA280ResultExtinctionCoefficient(Double value) {
		setField(DROP_SENSE_A_280_RESULT_EXTINCTION_COEFFICIENT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_280_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA280Result.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "DropSenseA280Result.RecordId" field
	 */
	public Long getDropSenseA280ResultRecordId() {
		return getField(DROP_SENSE_A_280_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_280_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA280Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "DropSenseA280Result.RelatedParentRecordId" field
	 */
	public Long getDropSenseA280ResultRelatedParentRecordId() {
		return getField(DROP_SENSE_A_280_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #DROP_SENSE_A_280_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA280Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "DropSenseA280Result.RelatedParentRecordId" field
	 */
	public void setDropSenseA280ResultRelatedParentRecordId(Long value) {
		setField(DROP_SENSE_A_280_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_280_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA280Result.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "DropSenseA280Result.VeloxLastModifiedBy" field
	 */
	public String getDropSenseA280ResultVeloxLastModifiedBy() {
		return getField(DROP_SENSE_A_280_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DROP_SENSE_A_280_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DropSenseA280Result.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "DropSenseA280Result.VeloxLastModifiedDate" field
	 */
	public Long getDropSenseA280ResultVeloxLastModifiedDate() {
		return getField(DROP_SENSE_A_280_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_ACQ_METHOD_SET} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.AcqMethodSet<br/>
	 * <br/>
	 * <b>Display Name</b>: ACQUITY Method Set<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.AcqMethodSet" field
	 */
	public String getEmpowerLCChannelAcqMethodSet() {
		return getField(EMPOWER_LCCHANNEL_ACQ_METHOD_SET);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_ACQ_METHOD_SET} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.AcqMethodSet<br/>
	 * <br/>
	 * <b>Display Name</b>: ACQUITY Method Set<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.AcqMethodSet" field
	 */
	public void setEmpowerLCChannelAcqMethodSet(String value) {
		setField(EMPOWER_LCCHANNEL_ACQ_METHOD_SET, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_ACQ_SWVERSION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.AcqSWVersion<br/>
	 * <br/>
	 * <b>Display Name</b>: ACQUITY Software Version<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.AcqSWVersion" field
	 */
	public String getEmpowerLCChannelAcqSWVersion() {
		return getField(EMPOWER_LCCHANNEL_ACQ_SWVERSION);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_ACQ_SWVERSION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.AcqSWVersion<br/>
	 * <br/>
	 * <b>Display Name</b>: ACQUITY Software Version<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.AcqSWVersion" field
	 */
	public void setEmpowerLCChannelAcqSWVersion(String value) {
		setField(EMPOWER_LCCHANNEL_ACQ_SWVERSION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_ALTERED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Altered<br/>
	 * <br/>
	 * <b>Display Name</b>: Altered<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.Altered" field
	 */
	public Boolean getEmpowerLCChannelAltered() {
		return getField(EMPOWER_LCCHANNEL_ALTERED);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_ALTERED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Altered<br/>
	 * <br/>
	 * <b>Display Name</b>: Altered<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.Altered" field
	 */
	public void setEmpowerLCChannelAltered(Boolean value) {
		setField(EMPOWER_LCCHANNEL_ALTERED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_AUTO_ADDITIONS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.AutoAdditions<br/>
	 * <br/>
	 * <b>Display Name</b>: Auto Additions<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.AutoAdditions" field
	 */
	public String getEmpowerLCChannelAutoAdditions() {
		return getField(EMPOWER_LCCHANNEL_AUTO_ADDITIONS);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_AUTO_ADDITIONS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.AutoAdditions<br/>
	 * <br/>
	 * <b>Display Name</b>: Auto Additions<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.AutoAdditions" field
	 */
	public void setEmpowerLCChannelAutoAdditions(String value) {
		setField(EMPOWER_LCCHANNEL_AUTO_ADDITIONS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_CHANNEL} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Channel<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.Channel" field
	 */
	public String getEmpowerLCChannelChannel() {
		return getField(EMPOWER_LCCHANNEL_CHANNEL);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_CHANNEL} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Channel<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.Channel" field
	 */
	public void setEmpowerLCChannelChannel(String value) {
		setField(EMPOWER_LCCHANNEL_CHANNEL, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_CHANNEL_DESCRIPTION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ChannelDescription<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel Description<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.ChannelDescription" field
	 */
	public String getEmpowerLCChannelChannelDescription() {
		return getField(EMPOWER_LCCHANNEL_CHANNEL_DESCRIPTION);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_CHANNEL_DESCRIPTION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ChannelDescription<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel Description<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.ChannelDescription" field
	 */
	public void setEmpowerLCChannelChannelDescription(String value) {
		setField(EMPOWER_LCCHANNEL_CHANNEL_DESCRIPTION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_CHANNEL_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ChannelId<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.ChannelId" field
	 */
	public Integer getEmpowerLCChannelChannelId() {
		return getField(EMPOWER_LCCHANNEL_CHANNEL_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_CHANNEL_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ChannelId<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.ChannelId" field
	 */
	public void setEmpowerLCChannelChannelId(Integer value) {
		setField(EMPOWER_LCCHANNEL_CHANNEL_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_CHANNEL_STATUS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ChannelStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.ChannelStatus" field
	 */
	public String getEmpowerLCChannelChannelStatus() {
		return getField(EMPOWER_LCCHANNEL_CHANNEL_STATUS);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_CHANNEL_STATUS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ChannelStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.ChannelStatus" field
	 */
	public void setEmpowerLCChannelChannelStatus(String value) {
		setField(EMPOWER_LCCHANNEL_CHANNEL_STATUS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_CHANNEL_TYPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ChannelType<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.ChannelType" field
	 */
	public String getEmpowerLCChannelChannelType() {
		return getField(EMPOWER_LCCHANNEL_CHANNEL_TYPE);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_CHANNEL_TYPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ChannelType<br/>
	 * <br/>
	 * <b>Display Name</b>: Channel Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.ChannelType" field
	 */
	public void setEmpowerLCChannelChannelType(String value) {
		setField(EMPOWER_LCCHANNEL_CHANNEL_TYPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_COMMENTS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Comments<br/>
	 * <br/>
	 * <b>Display Name</b>: Comments<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.Comments" field
	 */
	public String getEmpowerLCChannelComments() {
		return getField(EMPOWER_LCCHANNEL_COMMENTS);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_COMMENTS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Comments<br/>
	 * <br/>
	 * <b>Display Name</b>: Comments<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.Comments" field
	 */
	public void setEmpowerLCChannelComments(String value) {
		setField(EMPOWER_LCCHANNEL_COMMENTS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "EmpowerLCChannel.CreatedBy" field
	 */
	public String getEmpowerLCChannelCreatedBy() {
		return getField(EMPOWER_LCCHANNEL_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_DATA_END} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.DataEnd<br/>
	 * <br/>
	 * <b>Display Name</b>: Data End<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.DataEnd" field
	 */
	public Double getEmpowerLCChannelDataEnd() {
		return getField(EMPOWER_LCCHANNEL_DATA_END);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_DATA_END} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.DataEnd<br/>
	 * <br/>
	 * <b>Display Name</b>: Data End<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.DataEnd" field
	 */
	public void setEmpowerLCChannelDataEnd(Double value) {
		setField(EMPOWER_LCCHANNEL_DATA_END, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "EmpowerLCChannel.DataRecordName" field
	 */
	public String getEmpowerLCChannelDataRecordName() {
		return getField(EMPOWER_LCCHANNEL_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_DATA_START} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.DataStart<br/>
	 * <br/>
	 * <b>Display Name</b>: Data Start<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.DataStart" field
	 */
	public Double getEmpowerLCChannelDataStart() {
		return getField(EMPOWER_LCCHANNEL_DATA_START);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_DATA_START} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.DataStart<br/>
	 * <br/>
	 * <b>Display Name</b>: Data Start<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.DataStart" field
	 */
	public void setEmpowerLCChannelDataStart(Double value) {
		setField(EMPOWER_LCCHANNEL_DATA_START, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_DATE_ACQUIRED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.DateAcquired<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Acquired<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.DateAcquired" field
	 */
	public Long getEmpowerLCChannelDateAcquired() {
		return getField(EMPOWER_LCCHANNEL_DATE_ACQUIRED);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_DATE_ACQUIRED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.DateAcquired<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Acquired<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.DateAcquired" field
	 */
	public void setEmpowerLCChannelDateAcquired(Long value) {
		setField(EMPOWER_LCCHANNEL_DATE_ACQUIRED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "EmpowerLCChannel.DateCreated" field
	 */
	public Long getEmpowerLCChannelDateCreated() {
		return getField(EMPOWER_LCCHANNEL_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_DET_UNITS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.DetUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Det Units<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.DetUnits" field
	 */
	public String getEmpowerLCChannelDetUnits() {
		return getField(EMPOWER_LCCHANNEL_DET_UNITS);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_DET_UNITS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.DetUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Det Units<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.DetUnits" field
	 */
	public void setEmpowerLCChannelDetUnits(String value) {
		setField(EMPOWER_LCCHANNEL_DET_UNITS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_DILUTION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Dilution<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.Dilution" field
	 */
	public Double getEmpowerLCChannelDilution() {
		return getField(EMPOWER_LCCHANNEL_DILUTION);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_DILUTION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Dilution<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.Dilution" field
	 */
	public void setEmpowerLCChannelDilution(Double value) {
		setField(EMPOWER_LCCHANNEL_DILUTION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_ECORD_MAX_PRESSURE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ECordMaxPressure<br/>
	 * <br/>
	 * <b>Display Name</b>: E-Cord Max Pressure<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.ECordMaxPressure" field
	 */
	public Double getEmpowerLCChannelECordMaxPressure() {
		return getField(EMPOWER_LCCHANNEL_ECORD_MAX_PRESSURE);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_ECORD_MAX_PRESSURE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ECordMaxPressure<br/>
	 * <br/>
	 * <b>Display Name</b>: E-Cord Max Pressure<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.ECordMaxPressure" field
	 */
	public void setEmpowerLCChannelECordMaxPressure(Double value) {
		setField(EMPOWER_LCCHANNEL_ECORD_MAX_PRESSURE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_ECORD_MAX_TEMPERATURE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ECordMaxTemperature<br/>
	 * <br/>
	 * <b>Display Name</b>: E-Cord Max Temperature<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.ECordMaxTemperature" field
	 */
	public Double getEmpowerLCChannelECordMaxTemperature() {
		return getField(EMPOWER_LCCHANNEL_ECORD_MAX_TEMPERATURE);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_ECORD_MAX_TEMPERATURE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ECordMaxTemperature<br/>
	 * <br/>
	 * <b>Display Name</b>: E-Cord Max Temperature<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.ECordMaxTemperature" field
	 */
	public void setEmpowerLCChannelECordMaxTemperature(Double value) {
		setField(EMPOWER_LCCHANNEL_ECORD_MAX_TEMPERATURE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_ECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ECordName<br/>
	 * <br/>
	 * <b>Display Name</b>: E-Cord Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.ECordName" field
	 */
	public String getEmpowerLCChannelECordName() {
		return getField(EMPOWER_LCCHANNEL_ECORD_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_ECORD_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ECordName<br/>
	 * <br/>
	 * <b>Display Name</b>: E-Cord Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.ECordName" field
	 */
	public void setEmpowerLCChannelECordName(String value) {
		setField(EMPOWER_LCCHANNEL_ECORD_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_ECORD_SERIAL_NUMBER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ECordSerialNumber<br/>
	 * <br/>
	 * <b>Display Name</b>: E-Cord Serial Number<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.ECordSerialNumber" field
	 */
	public String getEmpowerLCChannelECordSerialNumber() {
		return getField(EMPOWER_LCCHANNEL_ECORD_SERIAL_NUMBER);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_ECORD_SERIAL_NUMBER} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ECordSerialNumber<br/>
	 * <br/>
	 * <b>Display Name</b>: E-Cord Serial Number<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.ECordSerialNumber" field
	 */
	public void setEmpowerLCChannelECordSerialNumber(String value) {
		setField(EMPOWER_LCCHANNEL_ECORD_SERIAL_NUMBER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_EMPOWER_SAMPLE_TYPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.EmpowerSampleType<br/>
	 * <br/>
	 * <b>Display Name</b>: Empower Sample Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.EmpowerSampleType" field
	 */
	public String getEmpowerLCChannelEmpowerSampleType() {
		return getField(EMPOWER_LCCHANNEL_EMPOWER_SAMPLE_TYPE);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_EMPOWER_SAMPLE_TYPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.EmpowerSampleType<br/>
	 * <br/>
	 * <b>Display Name</b>: Empower Sample Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.EmpowerSampleType" field
	 */
	public void setEmpowerLCChannelEmpowerSampleType(String value) {
		setField(EMPOWER_LCCHANNEL_EMPOWER_SAMPLE_TYPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_INJECTION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Injection<br/>
	 * <br/>
	 * <b>Display Name</b>: Injection<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.Injection" field
	 */
	public Integer getEmpowerLCChannelInjection() {
		return getField(EMPOWER_LCCHANNEL_INJECTION);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_INJECTION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Injection<br/>
	 * <br/>
	 * <b>Display Name</b>: Injection<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.Injection" field
	 */
	public void setEmpowerLCChannelInjection(Integer value) {
		setField(EMPOWER_LCCHANNEL_INJECTION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_INJECTION_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.InjectionId<br/>
	 * <br/>
	 * <b>Display Name</b>: Injection ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.InjectionId" field
	 */
	public Integer getEmpowerLCChannelInjectionId() {
		return getField(EMPOWER_LCCHANNEL_INJECTION_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_INJECTION_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.InjectionId<br/>
	 * <br/>
	 * <b>Display Name</b>: Injection ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.InjectionId" field
	 */
	public void setEmpowerLCChannelInjectionId(Integer value) {
		setField(EMPOWER_LCCHANNEL_INJECTION_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_INJECTION_STATUS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.InjectionStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Injection Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.InjectionStatus" field
	 */
	public String getEmpowerLCChannelInjectionStatus() {
		return getField(EMPOWER_LCCHANNEL_INJECTION_STATUS);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_INJECTION_STATUS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.InjectionStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Injection Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.InjectionStatus" field
	 */
	public void setEmpowerLCChannelInjectionStatus(String value) {
		setField(EMPOWER_LCCHANNEL_INJECTION_STATUS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_INJECTION_VOLUME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.InjectionVolume<br/>
	 * <br/>
	 * <b>Display Name</b>: Injection Volume<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.InjectionVolume" field
	 */
	public Double getEmpowerLCChannelInjectionVolume() {
		return getField(EMPOWER_LCCHANNEL_INJECTION_VOLUME);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_INJECTION_VOLUME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.InjectionVolume<br/>
	 * <br/>
	 * <b>Display Name</b>: Injection Volume<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.InjectionVolume" field
	 */
	public void setEmpowerLCChannelInjectionVolume(Double value) {
		setField(EMPOWER_LCCHANNEL_INJECTION_VOLUME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_INSTRUMENT_METHOD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.InstrumentMethodId<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Method ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.InstrumentMethodId" field
	 */
	public Integer getEmpowerLCChannelInstrumentMethodId() {
		return getField(EMPOWER_LCCHANNEL_INSTRUMENT_METHOD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_INSTRUMENT_METHOD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.InstrumentMethodId<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Method ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.InstrumentMethodId" field
	 */
	public void setEmpowerLCChannelInstrumentMethodId(Integer value) {
		setField(EMPOWER_LCCHANNEL_INSTRUMENT_METHOD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_INSTRUMENT_METHOD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.InstrumentMethodName<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Method Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.InstrumentMethodName" field
	 */
	public String getEmpowerLCChannelInstrumentMethodName() {
		return getField(EMPOWER_LCCHANNEL_INSTRUMENT_METHOD_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_INSTRUMENT_METHOD_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.InstrumentMethodName<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Method Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.InstrumentMethodName" field
	 */
	public void setEmpowerLCChannelInstrumentMethodName(String value) {
		setField(EMPOWER_LCCHANNEL_INSTRUMENT_METHOD_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_LABEL} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Label<br/>
	 * <br/>
	 * <b>Display Name</b>: Label<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.Label" field
	 */
	public String getEmpowerLCChannelLabel() {
		return getField(EMPOWER_LCCHANNEL_LABEL);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_LABEL} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Label<br/>
	 * <br/>
	 * <b>Display Name</b>: Label<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.Label" field
	 */
	public void setEmpowerLCChannelLabel(String value) {
		setField(EMPOWER_LCCHANNEL_LABEL, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_LINE_LEVEL} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.LineLevel<br/>
	 * <br/>
	 * <b>Display Name</b>: Level<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.LineLevel" field
	 */
	public String getEmpowerLCChannelLineLevel() {
		return getField(EMPOWER_LCCHANNEL_LINE_LEVEL);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_LINE_LEVEL} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.LineLevel<br/>
	 * <br/>
	 * <b>Display Name</b>: Level<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.LineLevel" field
	 */
	public void setEmpowerLCChannelLineLevel(String value) {
		setField(EMPOWER_LCCHANNEL_LINE_LEVEL, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_NUM_ECORD_INJECTIONS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.NumECordInjections<br/>
	 * <br/>
	 * <b>Display Name</b>: # E-Cord Injections<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.NumECordInjections" field
	 */
	public Integer getEmpowerLCChannelNumECordInjections() {
		return getField(EMPOWER_LCCHANNEL_NUM_ECORD_INJECTIONS);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_NUM_ECORD_INJECTIONS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.NumECordInjections<br/>
	 * <br/>
	 * <b>Display Name</b>: # E-Cord Injections<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.NumECordInjections" field
	 */
	public void setEmpowerLCChannelNumECordInjections(Integer value) {
		setField(EMPOWER_LCCHANNEL_NUM_ECORD_INJECTIONS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_NUM_ECORD_SAMPLES} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.NumECordSamples<br/>
	 * <br/>
	 * <b>Display Name</b>: # E-Cord Samples<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.NumECordSamples" field
	 */
	public Integer getEmpowerLCChannelNumECordSamples() {
		return getField(EMPOWER_LCCHANNEL_NUM_ECORD_SAMPLES);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_NUM_ECORD_SAMPLES} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.NumECordSamples<br/>
	 * <br/>
	 * <b>Display Name</b>: # E-Cord Samples<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.NumECordSamples" field
	 */
	public void setEmpowerLCChannelNumECordSamples(Integer value) {
		setField(EMPOWER_LCCHANNEL_NUM_ECORD_SAMPLES, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_NUM_RESULTS_STORED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.NumResultsStored<br/>
	 * <br/>
	 * <b>Display Name</b>: # Results Stored<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.NumResultsStored" field
	 */
	public Integer getEmpowerLCChannelNumResultsStored() {
		return getField(EMPOWER_LCCHANNEL_NUM_RESULTS_STORED);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_NUM_RESULTS_STORED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.NumResultsStored<br/>
	 * <br/>
	 * <b>Display Name</b>: # Results Stored<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.NumResultsStored" field
	 */
	public void setEmpowerLCChannelNumResultsStored(Integer value) {
		setField(EMPOWER_LCCHANNEL_NUM_RESULTS_STORED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_PROCESSING_LOCKED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ProcessingLocked<br/>
	 * <br/>
	 * <b>Display Name</b>: Processing Locked<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.ProcessingLocked" field
	 */
	public Boolean getEmpowerLCChannelProcessingLocked() {
		return getField(EMPOWER_LCCHANNEL_PROCESSING_LOCKED);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_PROCESSING_LOCKED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.ProcessingLocked<br/>
	 * <br/>
	 * <b>Display Name</b>: Processing Locked<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.ProcessingLocked" field
	 */
	public void setEmpowerLCChannelProcessingLocked(Boolean value) {
		setField(EMPOWER_LCCHANNEL_PROCESSING_LOCKED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "EmpowerLCChannel.RecordId" field
	 */
	public Long getEmpowerLCChannelRecordId() {
		return getField(EMPOWER_LCCHANNEL_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "EmpowerLCChannel.RelatedParentRecordId" field
	 */
	public Long getEmpowerLCChannelRelatedParentRecordId() {
		return getField(EMPOWER_LCCHANNEL_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.RelatedParentRecordId" field
	 */
	public void setEmpowerLCChannelRelatedParentRecordId(Long value) {
		setField(EMPOWER_LCCHANNEL_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_RUNTIME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Runtime<br/>
	 * <br/>
	 * <b>Display Name</b>: Runtime<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.Runtime" field
	 */
	public Double getEmpowerLCChannelRuntime() {
		return getField(EMPOWER_LCCHANNEL_RUNTIME);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_RUNTIME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Runtime<br/>
	 * <br/>
	 * <b>Display Name</b>: Runtime<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.Runtime" field
	 */
	public void setEmpowerLCChannelRuntime(Double value) {
		setField(EMPOWER_LCCHANNEL_RUNTIME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_SAMPLE_SET_SIDE_LINK} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.SampleSetSideLink<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Set<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.SampleSetSideLink" field
	 */
	public Long getEmpowerLCChannelSampleSetSideLink() {
		return getField(EMPOWER_LCCHANNEL_SAMPLE_SET_SIDE_LINK);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_SAMPLE_SET_SIDE_LINK} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.SampleSetSideLink<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Set<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.SampleSetSideLink" field
	 */
	public void setEmpowerLCChannelSampleSetSideLink(Long value) {
		setField(EMPOWER_LCCHANNEL_SAMPLE_SET_SIDE_LINK, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_SAMPLE_WEIGHT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.SampleWeight<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Weight<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.SampleWeight" field
	 */
	public Double getEmpowerLCChannelSampleWeight() {
		return getField(EMPOWER_LCCHANNEL_SAMPLE_WEIGHT);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_SAMPLE_WEIGHT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.SampleWeight<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Weight<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.SampleWeight" field
	 */
	public void setEmpowerLCChannelSampleWeight(Double value) {
		setField(EMPOWER_LCCHANNEL_SAMPLE_WEIGHT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_SAMPLING_RATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.SamplingRate<br/>
	 * <br/>
	 * <b>Display Name</b>: Sampling Rate<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.SamplingRate" field
	 */
	public Double getEmpowerLCChannelSamplingRate() {
		return getField(EMPOWER_LCCHANNEL_SAMPLING_RATE);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_SAMPLING_RATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.SamplingRate<br/>
	 * <br/>
	 * <b>Display Name</b>: Sampling Rate<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.SamplingRate" field
	 */
	public void setEmpowerLCChannelSamplingRate(Double value) {
		setField(EMPOWER_LCCHANNEL_SAMPLING_RATE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_STATIC_IMAGE_SIDE_LINK} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.StaticImageSideLink<br/>
	 * <br/>
	 * <b>Display Name</b>: Static Image<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.StaticImageSideLink" field
	 */
	public Long getEmpowerLCChannelStaticImageSideLink() {
		return getField(EMPOWER_LCCHANNEL_STATIC_IMAGE_SIDE_LINK);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_STATIC_IMAGE_SIDE_LINK} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.StaticImageSideLink<br/>
	 * <br/>
	 * <b>Display Name</b>: Static Image<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.StaticImageSideLink" field
	 */
	public void setEmpowerLCChannelStaticImageSideLink(Long value) {
		setField(EMPOWER_LCCHANNEL_STATIC_IMAGE_SIDE_LINK, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_SYSTEM_COMMENTS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.SystemComments<br/>
	 * <br/>
	 * <b>Display Name</b>: System Comments<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.SystemComments" field
	 */
	public String getEmpowerLCChannelSystemComments() {
		return getField(EMPOWER_LCCHANNEL_SYSTEM_COMMENTS);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_SYSTEM_COMMENTS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.SystemComments<br/>
	 * <br/>
	 * <b>Display Name</b>: System Comments<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.SystemComments" field
	 */
	public void setEmpowerLCChannelSystemComments(String value) {
		setField(EMPOWER_LCCHANNEL_SYSTEM_COMMENTS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_SYSTEM_CREATE_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.SystemCreateDate<br/>
	 * <br/>
	 * <b>Display Name</b>: System Create Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.SystemCreateDate" field
	 */
	public Long getEmpowerLCChannelSystemCreateDate() {
		return getField(EMPOWER_LCCHANNEL_SYSTEM_CREATE_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_SYSTEM_CREATE_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.SystemCreateDate<br/>
	 * <br/>
	 * <b>Display Name</b>: System Create Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.SystemCreateDate" field
	 */
	public void setEmpowerLCChannelSystemCreateDate(Long value) {
		setField(EMPOWER_LCCHANNEL_SYSTEM_CREATE_DATE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_SYSTEM_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.SystemName<br/>
	 * <br/>
	 * <b>Display Name</b>: System Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.SystemName" field
	 */
	public String getEmpowerLCChannelSystemName() {
		return getField(EMPOWER_LCCHANNEL_SYSTEM_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_SYSTEM_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.SystemName<br/>
	 * <br/>
	 * <b>Display Name</b>: System Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.SystemName" field
	 */
	public void setEmpowerLCChannelSystemName(String value) {
		setField(EMPOWER_LCCHANNEL_SYSTEM_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "EmpowerLCChannel.VeloxLastModifiedBy" field
	 */
	public String getEmpowerLCChannelVeloxLastModifiedBy() {
		return getField(EMPOWER_LCCHANNEL_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "EmpowerLCChannel.VeloxLastModifiedDate" field
	 */
	public Long getEmpowerLCChannelVeloxLastModifiedDate() {
		return getField(EMPOWER_LCCHANNEL_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EMPOWER_LCCHANNEL_VIAL} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Vial<br/>
	 * <br/>
	 * <b>Display Name</b>: Vial<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "EmpowerLCChannel.Vial" field
	 */
	public String getEmpowerLCChannelVial() {
		return getField(EMPOWER_LCCHANNEL_VIAL);
	}
	
	/**
	 * Sets the value stored on the {@link #EMPOWER_LCCHANNEL_VIAL} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EmpowerLCChannel.Vial<br/>
	 * <br/>
	 * <b>Display Name</b>: Vial<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "EmpowerLCChannel.Vial" field
	 */
	public void setEmpowerLCChannelVial(String value) {
		setField(EMPOWER_LCCHANNEL_VIAL, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ENTRY_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EntryId<br/>
	 * <br/>
	 * <b>Display Name</b>: Entry Id<br/>
	 * <br/>
	 * <b>Description</b>: Id of the experiment entry this datum belongs to.
	 * 
	 * @return the value stored on the "EntryId" field
	 */
	public Long getEntryId() {
		return getField(ENTRY_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #ENTRY_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: EntryId<br/>
	 * <br/>
	 * <b>Display Name</b>: Entry Id<br/>
	 * <br/>
	 * <b>Description</b>: Id of the experiment entry this datum belongs to.
	 * 
	 * @param value The value to set on the "EntryId" field
	 */
	public void setEntryId(Long value) {
		setField(ENTRY_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EXPERIMENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ExperimentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Experiment Record ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ExperimentRecordId" field
	 */
	public Long getExperimentRecordId() {
		return getField(EXPERIMENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #EXPERIMENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ExperimentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Experiment Record ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ExperimentRecordId" field
	 */
	public void setExperimentRecordId(Long value) {
		setField(EXPERIMENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_AGIT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.AGIT<br/>
	 * <br/>
	 * <b>Display Name</b>: Agitation (rpm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FermentationResult.AGIT" field
	 */
	public Double getFermentationResultAGIT() {
		return getField(FERMENTATION_RESULT_AGIT);
	}
	
	/**
	 * Sets the value stored on the {@link #FERMENTATION_RESULT_AGIT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.AGIT<br/>
	 * <br/>
	 * <b>Display Name</b>: Agitation (rpm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FermentationResult.AGIT" field
	 */
	public void setFermentationResultAGIT(Double value) {
		setField(FERMENTATION_RESULT_AGIT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_AIR} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.AIR<br/>
	 * <br/>
	 * <b>Display Name</b>: AIR (lpm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FermentationResult.AIR" field
	 */
	public Double getFermentationResultAIR() {
		return getField(FERMENTATION_RESULT_AIR);
	}
	
	/**
	 * Sets the value stored on the {@link #FERMENTATION_RESULT_AIR} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.AIR<br/>
	 * <br/>
	 * <b>Display Name</b>: AIR (lpm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FermentationResult.AIR" field
	 */
	public void setFermentationResultAIR(Double value) {
		setField(FERMENTATION_RESULT_AIR, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_CER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.CER<br/>
	 * <br/>
	 * <b>Display Name</b>: Carbon Dioxide Evolution Rate (mmol/L-hr)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FermentationResult.CER" field
	 */
	public Double getFermentationResultCER() {
		return getField(FERMENTATION_RESULT_CER);
	}
	
	/**
	 * Sets the value stored on the {@link #FERMENTATION_RESULT_CER} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.CER<br/>
	 * <br/>
	 * <b>Display Name</b>: Carbon Dioxide Evolution Rate (mmol/L-hr)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FermentationResult.CER" field
	 */
	public void setFermentationResultCER(Double value) {
		setField(FERMENTATION_RESULT_CER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "FermentationResult.CreatedBy" field
	 */
	public String getFermentationResultCreatedBy() {
		return getField(FERMENTATION_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_DO_1} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.DO1<br/>
	 * <br/>
	 * <b>Display Name</b>: Dissolved Oxygen (%)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FermentationResult.DO1" field
	 */
	public Double getFermentationResultDO1() {
		return getField(FERMENTATION_RESULT_DO_1);
	}
	
	/**
	 * Sets the value stored on the {@link #FERMENTATION_RESULT_DO_1} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.DO1<br/>
	 * <br/>
	 * <b>Display Name</b>: Dissolved Oxygen (%)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FermentationResult.DO1" field
	 */
	public void setFermentationResultDO1(Double value) {
		setField(FERMENTATION_RESULT_DO_1, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "FermentationResult.DataRecordName" field
	 */
	public String getFermentationResultDataRecordName() {
		return getField(FERMENTATION_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "FermentationResult.DateCreated" field
	 */
	public Long getFermentationResultDateCreated() {
		return getField(FERMENTATION_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_LH} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.LH<br/>
	 * <br/>
	 * <b>Display Name</b>: Log Hour<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FermentationResult.LH" field
	 */
	public Double getFermentationResultLH() {
		return getField(FERMENTATION_RESULT_LH);
	}
	
	/**
	 * Sets the value stored on the {@link #FERMENTATION_RESULT_LH} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.LH<br/>
	 * <br/>
	 * <b>Display Name</b>: Log Hour<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FermentationResult.LH" field
	 */
	public void setFermentationResultLH(Double value) {
		setField(FERMENTATION_RESULT_LH, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_O_2} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.O2<br/>
	 * <br/>
	 * <b>Display Name</b>: Oxygen (lpm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FermentationResult.O2" field
	 */
	public Double getFermentationResultO2() {
		return getField(FERMENTATION_RESULT_O_2);
	}
	
	/**
	 * Sets the value stored on the {@link #FERMENTATION_RESULT_O_2} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.O2<br/>
	 * <br/>
	 * <b>Display Name</b>: Oxygen (lpm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FermentationResult.O2" field
	 */
	public void setFermentationResultO2(Double value) {
		setField(FERMENTATION_RESULT_O_2, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_OUR} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.OUR<br/>
	 * <br/>
	 * <b>Display Name</b>: Oxygen Uptake Rate (mmol/L-hr)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FermentationResult.OUR" field
	 */
	public Double getFermentationResultOUR() {
		return getField(FERMENTATION_RESULT_OUR);
	}
	
	/**
	 * Sets the value stored on the {@link #FERMENTATION_RESULT_OUR} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.OUR<br/>
	 * <br/>
	 * <b>Display Name</b>: Oxygen Uptake Rate (mmol/L-hr)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FermentationResult.OUR" field
	 */
	public void setFermentationResultOUR(Double value) {
		setField(FERMENTATION_RESULT_OUR, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_PH} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.PH<br/>
	 * <br/>
	 * <b>Display Name</b>: PH<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FermentationResult.PH" field
	 */
	public Double getFermentationResultPH() {
		return getField(FERMENTATION_RESULT_PH);
	}
	
	/**
	 * Sets the value stored on the {@link #FERMENTATION_RESULT_PH} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.PH<br/>
	 * <br/>
	 * <b>Display Name</b>: PH<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FermentationResult.PH" field
	 */
	public void setFermentationResultPH(Double value) {
		setField(FERMENTATION_RESULT_PH, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "FermentationResult.RecordId" field
	 */
	public Long getFermentationResultRecordId() {
		return getField(FERMENTATION_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "FermentationResult.RelatedParentRecordId" field
	 */
	public Long getFermentationResultRelatedParentRecordId() {
		return getField(FERMENTATION_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #FERMENTATION_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "FermentationResult.RelatedParentRecordId" field
	 */
	public void setFermentationResultRelatedParentRecordId(Long value) {
		setField(FERMENTATION_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_TOTFLOW} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.TOTFLOW<br/>
	 * <br/>
	 * <b>Display Name</b>: Total Flow (lpm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FermentationResult.TOTFLOW" field
	 */
	public Double getFermentationResultTOTFLOW() {
		return getField(FERMENTATION_RESULT_TOTFLOW);
	}
	
	/**
	 * Sets the value stored on the {@link #FERMENTATION_RESULT_TOTFLOW} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.TOTFLOW<br/>
	 * <br/>
	 * <b>Display Name</b>: Total Flow (lpm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FermentationResult.TOTFLOW" field
	 */
	public void setFermentationResultTOTFLOW(Double value) {
		setField(FERMENTATION_RESULT_TOTFLOW, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_TEMPERATURE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.Temperature<br/>
	 * <br/>
	 * <b>Display Name</b>: Temperature (C)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FermentationResult.Temperature" field
	 */
	public Double getFermentationResultTemperature() {
		return getField(FERMENTATION_RESULT_TEMPERATURE);
	}
	
	/**
	 * Sets the value stored on the {@link #FERMENTATION_RESULT_TEMPERATURE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.Temperature<br/>
	 * <br/>
	 * <b>Display Name</b>: Temperature (C)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FermentationResult.Temperature" field
	 */
	public void setFermentationResultTemperature(Double value) {
		setField(FERMENTATION_RESULT_TEMPERATURE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "FermentationResult.VeloxLastModifiedBy" field
	 */
	public String getFermentationResultVeloxLastModifiedBy() {
		return getField(FERMENTATION_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FERMENTATION_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FermentationResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "FermentationResult.VeloxLastModifiedDate" field
	 */
	public Long getFermentationResultVeloxLastModifiedDate() {
		return getField(FERMENTATION_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FILE_SOURCE_DIRECTORY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FileSourceDirectory<br/>
	 * <br/>
	 * <b>Display Name</b>: File Source Directory<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FileSourceDirectory" field
	 */
	public String getFileSourceDirectory() {
		return getField(FILE_SOURCE_DIRECTORY);
	}
	
	/**
	 * Sets the value stored on the {@link #FILE_SOURCE_DIRECTORY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FileSourceDirectory<br/>
	 * <br/>
	 * <b>Display Name</b>: File Source Directory<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FileSourceDirectory" field
	 */
	public void setFileSourceDirectory(String value) {
		setField(FILE_SOURCE_DIRECTORY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_AVG_BPSIZE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.AvgBPSize<br/>
	 * <br/>
	 * <b>Display Name</b>: Avg BP Size<br/>
	 * <br/>
	 * <b>Description</b>: The average basepair size
	 * 
	 * @return the value stored on the "FragmentAnalyzerResult.AvgBPSize" field
	 */
	public Double getFragmentAnalyzerResultAvgBPSize() {
		return getField(FRAGMENT_ANALYZER_RESULT_AVG_BPSIZE);
	}
	
	/**
	 * Sets the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_AVG_BPSIZE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.AvgBPSize<br/>
	 * <br/>
	 * <b>Display Name</b>: Avg BP Size<br/>
	 * <br/>
	 * <b>Description</b>: The average basepair size
	 * 
	 * @param value The value to set on the "FragmentAnalyzerResult.AvgBPSize" field
	 */
	public void setFragmentAnalyzerResultAvgBPSize(Double value) {
		setField(FRAGMENT_ANALYZER_RESULT_AVG_BPSIZE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "FragmentAnalyzerResult.CreatedBy" field
	 */
	public String getFragmentAnalyzerResultCreatedBy() {
		return getField(FRAGMENT_ANALYZER_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "FragmentAnalyzerResult.DataRecordName" field
	 */
	public String getFragmentAnalyzerResultDataRecordName() {
		return getField(FRAGMENT_ANALYZER_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "FragmentAnalyzerResult.DateCreated" field
	 */
	public Long getFragmentAnalyzerResultDateCreated() {
		return getField(FRAGMENT_ANALYZER_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_MOLARITY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.Molarity<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity<br/>
	 * <br/>
	 * <b>Description</b>: The molarity for this sample.
	 * 
	 * @return the value stored on the "FragmentAnalyzerResult.Molarity" field
	 */
	public Double getFragmentAnalyzerResultMolarity() {
		return getField(FRAGMENT_ANALYZER_RESULT_MOLARITY);
	}
	
	/**
	 * Sets the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_MOLARITY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.Molarity<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity<br/>
	 * <br/>
	 * <b>Description</b>: The molarity for this sample.
	 * 
	 * @param value The value to set on the "FragmentAnalyzerResult.Molarity" field
	 */
	public void setFragmentAnalyzerResultMolarity(Double value) {
		setField(FRAGMENT_ANALYZER_RESULT_MOLARITY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_MOLARITY_UNITS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.MolarityUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity Units<br/>
	 * <br/>
	 * <b>Description</b>: The unit of measure for the molarity
	 * 
	 * @return the value stored on the "FragmentAnalyzerResult.MolarityUnits" field
	 */
	public String getFragmentAnalyzerResultMolarityUnits() {
		return getField(FRAGMENT_ANALYZER_RESULT_MOLARITY_UNITS);
	}
	
	/**
	 * Sets the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_MOLARITY_UNITS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.MolarityUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity Units<br/>
	 * <br/>
	 * <b>Description</b>: The unit of measure for the molarity
	 * 
	 * @param value The value to set on the "FragmentAnalyzerResult.MolarityUnits" field
	 */
	public void setFragmentAnalyzerResultMolarityUnits(String value) {
		setField(FRAGMENT_ANALYZER_RESULT_MOLARITY_UNITS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_PEAK_REGION_IDENTIFIER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.PeakRegionIdentifier<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak/Region Identifier<br/>
	 * <br/>
	 * <b>Description</b>: The Peak or Region from which this datum was pulled from
	 * 
	 * @return the value stored on the "FragmentAnalyzerResult.PeakRegionIdentifier" field
	 */
	public String getFragmentAnalyzerResultPeakRegionIdentifier() {
		return getField(FRAGMENT_ANALYZER_RESULT_PEAK_REGION_IDENTIFIER);
	}
	
	/**
	 * Sets the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_PEAK_REGION_IDENTIFIER} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.PeakRegionIdentifier<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak/Region Identifier<br/>
	 * <br/>
	 * <b>Description</b>: The Peak or Region from which this datum was pulled from
	 * 
	 * @param value The value to set on the "FragmentAnalyzerResult.PeakRegionIdentifier" field
	 */
	public void setFragmentAnalyzerResultPeakRegionIdentifier(String value) {
		setField(FRAGMENT_ANALYZER_RESULT_PEAK_REGION_IDENTIFIER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "FragmentAnalyzerResult.RecordId" field
	 */
	public Long getFragmentAnalyzerResultRecordId() {
		return getField(FRAGMENT_ANALYZER_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "FragmentAnalyzerResult.RelatedParentRecordId" field
	 */
	public Long getFragmentAnalyzerResultRelatedParentRecordId() {
		return getField(FRAGMENT_ANALYZER_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "FragmentAnalyzerResult.RelatedParentRecordId" field
	 */
	public void setFragmentAnalyzerResultRelatedParentRecordId(Long value) {
		setField(FRAGMENT_ANALYZER_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "FragmentAnalyzerResult.VeloxLastModifiedBy" field
	 */
	public String getFragmentAnalyzerResultVeloxLastModifiedBy() {
		return getField(FRAGMENT_ANALYZER_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FRAGMENT_ANALYZER_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FragmentAnalyzerResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "FragmentAnalyzerResult.VeloxLastModifiedDate" field
	 */
	public Long getFragmentAnalyzerResultVeloxLastModifiedDate() {
		return getField(FRAGMENT_ANALYZER_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FROM_TIME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FromTime<br/>
	 * <br/>
	 * <b>Display Name</b>: From<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FromTime" field
	 */
	public Integer getFromTime() {
		return getField(FROM_TIME);
	}
	
	/**
	 * Sets the value stored on the {@link #FROM_TIME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FromTime<br/>
	 * <br/>
	 * <b>Display Name</b>: From<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FromTime" field
	 */
	public void setFromTime(Integer value) {
		setField(FROM_TIME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #GENE_EXPRESSED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: GeneExpressed<br/>
	 * <br/>
	 * <b>Display Name</b>: Gene Expressed<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "GeneExpressed" field
	 */
	public String getGeneExpressed() {
		return getField(GENE_EXPRESSED);
	}
	
	/**
	 * Sets the value stored on the {@link #GENE_EXPRESSED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: GeneExpressed<br/>
	 * <br/>
	 * <b>Display Name</b>: Gene Expressed<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "GeneExpressed" field
	 */
	public void setGeneExpressed(String value) {
		setField(GENE_EXPRESSED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #GENE_EXPRESSION_VALUE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: GeneExpressionValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Gene Expression Value<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "GeneExpressionValue" field
	 */
	public Double getGeneExpressionValue() {
		return getField(GENE_EXPRESSION_VALUE);
	}
	
	/**
	 * Sets the value stored on the {@link #GENE_EXPRESSION_VALUE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: GeneExpressionValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Gene Expression Value<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "GeneExpressionValue" field
	 */
	public void setGeneExpressionValue(Double value) {
		setField(GENE_EXPRESSION_VALUE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #INSTRUMENT_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: InstrumentName<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Name<br/>
	 * <br/>
	 * <b>Description</b>: The instrument name for the QC datum as it is being created. Note if the instrument name is changed for the instrument, this will not be reflected here.
This can be blank, in case the QC was wrong manually without an instrument.
	 * 
	 * @return the value stored on the "InstrumentName" field
	 */
	public String getInstrumentName() {
		return getField(INSTRUMENT_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #INSTRUMENT_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: InstrumentName<br/>
	 * <br/>
	 * <b>Display Name</b>: Instrument Name<br/>
	 * <br/>
	 * <b>Description</b>: The instrument name for the QC datum as it is being created. Note if the instrument name is changed for the instrument, this will not be reflected here.
This can be blank, in case the QC was wrong manually without an instrument.
	 * 
	 * @param value The value to set on the "InstrumentName" field
	 */
	public void setInstrumentName(String value) {
		setField(INSTRUMENT_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #IS_CONTROL} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: IsControl<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Control?<br/>
	 * <br/>
	 * <b>Description</b>: Denotes if this sample represents a control sample or not.
	 * 
	 * @return the value stored on the "IsControl" field
	 */
	public Boolean getIsControl() {
		return getField(IS_CONTROL);
	}
	
	/**
	 * Sets the value stored on the {@link #IS_CONTROL} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: IsControl<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Control?<br/>
	 * <br/>
	 * <b>Description</b>: Denotes if this sample represents a control sample or not.
	 * 
	 * @param value The value to set on the "IsControl" field
	 */
	public void setIsControl(Boolean value) {
		setField(IS_CONTROL, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_ACCURACY_PERCENT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.AccuracyPercent<br/>
	 * <br/>
	 * <b>Display Name</b>: Accuracy %<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LCMSResult.AccuracyPercent" field
	 */
	public String getLCMSResultAccuracyPercent() {
		return getField(LCMSRESULT_ACCURACY_PERCENT);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_ACCURACY_PERCENT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.AccuracyPercent<br/>
	 * <br/>
	 * <b>Display Name</b>: Accuracy %<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LCMSResult.AccuracyPercent" field
	 */
	public void setLCMSResultAccuracyPercent(String value) {
		setField(LCMSRESULT_ACCURACY_PERCENT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_ANALYTE_ISAREA} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.AnalyteISArea<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte/IS Area<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LCMSResult.AnalyteISArea" field
	 */
	public Double getLCMSResultAnalyteISArea() {
		return getField(LCMSRESULT_ANALYTE_ISAREA);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_ANALYTE_ISAREA} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.AnalyteISArea<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte/IS Area<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LCMSResult.AnalyteISArea" field
	 */
	public void setLCMSResultAnalyteISArea(Double value) {
		setField(LCMSRESULT_ANALYTE_ISAREA, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_AREA} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.Area<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Peak Area (counts)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LCMSResult.Area" field
	 */
	public Double getLCMSResultArea() {
		return getField(LCMSRESULT_AREA);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_AREA} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.Area<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Peak Area (counts)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LCMSResult.Area" field
	 */
	public void setLCMSResultArea(Double value) {
		setField(LCMSRESULT_AREA, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_CALCULATED_CONCENTRATION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.CalculatedConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calculated Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LCMSResult.CalculatedConcentration" field
	 */
	public Double getLCMSResultCalculatedConcentration() {
		return getField(LCMSRESULT_CALCULATED_CONCENTRATION);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_CALCULATED_CONCENTRATION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.CalculatedConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calculated Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LCMSResult.CalculatedConcentration" field
	 */
	public void setLCMSResultCalculatedConcentration(Double value) {
		setField(LCMSRESULT_CALCULATED_CONCENTRATION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_COMPOUND_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.CompoundName<br/>
	 * <br/>
	 * <b>Display Name</b>: Compound Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LCMSResult.CompoundName" field
	 */
	public String getLCMSResultCompoundName() {
		return getField(LCMSRESULT_COMPOUND_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_COMPOUND_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.CompoundName<br/>
	 * <br/>
	 * <b>Display Name</b>: Compound Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LCMSResult.CompoundName" field
	 */
	public void setLCMSResultCompoundName(String value) {
		setField(LCMSRESULT_COMPOUND_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_CONCENTRATION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.Concentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Concentration (uM)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LCMSResult.Concentration" field
	 */
	public Double getLCMSResultConcentration() {
		return getField(LCMSRESULT_CONCENTRATION);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_CONCENTRATION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.Concentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Concentration (uM)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LCMSResult.Concentration" field
	 */
	public void setLCMSResultConcentration(Double value) {
		setField(LCMSRESULT_CONCENTRATION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "LCMSResult.CreatedBy" field
	 */
	public String getLCMSResultCreatedBy() {
		return getField(LCMSRESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "LCMSResult.DataRecordName" field
	 */
	public String getLCMSResultDataRecordName() {
		return getField(LCMSRESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "LCMSResult.DateCreated" field
	 */
	public Long getLCMSResultDateCreated() {
		return getField(LCMSRESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_DILUTION_FACTOR} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.DilutionFactor<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution Factor<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LCMSResult.DilutionFactor" field
	 */
	public Double getLCMSResultDilutionFactor() {
		return getField(LCMSRESULT_DILUTION_FACTOR);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_DILUTION_FACTOR} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.DilutionFactor<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution Factor<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LCMSResult.DilutionFactor" field
	 */
	public void setLCMSResultDilutionFactor(Double value) {
		setField(LCMSRESULT_DILUTION_FACTOR, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_FILE_TYPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.FileType<br/>
	 * <br/>
	 * <b>Display Name</b>: File Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LCMSResult.FileType" field
	 */
	public String getLCMSResultFileType() {
		return getField(LCMSRESULT_FILE_TYPE);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_FILE_TYPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.FileType<br/>
	 * <br/>
	 * <b>Display Name</b>: File Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LCMSResult.FileType" field
	 */
	public void setLCMSResultFileType(String value) {
		setField(LCMSRESULT_FILE_TYPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_FILENAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.Filename<br/>
	 * <br/>
	 * <b>Display Name</b>: Filename<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LCMSResult.Filename" field
	 */
	public String getLCMSResultFilename() {
		return getField(LCMSRESULT_FILENAME);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_FILENAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.Filename<br/>
	 * <br/>
	 * <b>Display Name</b>: Filename<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LCMSResult.Filename" field
	 */
	public void setLCMSResultFilename(String value) {
		setField(LCMSRESULT_FILENAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_HEIGHT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.Height<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Peak Height (cps)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LCMSResult.Height" field
	 */
	public Double getLCMSResultHeight() {
		return getField(LCMSRESULT_HEIGHT);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_HEIGHT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.Height<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Peak Height (cps)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LCMSResult.Height" field
	 */
	public void setLCMSResultHeight(Double value) {
		setField(LCMSRESULT_HEIGHT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_ISAREA} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.ISArea<br/>
	 * <br/>
	 * <b>Display Name</b>: IS Peak Area (counts)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LCMSResult.ISArea" field
	 */
	public Double getLCMSResultISArea() {
		return getField(LCMSRESULT_ISAREA);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_ISAREA} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.ISArea<br/>
	 * <br/>
	 * <b>Display Name</b>: IS Peak Area (counts)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LCMSResult.ISArea" field
	 */
	public void setLCMSResultISArea(Double value) {
		setField(LCMSRESULT_ISAREA, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_ISHEIGHT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.ISHeight<br/>
	 * <br/>
	 * <b>Display Name</b>: IS Peak Height (cps)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LCMSResult.ISHeight" field
	 */
	public Double getLCMSResultISHeight() {
		return getField(LCMSRESULT_ISHEIGHT);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_ISHEIGHT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.ISHeight<br/>
	 * <br/>
	 * <b>Display Name</b>: IS Peak Height (cps)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LCMSResult.ISHeight" field
	 */
	public void setLCMSResultISHeight(Double value) {
		setField(LCMSRESULT_ISHEIGHT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "LCMSResult.RecordId" field
	 */
	public Long getLCMSResultRecordId() {
		return getField(LCMSRESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "LCMSResult.RelatedParentRecordId" field
	 */
	public Long getLCMSResultRelatedParentRecordId() {
		return getField(LCMSRESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "LCMSResult.RelatedParentRecordId" field
	 */
	public void setLCMSResultRelatedParentRecordId(Long value) {
		setField(LCMSRESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_SAMPLE_TYPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.SampleType<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LCMSResult.SampleType" field
	 */
	public String getLCMSResultSampleType() {
		return getField(LCMSRESULT_SAMPLE_TYPE);
	}
	
	/**
	 * Sets the value stored on the {@link #LCMSRESULT_SAMPLE_TYPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.SampleType<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LCMSResult.SampleType" field
	 */
	public void setLCMSResultSampleType(String value) {
		setField(LCMSRESULT_SAMPLE_TYPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "LCMSResult.VeloxLastModifiedBy" field
	 */
	public String getLCMSResultVeloxLastModifiedBy() {
		return getField(LCMSRESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LCMSRESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LCMSResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "LCMSResult.VeloxLastModifiedDate" field
	 */
	public Long getLCMSResultVeloxLastModifiedDate() {
		return getField(LCMSRESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MAP_TO_SAMPLE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MapToSample<br/>
	 * <br/>
	 * <b>Display Name</b>: Map to Sample<br/>
	 * <br/>
	 * <b>Description</b>: Map this record's values to the sample instead of another datum record for the same sample. Only one record per sample should have this set to true.
	 * 
	 * @return the value stored on the "MapToSample" field
	 */
	public Boolean getMapToSample() {
		return getField(MAP_TO_SAMPLE);
	}
	
	/**
	 * Sets the value stored on the {@link #MAP_TO_SAMPLE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MapToSample<br/>
	 * <br/>
	 * <b>Display Name</b>: Map to Sample<br/>
	 * <br/>
	 * <b>Description</b>: Map this record's values to the sample instead of another datum record for the same sample. Only one record per sample should have this set to true.
	 * 
	 * @param value The value to set on the "MapToSample" field
	 */
	public void setMapToSample(Boolean value) {
		setField(MAP_TO_SAMPLE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_ALGORITHM} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Algorithm<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.Algorithm" field
	 */
	public String getMsdResultAlgorithm() {
		return getField(MSD_RESULT_ALGORITHM);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_ALGORITHM} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Algorithm<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.Algorithm" field
	 */
	public void setMsdResultAlgorithm(String value) {
		setField(MSD_RESULT_ALGORITHM, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAM_CALC_ASYM_FACTOR} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcAsymFactor<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. AsymmetryFactor<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.AlgorithmParamCalcAsymFactor" field
	 */
	public Double getMsdResultAlgorithmParamCalcAsymFactor() {
		return getField(MSD_RESULT_ALGORITHM_PARAM_CALC_ASYM_FACTOR);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAM_CALC_ASYM_FACTOR} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcAsymFactor<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. AsymmetryFactor<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.AlgorithmParamCalcAsymFactor" field
	 */
	public void setMsdResultAlgorithmParamCalcAsymFactor(Double value) {
		setField(MSD_RESULT_ALGORITHM_PARAM_CALC_ASYM_FACTOR, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAM_CALC_BOTTOM} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcBottom<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Bottom<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.AlgorithmParamCalcBottom" field
	 */
	public Double getMsdResultAlgorithmParamCalcBottom() {
		return getField(MSD_RESULT_ALGORITHM_PARAM_CALC_BOTTOM);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAM_CALC_BOTTOM} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcBottom<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Bottom<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.AlgorithmParamCalcBottom" field
	 */
	public void setMsdResultAlgorithmParamCalcBottom(Double value) {
		setField(MSD_RESULT_ALGORITHM_PARAM_CALC_BOTTOM, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAM_CALC_HILL_SLOPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcHillSlope<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. HillSlope<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.AlgorithmParamCalcHillSlope" field
	 */
	public Double getMsdResultAlgorithmParamCalcHillSlope() {
		return getField(MSD_RESULT_ALGORITHM_PARAM_CALC_HILL_SLOPE);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAM_CALC_HILL_SLOPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcHillSlope<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. HillSlope<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.AlgorithmParamCalcHillSlope" field
	 */
	public void setMsdResultAlgorithmParamCalcHillSlope(Double value) {
		setField(MSD_RESULT_ALGORITHM_PARAM_CALC_HILL_SLOPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAM_CALC_MID_POINT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcMidPoint<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. MidPoint<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.AlgorithmParamCalcMidPoint" field
	 */
	public Double getMsdResultAlgorithmParamCalcMidPoint() {
		return getField(MSD_RESULT_ALGORITHM_PARAM_CALC_MID_POINT);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAM_CALC_MID_POINT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcMidPoint<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. MidPoint<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.AlgorithmParamCalcMidPoint" field
	 */
	public void setMsdResultAlgorithmParamCalcMidPoint(Double value) {
		setField(MSD_RESULT_ALGORITHM_PARAM_CALC_MID_POINT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAM_CALC_TOP} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcTop<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Top<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.AlgorithmParamCalcTop" field
	 */
	public Double getMsdResultAlgorithmParamCalcTop() {
		return getField(MSD_RESULT_ALGORITHM_PARAM_CALC_TOP);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAM_CALC_TOP} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcTop<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Top<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.AlgorithmParamCalcTop" field
	 */
	public void setMsdResultAlgorithmParamCalcTop(Double value) {
		setField(MSD_RESULT_ALGORITHM_PARAM_CALC_TOP, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAM_CALC_YINT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcYInt<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Y intercept<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.AlgorithmParamCalcYInt" field
	 */
	public Double getMsdResultAlgorithmParamCalcYInt() {
		return getField(MSD_RESULT_ALGORITHM_PARAM_CALC_YINT);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAM_CALC_YINT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParamCalcYInt<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Y intercept<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.AlgorithmParamCalcYInt" field
	 */
	public void setMsdResultAlgorithmParamCalcYInt(Double value) {
		setField(MSD_RESULT_ALGORITHM_PARAM_CALC_YINT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAMETER_WEIGHTING} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParameterWeighting<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Weighting<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.AlgorithmParameterWeighting" field
	 */
	public String getMsdResultAlgorithmParameterWeighting() {
		return getField(MSD_RESULT_ALGORITHM_PARAMETER_WEIGHTING);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_ALGORITHM_PARAMETER_WEIGHTING} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.AlgorithmParameterWeighting<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Weighting<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.AlgorithmParameterWeighting" field
	 */
	public void setMsdResultAlgorithmParameterWeighting(String value) {
		setField(MSD_RESULT_ALGORITHM_PARAMETER_WEIGHTING, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_ASSAY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Assay<br/>
	 * <br/>
	 * <b>Display Name</b>: Assay<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.Assay" field
	 */
	public String getMsdResultAssay() {
		return getField(MSD_RESULT_ASSAY);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_ASSAY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Assay<br/>
	 * <br/>
	 * <b>Display Name</b>: Assay<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.Assay" field
	 */
	public void setMsdResultAssay(String value) {
		setField(MSD_RESULT_ASSAY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_BACK_FIT_CURVE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.BackFitCurve<br/>
	 * <br/>
	 * <b>Display Name</b>: Back Fit Curve<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.BackFitCurve" field
	 */
	public String getMsdResultBackFitCurve() {
		return getField(MSD_RESULT_BACK_FIT_CURVE);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_BACK_FIT_CURVE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.BackFitCurve<br/>
	 * <br/>
	 * <b>Display Name</b>: Back Fit Curve<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.BackFitCurve" field
	 */
	public void setMsdResultBackFitCurve(String value) {
		setField(MSD_RESULT_BACK_FIT_CURVE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_CV} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.CV<br/>
	 * <br/>
	 * <b>Display Name</b>: CV<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.CV" field
	 */
	public Double getMsdResultCV() {
		return getField(MSD_RESULT_CV);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_CV} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.CV<br/>
	 * <br/>
	 * <b>Display Name</b>: CV<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.CV" field
	 */
	public void setMsdResultCV(Double value) {
		setField(MSD_RESULT_CV, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_CALC_CONC_CV} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.CalcConcCV<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Conc. CV<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.CalcConcCV" field
	 */
	public Double getMsdResultCalcConcCV() {
		return getField(MSD_RESULT_CALC_CONC_CV);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_CALC_CONC_CV} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.CalcConcCV<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Conc. CV<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.CalcConcCV" field
	 */
	public void setMsdResultCalcConcCV(Double value) {
		setField(MSD_RESULT_CALC_CONC_CV, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_CALC_CONC_MEAN} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.CalcConcMean<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Conc. Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.CalcConcMean" field
	 */
	public Double getMsdResultCalcConcMean() {
		return getField(MSD_RESULT_CALC_CONC_MEAN);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_CALC_CONC_MEAN} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.CalcConcMean<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Conc. Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.CalcConcMean" field
	 */
	public void setMsdResultCalcConcMean(Double value) {
		setField(MSD_RESULT_CALC_CONC_MEAN, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_CALC_CONCENTRATION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.CalcConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.CalcConcentration" field
	 */
	public Double getMsdResultCalcConcentration() {
		return getField(MSD_RESULT_CALC_CONCENTRATION);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_CALC_CONCENTRATION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.CalcConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.CalcConcentration" field
	 */
	public void setMsdResultCalcConcentration(Double value) {
		setField(MSD_RESULT_CALC_CONCENTRATION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_CONCENTRATION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Concentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.Concentration" field
	 */
	public Double getMsdResultConcentration() {
		return getField(MSD_RESULT_CONCENTRATION);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_CONCENTRATION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Concentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.Concentration" field
	 */
	public void setMsdResultConcentration(Double value) {
		setField(MSD_RESULT_CONCENTRATION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "MsdResult.CreatedBy" field
	 */
	public String getMsdResultCreatedBy() {
		return getField(MSD_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "MsdResult.DataRecordName" field
	 */
	public String getMsdResultDataRecordName() {
		return getField(MSD_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "MsdResult.DateCreated" field
	 */
	public Long getMsdResultDateCreated() {
		return getField(MSD_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_DETECTION_LIMITS_BOT_OF_RANGE_PARAM} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsBotOfRangeParam<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Bottom of Range Parameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.DetectionLimitsBotOfRangeParam" field
	 */
	public Double getMsdResultDetectionLimitsBotOfRangeParam() {
		return getField(MSD_RESULT_DETECTION_LIMITS_BOT_OF_RANGE_PARAM);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_DETECTION_LIMITS_BOT_OF_RANGE_PARAM} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsBotOfRangeParam<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Bottom of Range Parameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.DetectionLimitsBotOfRangeParam" field
	 */
	public void setMsdResultDetectionLimitsBotOfRangeParam(Double value) {
		setField(MSD_RESULT_DETECTION_LIMITS_BOT_OF_RANGE_PARAM, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_DETECTION_LIMITS_BOT_OF_RANGE_TYPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsBotOfRangeType<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Bottom of Range Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.DetectionLimitsBotOfRangeType" field
	 */
	public String getMsdResultDetectionLimitsBotOfRangeType() {
		return getField(MSD_RESULT_DETECTION_LIMITS_BOT_OF_RANGE_TYPE);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_DETECTION_LIMITS_BOT_OF_RANGE_TYPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsBotOfRangeType<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Bottom of Range Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.DetectionLimitsBotOfRangeType" field
	 */
	public void setMsdResultDetectionLimitsBotOfRangeType(String value) {
		setField(MSD_RESULT_DETECTION_LIMITS_BOT_OF_RANGE_TYPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_DETECTION_LIMITS_CALC_HIGH} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsCalcHigh<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Calc. High<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.DetectionLimitsCalcHigh" field
	 */
	public Double getMsdResultDetectionLimitsCalcHigh() {
		return getField(MSD_RESULT_DETECTION_LIMITS_CALC_HIGH);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_DETECTION_LIMITS_CALC_HIGH} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsCalcHigh<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Calc. High<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.DetectionLimitsCalcHigh" field
	 */
	public void setMsdResultDetectionLimitsCalcHigh(Double value) {
		setField(MSD_RESULT_DETECTION_LIMITS_CALC_HIGH, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_DETECTION_LIMITS_CALC_LOW} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsCalcLow<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Calc. Low<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.DetectionLimitsCalcLow" field
	 */
	public Double getMsdResultDetectionLimitsCalcLow() {
		return getField(MSD_RESULT_DETECTION_LIMITS_CALC_LOW);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_DETECTION_LIMITS_CALC_LOW} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsCalcLow<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Calc. Low<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.DetectionLimitsCalcLow" field
	 */
	public void setMsdResultDetectionLimitsCalcLow(Double value) {
		setField(MSD_RESULT_DETECTION_LIMITS_CALC_LOW, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_DETECTION_LIMITS_TOP_OF_RANGE_PARAM} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsTopOfRangeParam<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Top of Range Parameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.DetectionLimitsTopOfRangeParam" field
	 */
	public Double getMsdResultDetectionLimitsTopOfRangeParam() {
		return getField(MSD_RESULT_DETECTION_LIMITS_TOP_OF_RANGE_PARAM);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_DETECTION_LIMITS_TOP_OF_RANGE_PARAM} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsTopOfRangeParam<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Top of Range Parameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.DetectionLimitsTopOfRangeParam" field
	 */
	public void setMsdResultDetectionLimitsTopOfRangeParam(Double value) {
		setField(MSD_RESULT_DETECTION_LIMITS_TOP_OF_RANGE_PARAM, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_DETECTION_LIMITS_TOP_OF_RANGE_TYPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsTopOfRangeType<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Top of Range Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.DetectionLimitsTopOfRangeType" field
	 */
	public String getMsdResultDetectionLimitsTopOfRangeType() {
		return getField(MSD_RESULT_DETECTION_LIMITS_TOP_OF_RANGE_TYPE);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_DETECTION_LIMITS_TOP_OF_RANGE_TYPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionLimitsTopOfRangeType<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Top of Range Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.DetectionLimitsTopOfRangeType" field
	 */
	public void setMsdResultDetectionLimitsTopOfRangeType(String value) {
		setField(MSD_RESULT_DETECTION_LIMITS_TOP_OF_RANGE_TYPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_DETECTION_RANGE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionRange<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Range<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.DetectionRange" field
	 */
	public String getMsdResultDetectionRange() {
		return getField(MSD_RESULT_DETECTION_RANGE);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_DETECTION_RANGE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.DetectionRange<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Range<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.DetectionRange" field
	 */
	public void setMsdResultDetectionRange(String value) {
		setField(MSD_RESULT_DETECTION_RANGE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_DILUTION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Dilution<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.Dilution" field
	 */
	public Double getMsdResultDilution() {
		return getField(MSD_RESULT_DILUTION);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_DILUTION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Dilution<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.Dilution" field
	 */
	public void setMsdResultDilution(Double value) {
		setField(MSD_RESULT_DILUTION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_EXCLUDED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Excluded<br/>
	 * <br/>
	 * <b>Display Name</b>: Excluded<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.Excluded" field
	 */
	public String getMsdResultExcluded() {
		return getField(MSD_RESULT_EXCLUDED);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_EXCLUDED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Excluded<br/>
	 * <br/>
	 * <b>Display Name</b>: Excluded<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.Excluded" field
	 */
	public void setMsdResultExcluded(String value) {
		setField(MSD_RESULT_EXCLUDED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_FIT_STATISTIC_RSQUARED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.FitStatisticRSquared<br/>
	 * <br/>
	 * <b>Display Name</b>: Fit Statistic: R Squared<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.FitStatisticRSquared" field
	 */
	public Double getMsdResultFitStatisticRSquared() {
		return getField(MSD_RESULT_FIT_STATISTIC_RSQUARED);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_FIT_STATISTIC_RSQUARED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.FitStatisticRSquared<br/>
	 * <br/>
	 * <b>Display Name</b>: Fit Statistic: R Squared<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.FitStatisticRSquared" field
	 */
	public void setMsdResultFitStatisticRSquared(Double value) {
		setField(MSD_RESULT_FIT_STATISTIC_RSQUARED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_MEAN} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Mean<br/>
	 * <br/>
	 * <b>Display Name</b>: Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.Mean" field
	 */
	public Double getMsdResultMean() {
		return getField(MSD_RESULT_MEAN);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_MEAN} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Mean<br/>
	 * <br/>
	 * <b>Display Name</b>: Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.Mean" field
	 */
	public void setMsdResultMean(Double value) {
		setField(MSD_RESULT_MEAN, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_PERCENT_RECOVERY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.PercentRecovery<br/>
	 * <br/>
	 * <b>Display Name</b>: % Recovery<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.PercentRecovery" field
	 */
	public Double getMsdResultPercentRecovery() {
		return getField(MSD_RESULT_PERCENT_RECOVERY);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_PERCENT_RECOVERY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.PercentRecovery<br/>
	 * <br/>
	 * <b>Display Name</b>: % Recovery<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.PercentRecovery" field
	 */
	public void setMsdResultPercentRecovery(Double value) {
		setField(MSD_RESULT_PERCENT_RECOVERY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_PERCENT_RECOVERY_MEAN} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.PercentRecoveryMean<br/>
	 * <br/>
	 * <b>Display Name</b>: % Recovery Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.PercentRecoveryMean" field
	 */
	public Double getMsdResultPercentRecoveryMean() {
		return getField(MSD_RESULT_PERCENT_RECOVERY_MEAN);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_PERCENT_RECOVERY_MEAN} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.PercentRecoveryMean<br/>
	 * <br/>
	 * <b>Display Name</b>: % Recovery Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.PercentRecoveryMean" field
	 */
	public void setMsdResultPercentRecoveryMean(Double value) {
		setField(MSD_RESULT_PERCENT_RECOVERY_MEAN, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_PLATE_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.PlateName<br/>
	 * <br/>
	 * <b>Display Name</b>: Plate Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.PlateName" field
	 */
	public String getMsdResultPlateName() {
		return getField(MSD_RESULT_PLATE_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_PLATE_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.PlateName<br/>
	 * <br/>
	 * <b>Display Name</b>: Plate Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.PlateName" field
	 */
	public void setMsdResultPlateName(String value) {
		setField(MSD_RESULT_PLATE_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "MsdResult.RecordId" field
	 */
	public Long getMsdResultRecordId() {
		return getField(MSD_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "MsdResult.RelatedParentRecordId" field
	 */
	public Long getMsdResultRelatedParentRecordId() {
		return getField(MSD_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "MsdResult.RelatedParentRecordId" field
	 */
	public void setMsdResultRelatedParentRecordId(Long value) {
		setField(MSD_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_SAMPLE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Sample<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.Sample" field
	 */
	public String getMsdResultSample() {
		return getField(MSD_RESULT_SAMPLE);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_SAMPLE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Sample<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.Sample" field
	 */
	public void setMsdResultSample(String value) {
		setField(MSD_RESULT_SAMPLE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_SAMPLE_DESCRIPTION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.SampleDescription<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Description<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.SampleDescription" field
	 */
	public String getMsdResultSampleDescription() {
		return getField(MSD_RESULT_SAMPLE_DESCRIPTION);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_SAMPLE_DESCRIPTION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.SampleDescription<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Description<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.SampleDescription" field
	 */
	public void setMsdResultSampleDescription(String value) {
		setField(MSD_RESULT_SAMPLE_DESCRIPTION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_SAMPLE_GROUP} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.SampleGroup<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Group<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.SampleGroup" field
	 */
	public String getMsdResultSampleGroup() {
		return getField(MSD_RESULT_SAMPLE_GROUP);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_SAMPLE_GROUP} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.SampleGroup<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Group<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.SampleGroup" field
	 */
	public void setMsdResultSampleGroup(String value) {
		setField(MSD_RESULT_SAMPLE_GROUP, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_SIGNAL_VALUE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.SignalValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Signal<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.SignalValue" field
	 */
	public Double getMsdResultSignalValue() {
		return getField(MSD_RESULT_SIGNAL_VALUE);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_SIGNAL_VALUE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.SignalValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Signal<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.SignalValue" field
	 */
	public void setMsdResultSignalValue(Double value) {
		setField(MSD_RESULT_SIGNAL_VALUE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_SPOT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Spot<br/>
	 * <br/>
	 * <b>Display Name</b>: Spot<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.Spot" field
	 */
	public String getMsdResultSpot() {
		return getField(MSD_RESULT_SPOT);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_SPOT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Spot<br/>
	 * <br/>
	 * <b>Display Name</b>: Spot<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.Spot" field
	 */
	public void setMsdResultSpot(String value) {
		setField(MSD_RESULT_SPOT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "MsdResult.VeloxLastModifiedBy" field
	 */
	public String getMsdResultVeloxLastModifiedBy() {
		return getField(MSD_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "MsdResult.VeloxLastModifiedDate" field
	 */
	public Long getMsdResultVeloxLastModifiedDate() {
		return getField(MSD_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MSD_RESULT_WELL} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Well<br/>
	 * <br/>
	 * <b>Display Name</b>: Well<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MsdResult.Well" field
	 */
	public String getMsdResultWell() {
		return getField(MSD_RESULT_WELL);
	}
	
	/**
	 * Sets the value stored on the {@link #MSD_RESULT_WELL} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MsdResult.Well<br/>
	 * <br/>
	 * <b>Display Name</b>: Well<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MsdResult.Well" field
	 */
	public void setMsdResultWell(String value) {
		setField(MSD_RESULT_WELL, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #NANODROP_RESULT_A_260} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.A260<br/>
	 * <br/>
	 * <b>Display Name</b>: A260<br/>
	 * <br/>
	 * <b>Description</b>: The A260 result from the Nanodrop instrument
	 * 
	 * @return the value stored on the "NanodropResult.A260" field
	 */
	public Double getNanodropResultA260() {
		return getField(NANODROP_RESULT_A_260);
	}
	
	/**
	 * Sets the value stored on the {@link #NANODROP_RESULT_A_260} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.A260<br/>
	 * <br/>
	 * <b>Display Name</b>: A260<br/>
	 * <br/>
	 * <b>Description</b>: The A260 result from the Nanodrop instrument
	 * 
	 * @param value The value to set on the "NanodropResult.A260" field
	 */
	public void setNanodropResultA260(Double value) {
		setField(NANODROP_RESULT_A_260, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #NANODROP_RESULT_A_260230} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.A260230<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/230<br/>
	 * <br/>
	 * <b>Description</b>: The A260/230 result from the Nanodrop instrument
	 * 
	 * @return the value stored on the "NanodropResult.A260230" field
	 */
	public Double getNanodropResultA260230() {
		return getField(NANODROP_RESULT_A_260230);
	}
	
	/**
	 * Sets the value stored on the {@link #NANODROP_RESULT_A_260230} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.A260230<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/230<br/>
	 * <br/>
	 * <b>Description</b>: The A260/230 result from the Nanodrop instrument
	 * 
	 * @param value The value to set on the "NanodropResult.A260230" field
	 */
	public void setNanodropResultA260230(Double value) {
		setField(NANODROP_RESULT_A_260230, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #NANODROP_RESULT_A_260280} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.A260280<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/280<br/>
	 * <br/>
	 * <b>Description</b>: The A260/280 result from the Nanodrop instrument
	 * 
	 * @return the value stored on the "NanodropResult.A260280" field
	 */
	public Double getNanodropResultA260280() {
		return getField(NANODROP_RESULT_A_260280);
	}
	
	/**
	 * Sets the value stored on the {@link #NANODROP_RESULT_A_260280} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.A260280<br/>
	 * <br/>
	 * <b>Display Name</b>: A260/280<br/>
	 * <br/>
	 * <b>Description</b>: The A260/280 result from the Nanodrop instrument
	 * 
	 * @param value The value to set on the "NanodropResult.A260280" field
	 */
	public void setNanodropResultA260280(Double value) {
		setField(NANODROP_RESULT_A_260280, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #NANODROP_RESULT_A_280} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.A280<br/>
	 * <br/>
	 * <b>Display Name</b>: A280<br/>
	 * <br/>
	 * <b>Description</b>: The A280 result from the Nanodrop instrument
	 * 
	 * @return the value stored on the "NanodropResult.A280" field
	 */
	public Double getNanodropResultA280() {
		return getField(NANODROP_RESULT_A_280);
	}
	
	/**
	 * Sets the value stored on the {@link #NANODROP_RESULT_A_280} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.A280<br/>
	 * <br/>
	 * <b>Display Name</b>: A280<br/>
	 * <br/>
	 * <b>Description</b>: The A280 result from the Nanodrop instrument
	 * 
	 * @param value The value to set on the "NanodropResult.A280" field
	 */
	public void setNanodropResultA280(Double value) {
		setField(NANODROP_RESULT_A_280, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #NANODROP_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "NanodropResult.CreatedBy" field
	 */
	public String getNanodropResultCreatedBy() {
		return getField(NANODROP_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #NANODROP_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "NanodropResult.DataRecordName" field
	 */
	public String getNanodropResultDataRecordName() {
		return getField(NANODROP_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #NANODROP_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "NanodropResult.DateCreated" field
	 */
	public Long getNanodropResultDateCreated() {
		return getField(NANODROP_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #NANODROP_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "NanodropResult.RecordId" field
	 */
	public Long getNanodropResultRecordId() {
		return getField(NANODROP_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #NANODROP_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "NanodropResult.RelatedParentRecordId" field
	 */
	public Long getNanodropResultRelatedParentRecordId() {
		return getField(NANODROP_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #NANODROP_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "NanodropResult.RelatedParentRecordId" field
	 */
	public void setNanodropResultRelatedParentRecordId(Long value) {
		setField(NANODROP_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #NANODROP_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "NanodropResult.VeloxLastModifiedBy" field
	 */
	public String getNanodropResultVeloxLastModifiedBy() {
		return getField(NANODROP_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #NANODROP_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NanodropResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "NanodropResult.VeloxLastModifiedDate" field
	 */
	public Long getNanodropResultVeloxLastModifiedDate() {
		return getField(NANODROP_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #OBSERVATIONS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Observations<br/>
	 * <br/>
	 * <b>Display Name</b>: Observations<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Observations" field
	 */
	public String getObservations() {
		return getField(OBSERVATIONS);
	}
	
	/**
	 * Sets the value stored on the {@link #OBSERVATIONS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Observations<br/>
	 * <br/>
	 * <b>Display Name</b>: Observations<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Observations" field
	 */
	public void setObservations(String value) {
		setField(OBSERVATIONS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #OTHER_SAMPLE_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: OtherSampleId<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Name<br/>
	 * <br/>
	 * <b>Description</b>: The Sample Name of the Sample record for which the data was loaded.
	 * 
	 * @return the value stored on the "OtherSampleId" field
	 */
	public String getOtherSampleId() {
		return getField(OTHER_SAMPLE_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #OTHER_SAMPLE_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: OtherSampleId<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Name<br/>
	 * <br/>
	 * <b>Description</b>: The Sample Name of the Sample record for which the data was loaded.
	 * 
	 * @param value The value to set on the "OtherSampleId" field
	 */
	public void setOtherSampleId(String value) {
		setField(OTHER_SAMPLE_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #OVERRIDE_EXPLANATION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: OverrideExplanation<br/>
	 * <br/>
	 * <b>Display Name</b>: Override Explanation<br/>
	 * <br/>
	 * <b>Description</b>: The reason for overriding the quality control status.
	 * 
	 * @return the value stored on the "OverrideExplanation" field
	 */
	public String getOverrideExplanation() {
		return getField(OVERRIDE_EXPLANATION);
	}
	
	/**
	 * Sets the value stored on the {@link #OVERRIDE_EXPLANATION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: OverrideExplanation<br/>
	 * <br/>
	 * <b>Display Name</b>: Override Explanation<br/>
	 * <br/>
	 * <b>Description</b>: The reason for overriding the quality control status.
	 * 
	 * @param value The value to set on the "OverrideExplanation" field
	 */
	public void setOverrideExplanation(String value) {
		setField(OVERRIDE_EXPLANATION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #OVERRIDE_USER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: OverrideUser<br/>
	 * <br/>
	 * <b>Display Name</b>: Override User<br/>
	 * <br/>
	 * <b>Description</b>: The user who authorized the override.
	 * 
	 * @return the value stored on the "OverrideUser" field
	 */
	public String getOverrideUser() {
		return getField(OVERRIDE_USER);
	}
	
	/**
	 * Sets the value stored on the {@link #OVERRIDE_USER} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: OverrideUser<br/>
	 * <br/>
	 * <b>Display Name</b>: Override User<br/>
	 * <br/>
	 * <b>Description</b>: The user who authorized the override.
	 * 
	 * @param value The value to set on the "OverrideUser" field
	 */
	public void setOverrideUser(String value) {
		setField(OVERRIDE_USER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #PATHLENGTH} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Pathlength<br/>
	 * <br/>
	 * <b>Display Name</b>: Pathlength (mm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Pathlength" field
	 */
	public Double getPathlength() {
		return getField(PATHLENGTH);
	}
	
	/**
	 * Sets the value stored on the {@link #PATHLENGTH} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Pathlength<br/>
	 * <br/>
	 * <b>Display Name</b>: Pathlength (mm)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Pathlength" field
	 */
	public void setPathlength(Double value) {
		setField(PATHLENGTH, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #PERCENT_OF_TOTAL} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PercentOfTotal<br/>
	 * <br/>
	 * <b>Display Name</b>: % Of Total<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "PercentOfTotal" field
	 */
	public Double getPercentOfTotal() {
		return getField(PERCENT_OF_TOTAL);
	}
	
	/**
	 * Sets the value stored on the {@link #PERCENT_OF_TOTAL} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PercentOfTotal<br/>
	 * <br/>
	 * <b>Display Name</b>: % Of Total<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "PercentOfTotal" field
	 */
	public void setPercentOfTotal(Double value) {
		setField(PERCENT_OF_TOTAL, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #PLATE_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PlateID<br/>
	 * <br/>
	 * <b>Display Name</b>: Plate ID<br/>
	 * <br/>
	 * <b>Description</b>: Plate ID of the plate the sample is on
	 * 
	 * @return the value stored on the "PlateID" field
	 */
	public String getPlateID() {
		return getField(PLATE_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #PLATE_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PlateID<br/>
	 * <br/>
	 * <b>Display Name</b>: Plate ID<br/>
	 * <br/>
	 * <b>Description</b>: Plate ID of the plate the sample is on
	 * 
	 * @param value The value to set on the "PlateID" field
	 */
	public void setPlateID(String value) {
		setField(PLATE_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #POSITION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Position<br/>
	 * <br/>
	 * <b>Display Name</b>: Position<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Position" field
	 */
	public String getPosition() {
		return getField(POSITION);
	}
	
	/**
	 * Sets the value stored on the {@link #POSITION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Position<br/>
	 * <br/>
	 * <b>Display Name</b>: Position<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Position" field
	 */
	public void setPosition(String value) {
		setField(POSITION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #QCSTATUS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QCStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: QC Status<br/>
	 * <br/>
	 * <b>Description</b>: The pass or fail status indicated by the results on this record.
	 * 
	 * @return the value stored on the "QCStatus" field
	 */
	public String getQCStatus() {
		return getField(QCSTATUS);
	}
	
	/**
	 * Sets the value stored on the {@link #QCSTATUS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QCStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: QC Status<br/>
	 * <br/>
	 * <b>Description</b>: The pass or fail status indicated by the results on this record.
	 * 
	 * @param value The value to set on the "QCStatus" field
	 */
	public void setQCStatus(String value) {
		setField(QCSTATUS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "QuantStudioGenotypingDatum.CreatedBy" field
	 */
	public String getQuantStudioGenotypingDatumCreatedBy() {
		return getField(QUANT_STUDIO_GENOTYPING_DATUM_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "QuantStudioGenotypingDatum.DataRecordName" field
	 */
	public String getQuantStudioGenotypingDatumDataRecordName() {
		return getField(QUANT_STUDIO_GENOTYPING_DATUM_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "QuantStudioGenotypingDatum.DateCreated" field
	 */
	public Long getQuantStudioGenotypingDatumDateCreated() {
		return getField(QUANT_STUDIO_GENOTYPING_DATUM_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_GENE_CALL} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.GeneCall<br/>
	 * <br/>
	 * <b>Display Name</b>: Call<br/>
	 * <br/>
	 * <b>Description</b>: QuantStudio Genotyping
	 * 
	 * @return the value stored on the "QuantStudioGenotypingDatum.GeneCall" field
	 */
	public String getQuantStudioGenotypingDatumGeneCall() {
		return getField(QUANT_STUDIO_GENOTYPING_DATUM_GENE_CALL);
	}
	
	/**
	 * Sets the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_GENE_CALL} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.GeneCall<br/>
	 * <br/>
	 * <b>Display Name</b>: Call<br/>
	 * <br/>
	 * <b>Description</b>: QuantStudio Genotyping
	 * 
	 * @param value The value to set on the "QuantStudioGenotypingDatum.GeneCall" field
	 */
	public void setQuantStudioGenotypingDatumGeneCall(String value) {
		setField(QUANT_STUDIO_GENOTYPING_DATUM_GENE_CALL, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_GENE_SYMBOL} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.GeneSymbol<br/>
	 * <br/>
	 * <b>Display Name</b>: Gene Symbol<br/>
	 * <br/>
	 * <b>Description</b>: QuantStudio Genotyping
	 * 
	 * @return the value stored on the "QuantStudioGenotypingDatum.GeneSymbol" field
	 */
	public String getQuantStudioGenotypingDatumGeneSymbol() {
		return getField(QUANT_STUDIO_GENOTYPING_DATUM_GENE_SYMBOL);
	}
	
	/**
	 * Sets the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_GENE_SYMBOL} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.GeneSymbol<br/>
	 * <br/>
	 * <b>Display Name</b>: Gene Symbol<br/>
	 * <br/>
	 * <b>Description</b>: QuantStudio Genotyping
	 * 
	 * @param value The value to set on the "QuantStudioGenotypingDatum.GeneSymbol" field
	 */
	public void setQuantStudioGenotypingDatumGeneSymbol(String value) {
		setField(QUANT_STUDIO_GENOTYPING_DATUM_GENE_SYMBOL, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_NCBISNPREFERENCE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.NCBISNPReference<br/>
	 * <br/>
	 * <b>Display Name</b>: NCBI SNP Reference<br/>
	 * <br/>
	 * <b>Description</b>: QuantStudio Genotyping
	 * 
	 * @return the value stored on the "QuantStudioGenotypingDatum.NCBISNPReference" field
	 */
	public String getQuantStudioGenotypingDatumNCBISNPReference() {
		return getField(QUANT_STUDIO_GENOTYPING_DATUM_NCBISNPREFERENCE);
	}
	
	/**
	 * Sets the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_NCBISNPREFERENCE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.NCBISNPReference<br/>
	 * <br/>
	 * <b>Display Name</b>: NCBI SNP Reference<br/>
	 * <br/>
	 * <b>Description</b>: QuantStudio Genotyping
	 * 
	 * @param value The value to set on the "QuantStudioGenotypingDatum.NCBISNPReference" field
	 */
	public void setQuantStudioGenotypingDatumNCBISNPReference(String value) {
		setField(QUANT_STUDIO_GENOTYPING_DATUM_NCBISNPREFERENCE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "QuantStudioGenotypingDatum.RecordId" field
	 */
	public Long getQuantStudioGenotypingDatumRecordId() {
		return getField(QUANT_STUDIO_GENOTYPING_DATUM_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "QuantStudioGenotypingDatum.RelatedParentRecordId" field
	 */
	public Long getQuantStudioGenotypingDatumRelatedParentRecordId() {
		return getField(QUANT_STUDIO_GENOTYPING_DATUM_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "QuantStudioGenotypingDatum.RelatedParentRecordId" field
	 */
	public void setQuantStudioGenotypingDatumRelatedParentRecordId(Long value) {
		setField(QUANT_STUDIO_GENOTYPING_DATUM_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "QuantStudioGenotypingDatum.VeloxLastModifiedBy" field
	 */
	public String getQuantStudioGenotypingDatumVeloxLastModifiedBy() {
		return getField(QUANT_STUDIO_GENOTYPING_DATUM_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #QUANT_STUDIO_GENOTYPING_DATUM_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuantStudioGenotypingDatum.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "QuantStudioGenotypingDatum.VeloxLastModifiedDate" field
	 */
	public Long getQuantStudioGenotypingDatumVeloxLastModifiedDate() {
		return getField(QUANT_STUDIO_GENOTYPING_DATUM_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #RIN} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RIN<br/>
	 * <br/>
	 * <b>Display Name</b>: RIN<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "RIN" field
	 */
	public Double getRIN() {
		return getField(RIN);
	}
	
	/**
	 * Sets the value stored on the {@link #RIN} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RIN<br/>
	 * <br/>
	 * <b>Display Name</b>: RIN<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "RIN" field
	 */
	public void setRIN(Double value) {
		setField(RIN, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #RAW_DATA_VALUE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RawDataValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Raw Reading<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "RawDataValue" field
	 */
	public Double getRawDataValue() {
		return getField(RAW_DATA_VALUE);
	}
	
	/**
	 * Sets the value stored on the {@link #RAW_DATA_VALUE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RawDataValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Raw Reading<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "RawDataValue" field
	 */
	public void setRawDataValue(Double value) {
		setField(RAW_DATA_VALUE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Related Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "RelatedParentRecordId" field
	 */
	public Long getRelatedParentRecordId() {
		return getField(RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Related Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "RelatedParentRecordId" field
	 */
	public void setRelatedParentRecordId(Long value) {
		setField(RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ROW_POSITION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RowPosition<br/>
	 * <br/>
	 * <b>Display Name</b>: Row Position<br/>
	 * <br/>
	 * <b>Description</b>: Row position of the sample on a plate
	 * 
	 * @return the value stored on the "RowPosition" field
	 */
	public String getRowPosition() {
		return getField(ROW_POSITION);
	}
	
	/**
	 * Sets the value stored on the {@link #ROW_POSITION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RowPosition<br/>
	 * <br/>
	 * <b>Display Name</b>: Row Position<br/>
	 * <br/>
	 * <b>Description</b>: Row position of the sample on a plate
	 * 
	 * @param value The value to set on the "RowPosition" field
	 */
	public void setRowPosition(String value) {
		setField(ROW_POSITION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SCIEXRESULT_ANALYTE_PEAK_AREA} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.AnalytePeakArea<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Peak Area (counts)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "SCIEXResult.AnalytePeakArea" field
	 */
	public Double getSCIEXResultAnalytePeakArea() {
		return getField(SCIEXRESULT_ANALYTE_PEAK_AREA);
	}
	
	/**
	 * Sets the value stored on the {@link #SCIEXRESULT_ANALYTE_PEAK_AREA} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.AnalytePeakArea<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Peak Area (counts)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "SCIEXResult.AnalytePeakArea" field
	 */
	public void setSCIEXResultAnalytePeakArea(Double value) {
		setField(SCIEXRESULT_ANALYTE_PEAK_AREA, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SCIEXRESULT_ANALYTE_PEAK_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.AnalytePeakName<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Peak Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "SCIEXResult.AnalytePeakName" field
	 */
	public String getSCIEXResultAnalytePeakName() {
		return getField(SCIEXRESULT_ANALYTE_PEAK_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #SCIEXRESULT_ANALYTE_PEAK_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.AnalytePeakName<br/>
	 * <br/>
	 * <b>Display Name</b>: Analyte Peak Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "SCIEXResult.AnalytePeakName" field
	 */
	public void setSCIEXResultAnalytePeakName(String value) {
		setField(SCIEXRESULT_ANALYTE_PEAK_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SCIEXRESULT_CALCULATED_CONCENTRATION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.CalculatedConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calculated Concentration (uM)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "SCIEXResult.CalculatedConcentration" field
	 */
	public Double getSCIEXResultCalculatedConcentration() {
		return getField(SCIEXRESULT_CALCULATED_CONCENTRATION);
	}
	
	/**
	 * Sets the value stored on the {@link #SCIEXRESULT_CALCULATED_CONCENTRATION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.CalculatedConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calculated Concentration (uM)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "SCIEXResult.CalculatedConcentration" field
	 */
	public void setSCIEXResultCalculatedConcentration(Double value) {
		setField(SCIEXRESULT_CALCULATED_CONCENTRATION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SCIEXRESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "SCIEXResult.CreatedBy" field
	 */
	public String getSCIEXResultCreatedBy() {
		return getField(SCIEXRESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SCIEXRESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "SCIEXResult.DataRecordName" field
	 */
	public String getSCIEXResultDataRecordName() {
		return getField(SCIEXRESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SCIEXRESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "SCIEXResult.DateCreated" field
	 */
	public Long getSCIEXResultDateCreated() {
		return getField(SCIEXRESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SCIEXRESULT_ISPEAK_AREA} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.ISPeakArea<br/>
	 * <br/>
	 * <b>Display Name</b>: IS Peak Area (counts)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "SCIEXResult.ISPeakArea" field
	 */
	public Double getSCIEXResultISPeakArea() {
		return getField(SCIEXRESULT_ISPEAK_AREA);
	}
	
	/**
	 * Sets the value stored on the {@link #SCIEXRESULT_ISPEAK_AREA} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.ISPeakArea<br/>
	 * <br/>
	 * <b>Display Name</b>: IS Peak Area (counts)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "SCIEXResult.ISPeakArea" field
	 */
	public void setSCIEXResultISPeakArea(Double value) {
		setField(SCIEXRESULT_ISPEAK_AREA, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SCIEXRESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "SCIEXResult.RecordId" field
	 */
	public Long getSCIEXResultRecordId() {
		return getField(SCIEXRESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SCIEXRESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "SCIEXResult.RelatedParentRecordId" field
	 */
	public Long getSCIEXResultRelatedParentRecordId() {
		return getField(SCIEXRESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #SCIEXRESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "SCIEXResult.RelatedParentRecordId" field
	 */
	public void setSCIEXResultRelatedParentRecordId(Long value) {
		setField(SCIEXRESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SCIEXRESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "SCIEXResult.VeloxLastModifiedBy" field
	 */
	public String getSCIEXResultVeloxLastModifiedBy() {
		return getField(SCIEXRESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SCIEXRESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SCIEXResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "SCIEXResult.VeloxLastModifiedDate" field
	 */
	public Long getSCIEXResultVeloxLastModifiedDate() {
		return getField(SCIEXRESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SAMPLE_FINAL_QCSTATUS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SampleFinalQCStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Final QC Status<br/>
	 * <br/>
	 * <b>Description</b>: The overall pass or fail status used for the sample.  DO NOT SET WITH DEFAULT VALUE
	 * 
	 * @return the value stored on the "SampleFinalQCStatus" field
	 */
	public String getSampleFinalQCStatus() {
		return getField(SAMPLE_FINAL_QCSTATUS);
	}
	
	/**
	 * Sets the value stored on the {@link #SAMPLE_FINAL_QCSTATUS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SampleFinalQCStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Final QC Status<br/>
	 * <br/>
	 * <b>Description</b>: The overall pass or fail status used for the sample.  DO NOT SET WITH DEFAULT VALUE
	 * 
	 * @param value The value to set on the "SampleFinalQCStatus" field
	 */
	public void setSampleFinalQCStatus(String value) {
		setField(SAMPLE_FINAL_QCSTATUS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SAMPLE_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SampleId<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample ID<br/>
	 * <br/>
	 * <b>Description</b>: The Sample ID of the Sample record for which the data was loaded.
	 * 
	 * @return the value stored on the "SampleId" field
	 */
	public String getSampleId() {
		return getField(SAMPLE_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #SAMPLE_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SampleId<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample ID<br/>
	 * <br/>
	 * <b>Description</b>: The Sample ID of the Sample record for which the data was loaded.
	 * 
	 * @param value The value to set on the "SampleId" field
	 */
	public void setSampleId(String value) {
		setField(SAMPLE_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SIRIUS_WEIGHER_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "SiriusWeigherResult.CreatedBy" field
	 */
	public String getSiriusWeigherResultCreatedBy() {
		return getField(SIRIUS_WEIGHER_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SIRIUS_WEIGHER_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "SiriusWeigherResult.DataRecordName" field
	 */
	public String getSiriusWeigherResultDataRecordName() {
		return getField(SIRIUS_WEIGHER_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SIRIUS_WEIGHER_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "SiriusWeigherResult.DateCreated" field
	 */
	public Long getSiriusWeigherResultDateCreated() {
		return getField(SIRIUS_WEIGHER_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SIRIUS_WEIGHER_RESULT_GROSS_WEIGHT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.GrossWeight<br/>
	 * <br/>
	 * <b>Display Name</b>: Gross Weight<br/>
	 * <br/>
	 * <b>Description</b>: The gross weight result for the sirius instrument
	 * 
	 * @return the value stored on the "SiriusWeigherResult.GrossWeight" field
	 */
	public Double getSiriusWeigherResultGrossWeight() {
		return getField(SIRIUS_WEIGHER_RESULT_GROSS_WEIGHT);
	}
	
	/**
	 * Sets the value stored on the {@link #SIRIUS_WEIGHER_RESULT_GROSS_WEIGHT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.GrossWeight<br/>
	 * <br/>
	 * <b>Display Name</b>: Gross Weight<br/>
	 * <br/>
	 * <b>Description</b>: The gross weight result for the sirius instrument
	 * 
	 * @param value The value to set on the "SiriusWeigherResult.GrossWeight" field
	 */
	public void setSiriusWeigherResultGrossWeight(Double value) {
		setField(SIRIUS_WEIGHER_RESULT_GROSS_WEIGHT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SIRIUS_WEIGHER_RESULT_NET_WEIGHT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.NetWeight<br/>
	 * <br/>
	 * <b>Display Name</b>: Net Weight<br/>
	 * <br/>
	 * <b>Description</b>: The net weight result for the sirius instrument
	 * 
	 * @return the value stored on the "SiriusWeigherResult.NetWeight" field
	 */
	public Double getSiriusWeigherResultNetWeight() {
		return getField(SIRIUS_WEIGHER_RESULT_NET_WEIGHT);
	}
	
	/**
	 * Sets the value stored on the {@link #SIRIUS_WEIGHER_RESULT_NET_WEIGHT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.NetWeight<br/>
	 * <br/>
	 * <b>Display Name</b>: Net Weight<br/>
	 * <br/>
	 * <b>Description</b>: The net weight result for the sirius instrument
	 * 
	 * @param value The value to set on the "SiriusWeigherResult.NetWeight" field
	 */
	public void setSiriusWeigherResultNetWeight(Double value) {
		setField(SIRIUS_WEIGHER_RESULT_NET_WEIGHT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SIRIUS_WEIGHER_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "SiriusWeigherResult.RecordId" field
	 */
	public Long getSiriusWeigherResultRecordId() {
		return getField(SIRIUS_WEIGHER_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SIRIUS_WEIGHER_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "SiriusWeigherResult.RelatedParentRecordId" field
	 */
	public Long getSiriusWeigherResultRelatedParentRecordId() {
		return getField(SIRIUS_WEIGHER_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #SIRIUS_WEIGHER_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "SiriusWeigherResult.RelatedParentRecordId" field
	 */
	public void setSiriusWeigherResultRelatedParentRecordId(Long value) {
		setField(SIRIUS_WEIGHER_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SIRIUS_WEIGHER_RESULT_TARE_WEIGHT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.TareWeight<br/>
	 * <br/>
	 * <b>Display Name</b>: Tare Weight<br/>
	 * <br/>
	 * <b>Description</b>: The tare weight result for the sirius instrument
	 * 
	 * @return the value stored on the "SiriusWeigherResult.TareWeight" field
	 */
	public Double getSiriusWeigherResultTareWeight() {
		return getField(SIRIUS_WEIGHER_RESULT_TARE_WEIGHT);
	}
	
	/**
	 * Sets the value stored on the {@link #SIRIUS_WEIGHER_RESULT_TARE_WEIGHT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.TareWeight<br/>
	 * <br/>
	 * <b>Display Name</b>: Tare Weight<br/>
	 * <br/>
	 * <b>Description</b>: The tare weight result for the sirius instrument
	 * 
	 * @param value The value to set on the "SiriusWeigherResult.TareWeight" field
	 */
	public void setSiriusWeigherResultTareWeight(Double value) {
		setField(SIRIUS_WEIGHER_RESULT_TARE_WEIGHT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SIRIUS_WEIGHER_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "SiriusWeigherResult.VeloxLastModifiedBy" field
	 */
	public String getSiriusWeigherResultVeloxLastModifiedBy() {
		return getField(SIRIUS_WEIGHER_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SIRIUS_WEIGHER_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SiriusWeigherResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "SiriusWeigherResult.VeloxLastModifiedDate" field
	 */
	public Long getSiriusWeigherResultVeloxLastModifiedDate() {
		return getField(SIRIUS_WEIGHER_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SIZE_DISTRIBUTION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SizeDistribution<br/>
	 * <br/>
	 * <b>Display Name</b>: Size Distribution<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "SizeDistribution" field
	 */
	public Double getSizeDistribution() {
		return getField(SIZE_DISTRIBUTION);
	}
	
	/**
	 * Sets the value stored on the {@link #SIZE_DISTRIBUTION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SizeDistribution<br/>
	 * <br/>
	 * <b>Display Name</b>: Size Distribution<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "SizeDistribution" field
	 */
	public void setSizeDistribution(Double value) {
		setField(SIZE_DISTRIBUTION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TABLE_ENTRY_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TableEntryName<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak/Region Identifier<br/>
	 * <br/>
	 * <b>Description</b>: The Peak or Region from which this datum was pulled from.
	 * 
	 * @return the value stored on the "TableEntryName" field
	 */
	public String getTableEntryName() {
		return getField(TABLE_ENTRY_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #TABLE_ENTRY_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TableEntryName<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak/Region Identifier<br/>
	 * <br/>
	 * <b>Description</b>: The Peak or Region from which this datum was pulled from.
	 * 
	 * @param value The value to set on the "TableEntryName" field
	 */
	public void setTableEntryName(String value) {
		setField(TABLE_ENTRY_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TAPE_STATION_RESULT_AREA} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.Area<br/>
	 * <br/>
	 * <b>Display Name</b>: Area<br/>
	 * <br/>
	 * <b>Description</b>: The area measurement for the sample
	 * 
	 * @return the value stored on the "TapeStationResult.Area" field
	 */
	public Double getTapeStationResultArea() {
		return getField(TAPE_STATION_RESULT_AREA);
	}
	
	/**
	 * Sets the value stored on the {@link #TAPE_STATION_RESULT_AREA} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.Area<br/>
	 * <br/>
	 * <b>Display Name</b>: Area<br/>
	 * <br/>
	 * <b>Description</b>: The area measurement for the sample
	 * 
	 * @param value The value to set on the "TapeStationResult.Area" field
	 */
	public void setTapeStationResultArea(Double value) {
		setField(TAPE_STATION_RESULT_AREA, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TAPE_STATION_RESULT_AVG_BPSIZE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.AvgBPSize<br/>
	 * <br/>
	 * <b>Display Name</b>: Avg BP Size<br/>
	 * <br/>
	 * <b>Description</b>: The average basepair size
	 * 
	 * @return the value stored on the "TapeStationResult.AvgBPSize" field
	 */
	public Double getTapeStationResultAvgBPSize() {
		return getField(TAPE_STATION_RESULT_AVG_BPSIZE);
	}
	
	/**
	 * Sets the value stored on the {@link #TAPE_STATION_RESULT_AVG_BPSIZE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.AvgBPSize<br/>
	 * <br/>
	 * <b>Display Name</b>: Avg BP Size<br/>
	 * <br/>
	 * <b>Description</b>: The average basepair size
	 * 
	 * @param value The value to set on the "TapeStationResult.AvgBPSize" field
	 */
	public void setTapeStationResultAvgBPSize(Double value) {
		setField(TAPE_STATION_RESULT_AVG_BPSIZE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TAPE_STATION_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "TapeStationResult.CreatedBy" field
	 */
	public String getTapeStationResultCreatedBy() {
		return getField(TAPE_STATION_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TAPE_STATION_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "TapeStationResult.DataRecordName" field
	 */
	public String getTapeStationResultDataRecordName() {
		return getField(TAPE_STATION_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TAPE_STATION_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "TapeStationResult.DateCreated" field
	 */
	public Long getTapeStationResultDateCreated() {
		return getField(TAPE_STATION_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TAPE_STATION_RESULT_MOLARITY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.Molarity<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity<br/>
	 * <br/>
	 * <b>Description</b>: The molarity for this sample.
	 * 
	 * @return the value stored on the "TapeStationResult.Molarity" field
	 */
	public Double getTapeStationResultMolarity() {
		return getField(TAPE_STATION_RESULT_MOLARITY);
	}
	
	/**
	 * Sets the value stored on the {@link #TAPE_STATION_RESULT_MOLARITY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.Molarity<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity<br/>
	 * <br/>
	 * <b>Description</b>: The molarity for this sample.
	 * 
	 * @param value The value to set on the "TapeStationResult.Molarity" field
	 */
	public void setTapeStationResultMolarity(Double value) {
		setField(TAPE_STATION_RESULT_MOLARITY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TAPE_STATION_RESULT_MOLARITY_UNITS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.MolarityUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity Units<br/>
	 * <br/>
	 * <b>Description</b>: The unit of measure for the molarity
	 * 
	 * @return the value stored on the "TapeStationResult.MolarityUnits" field
	 */
	public String getTapeStationResultMolarityUnits() {
		return getField(TAPE_STATION_RESULT_MOLARITY_UNITS);
	}
	
	/**
	 * Sets the value stored on the {@link #TAPE_STATION_RESULT_MOLARITY_UNITS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.MolarityUnits<br/>
	 * <br/>
	 * <b>Display Name</b>: Molarity Units<br/>
	 * <br/>
	 * <b>Description</b>: The unit of measure for the molarity
	 * 
	 * @param value The value to set on the "TapeStationResult.MolarityUnits" field
	 */
	public void setTapeStationResultMolarityUnits(String value) {
		setField(TAPE_STATION_RESULT_MOLARITY_UNITS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TAPE_STATION_RESULT_PEAK_REGION_IDENTIFIER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.PeakRegionIdentifier<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak/Region Identifier<br/>
	 * <br/>
	 * <b>Description</b>: The Peak or Region from which this datum was pulled from
	 * 
	 * @return the value stored on the "TapeStationResult.PeakRegionIdentifier" field
	 */
	public String getTapeStationResultPeakRegionIdentifier() {
		return getField(TAPE_STATION_RESULT_PEAK_REGION_IDENTIFIER);
	}
	
	/**
	 * Sets the value stored on the {@link #TAPE_STATION_RESULT_PEAK_REGION_IDENTIFIER} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.PeakRegionIdentifier<br/>
	 * <br/>
	 * <b>Display Name</b>: Peak/Region Identifier<br/>
	 * <br/>
	 * <b>Description</b>: The Peak or Region from which this datum was pulled from
	 * 
	 * @param value The value to set on the "TapeStationResult.PeakRegionIdentifier" field
	 */
	public void setTapeStationResultPeakRegionIdentifier(String value) {
		setField(TAPE_STATION_RESULT_PEAK_REGION_IDENTIFIER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TAPE_STATION_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "TapeStationResult.RecordId" field
	 */
	public Long getTapeStationResultRecordId() {
		return getField(TAPE_STATION_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TAPE_STATION_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "TapeStationResult.RelatedParentRecordId" field
	 */
	public Long getTapeStationResultRelatedParentRecordId() {
		return getField(TAPE_STATION_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #TAPE_STATION_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "TapeStationResult.RelatedParentRecordId" field
	 */
	public void setTapeStationResultRelatedParentRecordId(Long value) {
		setField(TAPE_STATION_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TAPE_STATION_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "TapeStationResult.VeloxLastModifiedBy" field
	 */
	public String getTapeStationResultVeloxLastModifiedBy() {
		return getField(TAPE_STATION_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TAPE_STATION_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TapeStationResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "TapeStationResult.VeloxLastModifiedDate" field
	 */
	public Long getTapeStationResultVeloxLastModifiedDate() {
		return getField(TAPE_STATION_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TIME_CORRECTED_AREA} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TimeCorrectedArea<br/>
	 * <br/>
	 * <b>Display Name</b>: Time Corrected Area<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "TimeCorrectedArea" field
	 */
	public Double getTimeCorrectedArea() {
		return getField(TIME_CORRECTED_AREA);
	}
	
	/**
	 * Sets the value stored on the {@link #TIME_CORRECTED_AREA} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TimeCorrectedArea<br/>
	 * <br/>
	 * <b>Display Name</b>: Time Corrected Area<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "TimeCorrectedArea" field
	 */
	public void setTimeCorrectedArea(Double value) {
		setField(TIME_CORRECTED_AREA, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TO_TIME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ToTime<br/>
	 * <br/>
	 * <b>Display Name</b>: To<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ToTime" field
	 */
	public Integer getToTime() {
		return getField(TO_TIME);
	}
	
	/**
	 * Sets the value stored on the {@link #TO_TIME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ToTime<br/>
	 * <br/>
	 * <b>Display Name</b>: To<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ToTime" field
	 */
	public void setToTime(Integer value) {
		setField(TO_TIME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "VeloxLastModifiedBy" field
	 */
	public String getVeloxLastModifiedBy() {
		return getField(VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "VeloxLastModifiedDate" field
	 */
	public Long getVeloxLastModifiedDate() {
		return getField(VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_ASPIRATE_CYCLES} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.AspirateCycles<br/>
	 * <br/>
	 * <b>Display Name</b>: Aspirate Cycles<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.AspirateCycles" field
	 */
	public Double getViCellResultAspirateCycles() {
		return getField(VI_CELL_RESULT_ASPIRATE_CYCLES);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_ASPIRATE_CYCLES} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.AspirateCycles<br/>
	 * <br/>
	 * <b>Display Name</b>: Aspirate Cycles<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.AspirateCycles" field
	 */
	public void setViCellResultAspirateCycles(Double value) {
		setField(VI_CELL_RESULT_ASPIRATE_CYCLES, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_AVG_BG} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.AvgBg<br/>
	 * <br/>
	 * <b>Display Name</b>: Average BG Intensity<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.AvgBg" field
	 */
	public Double getViCellResultAvgBg() {
		return getField(VI_CELL_RESULT_AVG_BG);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_AVG_BG} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.AvgBg<br/>
	 * <br/>
	 * <b>Display Name</b>: Average BG Intensity<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.AvgBg" field
	 */
	public void setViCellResultAvgBg(Double value) {
		setField(VI_CELL_RESULT_AVG_BG, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_AVG_CELLS_IMG} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.AvgCellsImg<br/>
	 * <br/>
	 * <b>Display Name</b>: Average Cells/Image<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.AvgCellsImg" field
	 */
	public Double getViCellResultAvgCellsImg() {
		return getField(VI_CELL_RESULT_AVG_CELLS_IMG);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_AVG_CELLS_IMG} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.AvgCellsImg<br/>
	 * <br/>
	 * <b>Display Name</b>: Average Cells/Image<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.AvgCellsImg" field
	 */
	public void setViCellResultAvgCellsImg(Double value) {
		setField(VI_CELL_RESULT_AVG_CELLS_IMG, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_AVG_CIRC} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.AvgCirc<br/>
	 * <br/>
	 * <b>Display Name</b>: Average Circularity<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.AvgCirc" field
	 */
	public Double getViCellResultAvgCirc() {
		return getField(VI_CELL_RESULT_AVG_CIRC);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_AVG_CIRC} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.AvgCirc<br/>
	 * <br/>
	 * <b>Display Name</b>: Average Circularity<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.AvgCirc" field
	 */
	public void setViCellResultAvgCirc(Double value) {
		setField(VI_CELL_RESULT_AVG_CIRC, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_AVG_DIAM} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.AvgDiam<br/>
	 * <br/>
	 * <b>Display Name</b>: Average Diameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.AvgDiam" field
	 */
	public Double getViCellResultAvgDiam() {
		return getField(VI_CELL_RESULT_AVG_DIAM);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_AVG_DIAM} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.AvgDiam<br/>
	 * <br/>
	 * <b>Display Name</b>: Average Diameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.AvgDiam" field
	 */
	public void setViCellResultAvgDiam(Double value) {
		setField(VI_CELL_RESULT_AVG_DIAM, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_CELL_TYPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.CellType<br/>
	 * <br/>
	 * <b>Display Name</b>: Cell Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.CellType" field
	 */
	public String getViCellResultCellType() {
		return getField(VI_CELL_RESULT_CELL_TYPE);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_CELL_TYPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.CellType<br/>
	 * <br/>
	 * <b>Display Name</b>: Cell Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.CellType" field
	 */
	public void setViCellResultCellType(String value) {
		setField(VI_CELL_RESULT_CELL_TYPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "ViCellResult.CreatedBy" field
	 */
	public String getViCellResultCreatedBy() {
		return getField(VI_CELL_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "ViCellResult.DataRecordName" field
	 */
	public String getViCellResultDataRecordName() {
		return getField(VI_CELL_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "ViCellResult.DateCreated" field
	 */
	public Long getViCellResultDateCreated() {
		return getField(VI_CELL_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_DATE_TIME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.DateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.DateTime" field
	 */
	public Long getViCellResultDateTime() {
		return getField(VI_CELL_RESULT_DATE_TIME);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_DATE_TIME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.DateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.DateTime" field
	 */
	public void setViCellResultDateTime(Long value) {
		setField(VI_CELL_RESULT_DATE_TIME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_FILE_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.FileName<br/>
	 * <br/>
	 * <b>Display Name</b>: File Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.FileName" field
	 */
	public String getViCellResultFileName() {
		return getField(VI_CELL_RESULT_FILE_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_FILE_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.FileName<br/>
	 * <br/>
	 * <b>Display Name</b>: File Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.FileName" field
	 */
	public void setViCellResultFileName(String value) {
		setField(VI_CELL_RESULT_FILE_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_IMGS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.Imgs<br/>
	 * <br/>
	 * <b>Display Name</b>: Images<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.Imgs" field
	 */
	public Double getViCellResultImgs() {
		return getField(VI_CELL_RESULT_IMGS);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_IMGS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.Imgs<br/>
	 * <br/>
	 * <b>Display Name</b>: Images<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.Imgs" field
	 */
	public void setViCellResultImgs(Double value) {
		setField(VI_CELL_RESULT_IMGS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_MAX_DIAM} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.MaxDiam<br/>
	 * <br/>
	 * <b>Display Name</b>: Maxium Diameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.MaxDiam" field
	 */
	public Double getViCellResultMaxDiam() {
		return getField(VI_CELL_RESULT_MAX_DIAM);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_MAX_DIAM} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.MaxDiam<br/>
	 * <br/>
	 * <b>Display Name</b>: Maxium Diameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.MaxDiam" field
	 */
	public void setViCellResultMaxDiam(Double value) {
		setField(VI_CELL_RESULT_MAX_DIAM, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_MIN_CIR} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.MinCir<br/>
	 * <br/>
	 * <b>Display Name</b>: Minimum Circularity<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.MinCir" field
	 */
	public Double getViCellResultMinCir() {
		return getField(VI_CELL_RESULT_MIN_CIR);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_MIN_CIR} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.MinCir<br/>
	 * <br/>
	 * <b>Display Name</b>: Minimum Circularity<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.MinCir" field
	 */
	public void setViCellResultMinCir(Double value) {
		setField(VI_CELL_RESULT_MIN_CIR, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_MIN_DIAM} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.MinDiam<br/>
	 * <br/>
	 * <b>Display Name</b>: Minimum Diameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.MinDiam" field
	 */
	public Double getViCellResultMinDiam() {
		return getField(VI_CELL_RESULT_MIN_DIAM);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_MIN_DIAM} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.MinDiam<br/>
	 * <br/>
	 * <b>Display Name</b>: Minimum Diameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.MinDiam" field
	 */
	public void setViCellResultMinDiam(Double value) {
		setField(VI_CELL_RESULT_MIN_DIAM, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "ViCellResult.RecordId" field
	 */
	public Long getViCellResultRecordId() {
		return getField(VI_CELL_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "ViCellResult.RelatedParentRecordId" field
	 */
	public Long getViCellResultRelatedParentRecordId() {
		return getField(VI_CELL_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "ViCellResult.RelatedParentRecordId" field
	 */
	public void setViCellResultRelatedParentRecordId(Long value) {
		setField(VI_CELL_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_TOTAL_CELLS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.TotalCells<br/>
	 * <br/>
	 * <b>Display Name</b>: Total Cells<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.TotalCells" field
	 */
	public Double getViCellResultTotalCells() {
		return getField(VI_CELL_RESULT_TOTAL_CELLS);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_TOTAL_CELLS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.TotalCells<br/>
	 * <br/>
	 * <b>Display Name</b>: Total Cells<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.TotalCells" field
	 */
	public void setViCellResultTotalCells(Double value) {
		setField(VI_CELL_RESULT_TOTAL_CELLS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_TOTAL_CELLS_ML} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.TotalCellsMl<br/>
	 * <br/>
	 * <b>Display Name</b>: Total Cells/mL<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.TotalCellsMl" field
	 */
	public Double getViCellResultTotalCellsMl() {
		return getField(VI_CELL_RESULT_TOTAL_CELLS_ML);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_TOTAL_CELLS_ML} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.TotalCellsMl<br/>
	 * <br/>
	 * <b>Display Name</b>: Total Cells/mL<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.TotalCellsMl" field
	 */
	public void setViCellResultTotalCellsMl(Double value) {
		setField(VI_CELL_RESULT_TOTAL_CELLS_ML, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "ViCellResult.VeloxLastModifiedBy" field
	 */
	public String getViCellResultVeloxLastModifiedBy() {
		return getField(VI_CELL_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "ViCellResult.VeloxLastModifiedDate" field
	 */
	public Long getViCellResultVeloxLastModifiedDate() {
		return getField(VI_CELL_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_VIABILITY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.Viability<br/>
	 * <br/>
	 * <b>Display Name</b>: % Viability<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.Viability" field
	 */
	public Double getViCellResultViability() {
		return getField(VI_CELL_RESULT_VIABILITY);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_VIABILITY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.Viability<br/>
	 * <br/>
	 * <b>Display Name</b>: % Viability<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.Viability" field
	 */
	public void setViCellResultViability(Double value) {
		setField(VI_CELL_RESULT_VIABILITY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_VIABLE_CELLS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.ViableCells<br/>
	 * <br/>
	 * <b>Display Name</b>: Viable Cells<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.ViableCells" field
	 */
	public Double getViCellResultViableCells() {
		return getField(VI_CELL_RESULT_VIABLE_CELLS);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_VIABLE_CELLS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.ViableCells<br/>
	 * <br/>
	 * <b>Display Name</b>: Viable Cells<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.ViableCells" field
	 */
	public void setViCellResultViableCells(Double value) {
		setField(VI_CELL_RESULT_VIABLE_CELLS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VI_CELL_RESULT_VIABLE_CELLS_ML} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.ViableCellsMl<br/>
	 * <br/>
	 * <b>Display Name</b>: Viable Cells/mL<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ViCellResult.ViableCellsMl" field
	 */
	public Double getViCellResultViableCellsMl() {
		return getField(VI_CELL_RESULT_VIABLE_CELLS_ML);
	}
	
	/**
	 * Sets the value stored on the {@link #VI_CELL_RESULT_VIABLE_CELLS_ML} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViCellResult.ViableCellsMl<br/>
	 * <br/>
	 * <b>Display Name</b>: Viable Cells/mL<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ViCellResult.ViableCellsMl" field
	 */
	public void setViCellResultViableCellsMl(Double value) {
		setField(VI_CELL_RESULT_VIABLE_CELLS_ML, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VII_A_7_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "ViiA7Result.CreatedBy" field
	 */
	public String getViiA7ResultCreatedBy() {
		return getField(VII_A_7_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VII_A_7_RESULT_CT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.Ct<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct<br/>
	 * <br/>
	 * <b>Description</b>: The Ct value for this result
	 * 
	 * @return the value stored on the "ViiA7Result.Ct" field
	 */
	public Double getViiA7ResultCt() {
		return getField(VII_A_7_RESULT_CT);
	}
	
	/**
	 * Sets the value stored on the {@link #VII_A_7_RESULT_CT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.Ct<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct<br/>
	 * <br/>
	 * <b>Description</b>: The Ct value for this result
	 * 
	 * @param value The value to set on the "ViiA7Result.Ct" field
	 */
	public void setViiA7ResultCt(Double value) {
		setField(VII_A_7_RESULT_CT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VII_A_7_RESULT_CT_MEAN} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.CtMean<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct Mean<br/>
	 * <br/>
	 * <b>Description</b>: The Ct mean value for this result
	 * 
	 * @return the value stored on the "ViiA7Result.CtMean" field
	 */
	public Double getViiA7ResultCtMean() {
		return getField(VII_A_7_RESULT_CT_MEAN);
	}
	
	/**
	 * Sets the value stored on the {@link #VII_A_7_RESULT_CT_MEAN} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.CtMean<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct Mean<br/>
	 * <br/>
	 * <b>Description</b>: The Ct mean value for this result
	 * 
	 * @param value The value to set on the "ViiA7Result.CtMean" field
	 */
	public void setViiA7ResultCtMean(Double value) {
		setField(VII_A_7_RESULT_CT_MEAN, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VII_A_7_RESULT_CT_SD} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.CtSD<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct SD<br/>
	 * <br/>
	 * <b>Description</b>: The Ct SD value for this result
	 * 
	 * @return the value stored on the "ViiA7Result.CtSD" field
	 */
	public Double getViiA7ResultCtSD() {
		return getField(VII_A_7_RESULT_CT_SD);
	}
	
	/**
	 * Sets the value stored on the {@link #VII_A_7_RESULT_CT_SD} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.CtSD<br/>
	 * <br/>
	 * <b>Display Name</b>: Ct SD<br/>
	 * <br/>
	 * <b>Description</b>: The Ct SD value for this result
	 * 
	 * @param value The value to set on the "ViiA7Result.CtSD" field
	 */
	public void setViiA7ResultCtSD(Double value) {
		setField(VII_A_7_RESULT_CT_SD, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VII_A_7_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "ViiA7Result.DataRecordName" field
	 */
	public String getViiA7ResultDataRecordName() {
		return getField(VII_A_7_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VII_A_7_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "ViiA7Result.DateCreated" field
	 */
	public Long getViiA7ResultDateCreated() {
		return getField(VII_A_7_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VII_A_7_RESULT_QUANTITY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.Quantity<br/>
	 * <br/>
	 * <b>Display Name</b>: Quantity<br/>
	 * <br/>
	 * <b>Description</b>: The quantity value for this result
	 * 
	 * @return the value stored on the "ViiA7Result.Quantity" field
	 */
	public Double getViiA7ResultQuantity() {
		return getField(VII_A_7_RESULT_QUANTITY);
	}
	
	/**
	 * Sets the value stored on the {@link #VII_A_7_RESULT_QUANTITY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.Quantity<br/>
	 * <br/>
	 * <b>Display Name</b>: Quantity<br/>
	 * <br/>
	 * <b>Description</b>: The quantity value for this result
	 * 
	 * @param value The value to set on the "ViiA7Result.Quantity" field
	 */
	public void setViiA7ResultQuantity(Double value) {
		setField(VII_A_7_RESULT_QUANTITY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VII_A_7_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "ViiA7Result.RecordId" field
	 */
	public Long getViiA7ResultRecordId() {
		return getField(VII_A_7_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VII_A_7_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "ViiA7Result.RelatedParentRecordId" field
	 */
	public Long getViiA7ResultRelatedParentRecordId() {
		return getField(VII_A_7_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #VII_A_7_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "ViiA7Result.RelatedParentRecordId" field
	 */
	public void setViiA7ResultRelatedParentRecordId(Long value) {
		setField(VII_A_7_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VII_A_7_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "ViiA7Result.VeloxLastModifiedBy" field
	 */
	public String getViiA7ResultVeloxLastModifiedBy() {
		return getField(VII_A_7_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VII_A_7_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ViiA7Result.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "ViiA7Result.VeloxLastModifiedDate" field
	 */
	public Long getViiA7ResultVeloxLastModifiedDate() {
		return getField(VII_A_7_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #WELL_POSITION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: WellPosition<br/>
	 * <br/>
	 * <b>Display Name</b>: Well Position<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "WellPosition" field
	 */
	public String getWellPosition() {
		return getField(WELL_POSITION);
	}
	
	/**
	 * Sets the value stored on the {@link #WELL_POSITION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: WellPosition<br/>
	 * <br/>
	 * <b>Display Name</b>: Well Position<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "WellPosition" field
	 */
	public void setWellPosition(String value) {
		setField(WELL_POSITION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #N_COUNTER_RESULT_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: nCounterResult.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "nCounterResult.CreatedBy" field
	 */
	public String getnCounterResultCreatedBy() {
		return getField(N_COUNTER_RESULT_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #N_COUNTER_RESULT_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: nCounterResult.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "nCounterResult.DataRecordName" field
	 */
	public String getnCounterResultDataRecordName() {
		return getField(N_COUNTER_RESULT_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #N_COUNTER_RESULT_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: nCounterResult.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "nCounterResult.DateCreated" field
	 */
	public Long getnCounterResultDateCreated() {
		return getField(N_COUNTER_RESULT_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #N_COUNTER_RESULT_PROBE_COUNT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: nCounterResult.ProbeCount<br/>
	 * <br/>
	 * <b>Display Name</b>: Probe Count<br/>
	 * <br/>
	 * <b>Description</b>: The probe count result from the nCounter instrument
	 * 
	 * @return the value stored on the "nCounterResult.ProbeCount" field
	 */
	public Double getnCounterResultProbeCount() {
		return getField(N_COUNTER_RESULT_PROBE_COUNT);
	}
	
	/**
	 * Sets the value stored on the {@link #N_COUNTER_RESULT_PROBE_COUNT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: nCounterResult.ProbeCount<br/>
	 * <br/>
	 * <b>Display Name</b>: Probe Count<br/>
	 * <br/>
	 * <b>Description</b>: The probe count result from the nCounter instrument
	 * 
	 * @param value The value to set on the "nCounterResult.ProbeCount" field
	 */
	public void setnCounterResultProbeCount(Double value) {
		setField(N_COUNTER_RESULT_PROBE_COUNT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #N_COUNTER_RESULT_PROBE_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: nCounterResult.ProbeName<br/>
	 * <br/>
	 * <b>Display Name</b>: Probe Name<br/>
	 * <br/>
	 * <b>Description</b>: The probe name result from the nCounter instrument
	 * 
	 * @return the value stored on the "nCounterResult.ProbeName" field
	 */
	public String getnCounterResultProbeName() {
		return getField(N_COUNTER_RESULT_PROBE_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #N_COUNTER_RESULT_PROBE_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: nCounterResult.ProbeName<br/>
	 * <br/>
	 * <b>Display Name</b>: Probe Name<br/>
	 * <br/>
	 * <b>Description</b>: The probe name result from the nCounter instrument
	 * 
	 * @param value The value to set on the "nCounterResult.ProbeName" field
	 */
	public void setnCounterResultProbeName(String value) {
		setField(N_COUNTER_RESULT_PROBE_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #N_COUNTER_RESULT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: nCounterResult.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "nCounterResult.RecordId" field
	 */
	public Long getnCounterResultRecordId() {
		return getField(N_COUNTER_RESULT_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #N_COUNTER_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: nCounterResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @return the value stored on the "nCounterResult.RelatedParentRecordId" field
	 */
	public Long getnCounterResultRelatedParentRecordId() {
		return getField(N_COUNTER_RESULT_RELATED_PARENT_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #N_COUNTER_RESULT_RELATED_PARENT_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: nCounterResult.RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "nCounterResult.RelatedParentRecordId" field
	 */
	public void setnCounterResultRelatedParentRecordId(Long value) {
		setField(N_COUNTER_RESULT_RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #N_COUNTER_RESULT_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: nCounterResult.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "nCounterResult.VeloxLastModifiedBy" field
	 */
	public String getnCounterResultVeloxLastModifiedBy() {
		return getField(N_COUNTER_RESULT_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #N_COUNTER_RESULT_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: nCounterResult.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "nCounterResult.VeloxLastModifiedDate" field
	 */
	public Long getnCounterResultVeloxLastModifiedDate() {
		return getField(N_COUNTER_RESULT_VELOX_LAST_MODIFIED_DATE);
	}
}
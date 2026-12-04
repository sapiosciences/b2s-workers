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
 * Automatically generated class for: MSD Result
 */
@ExemplarDataTypeModel(dataTypeName="MsdResult")
public class MsdResultModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "MsdResult";

	/**
	 * <b>Data Field Name</b>: Algorithm<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ALGORITHM = "Algorithm";

	/**
	 * <b>Data Field Name</b>: AlgorithmParamCalcAsymFactor<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. AsymmetryFactor<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ALGORITHM_PARAM_CALC_ASYM_FACTOR = "AlgorithmParamCalcAsymFactor";

	/**
	 * <b>Data Field Name</b>: AlgorithmParamCalcBottom<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Bottom<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ALGORITHM_PARAM_CALC_BOTTOM = "AlgorithmParamCalcBottom";

	/**
	 * <b>Data Field Name</b>: AlgorithmParamCalcHillSlope<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. HillSlope<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ALGORITHM_PARAM_CALC_HILL_SLOPE = "AlgorithmParamCalcHillSlope";

	/**
	 * <b>Data Field Name</b>: AlgorithmParamCalcMidPoint<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. MidPoint<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ALGORITHM_PARAM_CALC_MID_POINT = "AlgorithmParamCalcMidPoint";

	/**
	 * <b>Data Field Name</b>: AlgorithmParamCalcTop<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Top<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ALGORITHM_PARAM_CALC_TOP = "AlgorithmParamCalcTop";

	/**
	 * <b>Data Field Name</b>: AlgorithmParamCalcYInt<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Y intercept<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ALGORITHM_PARAM_CALC_YINT = "AlgorithmParamCalcYInt";

	/**
	 * <b>Data Field Name</b>: AlgorithmParameterWeighting<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Weighting<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ALGORITHM_PARAMETER_WEIGHTING = "AlgorithmParameterWeighting";

	/**
	 * <b>Data Field Name</b>: Assay<br/>
	 * <br/>
	 * <b>Display Name</b>: Assay<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ASSAY = "Assay";

	/**
	 * <b>Data Field Name</b>: BackFitCurve<br/>
	 * <br/>
	 * <b>Display Name</b>: Back Fit Curve<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String BACK_FIT_CURVE = "BackFitCurve";

	/**
	 * <b>Data Field Name</b>: CV<br/>
	 * <br/>
	 * <b>Display Name</b>: CV<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String CV = "CV";

	/**
	 * <b>Data Field Name</b>: CalcConcCV<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Conc. CV<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String CALC_CONC_CV = "CalcConcCV";

	/**
	 * <b>Data Field Name</b>: CalcConcMean<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Conc. Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String CALC_CONC_MEAN = "CalcConcMean";

	/**
	 * <b>Data Field Name</b>: CalcConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String CALC_CONCENTRATION = "CalcConcentration";

	/**
	 * <b>Data Field Name</b>: Concentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String CONCENTRATION = "Concentration";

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
	 * <b>Data Field Name</b>: DetectionLimitsBotOfRangeParam<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Bottom of Range Parameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DETECTION_LIMITS_BOT_OF_RANGE_PARAM = "DetectionLimitsBotOfRangeParam";

	/**
	 * <b>Data Field Name</b>: DetectionLimitsBotOfRangeType<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Bottom of Range Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DETECTION_LIMITS_BOT_OF_RANGE_TYPE = "DetectionLimitsBotOfRangeType";

	/**
	 * <b>Data Field Name</b>: DetectionLimitsCalcHigh<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Calc. High<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DETECTION_LIMITS_CALC_HIGH = "DetectionLimitsCalcHigh";

	/**
	 * <b>Data Field Name</b>: DetectionLimitsCalcLow<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Calc. Low<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DETECTION_LIMITS_CALC_LOW = "DetectionLimitsCalcLow";

	/**
	 * <b>Data Field Name</b>: DetectionLimitsTopOfRangeParam<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Top of Range Parameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DETECTION_LIMITS_TOP_OF_RANGE_PARAM = "DetectionLimitsTopOfRangeParam";

	/**
	 * <b>Data Field Name</b>: DetectionLimitsTopOfRangeType<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Top of Range Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DETECTION_LIMITS_TOP_OF_RANGE_TYPE = "DetectionLimitsTopOfRangeType";

	/**
	 * <b>Data Field Name</b>: DetectionRange<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Range<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DETECTION_RANGE = "DetectionRange";

	/**
	 * <b>Data Field Name</b>: Dilution<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DILUTION = "Dilution";

	/**
	 * <b>Data Field Name</b>: Excluded<br/>
	 * <br/>
	 * <b>Display Name</b>: Excluded<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String EXCLUDED = "Excluded";

	/**
	 * <b>Data Field Name</b>: FitStatisticRSquared<br/>
	 * <br/>
	 * <b>Display Name</b>: Fit Statistic: R Squared<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FIT_STATISTIC_RSQUARED = "FitStatisticRSquared";

	/**
	 * <b>Data Field Name</b>: Mean<br/>
	 * <br/>
	 * <b>Display Name</b>: Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MEAN = "Mean";

	/**
	 * <b>Data Field Name</b>: PercentRecovery<br/>
	 * <br/>
	 * <b>Display Name</b>: % Recovery<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String PERCENT_RECOVERY = "PercentRecovery";

	/**
	 * <b>Data Field Name</b>: PercentRecoveryMean<br/>
	 * <br/>
	 * <b>Display Name</b>: % Recovery Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String PERCENT_RECOVERY_MEAN = "PercentRecoveryMean";

	/**
	 * <b>Data Field Name</b>: PlateName<br/>
	 * <br/>
	 * <b>Display Name</b>: Plate Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String PLATE_NAME = "PlateName";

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
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 */
	public static final String RELATED_PARENT_RECORD_ID = "RelatedParentRecordId";

	/**
	 * <b>Data Field Name</b>: Sample<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SAMPLE = "Sample";

	/**
	 * <b>Data Field Name</b>: SampleDescription<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Description<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SAMPLE_DESCRIPTION = "SampleDescription";

	/**
	 * <b>Data Field Name</b>: SampleGroup<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Group<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SAMPLE_GROUP = "SampleGroup";

	/**
	 * <b>Data Field Name</b>: SignalValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Signal<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SIGNAL_VALUE = "SignalValue";

	/**
	 * <b>Data Field Name</b>: Spot<br/>
	 * <br/>
	 * <b>Display Name</b>: Spot<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SPOT = "Spot";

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
	 * <b>Data Field Name</b>: Well<br/>
	 * <br/>
	 * <b>Display Name</b>: Well<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String WELL = "Well";

	protected MsdResultModel(RecordModel backingModel) {
		super(backingModel);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ALGORITHM} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Algorithm<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Algorithm" field
	 */
	public String getAlgorithm() {
		return getField(ALGORITHM);
	}
	
	/**
	 * Sets the value stored on the {@link #ALGORITHM} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Algorithm<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Algorithm" field
	 */
	public void setAlgorithm(String value) {
		setField(ALGORITHM, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ALGORITHM_PARAM_CALC_ASYM_FACTOR} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParamCalcAsymFactor<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. AsymmetryFactor<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "AlgorithmParamCalcAsymFactor" field
	 */
	public Double getAlgorithmParamCalcAsymFactor() {
		return getField(ALGORITHM_PARAM_CALC_ASYM_FACTOR);
	}
	
	/**
	 * Sets the value stored on the {@link #ALGORITHM_PARAM_CALC_ASYM_FACTOR} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParamCalcAsymFactor<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. AsymmetryFactor<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "AlgorithmParamCalcAsymFactor" field
	 */
	public void setAlgorithmParamCalcAsymFactor(Double value) {
		setField(ALGORITHM_PARAM_CALC_ASYM_FACTOR, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ALGORITHM_PARAM_CALC_BOTTOM} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParamCalcBottom<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Bottom<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "AlgorithmParamCalcBottom" field
	 */
	public Double getAlgorithmParamCalcBottom() {
		return getField(ALGORITHM_PARAM_CALC_BOTTOM);
	}
	
	/**
	 * Sets the value stored on the {@link #ALGORITHM_PARAM_CALC_BOTTOM} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParamCalcBottom<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Bottom<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "AlgorithmParamCalcBottom" field
	 */
	public void setAlgorithmParamCalcBottom(Double value) {
		setField(ALGORITHM_PARAM_CALC_BOTTOM, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ALGORITHM_PARAM_CALC_HILL_SLOPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParamCalcHillSlope<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. HillSlope<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "AlgorithmParamCalcHillSlope" field
	 */
	public Double getAlgorithmParamCalcHillSlope() {
		return getField(ALGORITHM_PARAM_CALC_HILL_SLOPE);
	}
	
	/**
	 * Sets the value stored on the {@link #ALGORITHM_PARAM_CALC_HILL_SLOPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParamCalcHillSlope<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. HillSlope<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "AlgorithmParamCalcHillSlope" field
	 */
	public void setAlgorithmParamCalcHillSlope(Double value) {
		setField(ALGORITHM_PARAM_CALC_HILL_SLOPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ALGORITHM_PARAM_CALC_MID_POINT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParamCalcMidPoint<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. MidPoint<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "AlgorithmParamCalcMidPoint" field
	 */
	public Double getAlgorithmParamCalcMidPoint() {
		return getField(ALGORITHM_PARAM_CALC_MID_POINT);
	}
	
	/**
	 * Sets the value stored on the {@link #ALGORITHM_PARAM_CALC_MID_POINT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParamCalcMidPoint<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. MidPoint<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "AlgorithmParamCalcMidPoint" field
	 */
	public void setAlgorithmParamCalcMidPoint(Double value) {
		setField(ALGORITHM_PARAM_CALC_MID_POINT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ALGORITHM_PARAM_CALC_TOP} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParamCalcTop<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Top<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "AlgorithmParamCalcTop" field
	 */
	public Double getAlgorithmParamCalcTop() {
		return getField(ALGORITHM_PARAM_CALC_TOP);
	}
	
	/**
	 * Sets the value stored on the {@link #ALGORITHM_PARAM_CALC_TOP} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParamCalcTop<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Top<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "AlgorithmParamCalcTop" field
	 */
	public void setAlgorithmParamCalcTop(Double value) {
		setField(ALGORITHM_PARAM_CALC_TOP, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ALGORITHM_PARAM_CALC_YINT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParamCalcYInt<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Y intercept<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "AlgorithmParamCalcYInt" field
	 */
	public Double getAlgorithmParamCalcYInt() {
		return getField(ALGORITHM_PARAM_CALC_YINT);
	}
	
	/**
	 * Sets the value stored on the {@link #ALGORITHM_PARAM_CALC_YINT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParamCalcYInt<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Calc. Y intercept<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "AlgorithmParamCalcYInt" field
	 */
	public void setAlgorithmParamCalcYInt(Double value) {
		setField(ALGORITHM_PARAM_CALC_YINT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ALGORITHM_PARAMETER_WEIGHTING} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParameterWeighting<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Weighting<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "AlgorithmParameterWeighting" field
	 */
	public String getAlgorithmParameterWeighting() {
		return getField(ALGORITHM_PARAMETER_WEIGHTING);
	}
	
	/**
	 * Sets the value stored on the {@link #ALGORITHM_PARAMETER_WEIGHTING} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AlgorithmParameterWeighting<br/>
	 * <br/>
	 * <b>Display Name</b>: Algorithm Parameter: Weighting<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "AlgorithmParameterWeighting" field
	 */
	public void setAlgorithmParameterWeighting(String value) {
		setField(ALGORITHM_PARAMETER_WEIGHTING, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ASSAY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Assay<br/>
	 * <br/>
	 * <b>Display Name</b>: Assay<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Assay" field
	 */
	public String getAssay() {
		return getField(ASSAY);
	}
	
	/**
	 * Sets the value stored on the {@link #ASSAY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Assay<br/>
	 * <br/>
	 * <b>Display Name</b>: Assay<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Assay" field
	 */
	public void setAssay(String value) {
		setField(ASSAY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #BACK_FIT_CURVE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BackFitCurve<br/>
	 * <br/>
	 * <b>Display Name</b>: Back Fit Curve<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "BackFitCurve" field
	 */
	public String getBackFitCurve() {
		return getField(BACK_FIT_CURVE);
	}
	
	/**
	 * Sets the value stored on the {@link #BACK_FIT_CURVE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: BackFitCurve<br/>
	 * <br/>
	 * <b>Display Name</b>: Back Fit Curve<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "BackFitCurve" field
	 */
	public void setBackFitCurve(String value) {
		setField(BACK_FIT_CURVE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #CV} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CV<br/>
	 * <br/>
	 * <b>Display Name</b>: CV<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "CV" field
	 */
	public Double getCV() {
		return getField(CV);
	}
	
	/**
	 * Sets the value stored on the {@link #CV} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CV<br/>
	 * <br/>
	 * <b>Display Name</b>: CV<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "CV" field
	 */
	public void setCV(Double value) {
		setField(CV, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #CALC_CONC_CV} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CalcConcCV<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Conc. CV<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "CalcConcCV" field
	 */
	public Double getCalcConcCV() {
		return getField(CALC_CONC_CV);
	}
	
	/**
	 * Sets the value stored on the {@link #CALC_CONC_CV} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CalcConcCV<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Conc. CV<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "CalcConcCV" field
	 */
	public void setCalcConcCV(Double value) {
		setField(CALC_CONC_CV, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #CALC_CONC_MEAN} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CalcConcMean<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Conc. Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "CalcConcMean" field
	 */
	public Double getCalcConcMean() {
		return getField(CALC_CONC_MEAN);
	}
	
	/**
	 * Sets the value stored on the {@link #CALC_CONC_MEAN} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CalcConcMean<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Conc. Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "CalcConcMean" field
	 */
	public void setCalcConcMean(Double value) {
		setField(CALC_CONC_MEAN, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #CALC_CONCENTRATION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CalcConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "CalcConcentration" field
	 */
	public Double getCalcConcentration() {
		return getField(CALC_CONCENTRATION);
	}
	
	/**
	 * Sets the value stored on the {@link #CALC_CONCENTRATION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CalcConcentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Calc. Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "CalcConcentration" field
	 */
	public void setCalcConcentration(Double value) {
		setField(CALC_CONCENTRATION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #CONCENTRATION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Concentration<br/>
	 * <br/>
	 * <b>Display Name</b>: Concentration<br/>
	 * <br/>
	 * <b>Description</b>: No Description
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
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Concentration" field
	 */
	public void setConcentration(Double value) {
		setField(CONCENTRATION, value);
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
	 * Retrieves the value stored on the {@link #DETECTION_LIMITS_BOT_OF_RANGE_PARAM} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionLimitsBotOfRangeParam<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Bottom of Range Parameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "DetectionLimitsBotOfRangeParam" field
	 */
	public Double getDetectionLimitsBotOfRangeParam() {
		return getField(DETECTION_LIMITS_BOT_OF_RANGE_PARAM);
	}
	
	/**
	 * Sets the value stored on the {@link #DETECTION_LIMITS_BOT_OF_RANGE_PARAM} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionLimitsBotOfRangeParam<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Bottom of Range Parameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "DetectionLimitsBotOfRangeParam" field
	 */
	public void setDetectionLimitsBotOfRangeParam(Double value) {
		setField(DETECTION_LIMITS_BOT_OF_RANGE_PARAM, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DETECTION_LIMITS_BOT_OF_RANGE_TYPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionLimitsBotOfRangeType<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Bottom of Range Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "DetectionLimitsBotOfRangeType" field
	 */
	public String getDetectionLimitsBotOfRangeType() {
		return getField(DETECTION_LIMITS_BOT_OF_RANGE_TYPE);
	}
	
	/**
	 * Sets the value stored on the {@link #DETECTION_LIMITS_BOT_OF_RANGE_TYPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionLimitsBotOfRangeType<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Bottom of Range Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "DetectionLimitsBotOfRangeType" field
	 */
	public void setDetectionLimitsBotOfRangeType(String value) {
		setField(DETECTION_LIMITS_BOT_OF_RANGE_TYPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DETECTION_LIMITS_CALC_HIGH} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionLimitsCalcHigh<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Calc. High<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "DetectionLimitsCalcHigh" field
	 */
	public Double getDetectionLimitsCalcHigh() {
		return getField(DETECTION_LIMITS_CALC_HIGH);
	}
	
	/**
	 * Sets the value stored on the {@link #DETECTION_LIMITS_CALC_HIGH} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionLimitsCalcHigh<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Calc. High<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "DetectionLimitsCalcHigh" field
	 */
	public void setDetectionLimitsCalcHigh(Double value) {
		setField(DETECTION_LIMITS_CALC_HIGH, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DETECTION_LIMITS_CALC_LOW} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionLimitsCalcLow<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Calc. Low<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "DetectionLimitsCalcLow" field
	 */
	public Double getDetectionLimitsCalcLow() {
		return getField(DETECTION_LIMITS_CALC_LOW);
	}
	
	/**
	 * Sets the value stored on the {@link #DETECTION_LIMITS_CALC_LOW} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionLimitsCalcLow<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Calc. Low<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "DetectionLimitsCalcLow" field
	 */
	public void setDetectionLimitsCalcLow(Double value) {
		setField(DETECTION_LIMITS_CALC_LOW, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DETECTION_LIMITS_TOP_OF_RANGE_PARAM} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionLimitsTopOfRangeParam<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Top of Range Parameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "DetectionLimitsTopOfRangeParam" field
	 */
	public Double getDetectionLimitsTopOfRangeParam() {
		return getField(DETECTION_LIMITS_TOP_OF_RANGE_PARAM);
	}
	
	/**
	 * Sets the value stored on the {@link #DETECTION_LIMITS_TOP_OF_RANGE_PARAM} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionLimitsTopOfRangeParam<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Top of Range Parameter<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "DetectionLimitsTopOfRangeParam" field
	 */
	public void setDetectionLimitsTopOfRangeParam(Double value) {
		setField(DETECTION_LIMITS_TOP_OF_RANGE_PARAM, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DETECTION_LIMITS_TOP_OF_RANGE_TYPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionLimitsTopOfRangeType<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Top of Range Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "DetectionLimitsTopOfRangeType" field
	 */
	public String getDetectionLimitsTopOfRangeType() {
		return getField(DETECTION_LIMITS_TOP_OF_RANGE_TYPE);
	}
	
	/**
	 * Sets the value stored on the {@link #DETECTION_LIMITS_TOP_OF_RANGE_TYPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionLimitsTopOfRangeType<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Limits: Top of Range Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "DetectionLimitsTopOfRangeType" field
	 */
	public void setDetectionLimitsTopOfRangeType(String value) {
		setField(DETECTION_LIMITS_TOP_OF_RANGE_TYPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DETECTION_RANGE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionRange<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Range<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "DetectionRange" field
	 */
	public String getDetectionRange() {
		return getField(DETECTION_RANGE);
	}
	
	/**
	 * Sets the value stored on the {@link #DETECTION_RANGE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DetectionRange<br/>
	 * <br/>
	 * <b>Display Name</b>: Detection Range<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "DetectionRange" field
	 */
	public void setDetectionRange(String value) {
		setField(DETECTION_RANGE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DILUTION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Dilution<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Dilution" field
	 */
	public Double getDilution() {
		return getField(DILUTION);
	}
	
	/**
	 * Sets the value stored on the {@link #DILUTION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Dilution<br/>
	 * <br/>
	 * <b>Display Name</b>: Dilution<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Dilution" field
	 */
	public void setDilution(Double value) {
		setField(DILUTION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EXCLUDED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Excluded<br/>
	 * <br/>
	 * <b>Display Name</b>: Excluded<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Excluded" field
	 */
	public String getExcluded() {
		return getField(EXCLUDED);
	}
	
	/**
	 * Sets the value stored on the {@link #EXCLUDED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Excluded<br/>
	 * <br/>
	 * <b>Display Name</b>: Excluded<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Excluded" field
	 */
	public void setExcluded(String value) {
		setField(EXCLUDED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FIT_STATISTIC_RSQUARED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FitStatisticRSquared<br/>
	 * <br/>
	 * <b>Display Name</b>: Fit Statistic: R Squared<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FitStatisticRSquared" field
	 */
	public Double getFitStatisticRSquared() {
		return getField(FIT_STATISTIC_RSQUARED);
	}
	
	/**
	 * Sets the value stored on the {@link #FIT_STATISTIC_RSQUARED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FitStatisticRSquared<br/>
	 * <br/>
	 * <b>Display Name</b>: Fit Statistic: R Squared<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FitStatisticRSquared" field
	 */
	public void setFitStatisticRSquared(Double value) {
		setField(FIT_STATISTIC_RSQUARED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MEAN} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Mean<br/>
	 * <br/>
	 * <b>Display Name</b>: Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Mean" field
	 */
	public Double getMean() {
		return getField(MEAN);
	}
	
	/**
	 * Sets the value stored on the {@link #MEAN} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Mean<br/>
	 * <br/>
	 * <b>Display Name</b>: Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Mean" field
	 */
	public void setMean(Double value) {
		setField(MEAN, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #PERCENT_RECOVERY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PercentRecovery<br/>
	 * <br/>
	 * <b>Display Name</b>: % Recovery<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "PercentRecovery" field
	 */
	public Double getPercentRecovery() {
		return getField(PERCENT_RECOVERY);
	}
	
	/**
	 * Sets the value stored on the {@link #PERCENT_RECOVERY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PercentRecovery<br/>
	 * <br/>
	 * <b>Display Name</b>: % Recovery<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "PercentRecovery" field
	 */
	public void setPercentRecovery(Double value) {
		setField(PERCENT_RECOVERY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #PERCENT_RECOVERY_MEAN} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PercentRecoveryMean<br/>
	 * <br/>
	 * <b>Display Name</b>: % Recovery Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "PercentRecoveryMean" field
	 */
	public Double getPercentRecoveryMean() {
		return getField(PERCENT_RECOVERY_MEAN);
	}
	
	/**
	 * Sets the value stored on the {@link #PERCENT_RECOVERY_MEAN} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PercentRecoveryMean<br/>
	 * <br/>
	 * <b>Display Name</b>: % Recovery Mean<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "PercentRecoveryMean" field
	 */
	public void setPercentRecoveryMean(Double value) {
		setField(PERCENT_RECOVERY_MEAN, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #PLATE_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PlateName<br/>
	 * <br/>
	 * <b>Display Name</b>: Plate Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "PlateName" field
	 */
	public String getPlateName() {
		return getField(PLATE_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #PLATE_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PlateName<br/>
	 * <br/>
	 * <b>Display Name</b>: Plate Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "PlateName" field
	 */
	public void setPlateName(String value) {
		setField(PLATE_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #RELATED_PARENT_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RelatedParentRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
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
	 * <b>Display Name</b>: Linked Parent Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The Record ID of the parent Data Record that is above this High-Volume data record.
	 * 
	 * @param value The value to set on the "RelatedParentRecordId" field
	 */
	public void setRelatedParentRecordId(Long value) {
		setField(RELATED_PARENT_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SAMPLE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Sample<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Sample" field
	 */
	public String getSample() {
		return getField(SAMPLE);
	}
	
	/**
	 * Sets the value stored on the {@link #SAMPLE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Sample<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Sample" field
	 */
	public void setSample(String value) {
		setField(SAMPLE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SAMPLE_DESCRIPTION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SampleDescription<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Description<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "SampleDescription" field
	 */
	public String getSampleDescription() {
		return getField(SAMPLE_DESCRIPTION);
	}
	
	/**
	 * Sets the value stored on the {@link #SAMPLE_DESCRIPTION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SampleDescription<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Description<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "SampleDescription" field
	 */
	public void setSampleDescription(String value) {
		setField(SAMPLE_DESCRIPTION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SAMPLE_GROUP} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SampleGroup<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Group<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "SampleGroup" field
	 */
	public String getSampleGroup() {
		return getField(SAMPLE_GROUP);
	}
	
	/**
	 * Sets the value stored on the {@link #SAMPLE_GROUP} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SampleGroup<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Group<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "SampleGroup" field
	 */
	public void setSampleGroup(String value) {
		setField(SAMPLE_GROUP, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SIGNAL_VALUE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SignalValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Signal<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "SignalValue" field
	 */
	public Double getSignalValue() {
		return getField(SIGNAL_VALUE);
	}
	
	/**
	 * Sets the value stored on the {@link #SIGNAL_VALUE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SignalValue<br/>
	 * <br/>
	 * <b>Display Name</b>: Signal<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "SignalValue" field
	 */
	public void setSignalValue(Double value) {
		setField(SIGNAL_VALUE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SPOT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Spot<br/>
	 * <br/>
	 * <b>Display Name</b>: Spot<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Spot" field
	 */
	public String getSpot() {
		return getField(SPOT);
	}
	
	/**
	 * Sets the value stored on the {@link #SPOT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Spot<br/>
	 * <br/>
	 * <b>Display Name</b>: Spot<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Spot" field
	 */
	public void setSpot(String value) {
		setField(SPOT, value);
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
	 * Retrieves the value stored on the {@link #WELL} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Well<br/>
	 * <br/>
	 * <b>Display Name</b>: Well<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Well" field
	 */
	public String getWell() {
		return getField(WELL);
	}
	
	/**
	 * Sets the value stored on the {@link #WELL} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Well<br/>
	 * <br/>
	 * <b>Display Name</b>: Well<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Well" field
	 */
	public void setWell(String value) {
		setField(WELL, value);
	}
}
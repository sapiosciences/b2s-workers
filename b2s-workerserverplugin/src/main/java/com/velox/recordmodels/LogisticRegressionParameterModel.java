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

/**
 * Automatically generated class for: Logistic Regression Parameter
 */
@ExemplarDataTypeModel(dataTypeName="LogisticRegressionParameter")
public class LogisticRegressionParameterModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "LogisticRegressionParameter";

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
	 * <b>Data Field Name</b>: LogisticAsymmetry<br/>
	 * <br/>
	 * <b>Display Name</b>: Asymmetry (5P only)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LOGISTIC_ASYMMETRY = "LogisticAsymmetry";

	/**
	 * <b>Data Field Name</b>: LogisticBottom<br/>
	 * <br/>
	 * <b>Display Name</b>: Bottom<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LOGISTIC_BOTTOM = "LogisticBottom";

	/**
	 * <b>Data Field Name</b>: LogisticICEC50<br/>
	 * <br/>
	 * <b>Display Name</b>: IC50/EC50<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LOGISTIC_ICEC_50 = "LogisticICEC50";

	/**
	 * <b>Data Field Name</b>: LogisticSlope<br/>
	 * <br/>
	 * <b>Display Name</b>: Slope<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LOGISTIC_SLOPE = "LogisticSlope";

	/**
	 * <b>Data Field Name</b>: LogisticTop<br/>
	 * <br/>
	 * <b>Display Name</b>: Top<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String LOGISTIC_TOP = "LogisticTop";

	/**
	 * <b>Data Field Name</b>: RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String RECORD_ID = "RecordId";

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

	protected LogisticRegressionParameterModel(RecordModel backingModel) {
		super(backingModel);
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
	 * Retrieves the value stored on the {@link #LOGISTIC_ASYMMETRY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LogisticAsymmetry<br/>
	 * <br/>
	 * <b>Display Name</b>: Asymmetry (5P only)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LogisticAsymmetry" field
	 */
	public Double getLogisticAsymmetry() {
		return getField(LOGISTIC_ASYMMETRY);
	}
	
	/**
	 * Sets the value stored on the {@link #LOGISTIC_ASYMMETRY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LogisticAsymmetry<br/>
	 * <br/>
	 * <b>Display Name</b>: Asymmetry (5P only)<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LogisticAsymmetry" field
	 */
	public void setLogisticAsymmetry(Double value) {
		setField(LOGISTIC_ASYMMETRY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LOGISTIC_BOTTOM} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LogisticBottom<br/>
	 * <br/>
	 * <b>Display Name</b>: Bottom<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LogisticBottom" field
	 */
	public Double getLogisticBottom() {
		return getField(LOGISTIC_BOTTOM);
	}
	
	/**
	 * Sets the value stored on the {@link #LOGISTIC_BOTTOM} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LogisticBottom<br/>
	 * <br/>
	 * <b>Display Name</b>: Bottom<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LogisticBottom" field
	 */
	public void setLogisticBottom(Double value) {
		setField(LOGISTIC_BOTTOM, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LOGISTIC_ICEC_50} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LogisticICEC50<br/>
	 * <br/>
	 * <b>Display Name</b>: IC50/EC50<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LogisticICEC50" field
	 */
	public Double getLogisticICEC50() {
		return getField(LOGISTIC_ICEC_50);
	}
	
	/**
	 * Sets the value stored on the {@link #LOGISTIC_ICEC_50} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LogisticICEC50<br/>
	 * <br/>
	 * <b>Display Name</b>: IC50/EC50<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LogisticICEC50" field
	 */
	public void setLogisticICEC50(Double value) {
		setField(LOGISTIC_ICEC_50, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LOGISTIC_SLOPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LogisticSlope<br/>
	 * <br/>
	 * <b>Display Name</b>: Slope<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LogisticSlope" field
	 */
	public Double getLogisticSlope() {
		return getField(LOGISTIC_SLOPE);
	}
	
	/**
	 * Sets the value stored on the {@link #LOGISTIC_SLOPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LogisticSlope<br/>
	 * <br/>
	 * <b>Display Name</b>: Slope<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LogisticSlope" field
	 */
	public void setLogisticSlope(Double value) {
		setField(LOGISTIC_SLOPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #LOGISTIC_TOP} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LogisticTop<br/>
	 * <br/>
	 * <b>Display Name</b>: Top<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "LogisticTop" field
	 */
	public Double getLogisticTop() {
		return getField(LOGISTIC_TOP);
	}
	
	/**
	 * Sets the value stored on the {@link #LOGISTIC_TOP} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: LogisticTop<br/>
	 * <br/>
	 * <b>Display Name</b>: Top<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "LogisticTop" field
	 */
	public void setLogisticTop(Double value) {
		setField(LOGISTIC_TOP, value);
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
}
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
 * Automatically generated class for: Linear Regression Parameter
 */
@ExemplarDataTypeModel(dataTypeName="LinearRegressionParameter")
public class LinearRegressionParameterModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "LinearRegressionParameter";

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
	 * <b>Data Field Name</b>: Intercept<br/>
	 * <br/>
	 * <b>Display Name</b>: Intercept<br/>
	 * <br/>
	 * <b>Description</b>: The intercept in linear regression
	 */
	public static final String INTERCEPT = "Intercept";

	/**
	 * <b>Data Field Name</b>: RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String RECORD_ID = "RecordId";

	/**
	 * <b>Data Field Name</b>: SBA_AdjRSquared<br/>
	 * <br/>
	 * <b>Display Name</b>: Adjusted R Squared<br/>
	 * <br/>
	 * <b>Description</b>: The adjusted r^2 value of the fitting.
	 */
	public static final String SBA___ADJ_RSQUARED = "SBA_AdjRSquared";

	/**
	 * <b>Data Field Name</b>: SBA_RSquared<br/>
	 * <br/>
	 * <b>Display Name</b>: R Squared<br/>
	 * <br/>
	 * <b>Description</b>: The r^2 value of the fitting
	 */
	public static final String SBA___RSQUARED = "SBA_RSquared";

	/**
	 * <b>Data Field Name</b>: Slope<br/>
	 * <br/>
	 * <b>Display Name</b>: Slope<br/>
	 * <br/>
	 * <b>Description</b>: The slope in linear regression
	 */
	public static final String SLOPE = "Slope";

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

	protected LinearRegressionParameterModel(RecordModel backingModel) {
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
	 * Retrieves the value stored on the {@link #INTERCEPT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Intercept<br/>
	 * <br/>
	 * <b>Display Name</b>: Intercept<br/>
	 * <br/>
	 * <b>Description</b>: The intercept in linear regression
	 * 
	 * @return the value stored on the "Intercept" field
	 */
	public Double getIntercept() {
		return getField(INTERCEPT);
	}
	
	/**
	 * Sets the value stored on the {@link #INTERCEPT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Intercept<br/>
	 * <br/>
	 * <b>Display Name</b>: Intercept<br/>
	 * <br/>
	 * <b>Description</b>: The intercept in linear regression
	 * 
	 * @param value The value to set on the "Intercept" field
	 */
	public void setIntercept(Double value) {
		setField(INTERCEPT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SBA___ADJ_RSQUARED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SBA_AdjRSquared<br/>
	 * <br/>
	 * <b>Display Name</b>: Adjusted R Squared<br/>
	 * <br/>
	 * <b>Description</b>: The adjusted r^2 value of the fitting.
	 * 
	 * @return the value stored on the "SBA_AdjRSquared" field
	 */
	public Double getSBA_AdjRSquared() {
		return getField(SBA___ADJ_RSQUARED);
	}
	
	/**
	 * Sets the value stored on the {@link #SBA___ADJ_RSQUARED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SBA_AdjRSquared<br/>
	 * <br/>
	 * <b>Display Name</b>: Adjusted R Squared<br/>
	 * <br/>
	 * <b>Description</b>: The adjusted r^2 value of the fitting.
	 * 
	 * @param value The value to set on the "SBA_AdjRSquared" field
	 */
	public void setSBA_AdjRSquared(Double value) {
		setField(SBA___ADJ_RSQUARED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SBA___RSQUARED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SBA_RSquared<br/>
	 * <br/>
	 * <b>Display Name</b>: R Squared<br/>
	 * <br/>
	 * <b>Description</b>: The r^2 value of the fitting
	 * 
	 * @return the value stored on the "SBA_RSquared" field
	 */
	public Double getSBA_RSquared() {
		return getField(SBA___RSQUARED);
	}
	
	/**
	 * Sets the value stored on the {@link #SBA___RSQUARED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SBA_RSquared<br/>
	 * <br/>
	 * <b>Display Name</b>: R Squared<br/>
	 * <br/>
	 * <b>Description</b>: The r^2 value of the fitting
	 * 
	 * @param value The value to set on the "SBA_RSquared" field
	 */
	public void setSBA_RSquared(Double value) {
		setField(SBA___RSQUARED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SLOPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Slope<br/>
	 * <br/>
	 * <b>Display Name</b>: Slope<br/>
	 * <br/>
	 * <b>Description</b>: The slope in linear regression
	 * 
	 * @return the value stored on the "Slope" field
	 */
	public Double getSlope() {
		return getField(SLOPE);
	}
	
	/**
	 * Sets the value stored on the {@link #SLOPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Slope<br/>
	 * <br/>
	 * <b>Display Name</b>: Slope<br/>
	 * <br/>
	 * <b>Description</b>: The slope in linear regression
	 * 
	 * @param value The value to set on the "Slope" field
	 */
	public void setSlope(Double value) {
		setField(SLOPE, value);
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
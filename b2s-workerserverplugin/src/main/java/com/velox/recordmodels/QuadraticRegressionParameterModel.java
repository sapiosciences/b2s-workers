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
 * Automatically generated class for: Quadratic Regression Parameter
 */
@ExemplarDataTypeModel(dataTypeName="QuadraticRegressionParameter")
public class QuadraticRegressionParameterModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "QuadraticRegressionParameter";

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
	 * <b>Data Field Name</b>: QuadraticA<br/>
	 * <br/>
	 * <b>Display Name</b>: A<br/>
	 * <br/>
	 * <b>Description</b>: Parameter A in the model y = a*x^2 + b*x + c
	 */
	public static final String QUADRATIC_A = "QuadraticA";

	/**
	 * <b>Data Field Name</b>: QuadraticB<br/>
	 * <br/>
	 * <b>Display Name</b>: B<br/>
	 * <br/>
	 * <b>Description</b>: Parameter B in the model y = a*x^2 + b*x + c
	 */
	public static final String QUADRATIC_B = "QuadraticB";

	/**
	 * <b>Data Field Name</b>: QuadraticC<br/>
	 * <br/>
	 * <b>Display Name</b>: C<br/>
	 * <br/>
	 * <b>Description</b>: Parameter C in the model y = a*x^2 + b*x + c
	 */
	public static final String QUADRATIC_C = "QuadraticC";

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

	protected QuadraticRegressionParameterModel(RecordModel backingModel) {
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
	 * Retrieves the value stored on the {@link #QUADRATIC_A} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuadraticA<br/>
	 * <br/>
	 * <b>Display Name</b>: A<br/>
	 * <br/>
	 * <b>Description</b>: Parameter A in the model y = a*x^2 + b*x + c
	 * 
	 * @return the value stored on the "QuadraticA" field
	 */
	public Double getQuadraticA() {
		return getField(QUADRATIC_A);
	}
	
	/**
	 * Sets the value stored on the {@link #QUADRATIC_A} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuadraticA<br/>
	 * <br/>
	 * <b>Display Name</b>: A<br/>
	 * <br/>
	 * <b>Description</b>: Parameter A in the model y = a*x^2 + b*x + c
	 * 
	 * @param value The value to set on the "QuadraticA" field
	 */
	public void setQuadraticA(Double value) {
		setField(QUADRATIC_A, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #QUADRATIC_B} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuadraticB<br/>
	 * <br/>
	 * <b>Display Name</b>: B<br/>
	 * <br/>
	 * <b>Description</b>: Parameter B in the model y = a*x^2 + b*x + c
	 * 
	 * @return the value stored on the "QuadraticB" field
	 */
	public Double getQuadraticB() {
		return getField(QUADRATIC_B);
	}
	
	/**
	 * Sets the value stored on the {@link #QUADRATIC_B} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuadraticB<br/>
	 * <br/>
	 * <b>Display Name</b>: B<br/>
	 * <br/>
	 * <b>Description</b>: Parameter B in the model y = a*x^2 + b*x + c
	 * 
	 * @param value The value to set on the "QuadraticB" field
	 */
	public void setQuadraticB(Double value) {
		setField(QUADRATIC_B, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #QUADRATIC_C} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuadraticC<br/>
	 * <br/>
	 * <b>Display Name</b>: C<br/>
	 * <br/>
	 * <b>Description</b>: Parameter C in the model y = a*x^2 + b*x + c
	 * 
	 * @return the value stored on the "QuadraticC" field
	 */
	public Double getQuadraticC() {
		return getField(QUADRATIC_C);
	}
	
	/**
	 * Sets the value stored on the {@link #QUADRATIC_C} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: QuadraticC<br/>
	 * <br/>
	 * <b>Display Name</b>: C<br/>
	 * <br/>
	 * <b>Description</b>: Parameter C in the model y = a*x^2 + b*x + c
	 * 
	 * @param value The value to set on the "QuadraticC" field
	 */
	public void setQuadraticC(Double value) {
		setField(QUADRATIC_C, value);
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
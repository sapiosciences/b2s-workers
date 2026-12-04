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
 * Automatically generated class for: PK Report Study Type Config
 */
@ExemplarDataTypeModel(dataTypeName="C_PKReportStudyTypeConfig")
public class C_PKReportStudyTypeConfigModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "C_PKReportStudyTypeConfig";

	/**
	 * <b>Data Field Name</b>: C_IsBEBA<br/>
	 * <br/>
	 * <b>Display Name</b>: BE/BA Study<br/>
	 * <br/>
	 * <b>Description</b>: Prints the BE/BA wording and plate reader ID (B2S1-264).
	 */
	public static final String C___IS_BEBA = "C_IsBEBA";

	/**
	 * <b>Data Field Name</b>: C_SOPCategory<br/>
	 * <br/>
	 * <b>Display Name</b>: SOP Category<br/>
	 * <br/>
	 * <b>Description</b>: B2S-SOP-03-019 category that decides the signers.
	 */
	public static final String C___SOPCATEGORY = "C_SOPCategory";

	/**
	 * <b>Data Field Name</b>: C_StudyType<br/>
	 * <br/>
	 * <b>Display Name</b>: Study Type<br/>
	 * <br/>
	 * <b>Description</b>: Study Type (same list as Study > Study Type). One row per Study Type.
	 */
	public static final String C___STUDY_TYPE = "C_StudyType";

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

	protected C_PKReportStudyTypeConfigModel(RecordModel backingModel) {
		super(backingModel);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___IS_BEBA} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_IsBEBA<br/>
	 * <br/>
	 * <b>Display Name</b>: BE/BA Study<br/>
	 * <br/>
	 * <b>Description</b>: Prints the BE/BA wording and plate reader ID (B2S1-264).
	 * 
	 * @return the value stored on the "C_IsBEBA" field
	 */
	public Boolean getC_IsBEBA() {
		return getField(C___IS_BEBA);
	}
	
	/**
	 * Sets the value stored on the {@link #C___IS_BEBA} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_IsBEBA<br/>
	 * <br/>
	 * <b>Display Name</b>: BE/BA Study<br/>
	 * <br/>
	 * <b>Description</b>: Prints the BE/BA wording and plate reader ID (B2S1-264).
	 * 
	 * @param value The value to set on the "C_IsBEBA" field
	 */
	public void setC_IsBEBA(Boolean value) {
		setField(C___IS_BEBA, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SOPCATEGORY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SOPCategory<br/>
	 * <br/>
	 * <b>Display Name</b>: SOP Category<br/>
	 * <br/>
	 * <b>Description</b>: B2S-SOP-03-019 category that decides the signers.
	 * 
	 * @return the value stored on the "C_SOPCategory" field
	 */
	public String getC_SOPCategory() {
		return getField(C___SOPCATEGORY);
	}
	
	/**
	 * Sets the value stored on the {@link #C___SOPCATEGORY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SOPCategory<br/>
	 * <br/>
	 * <b>Display Name</b>: SOP Category<br/>
	 * <br/>
	 * <b>Description</b>: B2S-SOP-03-019 category that decides the signers.
	 * 
	 * @param value The value to set on the "C_SOPCategory" field
	 */
	public void setC_SOPCategory(String value) {
		setField(C___SOPCATEGORY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___STUDY_TYPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_StudyType<br/>
	 * <br/>
	 * <b>Display Name</b>: Study Type<br/>
	 * <br/>
	 * <b>Description</b>: Study Type (same list as Study > Study Type). One row per Study Type.
	 * 
	 * @return the value stored on the "C_StudyType" field
	 */
	public String getC_StudyType() {
		return getField(C___STUDY_TYPE);
	}
	
	/**
	 * Sets the value stored on the {@link #C___STUDY_TYPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_StudyType<br/>
	 * <br/>
	 * <b>Display Name</b>: Study Type<br/>
	 * <br/>
	 * <b>Description</b>: Study Type (same list as Study > Study Type). One row per Study Type.
	 * 
	 * @param value The value to set on the "C_StudyType" field
	 */
	public void setC_StudyType(String value) {
		setField(C___STUDY_TYPE, value);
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
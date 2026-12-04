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
 * Automatically generated class for: PK Report Signer Config
 */
@ExemplarDataTypeModel(dataTypeName="C_PKReportSignerConfig")
public class C_PKReportSignerConfigModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "C_PKReportSignerConfig";

	/**
	 * <b>Data Field Name</b>: C_IsReleaseStep<br/>
	 * <br/>
	 * <b>Display Name</b>: Release Step<br/>
	 * <br/>
	 * <b>Description</b>: This signature releases and locks the report. Exactly one per SOP Category, on the highest order.
	 */
	public static final String C___IS_RELEASE_STEP = "C_IsReleaseStep";

	/**
	 * <b>Data Field Name</b>: C_SOPCategory<br/>
	 * <br/>
	 * <b>Display Name</b>: SOP Category<br/>
	 * <br/>
	 * <b>Description</b>: SOP category these signing steps apply to.
	 */
	public static final String C___SOPCATEGORY = "C_SOPCategory";

	/**
	 * <b>Data Field Name</b>: C_SignatureOrder<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Order<br/>
	 * <br/>
	 * <b>Description</b>: Signing sequence. Equal numbers can sign in any order; all lower numbers must be signed first.
	 */
	public static final String C___SIGNATURE_ORDER = "C_SignatureOrder";

	/**
	 * <b>Data Field Name</b>: C_SignerRole<br/>
	 * <br/>
	 * <b>Display Name</b>: Signer Role<br/>
	 * <br/>
	 * <b>Description</b>: Role from B2S-SOP-03-019 Table 3.
	 */
	public static final String C___SIGNER_ROLE = "C_SignerRole";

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

	protected C_PKReportSignerConfigModel(RecordModel backingModel) {
		super(backingModel);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___IS_RELEASE_STEP} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_IsReleaseStep<br/>
	 * <br/>
	 * <b>Display Name</b>: Release Step<br/>
	 * <br/>
	 * <b>Description</b>: This signature releases and locks the report. Exactly one per SOP Category, on the highest order.
	 * 
	 * @return the value stored on the "C_IsReleaseStep" field
	 */
	public Boolean getC_IsReleaseStep() {
		return getField(C___IS_RELEASE_STEP);
	}
	
	/**
	 * Sets the value stored on the {@link #C___IS_RELEASE_STEP} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_IsReleaseStep<br/>
	 * <br/>
	 * <b>Display Name</b>: Release Step<br/>
	 * <br/>
	 * <b>Description</b>: This signature releases and locks the report. Exactly one per SOP Category, on the highest order.
	 * 
	 * @param value The value to set on the "C_IsReleaseStep" field
	 */
	public void setC_IsReleaseStep(Boolean value) {
		setField(C___IS_RELEASE_STEP, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SOPCATEGORY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SOPCategory<br/>
	 * <br/>
	 * <b>Display Name</b>: SOP Category<br/>
	 * <br/>
	 * <b>Description</b>: SOP category these signing steps apply to.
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
	 * <b>Description</b>: SOP category these signing steps apply to.
	 * 
	 * @param value The value to set on the "C_SOPCategory" field
	 */
	public void setC_SOPCategory(String value) {
		setField(C___SOPCATEGORY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SIGNATURE_ORDER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SignatureOrder<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Order<br/>
	 * <br/>
	 * <b>Description</b>: Signing sequence. Equal numbers can sign in any order; all lower numbers must be signed first.
	 * 
	 * @return the value stored on the "C_SignatureOrder" field
	 */
	public Integer getC_SignatureOrder() {
		return getField(C___SIGNATURE_ORDER);
	}
	
	/**
	 * Sets the value stored on the {@link #C___SIGNATURE_ORDER} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SignatureOrder<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Order<br/>
	 * <br/>
	 * <b>Description</b>: Signing sequence. Equal numbers can sign in any order; all lower numbers must be signed first.
	 * 
	 * @param value The value to set on the "C_SignatureOrder" field
	 */
	public void setC_SignatureOrder(Integer value) {
		setField(C___SIGNATURE_ORDER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SIGNER_ROLE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SignerRole<br/>
	 * <br/>
	 * <b>Display Name</b>: Signer Role<br/>
	 * <br/>
	 * <b>Description</b>: Role from B2S-SOP-03-019 Table 3.
	 * 
	 * @return the value stored on the "C_SignerRole" field
	 */
	public String getC_SignerRole() {
		return getField(C___SIGNER_ROLE);
	}
	
	/**
	 * Sets the value stored on the {@link #C___SIGNER_ROLE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SignerRole<br/>
	 * <br/>
	 * <b>Display Name</b>: Signer Role<br/>
	 * <br/>
	 * <b>Description</b>: Role from B2S-SOP-03-019 Table 3.
	 * 
	 * @param value The value to set on the "C_SignerRole" field
	 */
	public void setC_SignerRole(String value) {
		setField(C___SIGNER_ROLE, value);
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
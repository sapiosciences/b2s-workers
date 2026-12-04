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
 * Automatically generated class for: PK Report Signature
 */
@ExemplarDataTypeModel(dataTypeName="C_PKReportSignature")
public class C_PKReportSignatureModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "C_PKReportSignature";

	/**
	 * <b>Data Field Name</b>: C_AssignedUser<br/>
	 * <br/>
	 * <b>Display Name</b>: Assigned User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___ASSIGNED_USER = "C_AssignedUser";

	/**
	 * <b>Data Field Name</b>: C_ReleaseStep<br/>
	 * <br/>
	 * <b>Display Name</b>: Release Step<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___RELEASE_STEP = "C_ReleaseStep";

	/**
	 * <b>Data Field Name</b>: C_SignatureKey<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Key<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___SIGNATURE_KEY = "C_SignatureKey";

	/**
	 * <b>Data Field Name</b>: C_SignatureOrder<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Order<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___SIGNATURE_ORDER = "C_SignatureOrder";

	/**
	 * <b>Data Field Name</b>: C_SignedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Signed By<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___SIGNED_BY = "C_SignedBy";

	/**
	 * <b>Data Field Name</b>: C_SignedOn<br/>
	 * <br/>
	 * <b>Display Name</b>: Signed On<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___SIGNED_ON = "C_SignedOn";

	/**
	 * <b>Data Field Name</b>: C_SignerRole<br/>
	 * <br/>
	 * <b>Display Name</b>: Signer Role<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___SIGNER_ROLE = "C_SignerRole";

	/**
	 * <b>Data Field Name</b>: C_Status<br/>
	 * <br/>
	 * <b>Display Name</b>: Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___STATUS = "C_Status";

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

	protected C_PKReportSignatureModel(RecordModel backingModel) {
		super(backingModel);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___ASSIGNED_USER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_AssignedUser<br/>
	 * <br/>
	 * <b>Display Name</b>: Assigned User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_AssignedUser" field
	 */
	public String getC_AssignedUser() {
		return getField(C___ASSIGNED_USER);
	}
	
	/**
	 * Sets the value stored on the {@link #C___ASSIGNED_USER} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_AssignedUser<br/>
	 * <br/>
	 * <b>Display Name</b>: Assigned User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_AssignedUser" field
	 */
	public void setC_AssignedUser(String value) {
		setField(C___ASSIGNED_USER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___RELEASE_STEP} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_ReleaseStep<br/>
	 * <br/>
	 * <b>Display Name</b>: Release Step<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_ReleaseStep" field
	 */
	public Boolean getC_ReleaseStep() {
		return getField(C___RELEASE_STEP);
	}
	
	/**
	 * Sets the value stored on the {@link #C___RELEASE_STEP} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_ReleaseStep<br/>
	 * <br/>
	 * <b>Display Name</b>: Release Step<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_ReleaseStep" field
	 */
	public void setC_ReleaseStep(Boolean value) {
		setField(C___RELEASE_STEP, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SIGNATURE_KEY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SignatureKey<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Key<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_SignatureKey" field
	 */
	public String getC_SignatureKey() {
		return getField(C___SIGNATURE_KEY);
	}
	
	/**
	 * Sets the value stored on the {@link #C___SIGNATURE_KEY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SignatureKey<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Key<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_SignatureKey" field
	 */
	public void setC_SignatureKey(String value) {
		setField(C___SIGNATURE_KEY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SIGNATURE_ORDER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SignatureOrder<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Order<br/>
	 * <br/>
	 * <b>Description</b>: No Description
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
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_SignatureOrder" field
	 */
	public void setC_SignatureOrder(Integer value) {
		setField(C___SIGNATURE_ORDER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SIGNED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SignedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Signed By<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_SignedBy" field
	 */
	public String getC_SignedBy() {
		return getField(C___SIGNED_BY);
	}
	
	/**
	 * Sets the value stored on the {@link #C___SIGNED_BY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SignedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Signed By<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_SignedBy" field
	 */
	public void setC_SignedBy(String value) {
		setField(C___SIGNED_BY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SIGNED_ON} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SignedOn<br/>
	 * <br/>
	 * <b>Display Name</b>: Signed On<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_SignedOn" field
	 */
	public Long getC_SignedOn() {
		return getField(C___SIGNED_ON);
	}
	
	/**
	 * Sets the value stored on the {@link #C___SIGNED_ON} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SignedOn<br/>
	 * <br/>
	 * <b>Display Name</b>: Signed On<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_SignedOn" field
	 */
	public void setC_SignedOn(Long value) {
		setField(C___SIGNED_ON, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SIGNER_ROLE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SignerRole<br/>
	 * <br/>
	 * <b>Display Name</b>: Signer Role<br/>
	 * <br/>
	 * <b>Description</b>: No Description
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
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_SignerRole" field
	 */
	public void setC_SignerRole(String value) {
		setField(C___SIGNER_ROLE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___STATUS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_Status<br/>
	 * <br/>
	 * <b>Display Name</b>: Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_Status" field
	 */
	public String getC_Status() {
		return getField(C___STATUS);
	}
	
	/**
	 * Sets the value stored on the {@link #C___STATUS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_Status<br/>
	 * <br/>
	 * <b>Display Name</b>: Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_Status" field
	 */
	public void setC_Status(String value) {
		setField(C___STATUS, value);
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
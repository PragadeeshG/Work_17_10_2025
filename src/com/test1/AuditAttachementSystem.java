package com.test1;

public class AuditAttachementSystem {
	private long auditAttachementSystemId;
	private String code;
	private String auditAttachementSystemName;
	private String auditAttachementSystemDef;
	private String issueDate;
	private String benefits;
	private String maturityDate;
	private String veerifications;
	private String creationDate;
	private String modifiedDate;

	public AuditAttachementSystem() {

	}

	public AuditAttachementSystem(long auditAttachementSystemId, String code, String auditAttachementSystemName,
			String auditAttachementSystemDef, String issueDate, String benefits, String maturityDate,
			String veerifications, String creationDate, String modifiedDate) {
		super();
		this.auditAttachementSystemId = auditAttachementSystemId;
		this.code = code;
		this.auditAttachementSystemName = auditAttachementSystemName;
		this.auditAttachementSystemDef = auditAttachementSystemDef;
		this.issueDate = issueDate;
		this.benefits = benefits;
		this.maturityDate = maturityDate;
		this.veerifications = veerifications;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
	}

	public long getAuditAttachementSystemId() {
		return auditAttachementSystemId;
	}

	public void setAuditAttachementSystemId(long auditAttachementSystemId) {
		this.auditAttachementSystemId = auditAttachementSystemId;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getAuditAttachementSystemName() {
		return auditAttachementSystemName;
	}

	public void setAuditAttachementSystemName(String auditAttachementSystemName) {
		this.auditAttachementSystemName = auditAttachementSystemName;
	}

	public String getAuditAttachementSystemDef() {
		return auditAttachementSystemDef;
	}

	public void setAuditAttachementSystemDef(String auditAttachementSystemDef) {
		this.auditAttachementSystemDef = auditAttachementSystemDef;
	}

	public String getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}

	public String getBenefits() {
		return benefits;
	}

	public void setBenefits(String benefits) {
		this.benefits = benefits;
	}

	public String getMaturityDate() {
		return maturityDate;
	}

	public void setMaturityDate(String maturityDate) {
		this.maturityDate = maturityDate;
	}

	public String getVeerifications() {
		return veerifications;
	}

	public void setVeerifications(String veerifications) {
		this.veerifications = veerifications;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

}

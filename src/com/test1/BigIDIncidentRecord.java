package com.test1;

public class BigIDIncidentRecord {
	private long incidentId;
	private String incidentName;
	private String incidentType;
	private String reportedBy;
	private String reportedDate;
	private String impactLevel;
	private String resolutionOwner;
	private String status;

	public BigIDIncidentRecord() {

	}

	public BigIDIncidentRecord(long incidentId, String incidentName, String incidentType, String reportedBy,
			String reportedDate, String impactLevel, String resolutionOwner, String status) {
		super();
		this.incidentId = incidentId;
		this.incidentName = incidentName;
		this.incidentType = incidentType;
		this.reportedBy = reportedBy;
		this.reportedDate = reportedDate;
		this.impactLevel = impactLevel;
		this.resolutionOwner = resolutionOwner;
		this.status = status;
	}

	public long getIncidentId() {
		return incidentId;
	}

	public void setIncidentId(long incidentId) {
		this.incidentId = incidentId;
	}

	public String getIncidentName() {
		return incidentName;
	}

	public void setIncidentName(String incidentName) {
		this.incidentName = incidentName;
	}

	public String getIncidentType() {
		return incidentType;
	}

	public void setIncidentType(String incidentType) {
		this.incidentType = incidentType;
	}

	public String getReportedBy() {
		return reportedBy;
	}

	public void setReportedBy(String reportedBy) {
		this.reportedBy = reportedBy;
	}

	public String getReportedDate() {
		return reportedDate;
	}

	public void setReportedDate(String reportedDate) {
		this.reportedDate = reportedDate;
	}

	public String getImpactLevel() {
		return impactLevel;
	}

	public void setImpactLevel(String impactLevel) {
		this.impactLevel = impactLevel;
	}

	public String getResolutionOwner() {
		return resolutionOwner;
	}

	public void setResolutionOwner(String resolutionOwner) {
		this.resolutionOwner = resolutionOwner;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}

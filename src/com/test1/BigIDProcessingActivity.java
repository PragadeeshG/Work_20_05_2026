package com.test1;

public class BigIDProcessingActivity {
	private long activityId;
	private String activityName;
	private String purposeOfProcessing;
	private String dataCategory;
	private String systemName;
	private String businessOwner;
	private String reviewDate;
	private String status;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public BigIDProcessingActivity() {

	}

	public BigIDProcessingActivity(long activityId, String activityName, String purposeOfProcessing,
			String dataCategory, String systemName, String businessOwner, String reviewDate, String status,
			String creationDate, String modifiedDate, String entityState) {
		super();
		this.activityId = activityId;
		this.activityName = activityName;
		this.purposeOfProcessing = purposeOfProcessing;
		this.dataCategory = dataCategory;
		this.systemName = systemName;
		this.businessOwner = businessOwner;
		this.reviewDate = reviewDate;
		this.status = status;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public long getActivityId() {
		return activityId;
	}

	public void setActivityId(long activityId) {
		this.activityId = activityId;
	}

	public String getActivityName() {
		return activityName;
	}

	public void setActivityName(String activityName) {
		this.activityName = activityName;
	}

	public String getPurposeOfProcessing() {
		return purposeOfProcessing;
	}

	public void setPurposeOfProcessing(String purposeOfProcessing) {
		this.purposeOfProcessing = purposeOfProcessing;
	}

	public String getDataCategory() {
		return dataCategory;
	}

	public void setDataCategory(String dataCategory) {
		this.dataCategory = dataCategory;
	}

	public String getSystemName() {
		return systemName;
	}

	public void setSystemName(String systemName) {
		this.systemName = systemName;
	}

	public String getBusinessOwner() {
		return businessOwner;
	}

	public void setBusinessOwner(String businessOwner) {
		this.businessOwner = businessOwner;
	}

	public String getReviewDate() {
		return reviewDate;
	}

	public void setReviewDate(String reviewDate) {
		this.reviewDate = reviewDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}

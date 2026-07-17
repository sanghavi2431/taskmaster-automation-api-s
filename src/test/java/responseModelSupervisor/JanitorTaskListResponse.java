package responseModelSupervisor;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class JanitorTaskListResponse {

	@JsonProperty("results")
	private List<TaskData> results;

	@JsonProperty("success")
	private Boolean success;

	// =====================================================

	public List<TaskData> getResults() {
		return results;
	}

	public void setResults(List<TaskData> results) {
		this.results = results;
	}

	public Boolean getSuccess() {
		return success;
	}

	public void setSuccess(Boolean success) {
		this.success = success;
	}

	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class TaskData {

		@JsonProperty("task_allocation_id")
		private Integer taskAllocationId;

		@JsonProperty("date")
		private String date;

		@JsonProperty("janitor_id")
		private Integer janitorId;

		@JsonProperty("request_type")
		private String requestType;

		@JsonProperty("issue_description")
		private String issueDescription;

		@JsonProperty("start_time")
		private String startTime;

		@JsonProperty("end_time")
		private String endTime;

		@JsonProperty("facility_id")
		private Integer facilityId;

		@JsonProperty("template_id")
		private Integer templateId;

		@JsonProperty("template_name")
		private String templateName;

		@JsonProperty("task_description")
		private String taskDescription;

		@JsonProperty("facility_name")
		private String facilityName;

		@JsonProperty("facility_translation_found")
		private Boolean facilityTranslationFound;

		@JsonProperty("location")
		private String location;

		@JsonProperty("location_translation_found")
		private Boolean locationTranslationFound;

		@JsonProperty("estimated_time")
		private Integer estimatedTime;

		@JsonProperty("total_tasks")
		private Integer totalTasks;

		@JsonProperty("booths")
		private Integer booths;

		@JsonProperty("floor_number")
		private Integer floorNumber;

		@JsonProperty("lat")
		private Object lat;

		@JsonProperty("lng")
		private Object lng;

		@JsonProperty("location_id")
		private Integer locationId;

		@JsonProperty("requires_task_image")
		private Boolean requiresTaskImage;

		@JsonProperty("block_name")
		private String blockName;

		@JsonProperty("pending_tasks")
		private String pendingTasks;

		@JsonProperty("status")
		private String status;

		@JsonProperty("translated_status")
		private String translatedStatus;

		// ================= GETTERS & SETTERS =================

		public Integer getTaskAllocationId() {
			return taskAllocationId;
		}

		public void setTaskAllocationId(Integer taskAllocationId) {
			this.taskAllocationId = taskAllocationId;
		}

		public String getDate() {
			return date;
		}

		public void setDate(String date) {
			this.date = date;
		}

		public Integer getJanitorId() {
			return janitorId;
		}

		public void setJanitorId(Integer janitorId) {
			this.janitorId = janitorId;
		}

		public String getRequestType() {
			return requestType;
		}

		public void setRequestType(String requestType) {
			this.requestType = requestType;
		}

		public String getIssueDescription() {
			return issueDescription;
		}

		public void setIssueDescription(String issueDescription) {
			this.issueDescription = issueDescription;
		}

		public String getStartTime() {
			return startTime;
		}

		public void setStartTime(String startTime) {
			this.startTime = startTime;
		}

		public String getEndTime() {
			return endTime;
		}

		public void setEndTime(String endTime) {
			this.endTime = endTime;
		}

		public Integer getFacilityId() {
			return facilityId;
		}

		public void setFacilityId(Integer facilityId) {
			this.facilityId = facilityId;
		}

		public Integer getTemplateId() {
			return templateId;
		}

		public void setTemplateId(Integer templateId) {
			this.templateId = templateId;
		}

		public String getTemplateName() {
			return templateName;
		}

		public void setTemplateName(String templateName) {
			this.templateName = templateName;
		}

		public String getTaskDescription() {
			return taskDescription;
		}

		public void setTaskDescription(String taskDescription) {
			this.taskDescription = taskDescription;
		}

		public String getFacilityName() {
			return facilityName;
		}

		public void setFacilityName(String facilityName) {
			this.facilityName = facilityName;
		}

		public Boolean getFacilityTranslationFound() {
			return facilityTranslationFound;
		}

		public void setFacilityTranslationFound(Boolean facilityTranslationFound) {
			this.facilityTranslationFound = facilityTranslationFound;
		}

		public String getLocation() {
			return location;
		}

		public void setLocation(String location) {
			this.location = location;
		}

		public Boolean getLocationTranslationFound() {
			return locationTranslationFound;
		}

		public void setLocationTranslationFound(Boolean locationTranslationFound) {
			this.locationTranslationFound = locationTranslationFound;
		}

		public Integer getEstimatedTime() {
			return estimatedTime;
		}

		public void setEstimatedTime(Integer estimatedTime) {
			this.estimatedTime = estimatedTime;
		}

		public Integer getTotalTasks() {
			return totalTasks;
		}

		public void setTotalTasks(Integer totalTasks) {
			this.totalTasks = totalTasks;
		}

		public Integer getBooths() {
			return booths;
		}

		public void setBooths(Integer booths) {
			this.booths = booths;
		}

		public Integer getFloorNumber() {
			return floorNumber;
		}

		public void setFloorNumber(Integer floorNumber) {
			this.floorNumber = floorNumber;
		}

		public Object getLat() {
			return lat;
		}

		public void setLat(Object lat) {
			this.lat = lat;
		}

		public Object getLng() {
			return lng;
		}

		public void setLng(Object lng) {
			this.lng = lng;
		}

		public Integer getLocationId() {
			return locationId;
		}

		public void setLocationId(Integer locationId) {
			this.locationId = locationId;
		}

		public Boolean getRequiresTaskImage() {
			return requiresTaskImage;
		}

		public void setRequiresTaskImage(Boolean requiresTaskImage) {
			this.requiresTaskImage = requiresTaskImage;
		}

		public String getBlockName() {
			return blockName;
		}

		public void setBlockName(String blockName) {
			this.blockName = blockName;
		}

		public String getPendingTasks() {
			return pendingTasks;
		}

		public void setPendingTasks(String pendingTasks) {
			this.pendingTasks = pendingTasks;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getTranslatedStatus() {
			return translatedStatus;
		}

		public void setTranslatedStatus(String translatedStatus) {
			this.translatedStatus = translatedStatus;
		}
	}
}

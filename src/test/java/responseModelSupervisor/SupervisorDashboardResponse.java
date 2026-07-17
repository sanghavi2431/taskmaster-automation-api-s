package responseModelSupervisor;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SupervisorDashboardResponse {

	@JsonProperty("results")
	private List<Result> results;

	@JsonProperty("success")
	private Boolean success;

	public List<Result> getResults() {
		return results;
	}

	public void setResults(List<Result> results) {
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
	public static class Result {

		@JsonProperty("task_allocation_id")
		private Integer taskAllocationId;

		@JsonProperty("date")
		private String date;

		@JsonProperty("janitor_id")
		private Integer janitorId;

		@JsonProperty("updated_at")
		private String updatedAt;

		@JsonProperty("request_type")
		private String requestType;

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

		@JsonProperty("description")
		private String description;

		@JsonProperty("facility_name")
		private String facilityName;

		@JsonProperty("estimated_time")
		private Integer estimatedTime;

		@JsonProperty("total_tasks")
		private Integer totalTasks;

		@JsonProperty("booths")
		private Integer booths;

		@JsonProperty("floor_number")
		private Integer floorNumber;

		@JsonProperty("location")
		private String location;

		@JsonProperty("lat")
		private String lat;

		@JsonProperty("lng")
		private String lng;

		@JsonProperty("janitor_name")
		private String janitorName;

		@JsonProperty("block_name")
		private String blockName;

		@JsonProperty("requires_task_image")
		private Boolean requiresTaskImage;

		@JsonProperty("pending_tasks")
		private String pendingTasks;

		@JsonProperty("status")
		private String status;

		// =====================================================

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

		public String getUpdatedAt() {
			return updatedAt;
		}

		public void setUpdatedAt(String updatedAt) {
			this.updatedAt = updatedAt;
		}

		public String getRequestType() {
			return requestType;
		}

		public void setRequestType(String requestType) {
			this.requestType = requestType;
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

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public String getFacilityName() {
			return facilityName;
		}

		public void setFacilityName(String facilityName) {
			this.facilityName = facilityName;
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

		public String getLocation() {
			return location;
		}

		public void setLocation(String location) {
			this.location = location;
		}

		public String getLat() {
			return lat;
		}

		public void setLat(String lat) {
			this.lat = lat;
		}

		public String getLng() {
			return lng;
		}

		public void setLng(String lng) {
			this.lng = lng;
		}

		public String getJanitorName() {
			return janitorName;
		}

		public void setJanitorName(String janitorName) {
			this.janitorName = janitorName;
		}

		public String getBlockName() {
			return blockName;
		}

		public void setBlockName(String blockName) {
			this.blockName = blockName;
		}

		public Boolean getRequiresTaskImage() {
			return requiresTaskImage;
		}

		public void setRequiresTaskImage(Boolean requiresTaskImage) {
			this.requiresTaskImage = requiresTaskImage;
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
	}
}

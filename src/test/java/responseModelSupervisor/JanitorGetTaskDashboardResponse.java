package responseModelSupervisor;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class JanitorGetTaskDashboardResponse {

	@JsonProperty("results")
	private Results results;

	@JsonProperty("success")
	private Boolean success;

	// =====================================================

	public Results getResults() {
		return results;
	}

	public void setResults(Results results) {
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
	public static class Results {

		@JsonProperty("Janitor_efficiency")
		private JanitorEfficiency janitorEfficiency;

		@JsonProperty("Task_status_distribution")
		private TaskStatusDistribution taskStatusDistribution;

		@JsonProperty("total_rewards_points")
		private TotalRewardsPoints totalRewardsPoints;

		@JsonProperty("Task_monitoring")
		private List<TaskMonitoring> taskMonitoring;

		@JsonProperty("task_closure_pending")
		private Integer taskClosurePending;

		@JsonProperty("Attendance_monitoring")
		private AttendanceMonitoring attendanceMonitoring;

		@JsonProperty("start_time")
		private String startTime;

		@JsonProperty("end_time")
		private String endTime;

		@JsonProperty("WAH_SCORE_URL")
		private String wahScoreUrl;

		// =====================================================

		public JanitorEfficiency getJanitorEfficiency() {
			return janitorEfficiency;
		}

		public void setJanitorEfficiency(JanitorEfficiency janitorEfficiency) {

			this.janitorEfficiency = janitorEfficiency;
		}

		public TaskStatusDistribution getTaskStatusDistribution() {
			return taskStatusDistribution;
		}

		public void setTaskStatusDistribution(TaskStatusDistribution taskStatusDistribution) {

			this.taskStatusDistribution = taskStatusDistribution;
		}

		public TotalRewardsPoints getTotalRewardsPoints() {
			return totalRewardsPoints;
		}

		public void setTotalRewardsPoints(TotalRewardsPoints totalRewardsPoints) {

			this.totalRewardsPoints = totalRewardsPoints;
		}

		public List<TaskMonitoring> getTaskMonitoring() {
			return taskMonitoring;
		}

		public void setTaskMonitoring(List<TaskMonitoring> taskMonitoring) {

			this.taskMonitoring = taskMonitoring;
		}

		public Integer getTaskClosurePending() {
			return taskClosurePending;
		}

		public void setTaskClosurePending(Integer taskClosurePending) {

			this.taskClosurePending = taskClosurePending;
		}

		public AttendanceMonitoring getAttendanceMonitoring() {
			return attendanceMonitoring;
		}

		public void setAttendanceMonitoring(AttendanceMonitoring attendanceMonitoring) {

			this.attendanceMonitoring = attendanceMonitoring;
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

		public String getWahScoreUrl() {
			return wahScoreUrl;
		}

		public void setWahScoreUrl(String wahScoreUrl) {
			this.wahScoreUrl = wahScoreUrl;
		}
	}

	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class JanitorEfficiency {

		@JsonProperty("totaltask")
		private List<String> totalTask;

		@JsonProperty("category")
		private List<String> category;

		@JsonProperty("unit")
		private String unit;

		@JsonProperty("closedtask")
		private List<String> closedTask;

		public List<String> getTotalTask() {
			return totalTask;
		}

		public void setTotalTask(List<String> totalTask) {
			this.totalTask = totalTask;
		}

		public List<String> getCategory() {
			return category;
		}

		public void setCategory(List<String> category) {
			this.category = category;
		}

		public String getUnit() {
			return unit;
		}

		public void setUnit(String unit) {
			this.unit = unit;
		}

		public List<String> getClosedTask() {
			return closedTask;
		}

		public void setClosedTask(List<String> closedTask) {
			this.closedTask = closedTask;
		}
	}

	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class TaskStatusDistribution {

		@JsonProperty("facility")
		private String facility;

		@JsonProperty("pending_count")
		private String pendingCount;

		@JsonProperty("accepted_count")
		private String acceptedCount;

		@JsonProperty("ongoing_count")
		private String ongoingCount;

		@JsonProperty("completed_count")
		private String completedCount;

		@JsonProperty("closure_count")
		private String closureCount;

		@JsonProperty("rejected_count")
		private String rejectedCount;

		@JsonProperty("completed_percentage")
		private String completedPercentage;

		@JsonProperty("pending_percentage")
		private String pendingPercentage;

		@JsonProperty("accepted_percentage")
		private String acceptedPercentage;

		@JsonProperty("ongoing_percentage")
		private String ongoingPercentage;

		@JsonProperty("closure_percentage")
		private String closurePercentage;

		@JsonProperty("rejected_percentage")
		private String rejectedPercentage;

		// getters setters
		public String getFacility() {
		    return facility;
		}

		public void setFacility(String facility) {
		    this.facility = facility;
		}

		public String getPendingCount() {
		    return pendingCount;
		}

		public void setPendingCount(String pendingCount) {
		    this.pendingCount = pendingCount;
		}

		public String getAcceptedCount() {
		    return acceptedCount;
		}

		public void setAcceptedCount(String acceptedCount) {
		    this.acceptedCount = acceptedCount;
		}

		public String getOngoingCount() {
		    return ongoingCount;
		}

		public void setOngoingCount(String ongoingCount) {
		    this.ongoingCount = ongoingCount;
		}

		public String getCompletedCount() {
		    return completedCount;
		}

		public void setCompletedCount(String completedCount) {
		    this.completedCount = completedCount;
		}

		public String getClosureCount() {
		    return closureCount;
		}

		public void setClosureCount(String closureCount) {
		    this.closureCount = closureCount;
		}

		public String getRejectedCount() {
		    return rejectedCount;
		}

		public void setRejectedCount(String rejectedCount) {
		    this.rejectedCount = rejectedCount;
		}

		public String getCompletedPercentage() {
		    return completedPercentage;
		}

		public void setCompletedPercentage(String completedPercentage) {
		    this.completedPercentage = completedPercentage;
		}

		public String getPendingPercentage() {
		    return pendingPercentage;
		}

		public void setPendingPercentage(String pendingPercentage) {
		    this.pendingPercentage = pendingPercentage;
		}

		public String getAcceptedPercentage() {
		    return acceptedPercentage;
		}

		public void setAcceptedPercentage(String acceptedPercentage) {
		    this.acceptedPercentage = acceptedPercentage;
		}

		public String getOngoingPercentage() {
		    return ongoingPercentage;
		}

		public void setOngoingPercentage(String ongoingPercentage) {
		    this.ongoingPercentage = ongoingPercentage;
		}

		public String getClosurePercentage() {
		    return closurePercentage;
		}

		public void setClosurePercentage(String closurePercentage) {
		    this.closurePercentage = closurePercentage;
		}

		public String getRejectedPercentage() {
		    return rejectedPercentage;
		}

		public void setRejectedPercentage(String rejectedPercentage) {
		    this.rejectedPercentage = rejectedPercentage;
		}
	}

	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class TotalRewardsPoints {

		@JsonProperty("key")
		private String key;

		@JsonProperty("value")
		private Integer value;

		public String getKey() {
			return key;
		}

		public void setKey(String key) {
			this.key = key;
		}

		public Integer getValue() {
			return value;
		}

		public void setValue(Integer value) {
			this.value = value;
		}
	}

	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class TaskMonitoring {

		@JsonProperty("allocation_id")
		private Integer allocationId;

		@JsonProperty("template_id")
		private Integer templateId;

		@JsonProperty("start_time")
		private String startTime;

		@JsonProperty("janitor_name")
		private String janitorName;

		@JsonProperty("status")
		private String status;

		@JsonProperty("task_names")
		private List<String> taskNames;

		@JsonProperty("task_template_name")
		private String taskTemplateName;

		// getters setters
		
		public Integer getAllocationId() {
		    return allocationId;
		}

		public void setAllocationId(Integer allocationId) {
		    this.allocationId = allocationId;
		}

		public Integer getTemplateId() {
		    return templateId;
		}

		public void setTemplateId(Integer templateId) {
		    this.templateId = templateId;
		}

		public String getStartTime() {
		    return startTime;
		}

		public void setStartTime(String startTime) {
		    this.startTime = startTime;
		}

		public String getJanitorName() {
		    return janitorName;
		}

		public void setJanitorName(String janitorName) {
		    this.janitorName = janitorName;
		}

		public String getStatus() {
		    return status;
		}

		public void setStatus(String status) {
		    this.status = status;
		}

		public List<String> getTaskNames() {
		    return taskNames;
		}

		public void setTaskNames(List<String> taskNames) {
		    this.taskNames = taskNames;
		}

		public String getTaskTemplateName() {
		    return taskTemplateName;
		}

		public void setTaskTemplateName(String taskTemplateName) {
		    this.taskTemplateName = taskTemplateName;
		}
	}

	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class AttendanceMonitoring {

		@JsonProperty("attendance_percentage")
		private String attendancePercentage;

		public String getAttendancePercentage() {
			return attendancePercentage;
		}

		public void setAttendancePercentage(String attendancePercentage) {

			this.attendancePercentage = attendancePercentage;
		}
	}
}

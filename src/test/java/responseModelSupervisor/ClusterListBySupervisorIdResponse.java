package responseModelSupervisor;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ClusterListBySupervisorIdResponse {

	@JsonProperty("results")
	private List<Result> results;

	@JsonProperty("success")
	private Boolean success;

	// =====================================================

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

		@JsonProperty("cluster_id")
		private Integer clusterId;

		@JsonProperty("cluster_name")
		private String clusterName;

		@JsonProperty("pincode")
		private Integer pincode;

		@JsonProperty("pending_tasks")
		private String pendingTasks;

		@JsonProperty("completed_tasks")
		private String completedTasks;

		@JsonProperty("ongoing_tasks")
		private String ongoingTasks;

		@JsonProperty("accepted_tasks")
		private String acceptedTasks;

		@JsonProperty("reopen_tasks")
		private String reopenTasks;

		@JsonProperty("requestforclosuer_tasks")
		private String requestforclosuerTasks;

		@JsonProperty("rejects_tasks")
		private String rejectsTasks;

		@JsonProperty("total_tasks")
		private String totalTasks;

		// =====================================================

		public Integer getClusterId() {
			return clusterId;
		}

		public void setClusterId(Integer clusterId) {
			this.clusterId = clusterId;
		}

		public String getClusterName() {
			return clusterName;
		}

		public void setClusterName(String clusterName) {
			this.clusterName = clusterName;
		}

		public Integer getPincode() {
			return pincode;
		}

		public void setPincode(Integer pincode) {
			this.pincode = pincode;
		}

		public String getPendingTasks() {
			return pendingTasks;
		}

		public void setPendingTasks(String pendingTasks) {
			this.pendingTasks = pendingTasks;
		}

		public String getCompletedTasks() {
			return completedTasks;
		}

		public void setCompletedTasks(String completedTasks) {
			this.completedTasks = completedTasks;
		}

		public String getOngoingTasks() {
			return ongoingTasks;
		}

		public void setOngoingTasks(String ongoingTasks) {
			this.ongoingTasks = ongoingTasks;
		}

		public String getAcceptedTasks() {
			return acceptedTasks;
		}

		public void setAcceptedTasks(String acceptedTasks) {
			this.acceptedTasks = acceptedTasks;
		}

		public String getReopenTasks() {
			return reopenTasks;
		}

		public void setReopenTasks(String reopenTasks) {
			this.reopenTasks = reopenTasks;
		}

		public String getRequestforclosuerTasks() {
			return requestforclosuerTasks;
		}

		public void setRequestforclosuerTasks(String requestforclosuerTasks) {

			this.requestforclosuerTasks = requestforclosuerTasks;
		}

		public String getRejectsTasks() {
			return rejectsTasks;
		}

		public void setRejectsTasks(String rejectsTasks) {
			this.rejectsTasks = rejectsTasks;
		}

		public String getTotalTasks() {
			return totalTasks;
		}

		public void setTotalTasks(String totalTasks) {
			this.totalTasks = totalTasks;
		}
	}
}

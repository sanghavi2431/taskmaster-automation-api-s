package responseModelSupervisor;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SubmittedTaskAllocationResponse {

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

		@JsonProperty("task_status")
		private List<TaskStatus> taskStatus;

		@JsonProperty("task_images")
		private List<String> taskImages;

		// =============================================

		public List<TaskStatus> getTaskStatus() {
			return taskStatus;
		}

		public void setTaskStatus(List<TaskStatus> taskStatus) {

			this.taskStatus = taskStatus;
		}

		public List<String> getTaskImages() {
			return taskImages;
		}

		public void setTaskImages(List<String> taskImages) {

			this.taskImages = taskImages;
		}
	}

	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class TaskStatus {

		@JsonProperty("status")
		private Integer status;

		@JsonProperty("task_id")
		private String taskId;

		@JsonProperty("task_name")
		private String taskName;

		// =============================================

		public Integer getStatus() {
			return status;
		}

		public void setStatus(Integer status) {
			this.status = status;
		}

		public String getTaskId() {
			return taskId;
		}

		public void setTaskId(String taskId) {
			this.taskId = taskId;
		}

		public String getTaskName() {
			return taskName;
		}

		public void setTaskName(String taskName) {
			this.taskName = taskName;
		}
	}
}

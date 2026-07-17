package responseModelAdmin;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TaskByCategoryResponse {

	@JsonProperty("results")
	private List<TaskCategory> results;

	@JsonProperty("success")
	private boolean success;

	// =========================================
	// TASK CATEGORY
	// =========================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class TaskCategory {

		@JsonProperty("id")
		private Integer id;

		@JsonProperty("image_url")
		private String imageUrl;

		@JsonProperty("task_name")
		private String taskName;

		@JsonProperty("status")
		private Boolean status;

		@JsonProperty("category")
		private String category;

		@JsonProperty("required_time")
		private Integer requiredTime;

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getImageUrl() {
			return imageUrl;
		}

		public void setImageUrl(String imageUrl) {
			this.imageUrl = imageUrl;
		}

		public String getTaskName() {
			return taskName;
		}

		public void setTaskName(String taskName) {
			this.taskName = taskName;
		}

		public Boolean getStatus() {
			return status;
		}

		public void setStatus(Boolean status) {
			this.status = status;
		}

		public String getCategory() {
			return category;
		}

		public void setCategory(String category) {
			this.category = category;
		}

		public Integer getRequiredTime() {
			return requiredTime;
		}

		public void setRequiredTime(Integer requiredTime) {
			this.requiredTime = requiredTime;
		}
	}

	// =========================================
	// ROOT GETTERS
	// =========================================

	public List<TaskCategory> getResults() {
		return results;
	}

	public void setResults(List<TaskCategory> results) {
		this.results = results;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}
}
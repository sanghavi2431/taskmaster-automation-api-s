package responseModelJanitor;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TaskTemplateResponse {

	@JsonProperty("results")
	private Results results;

	@JsonProperty("success")
	private Boolean success;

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

		@JsonProperty("template_id")
		private String templateId;

		@JsonProperty("tasks")
		private List<Task> tasks;

		public String getTemplateId() {
			return templateId;
		}

		public void setTemplateId(String templateId) {
			this.templateId = templateId;
		}

		public List<Task> getTasks() {
			return tasks;
		}

		public void setTasks(List<Task> tasks) {
			this.tasks = tasks;
		}
	}

	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Task {

		@JsonProperty("task_id")
		private String taskId;

		@JsonProperty("task_name")
		private String taskName;

		@JsonProperty("translated_task_names")
		private String translatedTaskNames;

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

		public String getTranslatedTaskNames() {
			return translatedTaskNames;
		}

		public void setTranslatedTaskNames(String translatedTaskNames) {
			this.translatedTaskNames = translatedTaskNames;
		}
	}
}
package validators_Janitor;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelJanitor.TaskTemplateResponse;
import responseModelJanitor.TaskTemplateResponse.Task;
import validators.SchemaValidator;

public final class TaskTemplateValidator {

	private TaskTemplateValidator() {
	}

	// =====================================================

	public static void validateTaskTemplate(

			Response response,

			Map<String, String> data) {

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		SchemaValidator.validate(response, "schemas/task-template-schema.json");

		TaskTemplateResponse apiResponse = response.as(TaskTemplateResponse.class);

		Assert.assertTrue(apiResponse.getSuccess(), "Success flag false");

		Assert.assertNotNull(apiResponse.getResults(), "Results null");

		validateTemplateId(apiResponse.getResults().getTemplateId());

		validateTasks(apiResponse.getResults().getTasks(), data);
	}

	// =====================================================

	private static void validateTemplateId(String templateId) {

		Assert.assertNotNull(templateId, "Template id null");

		Assert.assertFalse(templateId.isBlank(), "Template id empty");

		Assert.assertTrue(templateId.matches("\\d+"), "Invalid template id");
	}

	// =====================================================

	private static void validateTasks(List<Task> tasks, Map<String, String> data) {

		Assert.assertNotNull(tasks, "Tasks list null");

		if (tasks.isEmpty()) {

			return;
		}

		for (Task task : tasks) {

			validateTask(task);
		}

		// ==========================================
		// Optional Dynamic Validation
		// ==========================================

//		if (data.containsKey("expected_task_count")) {
//
//			Assert.assertEquals(tasks.size(), Integer.parseInt(data.get("expected_task_count")), "Task count mismatch");
//		}
	}

	// =====================================================

	private static void validateTask(Task task) {

		// Task Id

		Assert.assertNotNull(task.getTaskId());

		Assert.assertTrue(task.getTaskId().matches("\\d+"), "Invalid task id");

		// Task Name

		Assert.assertNotNull(task.getTaskName());

		Assert.assertFalse(task.getTaskName().trim().isBlank(), "Task name empty");

		// Translation

		Assert.assertNotNull(task.getTranslatedTaskNames());

		Assert.assertFalse(task.getTranslatedTaskNames().trim().isBlank(),

				"Translated task name empty");
	}
}

package validators_supervisor;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelSupervisor.SubmittedTaskAllocationResponse;
import responseModelSupervisor.SubmittedTaskAllocationResponse.TaskStatus;
import validators.SchemaValidator;

public final class SubmittedTaskAllocationValidator {

	private SubmittedTaskAllocationValidator() {
	}

	// =====================================================

	public static void validate(Response response, Map<String, String> data) {

		// =================================================
		// STATUS CODE
		// =================================================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// =================================================
		// SCHEMA VALIDATION
		// =================================================

		SchemaValidator.validate(response, "schemas/submitted-task-allocation-schema.json");

		// =================================================
		// RESPONSE MODEL
		// =================================================

		SubmittedTaskAllocationResponse apiResponse = response.as(SubmittedTaskAllocationResponse.class);

		Assert.assertNotNull(apiResponse, "Response model is null");

		Assert.assertTrue(apiResponse.getSuccess(), "Success flag is false");

		Assert.assertNotNull(apiResponse.getResults(), "Results object is null");

		validateTaskStatus(apiResponse.getResults().getTaskStatus(), data);

		validateTaskImages(apiResponse.getResults().getTaskImages());
	}

	// =====================================================

	private static void validateTaskStatus(List<TaskStatus> tasks, Map<String, String> data) {

		Assert.assertNotNull(tasks, "Task status list is null");

		Assert.assertFalse(tasks.isEmpty(), "Task status list is empty");

		Set<String> uniqueTaskIds = new HashSet<>();

		for (TaskStatus task : tasks) {

			// =============================================
			// TASK ID
			// =============================================

			Assert.assertNotNull(task.getTaskId(), "Task id is null");

			Assert.assertTrue(task.getTaskId().matches("\\d+"), "Invalid task id");

			// =============================================
			// TASK NAME
			// =============================================

			Assert.assertNotNull(task.getTaskName(), "Task name is null");

			Assert.assertFalse(task.getTaskName().trim().isBlank(), "Task name empty");

			// =============================================
			// STATUS
			// =============================================

			Assert.assertNotNull(task.getStatus(), "Status is null");

			Assert.assertTrue(task.getStatus() == 0 || task.getStatus() == 1,
					"Invalid task status : " + task.getStatus());

			// =============================================
			// DUPLICATE TASK ID CHECK
			// =============================================

			Assert.assertTrue(

					uniqueTaskIds.add(task.getTaskId()),

					"Duplicate task id found : " + task.getTaskId());
		}

		// =============================================
		// DYNAMIC VALIDATION
		// =============================================

		validateTaskMapping(tasks, data);
	}

	// =====================================================

	private static void validateTaskMapping(List<TaskStatus> tasks, Map<String, String> data) {

		Assert.assertTrue(data.containsKey("task_ids"), "task_ids missing in test data");

		Assert.assertTrue(data.containsKey("task_names"), "task_names missing in test data");

		String[] taskIds = data.get("task_ids").split(",");

		String[] taskNames = data.get("task_names").split(",");

		Assert.assertEquals(taskIds.length, taskNames.length, "Task IDs and Task Names count mismatch");

		Map<String, String> expectedTasks = new HashMap<>();

		for (int i = 0; i < taskIds.length; i++) {

			expectedTasks.put(taskIds[i].trim(), taskNames[i].trim());
		}

		Assert.assertEquals(tasks.size(), expectedTasks.size(), "Task count mismatch");

		for (TaskStatus task : tasks) {

			String expectedTaskName = expectedTasks.get(task.getTaskId());

			Assert.assertNotNull(expectedTaskName, "Unexpected task id found : " + task.getTaskId());

			Assert.assertEquals(task.getTaskName().trim(), expectedTaskName.trim(),
					"Task name mismatch for task id : " + task.getTaskId());
		}
	}

	// =====================================================

	private static void validateTaskImages(List<String> taskImages) {

		Assert.assertNotNull(taskImages, "Task images list is null");

		for (String image : taskImages) {

			Assert.assertFalse(image.isBlank(), "Image URL empty");

			Assert.assertTrue(image.startsWith("http"), "Invalid image URL");

			Assert.assertTrue(image.contains("/Images/Tasks/"), "Invalid task image path");
		}
	}
}

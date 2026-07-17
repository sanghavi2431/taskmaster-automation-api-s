package validators;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.TaskByCategoryResponse;
import responseModelAdmin.TaskByCategoryResponse.TaskCategory;
import validator.GenericValidator;

public final class TaskByCategoryResponseValidator {

	private TaskByCategoryResponseValidator() {
	}

	public static void validate(Response response, String expectedCategory) {

		// =====================================
		// STATUS CODE
		// =====================================

		GenericValidator.validateStatusCode(response, 200);

		// =====================================
		// SCHEMA VALIDATION
		// =====================================

		SchemaValidator.validate(response, "schemas/taskByCategory-response-schema.json");

		// =====================================
		// DESERIALIZATION
		// =====================================

		TaskByCategoryResponse taskResponse = response.as(TaskByCategoryResponse.class);

		// =====================================
		// SUCCESS FLAG
		// =====================================

		Assert.assertTrue(taskResponse.isSuccess(), "Success flag is false");

		// =====================================
		// RESULTS
		// =====================================

		List<TaskCategory> tasks = taskResponse.getResults();

		Assert.assertNotNull(tasks, "Task list is null");

		Assert.assertFalse(tasks.isEmpty(), "Task list is empty");

		// =====================================
		// VALID CATEGORIES
		// =====================================

		List<String> validCategories = Arrays.asList("Home", "Office", "Restaurant", "Others");

		Assert.assertTrue(validCategories.contains(expectedCategory),

				"Invalid expected category");

		// =====================================
		// TASK VALIDATION
		// =====================================

		for (TaskCategory task : tasks) {

			// ================================
			// ID
			// ================================

			Assert.assertNotNull(task.getId(), "Task ID is null");

			Assert.assertTrue(task.getId() > 0, "Invalid task ID");

			// ================================
			// TASK NAME
			// ================================

			GenericValidator.validateNotEmpty(task.getTaskName(), "Task name");

			// ================================
			// STATUS
			// ================================

			Assert.assertTrue(task.getStatus(), "Task status is false");

			// ================================
			// CATEGORY
			// ================================

			Assert.assertEquals(task.getCategory(), expectedCategory, "Category mismatch");

			// ================================
			// REQUIRED TIME
			// ================================

			Assert.assertNotNull(task.getRequiredTime(), "Required time is null");

			Assert.assertTrue(task.getRequiredTime() > 0, "Invalid required time");

			// ================================
			// IMAGE URL
			// ================================

			Assert.assertNotNull(task.getImageUrl(), "Image URL is null");
		}
	}
}
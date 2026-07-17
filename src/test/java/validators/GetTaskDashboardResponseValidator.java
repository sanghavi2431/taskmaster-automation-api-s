package validators;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.GetTaskDashboardResponse;
import responseModelAdmin.GetTaskDashboardResponse.TaskMonitoring;
import validator.GenericValidator;

public final class GetTaskDashboardResponseValidator {

	private GetTaskDashboardResponseValidator() {
	}

	public static void validate(Response response, Map<String, String> data) {

		// =====================================
		// STATUS CODE
		// =====================================

		GenericValidator.validateStatusCode(response, 200);

		// =====================================
		// SCHEMA
		// =====================================

		SchemaValidator.validate(response, "schemas/getTaskDashboard-response-schema.json");

		// =====================================
		// DESERIALIZATION
		// =====================================

		GetTaskDashboardResponse dashboard = response.as(GetTaskDashboardResponse.class);

		// =====================================
		// SUCCESS
		// =====================================

		Assert.assertTrue(dashboard.isSuccess(), "Success flag false");

		// =====================================
		// TASK MONITORING
		// =====================================

		List<TaskMonitoring> tasks = dashboard.getResults().getTaskMonitoring();

		Assert.assertNotNull(tasks, "Task monitoring null");

//		Assert.assertFalse(tasks.isEmpty(), "Task monitoring empty");

		// =====================================
		// PENDING COUNT
		// =====================================

		Assert.assertEquals(dashboard.getResults().getTaskClosurePending().intValue(),

				Integer.parseInt(data.get("task_closure_pending")),

				"Pending task mismatch");

		// =====================================
		// TASK VALIDATION
		// =====================================

		for (TaskMonitoring task : tasks) {

			GenericValidator.validatePositive(task.getAllocationId(), "Allocation ID");

			GenericValidator.validatePositive(task.getTemplateId(), "Template ID");

			GenericValidator.validateNotEmpty(task.getJanitorName(), "Janitor name");

			GenericValidator.validateNotEmpty(task.getStatus(), "Status");

			Assert.assertEquals(task.getStatus(), "Pending", "Task status mismatch");

//			Assert.assertDoesNotThrow(() -> Instant.parse(task.getStartTime()),
//
//					"Invalid task start time");

			Assert.assertNotNull(task.getTaskNames(), "Task names null");

			Assert.assertFalse(task.getTaskNames().isEmpty(), "Task names empty");

			GenericValidator.validateNotEmpty(task.getTaskTemplateName(), "Task template name");
		}

		// =====================================
		// WAH SCORE URL
		// =====================================

		String wahUrl = dashboard.getResults().getWahScoreUrl();

		GenericValidator.validateNotEmpty(wahUrl, "WAH score URL");

		Assert.assertTrue(wahUrl.startsWith("https://"), "Invalid WAH URL");
	}
}
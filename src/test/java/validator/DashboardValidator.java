package validator;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;

public final class DashboardValidator {

	private DashboardValidator() {
	}

	public static void validate(Response response, Map<String, String> data) {

		GenericValidator.validateSuccess(response);

		Assert.assertEquals(response.jsonPath().getInt("results.task_closure_pending"),

				Integer.parseInt(data.get("task_closure_pending")),

				"Task count mismatch");

		List<Map<String, Object>> monitoring = response.jsonPath().getList("results.Task_monitoring");

		Assert.assertFalse(monitoring.isEmpty(), "Task monitoring empty");

		for (int i = 0; i < monitoring.size(); i++) {

			GenericValidator.validatePositive(
					response.jsonPath().getInt("results.Task_monitoring[" + i + "].allocation_id"),

					"Allocation ID");

			GenericValidator.validatePositive(
					response.jsonPath().getInt("results.Task_monitoring[" + i + "].template_id"),

					"Template ID");

			GenericValidator.validateNotEmpty(
					response.jsonPath().getString("results.Task_monitoring[" + i + "].janitor_name"),

					"Janitor name");

			GenericValidator.validateNotEmpty(
					response.jsonPath().getString("results.Task_monitoring[" + i + "].status"),

					"Status");
		}
	}

	public static String fetchJanitorId(Response response, String janitorName) {

		int size = response.jsonPath().getList("results").size();

		for (int i = 0; i < size; i++) {

			String actualName = response.jsonPath().getString("results[" + i + "].janitor_name");

			if (actualName.equalsIgnoreCase(janitorName)) {

				return String.valueOf(response.jsonPath().getInt("results[" + i + "].janitor_id"));
			}
		}

		Assert.fail("Janitor not found: " + janitorName);

		return null;
	}
	
	public static String fetchAllJanitorId(Response response, String janitorName) {

		int size = response.jsonPath().getList("results.data").size();

		for (int i = 0; i < size; i++) {

			String actualName = response.jsonPath().getString("results.data[" + i + "].janitor_name");

			if (actualName.equalsIgnoreCase(janitorName)) {

				return String.valueOf(response.jsonPath().getInt("results.data[" + i + "].janitor_id"));
			}
		}

		Assert.fail("Janitor not found: " + janitorName);

		return null;
	}
}
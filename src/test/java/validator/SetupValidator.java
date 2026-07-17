package validator;

import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;

public final class SetupValidator {

	private SetupValidator() {
	}

	public static void validate(Response response, Map<String, String> data, Integer clientId) {

		GenericValidator.validateStatusCode(response, 201);

		GenericValidator.validateSuccess(response);

		Assert.assertEquals(response.jsonPath().getInt("results.client_id"),

				clientId.intValue(),

				"Client ID mismatch");

		Assert.assertEquals(response.jsonPath().getInt("results.auto_task_mapping_rows"),

				Integer.parseInt(data.get("task_count")),

				"Task count mismatch");

		Assert.assertEquals(response.jsonPath().getList("results.janitor_ids").size(),

				Integer.parseInt(data.get("janitor_count")),

				"Janitor count mismatch");

		Assert.assertEquals(response.jsonPath().getList("results.task_template_ids").size(),

				Integer.parseInt(data.get("task_count")),

				"Task template count mismatch");
	}
}
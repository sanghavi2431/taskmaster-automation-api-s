package validators_supervisor;

import java.util.Map;

import org.testng.Assert;

import enums.TaskType;
import io.restassured.response.Response;
import responseModelSupervisor.UpdateStatusResponse;
import validators.SchemaValidator;

public final class UpdateStatusValidator {

	private UpdateStatusValidator() {
	}

	// =====================================================

	public static void validate(

			Response response,

			Map<String, String> data, TaskType type) {

		// =================================================
		// STATUS CODE VALIDATION
		// =================================================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// =================================================
		// SCHEMA VALIDATION
		// =================================================

		SchemaValidator.validate(response, "schemas/update-status-schema.json");

		// =================================================
		// RESPONSE MODEL
		// =================================================

		UpdateStatusResponse apiResponse = response.as(UpdateStatusResponse.class);
		Assert.assertNotNull(apiResponse, "Response model null");

		// =================================================
		// SUCCESS VALIDATION
		// =================================================

		Assert.assertTrue(apiResponse.getSuccess(), "Success flag false");

		// =================================================
		// RESULTS VALIDATION
		// =================================================

		Assert.assertNotNull(apiResponse.getResults(), "Results object null");

		validateCurrentTaskStatus(apiResponse.getResults().getCurrentTaskStatus(), data, type);
	}

	// =====================================================

	private static void validateCurrentTaskStatus(Integer actualStatus, Map<String, String> data, TaskType type) {

		Assert.assertNotNull(actualStatus, "Current task status null");

		// =================================================
		// VALID STATUS CHECK
		// =================================================

		Assert.assertTrue(actualStatus == type.getIndex(), "Invalid task status");

		// =================================================
		// DYNAMIC VALIDATION
		// =================================================

//		if (data.containsKey("status")) {
//			Integer expectedStatus = type.getIndex();
//
//			Assert.assertEquals(actualStatus, expectedStatus, "Task status mismatch");
//		}
	}
}

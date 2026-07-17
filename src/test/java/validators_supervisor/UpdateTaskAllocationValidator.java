package validators_supervisor;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelSupervisor.UpdateTaskAllocationResponse;
import validators.SchemaValidator;

public final class UpdateTaskAllocationValidator {

	private UpdateTaskAllocationValidator() {
	}

	// =====================================================

	public static void validate(Response response) {

		// =====================================================
		// STATUS CODE VALIDATION
		// =====================================================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// =====================================================
		// SCHEMA VALIDATION
		// =====================================================

		SchemaValidator.validate(response, "schemas/update-task-allocation-schema.json");

		// =====================================================
		// RESPONSE MODEL MAPPING
		// =====================================================

		UpdateTaskAllocationResponse apiResponse = response.as(UpdateTaskAllocationResponse.class);

		Assert.assertNotNull(apiResponse, "Response model null");

		// =====================================================
		// SUCCESS VALIDATION
		// =====================================================

		Assert.assertTrue(apiResponse.getSuccess(), "Success flag false");

		// =====================================================
		// RESULTS VALIDATION
		// =====================================================

		Assert.assertNotNull(apiResponse.getResults(), "Results object null");

		validateMessage(apiResponse.getResults().getMessage());
	}

	// =====================================================

	private static void validateMessage(String message) {

		Assert.assertNotNull(message, "Message null");

		Assert.assertFalse(message.isBlank(), "Message empty");

		// =====================================================
		// BUSINESS VALIDATION
		// =====================================================

		Assert.assertTrue(message.equalsIgnoreCase("Record updated sucessfully!"),
				"Unexpected success message : " + message);
	}
}
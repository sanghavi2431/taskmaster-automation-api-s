package validators_Janitor;


import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelJanitor.SubmitTaskResponse;
import validators.SchemaValidator;

public final class SubmitTaskValidator {

	private SubmitTaskValidator() {
	}

	// =====================================================

	public static void validateSubmitTask(

			Response response,

			Map<String, String> data) {

		// ==========================================
		// STATUS CODE
		// ==========================================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// ==========================================
		// SCHEMA VALIDATION
		// ==========================================

		SchemaValidator.validate(response, "schemas/submit-task-schema.json");

		// ==========================================
		// RESPONSE MODEL
		// ==========================================

		SubmitTaskResponse submitResponse = response.as(SubmitTaskResponse.class);

		Assert.assertNotNull(submitResponse, "Response model is null");

		// ==========================================
		// SUCCESS FLAG
		// ==========================================

		Assert.assertTrue(submitResponse.getSuccess(), "Success flag is false");

		// ==========================================
		// RESPONSE MESSAGE
		// ==========================================

		validateMessage(submitResponse.getResults(), data);
	}

	// =====================================================

	private static void validateMessage(

			String actualMessage,

			Map<String, String> data) {

		Assert.assertNotNull(actualMessage, "Message is null");

		Assert.assertFalse(actualMessage.trim().isEmpty(), "Message is empty");

		Assert.assertTrue(

				actualMessage.toLowerCase().contains("submitted"),

				"Task submission message missing");

		// ==========================================
		// OPTIONAL DYNAMIC VALIDATION
		// ==========================================

//		if (data.containsKey("expected_message")) {
//
//			Assert.assertEquals(
//
//					actualMessage,
//
//					data.get("expected_message"),
//
//					"Response message mismatch");
//		}
	}
}

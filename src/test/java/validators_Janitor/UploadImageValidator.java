package validators_Janitor;

import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelJanitor.UploadImageResponse;
import validators.SchemaValidator;

public final class UploadImageValidator {

	private UploadImageValidator() {
	}

	// =====================================================

	public static void validateUploadImage(

			Response response,

			Map<String, String> data) {

		// ==========================================
		// STATUS CODE
		// ==========================================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// ==========================================
		// SCHEMA VALIDATION
		// ==========================================

		SchemaValidator.validate(response, "schemas/upload-image-schema.json");

		// ==========================================
		// RESPONSE MODEL
		// ==========================================

		UploadImageResponse uploadResponse = response.as(UploadImageResponse.class);

		Assert.assertNotNull(uploadResponse, "Response model is null");

		// ==========================================
		// SUCCESS FLAG
		// ==========================================

		Assert.assertTrue(uploadResponse.getSuccess(), "Success flag is false");

		// ==========================================
		// RESULTS MESSAGE
		// ==========================================

		validateMessage(uploadResponse.getResults(), data);
	}

	// =====================================================

	private static void validateMessage(

			String actualMessage,

			Map<String, String> data) {

		Assert.assertNotNull(actualMessage, "Message is null");

		Assert.assertFalse(actualMessage.isBlank(), "Message is empty");

		Assert.assertTrue(

				actualMessage.toLowerCase().contains("uploaded"),

				"Upload success message missing");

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
//					"Message mismatch");
//		}
	}
}

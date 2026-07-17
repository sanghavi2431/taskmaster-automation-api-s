package validators;

import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.CheckMobileResponse;
import validator.GenericValidator;

public final class CheckMobileResponseValidator {

	private CheckMobileResponseValidator() {
	}

	public static void validate(Response response, Map<String, String> data) {

		// =====================================
		// STATUS CODE
		// =====================================

		GenericValidator.validateStatusCode(response, 200);

		// =====================================
		// SCHEMA VALIDATION
		// =====================================

		SchemaValidator.validate(response, "schemas/checkMobile-response-schema.json");

		// =====================================
		// DESERIALIZATION
		// =====================================

		CheckMobileResponse mobileResponse = response.as(CheckMobileResponse.class);

		// =====================================
		// SUCCESS FLAG
		// =====================================

		Assert.assertTrue(mobileResponse.isSuccess(), "Success flag is false");

		// =====================================
		// RESULTS
		// =====================================

		Assert.assertNotNull(mobileResponse.getResults(), "Results object is null");

		// =====================================
		// AVAILABLE
		// =====================================

		Boolean available = mobileResponse.getResults().getAvailable();

		Assert.assertNotNull(available, "Available flag is null");

		// =====================================
		// EXPECTED AVAILABILITY
		// =====================================

		Boolean expectedAvailable = true;//Boolean.parseBoolean(data.get("mobileAvailable"));

		Assert.assertEquals(available, expectedAvailable, "Mobile availability mismatch");

		// =====================================
		// MESSAGE
		// =====================================

		String actualMessage = mobileResponse.getResults().getMessage();

		GenericValidator.validateNotEmpty(actualMessage, "Message");

		// =====================================
		// BUSINESS MESSAGE VALIDATION
		// =====================================

		if (available) {

			Assert.assertEquals(actualMessage, "Mobile number is available.", "Available message mismatch");
		}

		else {

			Assert.assertTrue(actualMessage.toLowerCase().contains("already"),

					"Unavailable message mismatch");
		}

		// =====================================
		// NEGATIVE VALIDATION
		// =====================================

		Assert.assertFalse(actualMessage.toLowerCase().contains("error"),

				"Unexpected error message found");
	}
}
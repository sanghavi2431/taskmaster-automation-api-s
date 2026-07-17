package validators;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.ClientSignupResponse;
import validator.GenericValidator;

public final class ClientSignupResponseValidator {

	private ClientSignupResponseValidator() {
	}

	public static void validate(Response response) {

		// =====================================
		// STATUS CODE
		// =====================================

		GenericValidator.validateStatusCode(response, 201);

		// =====================================
		// SCHEMA VALIDATION
		// =====================================

		SchemaValidator.validate(response, "schemas/clientSignup-response-schema.json");

		// =====================================
		// DESERIALIZATION
		// =====================================

		ClientSignupResponse signupResponse = response.as(ClientSignupResponse.class);

		// =====================================
		// SUCCESS FLAG
		// =====================================

		Assert.assertTrue(signupResponse.isSuccess(), "Success flag is false");

		// =====================================
		// RESULTS OBJECT
		// =====================================

		Assert.assertNotNull(signupResponse.getResults(), "Results object is null");

		// =====================================
		// MESSAGE
		// =====================================

		String actualMessage = signupResponse.getResults().getMessage();

		GenericValidator.validateNotEmpty(actualMessage, "Signup message");

		Assert.assertEquals(actualMessage, "Created Successfully", "Message mismatch");

		// =====================================
		// NEGATIVE VALIDATION
		// =====================================

		String lowerMessage = actualMessage.toLowerCase();

		Assert.assertFalse(lowerMessage.contains("error"), "Unexpected error message found");

		Assert.assertFalse(lowerMessage.contains("failed"), "Unexpected failed message found");
	}
}
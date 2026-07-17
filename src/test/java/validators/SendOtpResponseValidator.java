package validators;

import java.util.UUID;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.SendOtpResponse;

public final class SendOtpResponseValidator {

	private SendOtpResponseValidator() {
	}

	public static void validate(Response response) {

		// ===== STATUS CODE =====

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// ===== SCHEMA VALIDATION =====

		SchemaValidator.validate(response, "schemas/send-otp-schema.json");

		// ===== DESERIALIZE =====

		SendOtpResponse otpResponse = response.as(SendOtpResponse.class);

		// ===== BUSINESS VALIDATION =====

		Assert.assertTrue(otpResponse.isSuccess(), "Success flag is false");

		Assert.assertNotNull(otpResponse.getResults(), "Results object is null");

		String requestId = otpResponse.getResults().getRequest_id();

		Assert.assertNotNull(requestId, "Request ID is null");

		Assert.assertFalse(requestId.isBlank(), "Request ID is blank");

		// ===== UUID FORMAT VALIDATION =====

		try {

			UUID.fromString(requestId);

		} catch (IllegalArgumentException e) {

			Assert.fail("Invalid UUID format for request_id: " + requestId);
		}
	}
}
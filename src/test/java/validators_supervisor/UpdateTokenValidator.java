package validators_supervisor;

import java.util.List;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelSupervisor.UpdateTokenResponse;
import responseModelSupervisor.UpdateTokenResponse.Result;
import validators.SchemaValidator;

public final class UpdateTokenValidator {

	private UpdateTokenValidator() {
	}

	public static void validate(Response response, Integer roleId) {

		// =====================================================
		// STATUS CODE
		// =====================================================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// =====================================================
		// SCHEMA VALIDATION
		// =====================================================

		SchemaValidator.validate(response, "schemas/supervisor-update-token-schema.json");

		// =====================================================
		// DESERIALIZE RESPONSE
		// =====================================================

		UpdateTokenResponse updateResponse =

				response.as(UpdateTokenResponse.class);

		// =====================================================
		// SUCCESS VALIDATION
		// =====================================================

		Assert.assertTrue(updateResponse.getSuccess(), "Success flag false");

		// =====================================================
		// RESULTS VALIDATION
		// =====================================================

		List<Result> results = updateResponse.getResults();

		Assert.assertNotNull(results, "Results null");

		Assert.assertFalse(results.isEmpty(), "Results empty");

		for (Result result : results) {

			validateUser(result, roleId);
		}
	}

	// =====================================================
	// USER VALIDATION
	// =====================================================

	private static void validateUser(Result result, Integer roleId) {

		// =====================================================
		// ID VALIDATION
		// =====================================================

		Assert.assertTrue(result.getId() > 0, "Invalid id");

		// =====================================================
		// NAME VALIDATION
		// =====================================================

		validateNotBlank(result.getName(), "name");

		// =====================================================
		// MOBILE VALIDATION
		// =====================================================

		Assert.assertTrue(result.getMobile().matches("\\d{10}"), "Invalid mobile");

		// =====================================================
		// ROLE VALIDATION
		// =====================================================

		Assert.assertEquals(result.getRoleId(), roleId, "Invalid supervisor role_id");

		// =====================================================
		// GENDER VALIDATION
		// =====================================================

		Assert.assertTrue(result.getGender().equalsIgnoreCase("Male") || result.getGender().equalsIgnoreCase("Female")
				|| result.getGender().equalsIgnoreCase("Others"), "Invalid gender");

		// =====================================================
		// STATUS VALIDATION
		// =====================================================

		Assert.assertNotNull(result.getStatus(), "Status null");

		// =====================================================
		// CLIENT ID VALIDATION
		// =====================================================

		Assert.assertTrue(result.getClientId() > 0, "Invalid client_id");

		// =====================================================
		// PASSWORD VALIDATION
		// =====================================================

		validateNotBlank(result.getPassword(), "password");

		Assert.assertTrue(result.getPassword().startsWith("$2"), "Invalid bcrypt password");

		// =====================================================
		// FCM TOKEN VALIDATION
		// =====================================================

		validateNotBlank(result.getFcmToken(), "fcm_token");

		Assert.assertTrue(result.getFcmToken().length() >= 50, "Invalid FCM token");

		// =====================================================
		// LANGUAGE CODES VALIDATION
		// =====================================================

		Assert.assertNotNull(result.getLanguageCodes(), "language_codes null");

		Assert.assertFalse(result.getLanguageCodes().isEmpty(), "language_codes empty");

		result.getLanguageCodes().forEach(language -> {

			Assert.assertFalse(language.isBlank(), "Blank language code");
		});

		// =====================================================
		// OPTIONAL FIELD VALIDATIONS
		// =====================================================

		if (result.getStartTime() != null) {

			Assert.assertFalse(result.getStartTime().isBlank(), "Blank start_time");
		}

		if (result.getEndTime() != null) {

			Assert.assertFalse(result.getEndTime().isBlank(), "Blank end_time");
		}

		if (result.getEmail() != null) {

			Assert.assertTrue(result.getEmail().contains("@"), "Invalid email");
		}

		// =====================================================
		// BUSINESS VALIDATIONS
		// =====================================================

		validateBusinessRules(result, roleId);
	}

	// =====================================================
	// BUSINESS RULES
	// =====================================================

	private static void validateBusinessRules(Result result, Integer roleId) {

		// =========================================
		// ROLE BUSINESS VALIDATION
		// =========================================

		Assert.assertEquals(result.getRoleId(), roleId, "User is not supervisor");

		// =========================================
		// STATUS VALIDATION
		// =========================================

		Assert.assertTrue(result.getStatus(), "Supervisor inactive");

		// =========================================
		// ADDRESS VALIDATION
		// =========================================

		Assert.assertNotNull(result.getAddress(), "Address null");

		// =========================================
		// CITY VALIDATION
		// =========================================

		Assert.assertNotNull(result.getCity(), "City null");

		// =========================================
		// LANGUAGE BUSINESS VALIDATION
		// =========================================

		Assert.assertTrue(

				result.getLanguageCodes().contains("en") || result.getLanguageCodes().contains("hi")
						|| result.getLanguageCodes().contains("te") || result.getLanguageCodes().contains("mr")
						|| result.getLanguageCodes().contains("kn"),
				"Unsupported language");

		// =========================================
		// PASSWORD ENCRYPTION VALIDATION
		// =========================================

		Assert.assertTrue(result.getPassword().startsWith("$2b$"), "Password not encrypted");
	}

	// =====================================================
	// COMMON STRING VALIDATION
	// =====================================================

	private static void validateNotBlank(String value, String fieldName) {

		Assert.assertNotNull(value, fieldName + " null");

		Assert.assertFalse(value.isBlank(), fieldName + " blank");
	}
}

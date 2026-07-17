package validators_supervisor;


import org.testng.Assert;

import io.restassured.response.Response;
import responseModelSupervisor.VerifyOtpSupervisorResponse;
import responseModelSupervisor.VerifyOtpSupervisorResponse.Checkpoint;
import responseModelSupervisor.VerifyOtpSupervisorResponse.Results;
import validator.GenericValidator;
import validators.SchemaValidator;

public final class VerifyOtpSupervisorValidator {

	private VerifyOtpSupervisorValidator() {
	}

	public static void validate(Response response, String expectedName,String expectedMobile, Integer roleId) {

		// =========================================
		// STATUS CODE
		// =========================================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// =========================================
		// SCHEMA VALIDATION
		// =========================================

		SchemaValidator.validate(response, "schemas/verify-otp-supervisor-schema.json");

		// =========================================
		// DESERIALIZE
		// =========================================

		VerifyOtpSupervisorResponse verifyResponse =

				response.as(VerifyOtpSupervisorResponse.class);

		// =========================================
		// SUCCESS
		// =========================================

		Assert.assertTrue(verifyResponse.getSuccess(), "Success flag false");

		// =========================================
		// RESULTS
		// =========================================

		Results results = verifyResponse.getResults();

		Assert.assertNotNull(results, "Results null");

		// =========================================
		// ID VALIDATION
		// =========================================

		Assert.assertTrue(results.getId() > 0, "Invalid id");

		// =========================================
		// NAME VALIDATION
		// =========================================

		Assert.assertNotNull(results.getName(), "Name null");

		Assert.assertFalse(results.getName().isBlank(), "Name blank");
		
		Assert.assertEquals(results.getName(), expectedName, "Invalid supervisor name");

		// =========================================
		// MOBILE VALIDATION
		// =========================================

		Assert.assertTrue(

				results.getMobile().matches("\\d{10}"),

				"Invalid mobile");

		Assert.assertEquals(results.getMobile(), expectedMobile, "Invalid supervisor mobile");
		// =========================================
		// ROLE VALIDATION
		// =========================================

		Assert.assertEquals(results.getRoleId(), roleId, "Invalid supervisor role id");

		// =========================================
		// CLIENT ID
		// =========================================

		Assert.assertTrue(results.getClientId() > 0, "Invalid client id");

		// =========================================
		// PLAN VALIDATION
		// =========================================

		if (results.getPlanId() != null) {

			Assert.assertTrue(results.getPlanId() > 0, "Invalid plan id");
		}

		// =========================================
		// EXPIRY DATE
		// =========================================

		GenericValidator.validateIsoDateTime(results.getExpiryDate(),
				"expiry_date");

		// =========================================
		// TOKEN VALIDATION
		// =========================================

		Assert.assertNotNull(results.getToken(), "Token null");

		Assert.assertFalse(results.getToken().isBlank(), "Token blank");

		Assert.assertTrue(

				results.getToken().split("\\.").length == 3,

				"Invalid JWT token");

		// =========================================
		// FCM TOKEN
		// =========================================

		//Assert.assertNotNull(results.getFcmToken(), "FCM token null");//should not be null

		//Assert.assertFalse(results.getFcmToken().isBlank(), "FCM token blank");//should not be null

		// =========================================
		// LANGUAGE CODES
		// =========================================

		Assert.assertNotNull(results.getLanguageCodes(), "Language codes null");

		Assert.assertFalse(results.getLanguageCodes().isEmpty(), "Language codes empty");

		results.getLanguageCodes().forEach(language -> {

			Assert.assertFalse(language.isBlank(), "Blank language code");
		});

		// =========================================
		// CHECKPOINT VALIDATION
		// =========================================

		validateCheckpoint(results.getCheckpoint());

		// =========================================
		// ROLES ACCESS
		// =========================================

		Assert.assertNotNull(results.getRolesaccess(), "Rolesaccess null");

		// =========================================
		// PERMISSIONS
		// =========================================

		Assert.assertNotNull(results.getPermissions(), "Permissions null");
	}

	// =====================================================
	// CHECKPOINT VALIDATION
	// =====================================================

	private static void validateCheckpoint(Checkpoint checkpoint) {

		Assert.assertNotNull(checkpoint, "Checkpoint null");

		Assert.assertNotNull(checkpoint.getBlock(), "block null");

		Assert.assertNotNull(checkpoint.getShift(), "shift null");

		Assert.assertNotNull(checkpoint.getClient(), "client null");

		Assert.assertNotNull(checkpoint.getCluster(), "cluster null");

		Assert.assertNotNull(checkpoint.getJanitor(), "janitor null");

		Assert.assertNotNull(checkpoint.getFacility(), "facility null");

		Assert.assertNotNull(checkpoint.getLocation(), "location null");

		Assert.assertNotNull(checkpoint.getSupervisor(), "supervisor null");

		Assert.assertNotNull(checkpoint.getTemplateMap(), "templateMap null");

		Assert.assertNotNull(checkpoint.getTaskTemplate(), "task_template null");
	}
}

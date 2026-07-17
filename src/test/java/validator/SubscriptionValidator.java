package validator;

import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;

public final class SubscriptionValidator {

	private SubscriptionValidator() {
	}

	/**
	 * Validate subscription expiry response
	 */
//	public static void validate(Response response, Integer expectedClientId) {
//
//		// ============================================
//		// STATUS CODE
//		// ============================================
//
//		Assert.assertEquals(response.statusCode(), 201, "Subscription Expiry API failed");
//
//		// ============================================
//		// SUCCESS FLAG
//		// ============================================
//
//		Boolean success = response.jsonPath().getBoolean("success");
//
//		Assert.assertTrue(Boolean.TRUE.equals(success), "Success flag mismatch");
//
//		// ============================================
//		// CLIENT ID
//		// ============================================
//
//		Integer actualClientId = response.jsonPath().getObject("results.client_id", Integer.class);
//
//		Assert.assertNotNull(actualClientId, "Client ID is null");
//
//		Assert.assertTrue(actualClientId > 0, "Invalid client ID");
//
//		Assert.assertEquals(actualClientId, expectedClientId, "Client ID mismatch");
//
//		// ============================================
//		// EXPIRY DATE
//		// ============================================
//
//		String expiryDate = response.jsonPath().getString("results.expiry_date");
//
//		Assert.assertNotNull(expiryDate, "Expiry date is null");
//
//		Assert.assertFalse(expiryDate.trim().isEmpty(), "Expiry date is empty");
//
//		// ============================================
//		// ISO DATE FORMAT VALIDATION
//		// ============================================
//
//		try {
//
//			Instant.parse(expiryDate);
//
//		} catch (DateTimeParseException e) {
//
//			Assert.fail("Invalid expiry date format: " + expiryDate);
//		}
//
//		// ============================================
//		// PLAN ID
//		// ============================================
//
//		Object planId = response.jsonPath().get("results.plan_id");
//
//		// optional field
//		// may be null
//
//		if (planId != null) {
//
//			Assert.assertTrue(planId instanceof Integer, "Plan ID should be integer");
//		}
//
//		// ============================================
//		// FACILITIES
//		// ============================================
//
//		List<Object> facilities = response.jsonPath().getList("results.facilities");
//
//		Assert.assertNotNull(facilities, "Facilities list is null");
//
//		// can be empty
//	}

	public static void validate(Response response, Integer clientId) {

		GenericValidator.validateStatusCode(response, 201);

		GenericValidator.validateSuccess(response);

		Integer actualClientId = response.jsonPath().getInt("results.client_id");

		String expiry = response.jsonPath().getString("results.expiry_date");

		Assert.assertEquals(actualClientId, clientId, "Client ID mismatch");

		GenericValidator.validateNotEmpty(expiry, "Expiry Date");
	}

	public static void validateUpdatedSubscription(Response updated, Response oldResponse, Map<String, String> data,
			Integer facilityId) {

		GenericValidator.validateSuccess(updated);

		Assert.assertEquals(updated.jsonPath().getList("results.facilities").size(),

				Integer.parseInt(data.get("facility_count")),

				"Facility count mismatch");

		Assert.assertEquals(updated.jsonPath().getInt("results.facilities[0].id"),

				facilityId.intValue(),

				"Facility ID mismatch");

		if(data.get("isOnboardComplete").contains("FALSE")) {
		Assert.assertEquals(updated.jsonPath().getString("results.expiry_date"),

				oldResponse.jsonPath().getString("results.expiry_date"),

				"Expiry mismatch");}
	}
}
package validator;

import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;

public final class ClientValidator {

	private ClientValidator() {
	}

	/**
	 * Validate client user response
	 */
//	public static void validateUser(Response response, Map<String, String> data) {
//
//		// ============================================
//		// STATUS CODE
//		// ============================================
//
//		Assert.assertEquals(response.statusCode(), 200, "Get User API failed");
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
//		// MOBILE VALIDATION
//		// ============================================
//
//		String actualMobile = response.jsonPath().getString("results.client.label");
//
//		Assert.assertNotNull(actualMobile, "Mobile is null");
//
//		Assert.assertFalse(actualMobile.trim().isEmpty(), "Mobile is empty");
//
//		Assert.assertEquals(actualMobile, data.get("clientMobileNo"), "Mobile mismatch");
//
//		// ============================================
//		// CLIENT VALUE VALIDATION
//		// ============================================
//
//		Integer clientValue = response.jsonPath().getObject("results.client.value", Integer.class);
//
//		Assert.assertNotNull(clientValue, "Client value is null");
//
//		Assert.assertTrue(clientValue > 0, "Invalid client value");
//
//		// ============================================
//		// ONBOARD STATUS
//		// ============================================
//
//		Boolean isOnboardComplete = response.jsonPath().getObject("results.isOnboardComplete", Boolean.class);
//
//		Assert.assertNotNull(isOnboardComplete, "isOnboardComplete is null");
//
//		Assert.assertFalse(isOnboardComplete, "Onboarding should not be completed");
//
//		// ============================================
//		// CHECKPOINTS VALIDATION
//		// ============================================
//
//		Map<String, Boolean> checkpoints = response.jsonPath().getMap("results.checkpoints");
//
//		Assert.assertNotNull(checkpoints, "Checkpoints object is null");
//
//		Assert.assertFalse(checkpoints.isEmpty(), "Checkpoints are empty");
//
//		// ============================================
//		// FACILITY REF
//		// ============================================
//
//		Object facilityRef = response.jsonPath().get("results.facility_ref");
//
//		Assert.assertNull(facilityRef, "facility_ref should be null");
//	}

	public static void validateUser(Response response, Map<String, String> data) {

		GenericValidator.validateStatusCode(response, 200);

		GenericValidator.validateSuccess(response);

		String mobile = response.jsonPath().getString("results.client.label");

		Integer clientValue = response.jsonPath().getInt("results.client.value");

		Boolean onboard = response.jsonPath().getBoolean("results.isOnboardComplete");

		Assert.assertEquals(mobile, data.get("clientMobileNo"), "Mobile mismatch");

		GenericValidator.validatePositive(clientValue, "Client value");

		Assert.assertEquals(onboard, Boolean.parseBoolean(data.get("isOnboardComplete").toLowerCase()),"Onboarding should be false");
	}
}
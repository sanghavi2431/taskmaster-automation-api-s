package validators;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.SubscriptionExpiryResponse;
import responseModelAdmin.SubscriptionExpiryResponse.Facility;
import validator.GenericValidator;

public final class SubscriptionExpiryResponseValidator {

	private SubscriptionExpiryResponseValidator() {
	}

	public static void validate(Response response, Map<String, String> data, Integer expectedClientId) {

		// =====================================
		// STATUS CODE
		// =====================================

		GenericValidator.validateStatusCode(response, 201);

		// =====================================
		// SCHEMA VALIDATION
		// =====================================

		SchemaValidator.validate(response, "schemas/subscriptionExpiry-response-schema.json");

		// =====================================
		// DESERIALIZATION
		// =====================================

		SubscriptionExpiryResponse expiryResponse = response.as(SubscriptionExpiryResponse.class);

		// =====================================
		// SUCCESS FLAG
		// =====================================

		Assert.assertTrue(expiryResponse.isSuccess(), "Success flag is false");

		// =====================================
		// RESULTS
		// =====================================

		Assert.assertNotNull(expiryResponse.getResults(), "Results object is null");

		// =====================================
		// CLIENT ID
		// =====================================

		Assert.assertEquals(expiryResponse.getResults().getClientId(),

				expectedClientId,

				"Client ID mismatch");

		// =====================================
		// EXPIRY DATE
		// =====================================

		String expiryDate = expiryResponse.getResults().getExpiryDate();

		GenericValidator.validateNotEmpty(expiryDate, "Expiry date");

		// ISO DATE VALIDATION

		try {

			Instant.parse(expiryDate);

		} catch (Exception e) {

			Assert.fail("Invalid expiry date format: " + expiryDate);
		}

		// =====================================
		// PLAN ID
		// =====================================

		// plan_id can be null
		// no hard validation needed

		// =====================================
		// FACILITIES
		// =====================================

		List<Facility> facilities = expiryResponse.getResults().getFacilities();

		Assert.assertNotNull(facilities, "Facilities list is null");

		// =====================================
		// DYNAMIC FACILITY VALIDATION
		// =====================================

		if (facilities.isEmpty()) {

			Assert.assertEquals(facilities.size(), 0, "Facilities should be empty");
		}

		else {

			for (Facility facility : facilities) {

				GenericValidator.validatePositive(facility.getId(), "Facility ID");
			}
		}
	}
}
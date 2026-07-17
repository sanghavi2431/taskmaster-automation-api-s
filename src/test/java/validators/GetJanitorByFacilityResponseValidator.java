package validators;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.GetJanitorByFacilityResponse;
import responseModelAdmin.GetJanitorByFacilityResponse.Janitor;
import validator.GenericValidator;

public final class GetJanitorByFacilityResponseValidator {

	private GetJanitorByFacilityResponseValidator() {
	}

	public static void validate(Response response, Map<String, String> data, Integer expectedClientId,
			Integer expectedFacilityId) {

		// =====================================
		// STATUS CODE
		// =====================================

		GenericValidator.validateStatusCode(response, 200);

		// =====================================
		// SCHEMA VALIDATION
		// =====================================

		SchemaValidator.validate(response, "schemas/getJanitorByFacility-response-schema.json");

		// =====================================
		// DESERIALIZATION
		// =====================================

		GetJanitorByFacilityResponse janitorResponse = response.as(GetJanitorByFacilityResponse.class);

		// =====================================
		// SUCCESS FLAG
		// =====================================

		Assert.assertTrue(janitorResponse.isSuccess(), "Success flag is false");

		// =====================================
		// RESULTS
		// =====================================

		List<Janitor> janitors = janitorResponse.getResults();

		Assert.assertNotNull(janitors, "Janitor list is null");

		Assert.assertFalse(janitors.isEmpty(), "Janitor list is empty");

		// =====================================
		// EXPECTED JANITOR COUNT
		// =====================================

		int expectedCount = Integer.parseInt(data.get("janitor_count"));

		Assert.assertEquals(janitors.size(), expectedCount, "Janitor count mismatch");

		// =====================================
		// DUPLICATE VALIDATION
		// =====================================

		Set<Integer> uniqueJanitorIds = new HashSet<>();

		// =====================================
		// JANITOR VALIDATION
		// =====================================

		for (Janitor janitor : janitors) {

			// ================================
			// CLIENT ID
			// ================================

			Assert.assertEquals(janitor.getClientId(), expectedClientId, "Client ID mismatch");

			// ================================
			// FACILITY ID
			// ================================

			Assert.assertEquals(janitor.getFacilityId(), expectedFacilityId, "Facility ID mismatch");

			// ================================
			// JANITOR ID
			// ================================

			GenericValidator.validatePositive(janitor.getJanitorId(), "Janitor ID");

			// ================================
			// JANITOR NAME
			// ================================

			GenericValidator.validateNotEmpty(janitor.getJanitorName(), "Janitor name");

			// ================================
			// UNIQUE JANITOR ID
			// ================================

			Assert.assertTrue(uniqueJanitorIds.add(janitor.getJanitorId()),

					"Duplicate janitor ID found");
		}
	}
}
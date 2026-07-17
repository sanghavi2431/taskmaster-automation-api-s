package validators_supervisor;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelSupervisor.FacilityListByClusterIdResponse;
import responseModelSupervisor.FacilityListByClusterIdResponse.FacilityData;
import validators.SchemaValidator;

public final class FacilityListByClusterIdValidator {

	private FacilityListByClusterIdValidator() {
	}

	// =====================================================

	public static void validate(Response response) {

		// =====================================================
		// STATUS CODE VALIDATION
		// =====================================================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// =====================================================
		// SCHEMA VALIDATION
		// =====================================================

		SchemaValidator.validate(response, "schemas/facility-list-by-clusterid-schema.json");

		// =====================================================
		// RESPONSE MODEL
		// =====================================================

		FacilityListByClusterIdResponse apiResponse =

				response.as(FacilityListByClusterIdResponse.class);

		Assert.assertNotNull(apiResponse, "Response model null");

		// =====================================================
		// SUCCESS VALIDATION
		// =====================================================

		Assert.assertTrue(apiResponse.getSuccess(), "Success flag false");

		// =====================================================
		// RESULTS VALIDATION
		// =====================================================

		List<FacilityData> facilities = apiResponse.getResults();

		Assert.assertNotNull(facilities, "Facility results null");

		validateFacilities(facilities);
	}

	// =====================================================

	private static void validateFacilities(List<FacilityData> facilities) {

		Set<Integer> uniqueFacilityIds = new HashSet<>();

		Set<String> uniqueFacilityNames = new HashSet<>();

		for (FacilityData facility : facilities) {

			// =================================================
			// FACILITY ID VALIDATION
			// =================================================

			Assert.assertNotNull(facility.getId(), "Facility ID null");

			Assert.assertTrue(facility.getId() > 0, "Invalid facility ID");

			// =================================================
			// DUPLICATE FACILITY ID VALIDATION
			// =================================================

			Assert.assertTrue(uniqueFacilityIds.add(facility.getId()), "Duplicate facility ID found");

			// =================================================
			// FACILITY NAME VALIDATION
			// =================================================

			Assert.assertNotNull(facility.getFacilityName(), "Facility name null");

			Assert.assertFalse(facility.getFacilityName().isBlank(), "Facility name empty");

			// =================================================
			// DUPLICATE FACILITY NAME VALIDATION
			// =================================================

			Assert.assertTrue(uniqueFacilityNames.add(facility.getFacilityName()), "Duplicate facility name found");

			// =================================================
			// BUSINESS VALIDATION
			// =================================================

			Assert.assertTrue(facility.getFacilityName().length() >= 1, "Facility name too short");
		}
	}
}
package validator;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public final class FacilityValidator {

	private FacilityValidator() {
	}

	public static void validateEmptyFacility(Response response) {

		GenericValidator.validateSuccess(response);

		Assert.assertEquals(response.jsonPath().getInt("results.total"), 0, "Facility total mismatch");

		Assert.assertTrue(response.jsonPath().getList("results.facilities").isEmpty(),

				"Facility list should be empty");
	}

	public static void validateFacility(Response response, Map<String, String> data, Integer facilityId,
			Integer clusterId) {

		GenericValidator.validateSuccess(response);

		int total = response.jsonPath().getInt("results.total");

		Assert.assertEquals(total,

				Integer.parseInt(data.get("facility_count")),

				"Facility count mismatch");

		List<Map<String, Object>> facilities = response.jsonPath().getList("results.facilities");

		Assert.assertFalse(facilities.isEmpty(), "Facilities empty");

		for (int i = 0; i < facilities.size(); i++) {

			Assert.assertEquals(response.jsonPath().getInt("results.facilities[" + i + "].id"),

					facilityId.intValue(),

					"Facility ID mismatch");

			Assert.assertEquals(response.jsonPath().getString("results.facilities[" + i + "].facility_name"),

					data.get("facility_name"),

					"Facility name mismatch");

			Assert.assertEquals(response.jsonPath().getString("results.facilities[" + i + "].facility_type"),

					data.get("facility_type"),

					"Facility type mismatch");

			Assert.assertEquals(response.jsonPath().getInt("results.facilities[" + i + "].cluster_id"),

					clusterId.intValue(),

					"Cluster ID mismatch");

			Assert.assertEquals(response.jsonPath().getBoolean("results.facilities[" + i + "].isFreeTrial"),

					Boolean.parseBoolean(data.get("isFreeTrial")),

					"Free trial mismatch");
		}
	}

	public static Map<String, Object> getFacilityByNameAndType(Response response, String expectedFacilityName,
			String expectedFacilityType) {

		List<Map<String, Object>> facilities = response.jsonPath().getList("results.facilities");

		for (Map<String, Object> facility : facilities) {

			String facilityName = facility.get("facility_name").toString();

			String facilityType = facility.get("facility_type").toString();

			if (facilityName.equalsIgnoreCase(expectedFacilityName)
					&& facilityType.equalsIgnoreCase(expectedFacilityType)) {

				return facility;
			}
		}

		Assert.fail("Facility not found for name : " + expectedFacilityName + " and type : " + expectedFacilityType);

		return null;
	}

	public static boolean getFreeTrialStatus(Response response, String expectedFacilityName,
			String expectedFacilityType) {

		List<Map<String, Object>> facilities = response.jsonPath().getList("results.facilities");

		for (Map<String, Object> facility : facilities) {

			if (expectedFacilityName.equalsIgnoreCase(String.valueOf(facility.get("facility_name")))
					&& expectedFacilityType.equalsIgnoreCase(String.valueOf(facility.get("facility_type")))
					&& Boolean.TRUE.equals(facility.get("isFreeTrial"))) {

				return true;
			}
		}

		Assert.fail("Facility not found for name: " + expectedFacilityName + " and type: " + expectedFacilityType);

		return false;
	}

	public static boolean getSubscriptionStatus(Response response, String expectedFacilityName,
			String expectedFacilityType) {

		List<Map<String, Object>> facilities = response.jsonPath().getList("results.facilities");

		for (Map<String, Object> facility : facilities) {

			if (expectedFacilityName.equalsIgnoreCase(String.valueOf(facility.get("facility_name")))
					&& expectedFacilityType.equalsIgnoreCase(String.valueOf(facility.get("facility_type")))
					&& "inactive".equalsIgnoreCase(String.valueOf(facility.get("subscription_status")))) {

				return true;
			}
		}

		Assert.fail("Facility not found for name: " + expectedFacilityName + " and type: " + expectedFacilityType);

		return false;
	}

	public static Integer fetchClusterId(Response response) {
		int facilityCount = response.jsonPath().getList("results.facilities").size();
		if (facilityCount > 0) {
			return response.jsonPath().getInt("results.facilities[0].cluster_id");
		}

		return null;
	}
}
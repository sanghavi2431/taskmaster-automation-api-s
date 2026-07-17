package validators;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.GetFacilitiesResponse;
import responseModelAdmin.GetFacilitiesResponse.Facility;
import responseModelAdmin.GetFacilitiesResponse.Shift;
import validator.GenericValidator;

public final class GetFacilitiesResponseValidator {

	private GetFacilitiesResponseValidator() {
	}

	public static void validate(Response response, Map<String, String> data) {

		// =====================================
		// STATUS CODE
		// =====================================

		GenericValidator.validateStatusCode(response, 200);

		// =====================================
		// SCHEMA
		// =====================================

		SchemaValidator.validate(response, "schemas/getFacilities-response-schema.json");

		// =====================================
		// DESERIALIZATION
		// =====================================

		GetFacilitiesResponse facilitiesResponse = response.as(GetFacilitiesResponse.class);

		// =====================================
		// SUCCESS
		// =====================================

		Assert.assertTrue(facilitiesResponse.isSuccess(), "Success flag is false");

		// =====================================
		// RESULTS
		// =====================================

		Assert.assertNotNull(facilitiesResponse.getResults(), "Results object is null");

		Integer total = facilitiesResponse.getResults().getTotal();

		List<Facility> facilities = facilitiesResponse.getResults().getFacilities();

		Assert.assertNotNull(facilities, "Facilities list is null");

		// =====================================
		// TOTAL VALIDATION
		// =====================================

		Assert.assertEquals(total.intValue(), facilities.size(), "Facilities total mismatch");

		// =====================================
		// EMPTY FACILITY CASE
		// =====================================

		if (facilities.isEmpty()) {

			Assert.assertEquals(total.intValue(), 0, "Facility total should be zero");

			return;
		}

		// =====================================
		// FACILITY VALIDATION
		// =====================================

		for (Facility facility : facilities) {

			// ================================
			// ID
			// ================================

			GenericValidator.validatePositive(facility.getId(), "Facility ID");

			// ================================
			// BLOCK
			// ================================

			GenericValidator.validateNotEmpty(facility.getBlockName(), "Block name");

			GenericValidator.validatePositive(facility.getBlockId(), "Block ID");

			// ================================
			// LOCATION
			// ================================

			GenericValidator.validateNotEmpty(facility.getLocationName(), "Location name");

			// ================================
			// FACILITY NAME
			// ================================

			Assert.assertEquals(facility.getFacilityName(),

					data.get("facility_name"),

					"Facility name mismatch");

			// ================================
			// FACILITY TYPE
			// ================================

			Assert.assertEquals(facility.getFacilityType(),

					data.get("facility_type"),

					"Facility type mismatch");

			// ================================
			// STATUS
			// ================================

			Assert.assertTrue(facility.getStatus(), "Facility status is false");

			// ================================
			// DESCRIPTION
			// ================================

			GenericValidator.validateNotEmpty(facility.getDescription(), "Description");

			// ================================
			// CLUSTER ID
			// ================================

			GenericValidator.validatePositive(facility.getClusterId(), "Cluster ID");

			// ================================
			// WAH SCORE
			// ================================

			GenericValidator.validateNotEmpty(facility.getWahScore(), "WAH Score");

			// ================================
			// CREATED DATE
			// ================================

			GenericValidator.validateIsoDateTime(facility.getCreatedAt(),

					"created_at");

			// ================================
			// UPDATED DATE
			// ================================

			GenericValidator.validateIsoDateTime(facility.getUpdatedAt(),

					"updated_at");

			// ================================
			// SHIFTS
			// ================================

			List<Shift> shifts = facility.getShifts();
			if (shifts.size() > 0) {
				Assert.assertNotNull(shifts, "Shifts list is null");

				Assert.assertFalse(shifts.isEmpty(), "Shifts list empty");

				for (Shift shift : shifts) {

					GenericValidator.validatePositive(shift.getShiftId(), "Shift ID");

					GenericValidator.validateNotEmpty(shift.getShiftName(), "Shift name");

					GenericValidator.validateNotEmpty(shift.getStartTime(), "Shift start time");

					GenericValidator.validateNotEmpty(shift.getEndTime(), "Shift end time");
				}
			} else {
				Assert.assertTrue(shifts.isEmpty(), "shift is should be empty");
			}

			// ================================
			// FREE TRIAL, Subscription Status
			// ================================

			Assert.assertNotNull(facility.getIsFreeTrial(), "Free trial flag is null");
			Assert.assertNotNull(facility.getSubscriptionStatus(), "Subscription status is null");

			String subscriptionStatus = facility.getSubscriptionStatus();
			boolean isFreeTrial = facility.getIsFreeTrial();

			if (isFreeTrial) {

				Assert.assertNull(facility.getPlanId(), "Plan Id should be null");
				Assert.assertNull(facility.getPlanName(), "Plan Name should be null");

				Assert.assertEquals(subscriptionStatus, "inactive", "Subscription should be inactive");

				Assert.assertFalse(facility.getIsFutureSubscription(), "Future subscription should be false");

			} else if ("active".equals(subscriptionStatus)) {

				Assert.assertNotNull(facility.getPlanId(), "Plan Id should not be null");

				Assert.assertNotNull(facility.getPlanName(), "Plan Name should not be null");

			} else if ("inactive".equals(subscriptionStatus)) {

				Assert.assertNull(facility.getPlanId(), "Plan Id should be null");

				Assert.assertNull(facility.getPlanName(), "Plan Name should be null");

				Assert.assertFalse(facility.getIsFutureSubscription(), "Future subscription should be false");

			} else {

				Assert.fail("Unexpected subscription status: " + subscriptionStatus);
			}

			// ================================
			// TOTAL
			// ================================

			GenericValidator.validateNotEmpty(facility.getTotal(), "Facility total");
		}
	}
}
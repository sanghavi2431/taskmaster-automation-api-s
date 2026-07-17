package validators_supervisor;

import java.util.List;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelSupervisor.SupervisorDashboardResponse;
import responseModelSupervisor.SupervisorDashboardResponse.Result;
import validator.GenericValidator;
import validators.SchemaValidator;

public final class SupervisorDashboardValidator {

	private SupervisorDashboardValidator() {
	}

	public static void validate(Response response) {

		// =========================================
		// STATUS CODE
		// =========================================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// =========================================
		// SCHEMA VALIDATION
		// =========================================

		SchemaValidator.validate(response, "schemas/supervisor-dashboard-schema.json");

		// =========================================
		// DESERIALIZATION
		// =========================================

		SupervisorDashboardResponse dashboardResponse =

				response.as(SupervisorDashboardResponse.class);

		// =========================================
		// SUCCESS VALIDATION
		// =========================================

		Assert.assertTrue(dashboardResponse.getSuccess(), "Success flag false");

		// =========================================
		// RESULTS VALIDATION
		// =========================================

		Assert.assertNotNull(dashboardResponse.getResults(), "Results null");

		for (Result result : dashboardResponse.getResults()) {

			validateTaskAllocation(result);
		}
	}

	// =====================================================
	// TASK VALIDATION
	// =====================================================

	private static void validateTaskAllocation(Result result) {

		// =========================================
		// ID VALIDATIONS
		// =========================================

		Assert.assertTrue(result.getTaskAllocationId() > 0, "Invalid task_allocation_id");

		Assert.assertTrue(result.getJanitorId() > 0, "Invalid janitor_id");

		Assert.assertTrue(result.getFacilityId() > 0, "Invalid facility_id");

		Assert.assertTrue(result.getTemplateId() > 0, "Invalid template_id");

		// =========================================
		// DATE VALIDATIONS
		// =========================================

		GenericValidator.validateCurrentDate(result.getDate(), "dd-MM-yyyy", "date");

		GenericValidator.validateIsoDateTime(result.getUpdatedAt(), "updated_at");

		// =========================================
		// STRING VALIDATIONS
		// =========================================

		validateNotBlank(result.getRequestType(), "request_type");

		validateNotBlank(result.getTemplateName(), "template_name");

		validateNotBlank(result.getDescription(), "description");

		validateNotBlank(result.getFacilityName(), "facility_name");

		validateNotBlank(result.getLocation(), "location");

		validateNotBlank(result.getJanitorName(), "janitor_name");

		validateNotBlank(result.getBlockName(), "block_name");

		validateNotBlank(result.getStatus(), "status");

		// =========================================
		// TIME VALIDATIONS
		// =========================================

		Assert.assertTrue(

				result.getStartTime().matches("^(0[1-9]|1[0-2]):[0-5][0-9] (AM|PM)$"),

				"Invalid start_time");

		Assert.assertTrue(

				result.getEndTime().matches("^(0[1-9]|1[0-2]):[0-5][0-9] (AM|PM)$"),

				"Invalid end_time");

		// =========================================
		// NUMERIC VALIDATIONS
		// =========================================

		Assert.assertTrue(result.getEstimatedTime() >= 0, "Invalid estimated_time");

		Assert.assertTrue(result.getTotalTasks() >= 0, "Invalid total_tasks");

		Assert.assertTrue(result.getBooths() >= 0, "Invalid booths");

		Assert.assertTrue(result.getFloorNumber() >= 0, "Invalid floor_number");

		// =========================================
		// PENDING TASKS
		// =========================================

		Assert.assertTrue(

				result.getPendingTasks().matches("\\d+"),

				"Invalid pending_tasks");

		// =========================================
		// STATUS VALIDATION
		// =========================================

		validateTaskStatus(result.getStatus());
		

		// =========================================
		// REQUEST TYPE
		// =========================================

		Assert.assertTrue(

				result.getRequestType().equalsIgnoreCase("Regular")

						||

						result.getRequestType().equalsIgnoreCase("IOT"),

				"Invalid request_type");

		// =========================================
		// LAT LNG VALIDATION
		// =========================================

		if (result.getLat() != null) {

			double lat = Double.parseDouble(result.getLat());

			Assert.assertTrue(lat >= -90 && lat <= 90, "Invalid latitude");
		}

		if (result.getLng() != null) {

			double lng = Double.parseDouble(result.getLng());

			Assert.assertTrue(lng >= -180 && lng <= 180, "Invalid longitude");
		}

		// =========================================
		// BUSINESS VALIDATIONS
		// =========================================

		validateBusinessRules(result);
	}

	// =====================================================
	// COMMON STRING VALIDATION
	// =====================================================

	private static void validateTaskStatus(String status) {
		 List<String> validStatuses = List.of(

		            "Pending",
		            "Accepted",
		            "On going",
		            "Completed",
		            "Rejected",
		            "Request for closure"
		    );

		    Assert.assertTrue(

		            validStatuses.contains(status),

		            "Invalid task status : " + status);
		
	}

	private static void validateNotBlank(String value, String fieldName) {

		Assert.assertNotNull(value, fieldName + " null");

		Assert.assertFalse(value.isBlank(), fieldName + " blank");
	}

	// =====================================================
	// BUSINESS RULES
	// =====================================================

	private static void validateBusinessRules(Result result) {

		// =========================================
		// TEMPLATE NAME SHOULD CONTAIN TEMPLATE ID
		// =========================================

		Assert.assertTrue(

				result.getTemplateName().contains(String.valueOf(result.getTemplateId())),

				"Template name mismatch");

		// =========================================
		// DESCRIPTION SHOULD CONTAIN CUSTOMIZE TASK
		// =========================================

		Assert.assertTrue(

				result.getDescription().contains("Customize Task"),

				"Invalid description");

		// =========================================
		// ESTIMATED TIME LOGIC
		// =========================================

		Assert.assertTrue(

				result.getEstimatedTime() >= 15,

				"Estimated time too low");

		// =========================================
		// TOTAL TASKS VALIDATION
		// =========================================

		Assert.assertTrue(

				result.getTotalTasks() >0,

				"Invalid total tasks");

		// =========================================
		// BLOCK NAME VALIDATION
		// =========================================

		Assert.assertTrue(

				result.getBlockName().startsWith("BLD"),

				"Invalid block name");

		// =========================================
		// REQUIRES TASK IMAGE
		// =========================================

		Assert.assertNotNull(

				result.getRequiresTaskImage(),

				"requires_task_image null");
	}
}
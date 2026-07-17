package workflow;

import java.util.HashMap;
import java.util.Map;

import io.restassured.response.Response;
import utils.ApiUtilsFactory;
import utils.ExtentReportManager;
import validator.DashboardValidator;
import validator.GenericValidator;

public final class DashboardFacilityTaskValidationFlow {

	private static final String BASE_URL = "https://staging-api.woloo.in/api";

	private DashboardFacilityTaskValidationFlow() {
	}

	public static void executeDashboard(Map<String, String> data) {
		ExtentReportManager.info("Starting Task Assignment flow");

		// =================================================
		// UPDATED SUBSCRIPTION
		// =================================================

		Response updatedSubscription = ApiUtilsFactory.getSubscriptionExpiryApi(BASE_URL, data.get("token"),
				data.get("client_id"));

		Integer facilityId = updatedSubscription.jsonPath().getInt("results.facilities[0].id");
//				context.set("facility_id", facilityId);
//		data.put("facility_id", String.valueOf(facilityId));

		// =================================================
		// SUPERVISOR CHECK
		// =================================================

		Response supervisorResponse = ApiUtilsFactory.getSupervisorCheckApi(BASE_URL, data.get("token"),
				data.get("client_id"));

		GenericValidator.validateBoolean(supervisorResponse, "results.isClientSupervisor",
				Boolean.parseBoolean(data.get("isSelfAssign")));

		// =================================================
		// UPDATED FACILITY
		// =================================================

		Response updatedFacility = ApiUtilsFactory.getFacilityApi(BASE_URL, data.get("token"),
				Integer.parseInt(data.get("client_id")));
		Integer clusterId = updatedFacility.jsonPath().getInt("results.facilities[0].cluster_id");

//		context.set("cluster_id", clusterId);
//		data.put("cluster_id", String.valueOf(clusterId));

		// =================================================
		// ALL TASK DASHBOARD
		// =================================================

		Map<String, String> allJanitor = new HashMap<>();

		allJanitor.put("janitor_id", "all");

		Response dashboard = ApiUtilsFactory.getTaskDashboard(BASE_URL, data.get("token"), data, allJanitor);

		DashboardValidator.validate(dashboard, data);

		// =================================================
		// JANITOR BY FACILITY
		// =================================================

		Response janitors = ApiUtilsFactory.getJanitorByFacility(BASE_URL, data.get("token"), data.get("client_id"),
				String.valueOf(facilityId));

		String janitorId = DashboardValidator.fetchJanitorId(janitors, data.get("janitor1_name"));
//				context.set("janitor_id", janitorId);
//		data.put("janitor_id", janitorId);

		// =================================================
		// SPECIFIC JANITOR TASK
		// =================================================

		Map<String, String> specificJanitor = new HashMap<>();

		specificJanitor.put("janitor_id", janitorId);

		Response janitorDashboard = ApiUtilsFactory.getTaskDashboard(BASE_URL, data.get("token"), data, specificJanitor);

		DashboardValidator.validate(janitorDashboard, data);

		ExtentReportManager.pass("Client Task assignment flow completed");
	}
}

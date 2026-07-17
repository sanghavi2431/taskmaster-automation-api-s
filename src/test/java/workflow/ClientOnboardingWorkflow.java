package workflow;

import java.util.Map;

import io.restassured.response.Response;
import utils.ApiUtilsFactory;
import utils.ExtentReportManager;
import validator.DashboardValidator;
import validators.*;

public final class ClientOnboardingWorkflow {

	private static final String BASE_URL = "https://staging-api.woloo.in/api";

	private ClientOnboardingWorkflow() {
	}

	public static void execute(Map<String, String> data) {

		ExtentReportManager.info("Starting onboarding flow");

		ClientContext context = initializeClient(data);

		validateSubscription(context, data);

		validateEmptyFacility(context, data);

		validateMasterApis(context, data);

		setupClient(context, data);

		validatePostSetup(context, data);

		validateDashboard(context, data);

		ExtentReportManager.pass("Client onboarding flow completed");
	}

	// ====================================================
	// CLIENT INITIALIZATION
	// ====================================================

	private static ClientContext initializeClient(Map<String, String> data) {

		ClientContext context = new ClientContext();

		Response loginResponse = ApiUtilsFactory.login(BASE_URL, data.get("clientMobileNo"), data.get("role"),
				Integer.parseInt(data.get("clientRoleId")));

		context.setToken(loginResponse.jsonPath().getString("results.token"));

		context.setUserId(loginResponse.jsonPath().getInt("results.user_id"));

		data.put("token", context.getToken());
		data.put("userId", String.valueOf(context.getUserId()));

		Response signup = ApiUtilsFactory.verifySignUp(BASE_URL, context.getUserId(), data.get("clientMobileNo"), null);

		ClientSignupResponseValidator.validate(signup);

		Response userResponse = ApiUtilsFactory.getUserId(BASE_URL, context.getToken(), String.valueOf(context.getUserId()));

		context.setClientId(userResponse.jsonPath().getInt("results.client.value"));

		data.put("client_id", String.valueOf(context.getClientId()));

		ClientUserResponseValidator.validate(userResponse, data.get("clientMobileNo"),
				Boolean.parseBoolean(data.get("isOnboardComplete")));

		return context;
	}

	// ====================================================
	// SUBSCRIPTION
	// ====================================================

	private static void validateSubscription(ClientContext context, Map<String, String> data) {

		Response subscription = ApiUtilsFactory.getSubscriptionExpiryApi(BASE_URL, context.getToken(),
				String.valueOf(context.getClientId()));

		SubscriptionExpiryResponseValidator.validate(subscription, data, context.getClientId());
	}

	// ====================================================
	// EMPTY FACILITY
	// ====================================================

	private static void validateEmptyFacility(ClientContext context, Map<String, String> data) {

		Response facility = ApiUtilsFactory.getFacilityApi(BASE_URL, context.getToken(), context.getClientId());

		GetFacilitiesResponseValidator.validate(facility, data);
	}

	// ====================================================
	// MASTER APIs
	// ====================================================

	private static void validateMasterApis(ClientContext context, Map<String, String> data) {

		String token = context.getToken();
		String clientId = String.valueOf(context.getClientId());

		FacilityTypeResponseValidator.validate(ApiUtilsFactory.getFacilityTypeApi(BASE_URL, token, clientId));

		TaskByCategoryResponseValidator.validate(
				ApiUtilsFactory.getTaskByCategory(BASE_URL, data.get("facility_type"), clientId, token),
				data.get("facility_type"));

		if (Boolean.parseBoolean(data.get("isSelfAssign"))) {

			Response supervisorCheck = ApiUtilsFactory.checkMobileApi(BASE_URL, token,
					Integer.parseInt(data.get("supervisor_role_id")), data.get("supervisor_mobile"));

			CheckMobileResponseValidator.validate(supervisorCheck, data);
		}

		GetLanguagesResponseValidator.validate(ApiUtilsFactory.getUsersLanguagesApi(BASE_URL, token));

		validateJanitorMobiles(token, data);
	}

	private static void validateJanitorMobiles(String token, Map<String, String> data) {

		int janitorCount = Integer.parseInt(data.get("janitor_count"));

		int buddyRoleId = Integer.parseInt(data.get("buddyRoleId"));

		for (int i = 1; i <= janitorCount; i++) {

			Response response = ApiUtilsFactory.checkMobileApi(BASE_URL, token, buddyRoleId,
					data.get("janitor" + i + "_mobile"));

			CheckMobileResponseValidator.validate(response, data);
		}
	}

	// ====================================================
	// CLIENT SETUP
	// ====================================================

	private static void setupClient(ClientContext context, Map<String, String> data) {

		Response setupResponse = ApiUtilsFactory.clientFullSetup(BASE_URL, data, context.getToken());

		context.setFacilityId(setupResponse.jsonPath().getInt("results.facility_id"));

		context.setClusterId(setupResponse.jsonPath().getInt("results.cluster_id"));

		data.put("facility_id", String.valueOf(context.getFacilityId()));

		data.put("cluster_id", String.valueOf(context.getClusterId()));

		ClientFullSetupResponseValidator.validate(setupResponse, data, context.getClientId());
	}

	// ====================================================
	// POST SETUP VALIDATION
	// ====================================================

	private static void validatePostSetup(ClientContext context, Map<String, String> data) {

		String token = context.getToken();
		String clientId = String.valueOf(context.getClientId());

		Response allUsers = ApiUtilsFactory.getAllUser(BASE_URL, Integer.parseInt(data.get("buddyRoleId")), token);

		GetAllUserResponseValidator.validate(allUsers, data);

		validateSubscription(context, data);

		SupervisorCheckResponseValidator.validate(ApiUtilsFactory.getSupervisorCheckApi(BASE_URL, token, clientId), data);

		GetFacilitiesResponseValidator.validate(ApiUtilsFactory.getFacilityApi(BASE_URL, token, context.getClientId()), data);
	}

	// ====================================================
	// DASHBOARD VALIDATION
	// ====================================================

	private static void validateDashboard(ClientContext context, Map<String, String> data) {

		String token = context.getToken();

		Response dashboard = ApiUtilsFactory.getTaskDashboard(BASE_URL, token, data, Map.of("janitor_id", "all"));

		GetTaskDashboardResponseValidator.validate(dashboard, data);

		Response janitors = ApiUtilsFactory.getJanitorByFacility(BASE_URL, token, String.valueOf(context.getClientId()),
				String.valueOf(context.getFacilityId()));

		String janitorId = DashboardValidator.fetchJanitorId(janitors, data.get("janitor1_name"));

		Response janitorDashboard = ApiUtilsFactory.getTaskDashboard(BASE_URL, token, data, Map.of("janitor_id", janitorId));

		DashboardValidator.validate(janitorDashboard, data);
	}
}
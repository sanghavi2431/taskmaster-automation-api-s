package workflow;

import java.util.Map;

import io.restassured.response.Response;
import utils.ApiUtilsFactory;
import utils.ExtentReportManager;
import validator.FacilityValidator;
import validator.GetAllUserValidator;
import validator.LoginValidator;
import validators.ClientFullSetupResponseValidator;
import validators.ClientSignupExistingValidator;
import validators.ClientUserResponseValidator;
import validators.GetAllUserResponseValidator;
import validators.GetFacilitiesResponseValidator;

public final class ClientTaskAssignmentFlow {

	private static final String BASE_URL = "https://staging-api.woloo.in/api";

	private ClientTaskAssignmentFlow() {
	}

	public static void executeTask(Map<String, String> data) {

		ExtentReportManager.info("Starting Task Assignment Flow");

		ClientContext context = initializeClient(data);

		loadFacility(context, data);

		loadFacilityUsers(context, data);

		assignTask(context, data);

		ExtentReportManager.pass("Client Task Assignment Flow Completed");
	}

	// =====================================================
	// CLIENT INITIALIZATION
	// =====================================================

	private static ClientContext initializeClient(Map<String, String> data) {

		Response loginResponse = ApiUtilsFactory.login(BASE_URL, data.get("clientMobileNo"), data.get("role"),
				Integer.parseInt(data.get("clientRoleId")));

		LoginValidator.validate(loginResponse, data);

		ClientContext context = new ClientContext();

		context.setToken(loginResponse.jsonPath().getString("results.token"));

		context.setUserId(loginResponse.jsonPath().getInt("results.user_id"));

		data.put("token", context.getToken());

		data.put("userId", String.valueOf(context.getUserId()));

		Response signUp = ApiUtilsFactory.verifySignUp(BASE_URL, context.getUserId(), data.get("clientMobileNo"), null);

		ClientSignupExistingValidator.validate(signUp, data.get("clientMobileNo"));

		Response userResponse = ApiUtilsFactory.getUserId(BASE_URL, context.getToken(), String.valueOf(context.getUserId()));

		context.setClientId(userResponse.jsonPath().getInt("results.client.value"));

		data.put("client_id", String.valueOf(context.getClientId()));

		ClientUserResponseValidator.validate(userResponse, data.get("clientMobileNo"),
				Boolean.parseBoolean(data.get("isOnboardComplete")));

		return context;
	}

	// =====================================================
	// FACILITY
	// =====================================================

	private static void loadFacility(ClientContext context, Map<String, String> data) {

		Response facilityResponse = ApiUtilsFactory.getFacilityApi(BASE_URL, context.getToken(), context.getClientId());

		Map<String, Object> facility = FacilityValidator.getFacilityByNameAndType(facilityResponse,
				data.get("facility_name"), data.get("facility_type"));

		context.setFacilityId(((Number) facility.get("id")).intValue());

		context.setClusterId(((Number) facility.get("cluster_id")).intValue());

		data.put("facility_id", String.valueOf(context.getFacilityId()));

		data.put("cluster_id", String.valueOf(context.getClusterId()));

		GetFacilitiesResponseValidator.validate(facilityResponse, data);
	}

	// =====================================================
	// USERS
	// =====================================================

	private static void loadFacilityUsers(ClientContext context, Map<String, String> data) {

		Response usersResponse = ApiUtilsFactory.getUser(BASE_URL, context.getToken(), data);

		Map<String, Integer> janitorIds = GetAllUserValidator.getJanitorIds(usersResponse, data);

		janitorIds.forEach((key, value) -> data.put(key + "_id", String.valueOf(value)));

		GetAllUserResponseValidator.validate(usersResponse, data);
	}

	// =====================================================
	// TASK ASSIGNMENT
	// =====================================================

	private static void assignTask(ClientContext context, Map<String, String> data) {

		Response setupResponse = ApiUtilsFactory.clientFullSetupTask(BASE_URL, data, context.getToken());

		ClientFullSetupResponseValidator.validate(setupResponse, data, context.getClientId());
	}
}
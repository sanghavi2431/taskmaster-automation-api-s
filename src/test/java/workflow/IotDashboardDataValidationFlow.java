package workflow;

import java.util.Map;

import io.restassured.response.Response;
import utils.ApiUtilsFactory;
import utils.ExtentReportManager;
import validator.FacilityValidator;
import validator.LoginValidator;
import validators.ClientSignupExistingValidator;
import validators.ClientUserResponseValidator;
import validators.FacilityReviewValidator;
import validators.IotDashboardValidator;

public final class IotDashboardDataValidationFlow {

	private static final String BASE_URL = "https://staging-api.woloo.in/api";

	private IotDashboardDataValidationFlow() {
	}

	public static void executeTask(Map<String, String> data) {

		ExtentReportManager.info("Starting IoT Dashboard Validation Flow");

		ClientContext context = initializeClient(data);

		loadFacility(context, data);

		validateIotDashboard(context, data);

		validateFacilityReviews(data);

		ExtentReportManager.pass("IoT Data Validated Successfully");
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
	}

	// =====================================================
	// IOT DASHBOARD
	// =====================================================

	private static void validateIotDashboard(ClientContext context, Map<String, String> data) {

		Response dashboard = ApiUtilsFactory.getIotDashboardData(BASE_URL, data, context.getToken());

		IotDashboardValidator.validate(dashboard, data);
	}

	// =====================================================
	// REVIEWS
	// =====================================================

	private static void validateFacilityReviews(Map<String, String> data) {

		Response reviews = ApiUtilsFactory.getFacilityReview(BASE_URL, data);

		FacilityReviewValidator.validate(reviews);
	}
}
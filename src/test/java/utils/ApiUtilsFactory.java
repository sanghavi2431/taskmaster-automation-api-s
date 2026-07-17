package utils;

import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import static org.hamcrest.Matchers.equalTo;

import org.testng.Assert;

import enums.TaskType;
import factory.AddPaymentSubscriptionFactory;
import factory.AttendanceRequestFactory;
import factory.CheckMobileRequestFactory;
import factory.ClientFullSetupRequestFacilityFactory;
import factory.ClientFullSetupRequestFactory;
import factory.ClientFullSetupRequestTaskFactory;
import factory.ClientSignUpRequestFactory;
import factory.GetAllUserClientRequestFactory;
import factory.GetAllUserRequestFactory;
import factory.GetFacilitiesRequestFactory;
import factory.GetIotDashboardFactory;
import factory.GetUserRequestFactory;
import factory.InsertDevicePayloadFactory;
import factory.JanitorTaskDashboardRequestFactory;
import factory.PatternRequestFactory;
import factory.SubmitTaskRequestFactory;
import factory.TaskByCategoryRequestFactory;
import factory.TaskDashboardRequestFactory;
import factory.UpdateStatusRequestFactory;
import factory.UpdateTaskAllocationRequestFactory;
import factory.UpdateTokenRequestFactory;
import factory.UpdateWolooHostRequestFactory;
import factory.UploadImageRequestFactory;
import httpClients.ApiClient;

import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import requestModel.LoginRoleRequest;
import requestModel.OtpVerifyRequest;
import requestModel.SendOtpRequest;
import requestModel.UpdateTaskAllocationRequest;
import requestModel.UploadImageRequest;
import util.JsonUtils;
import validators.LoginResponseValidator;
import validators.RoleResponseValidator;
import validators.SendOtpResponseValidator;

public final class ApiUtilsFactory {

	private static final String CLIENT_ROLE_ENDPOINT = "/whms/clients/getLoginUserRole";

	private static final String CLIENT_SEND_OTP_ENDPOINT = "/wolooGuest/sendOTPForClient";

	private static final String CLIENT_VERIFY_OTP_ENDPOINT = "/wolooGuest/verifyOTPForClient";

	private static final String USER_SEND_OTP_ENDPOINT = "/whms/users/sendOTP";

	private static final String USER_VERIFY_OTP_ENDPOINT = "/whms/users/verifyOTP";

	private static final String DEFAULT_OTP = "1234";

	private ApiUtilsFactory() {
		throw new IllegalStateException("Utility class");
	}

	/**
	 * Creates ApiClient instance.
	 *
	 * @param baseUrl API base URL
	 * @return ApiClient
	 */
	private static ApiClient client(String baseUrl) {
		return new ApiClient(baseUrl);
	}

	/**
	 * Generates a random 10-digit mobile number.
	 *
	 * @return generated mobile number
	 */
	public static String generateMobileNumber() {
		return String.valueOf(ThreadLocalRandom.current().nextLong(5000000000L, 9999999999L));
	}

	/**
	 * Performs login based on detected user role.
	 *
	 * @param baseUrl      API base URL
	 * @param mobileNo     user mobile number
	 * @param expectedRole expected role
	 * @param roleId       role id for validation
	 * @return login response
	 */
	public static Response login(String baseUrl, String mobileNo, String expectedRole, Integer roleId) {

		String mobile = (mobileNo == null || mobileNo.isBlank()) ? generateMobileNumber() : mobileNo;

		String role = getRole(baseUrl, mobile, expectedRole);

		return executeLoginStrategy(role, baseUrl, mobile, roleId);
	}

	/**
	 * Fetches user role from API.
	 *
	 * @param baseUrl      API base URL
	 * @param mobile       mobile number
	 * @param expectedRole expected role
	 * @return role name
	 */
	private static String getRole(String baseUrl, String mobile, String expectedRole) {

		String endpoint = baseUrl + CLIENT_ROLE_ENDPOINT;

		LoginRoleRequest request = new LoginRoleRequest(Long.parseLong(mobile));

		String requestBody = JsonUtils.toJson(request);

		logRequest(endpoint, "POST", requestBody);

		Response response = given().contentType(ContentType.JSON).body(requestBody).post(endpoint);

		logResponse(response);

		Assert.assertEquals(response.statusCode(), 200, "Unexpected status code");

		String role = response.jsonPath().getString("results.role");

		Assert.assertNotNull(role, "Role missing in response");

		RoleResponseValidator.validate(response, expectedRole);

		return role;
	}

	/**
	 * Executes login strategy based on role.
	 *
	 * @param role    detected role
	 * @param baseUrl API base URL
	 * @param mobile  mobile number
	 * @param roleId  role id
	 * @return login response
	 */
	private static Response executeLoginStrategy(String role, String baseUrl, String mobile, Integer roleId) {

		if (role == null || role.isBlank()) {
			throw new IllegalArgumentException("Role cannot be null or empty");
		}

		String normalizedRole = role.toLowerCase();

		if (normalizedRole.contains("client") || normalizedRole.contains("host")) {

			return clientLogin(baseUrl, mobile, roleId);
		}

		if (normalizedRole.contains("supervisor") || normalizedRole.contains("janitor")) {

			return userLogin(baseUrl, mobile);
		}

		throw new IllegalArgumentException("Unsupported role: " + role);
	}

	/**
	 * Client login flow.
	 *
	 * Send OTP -> Verify OTP
	 *
	 * @param baseUrl API base URL
	 * @param mobile  mobile number
	 * @param roleId  role id
	 * @return login response
	 */
	public static Response clientLogin(String baseUrl, String mobile, Integer roleId) {

		String requestId = sendOtpClient(baseUrl, mobile);

		return verifyOtpClient(baseUrl, requestId, roleId, mobile);
	}

	/**
	 * User login flow.
	 *
	 * Send OTP -> Verify OTP
	 *
	 * @param baseUrl API base URL
	 * @param mobile  mobile number
	 * @return login response
	 */
	public static Response userLogin(String baseUrl, String mobile) {

		String requestId = sendOtpUser(baseUrl, mobile);

		return verifyOtpUser(baseUrl, requestId);
	}

	/**
	 * Sends OTP for client login.
	 *
	 * @param baseUrl API base URL
	 * @param mobile  mobile number
	 * @return request id
	 */
	private static String sendOtpClient(String baseUrl, String mobile) {

		String body = JsonUtils.toJson(new SendOtpRequest(mobile));

		String endpoint = baseUrl + CLIENT_SEND_OTP_ENDPOINT;

		logRequest(endpoint, "POST", body);

		Response response = given().contentType(ContentType.JSON).body(body).post(endpoint);

		logResponse(response);

		SendOtpResponseValidator.validate(response);

		String requestId = response.jsonPath().getString("results.request_id");

		Assert.assertNotNull(requestId, "request_id missing");

		return requestId;
	}

	/**
	 * Verifies client OTP.
	 *
	 * @param baseUrl   API base URL
	 * @param requestId request id
	 * @param roleId    role id
	 * @param mobile    mobile number
	 * @return login response
	 */
	private static Response verifyOtpClient(String baseUrl, String requestId, Integer roleId, String mobile) {

		String body = JsonUtils.toJson(new OtpVerifyRequest(requestId, DEFAULT_OTP));

		String endpoint = baseUrl + CLIENT_VERIFY_OTP_ENDPOINT;

		logRequest(endpoint, "POST", body);

		Response response = given().contentType(ContentType.JSON).body(body).post(endpoint);

		logResponse(response);

		LoginResponseValidator.validate(response, roleId, mobile);

		return response;
	}

	/**
	 * Sends OTP for supervisor/janitor login.
	 *
	 * @param baseUrl API base URL
	 * @param mobile  mobile number
	 * @return request id
	 */
	private static String sendOtpUser(String baseUrl, String mobile) {

		String body = JsonUtils.toJson(new SendOtpRequest(mobile));

		String endpoint = baseUrl + USER_SEND_OTP_ENDPOINT;

		logRequest(endpoint, "POST", body);

		Response response = given().contentType(ContentType.JSON).body(body).post(endpoint);

		logResponse(response);

		SendOtpResponseValidator.validate(response);

		String requestId = response.jsonPath().getString("results.request_id");

		Assert.assertNotNull(requestId, "request_id missing");

		return requestId;
	}

	/**
	 * Verifies user OTP.
	 *
	 * @param baseUrl   API base URL
	 * @param requestId request id
	 * @return login response
	 */
	private static Response verifyOtpUser(String baseUrl, String requestId) {

		String body = JsonUtils.toJson(new OtpVerifyRequest(requestId, DEFAULT_OTP));

		String endpoint = baseUrl + USER_VERIFY_OTP_ENDPOINT;

		logRequest(endpoint, "POST", body);

		Response response = given().contentType(ContentType.JSON).body(body).post(endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Logs API request in Extent Report.
	 */
	private static void logRequest(String endpoint, String method, Object requestBody) {

		ApiExtentLogger.logRequest(endpoint, method, "Content-Type: application/json", String.valueOf(requestBody));
	}

	/**
	 * Logs API response in Extent Report.
	 */
	private static void logResponse(Response response) {

		ApiExtentLogger.logResponse(response);
	}

	/**
	 * Creates or verifies client signup.
	 *
	 * @param baseUrl      API Base URL
	 * @param clientUserId Logged in client user id
	 * @param mobile       Client mobile number
	 * @param roleId       Client role id
	 * @return Signup API response
	 */
	public static Response verifySignUp(String baseUrl, int clientUserId, String mobile, String roleId) {

		String endpoint = "/whms/clients/clientSignUp";

		String requestBody = JsonUtils
				.toJson(ClientSignUpRequestFactory.create(clientUserId, 10, mobile, null, roleId, false));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postWithClientAuth(endpoint, requestBody);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves client details using user id.
	 *
	 * @param baseUrl API Base URL
	 * @param token   Authentication token
	 * @param userId  User id
	 * @return User details response
	 */
	public static Response getUserId(String baseUrl, String token, String userId) {

		String endpoint = "/whms/users/client";

		Map<String, Object> queryParams = Map.of("user_id", userId);

		ApiExtentLogger.logRequest(endpoint, "GET", queryParams.toString(), null);

		Response response = client(baseUrl).getClient(token, queryParams, endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves subscription expiry details.
	 *
	 * @param baseUrl  API Base URL
	 * @param token    Authentication token
	 * @param clientId Client id
	 * @return Subscription response
	 */
	public static Response getSubscriptionExpiryApi(String baseUrl, String token, String clientId) {

		String endpoint = "/whms/plans/getSubscriptionExpiry";

		Map<String, Object> queryParams = Map.of("id", clientId);

		ApiExtentLogger.logRequest(endpoint, "GET", queryParams.toString(), null);

		Response response = client(baseUrl).getClient(token, queryParams, endpoint);

		logResponse(response);

		Assert.assertEquals(response.statusCode(), 201, "Subscription API failed");

		Assert.assertTrue(response.jsonPath().getBoolean("success"), "Success flag is false");

		return response;
	}

	/**
	 * Retrieves all facilities for a client.
	 *
	 * @param baseUrl  API Base URL
	 * @param token    Authentication token
	 * @param clientId Client id
	 * @return Facility response
	 */
	public static Response getFacilityApi(String baseUrl, String token, Integer clientId) {

		String endpoint = "/whms/facilities/getFacilities";

		String requestBody = JsonUtils.toJson(GetFacilitiesRequestFactory.create(clientId, 1));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postClient(token, endpoint, requestBody);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves available facility types.
	 *
	 * @param baseUrl  API Base URL
	 * @param token    Authentication token
	 * @param clientId Client id
	 * @return Facility type response
	 */
	public static Response getFacilityTypeApi(String baseUrl, String token, String clientId) {

		String endpoint = "/whms/facilities/facilityType";

		Map<String, Object> queryParams = Map.of("client_id", clientId);

		ApiExtentLogger.logRequest(endpoint, "GET", queryParams.toString(), null);

		Response response = client(baseUrl).getClient(token, queryParams, endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves tasks based on facility category.
	 *
	 * @param baseUrl  API Base URL
	 * @param category Facility category
	 * @param clientId Client id
	 * @param token    Authentication token
	 * @return Task category response
	 */
	public static Response getTaskByCategory(String baseUrl, String category, String clientId, String token) {

		String endpoint = "/whms/task/byCategory";

		String requestBody = JsonUtils.toJson(TaskByCategoryRequestFactory.create(category, clientId));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postClient(token, endpoint, requestBody);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves supervisor availability status for a client.
	 *
	 * @param baseUrl  API Base URL
	 * @param token    Authentication token
	 * @param clientId Client identifier
	 * @return Supervisor check response
	 */
	public static Response getSupervisorCheckApi(String baseUrl, String token, String clientId) {

		final String endpoint = "/whms/clients/supervisorCheck";

		Map<String, Object> queryParams = Map.of("client_id", clientId);

		logRequest(endpoint, "GET", queryParams);

		Response response = client(baseUrl).getClient(token, queryParams, endpoint);

		logResponse(response);

		Assert.assertEquals(response.statusCode(), 200, "Supervisor Check API failed");

		return response;
	}

	/**
	 * Retrieves all supported application languages.
	 *
	 * @param baseUrl API Base URL
	 * @param token   Authentication token
	 * @return Language response
	 */
	public static Response getUsersLanguagesApi(String baseUrl, String token) {

		final String endpoint = "/whms/users/getLanguages";

		logRequest(endpoint, "GET", "No Query Params");

		Response response = client(baseUrl).getClientWithoutParams(token, endpoint);

		logResponse(response);

		Assert.assertEquals(response.statusCode(), 200, "Get Languages API failed");

		return response;
	}

	/**
	 * Validates whether mobile number already exists.
	 *
	 * @param baseUrl API Base URL
	 * @param token   Authentication token
	 * @param roleId  User role id
	 * @param mobile  Mobile number
	 * @return Mobile validation response
	 */
	public static Response checkMobileApi(String baseUrl, String token, Integer roleId, String mobile) {

		final String endpoint = "/whms/users/checkMobile";

		String requestBody = JsonUtils.toJson(CheckMobileRequestFactory.create(roleId, mobile));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postClient(token, endpoint, requestBody);

		logResponse(response);

		Assert.assertEquals(response.statusCode(), 200, "Check Mobile API failed");

		return response;
	}

	/**
	 * Performs complete client onboarding setup.
	 *
	 * Creates facility, cluster, supervisor, janitor mapping and task
	 * configurations.
	 *
	 * @param baseUrl API Base URL
	 * @param data    Test data
	 * @param token   Authentication token
	 * @return Setup response
	 */
	public static Response clientFullSetup(String baseUrl, Map<String, String> data, String token) {

		final String endpoint = "/whms/clients/client-full-setup";

		String requestBody = JsonUtils.toJson(ClientFullSetupRequestFactory.create(data));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postClient(token, endpoint, requestBody);

		logResponse(response);

		Assert.assertEquals(response.statusCode(), 201, "Client Full Setup API failed");

		return response;
	}

	/**
	 * Retrieves all users by role.
	 *
	 * @param baseUrl API Base URL
	 * @param roleId  Role identifier
	 * @param token   Authentication token
	 * @return User list response
	 */
	public static Response getAllUser(String baseUrl, Integer roleId, String token) {

		final String endpoint = "/whms/users/getAllUser";

		String requestBody = JsonUtils.toJson(GetAllUserRequestFactory.create(roleId));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postClient(token, endpoint, requestBody);

		logResponse(response);

		Assert.assertEquals(response.statusCode(), 200, "Get All User API failed");

		return response;
	}

	/**
	 * Retrieves task dashboard details.
	 *
	 * Supports all janitors or specific janitor filtering.
	 *
	 * @param baseUrl    API Base URL
	 * @param token      Authentication token
	 * @param data       Dashboard filters
	 * @param janitorIds Janitor filter data
	 * @return Dashboard response
	 */
	public static Response getTaskDashboard(String baseUrl, String token, Map<String, String> data,
			Map<String, String> janitorIds) {

		final String endpoint = "/whms/taskAllocation/getTaskDashboard";

		String requestBody = JsonUtils.toJson(TaskDashboardRequestFactory.create(data, janitorIds));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postClient(token, endpoint, requestBody);

		logResponse(response);

		Assert.assertEquals(response.statusCode(), 200, "Task Dashboard API failed");

		return response;
	}

	/**
	 * Retrieves janitors assigned to a facility.
	 *
	 * @param baseUrl    API Base URL
	 * @param token      Authentication token
	 * @param clientId   Client id
	 * @param facilityId Facility id
	 * @return Janitor list response
	 */
	public static Response getJanitorByFacility(String baseUrl, String token, String clientId, String facilityId) {

		final String endpoint = "/whms/facilities/getJanitorsByFacility";

		Map<String, Object> queryParams = Map.of("client_id", clientId, "facility_id", facilityId);

		logRequest(endpoint, "GET", queryParams);

		Response response = client(baseUrl).getClient(token, queryParams, endpoint);

		logResponse(response);

		Assert.assertEquals(response.statusCode(), 200, "Get Facility Janitor API failed");

		return response;
	}

	/**
	 * Retrieves filtered user list.
	 *
	 * Used for facility specific janitor retrieval.
	 *
	 * @param baseUrl API Base URL
	 * @param token   Authentication token
	 * @param data    User search criteria
	 * @return User response
	 */
	public static Response getUser(String baseUrl, String token, Map<String, String> data) {

		final String endpoint = "/whms/users/getAllUser";

		String requestBody = JsonUtils.toJson(GetUserRequestFactory.create(data));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postClient(token, endpoint, requestBody);

		logResponse(response);

		Assert.assertEquals(response.statusCode(), 200, "Get User API failed");

		return response;
	}

	/**
	 * Creates task configuration for an existing client.
	 *
	 * Used for task assignment setup without creating additional facilities.
	 *
	 * @param baseUrl API Base URL
	 * @param data    Setup request data
	 * @param token   Client authentication token
	 * @return Client setup response
	 */
	public static Response clientFullSetupTask(String baseUrl, Map<String, String> data, String token) {

		final String endpoint = "/whms/clients/client-full-setup";

		String requestBody = JsonUtils.toJson(ClientFullSetupRequestTaskFactory.create(data));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postClient(token, endpoint, requestBody);

		logResponse(response);

		Assert.assertEquals(response.statusCode(), 201, "Client Task Setup API failed");

		return response;
	}

	/**
	 * Creates additional facility for an existing client.
	 *
	 * Used when onboarding new facilities under an already onboarded client.
	 *
	 * @param baseUrl API Base URL
	 * @param data    Facility setup data
	 * @param token   Client authentication token
	 * @return Facility setup response
	 */
	public static Response clientFullSetupFacility(String baseUrl, Map<String, String> data, String token) {

		final String endpoint = "/whms/clients/client-full-setup";

		String requestBody = JsonUtils.toJson(ClientFullSetupRequestFacilityFactory.create(data));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postClient(token, endpoint, requestBody);

		logResponse(response);

		Assert.assertEquals(response.statusCode(), 201, "Facility Setup API failed");

		return response;
	}

	/**
	 * Creates payment subscription for a facility.
	 *
	 * Used to activate paid subscription plans.
	 *
	 * @param baseUrl API Base URL
	 * @param data    Payment request data
	 * @param token   Client authentication token
	 * @return Payment API response
	 */
	public static Response addPayment(String baseUrl, Map<String, String> data, String token) {

		final String endpoint = "/whms/payment/addPaymentSubscriptions";

		String requestBody = JsonUtils.toJson(AddPaymentSubscriptionFactory.create(data));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postClient(token, endpoint, requestBody);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves IoT dashboard statistics.
	 *
	 * Includes sensor data, facility usage and device metrics.
	 *
	 * @param baseUrl API Base URL
	 * @param data    Dashboard request data
	 * @param token   Client authentication token
	 * @return IoT dashboard response
	 */
	public static Response getIotDashboardData(String baseUrl, Map<String, String> data, String token) {

		final String endpoint = "/whms/iot/getIotDashboardData";

		String requestBody = JsonUtils.toJson(GetIotDashboardFactory.create(data));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postClient(token, endpoint, requestBody);

		logResponse(response);

		return response;
	}

	/**
	 * Inserts IoT device payload and validates response.
	 *
	 * Used for simulating device telemetry updates.
	 *
	 * @param baseUrl API Base URL
	 * @param data    Device payload data
	 */
	public static void postAndValidate(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/iot/insertDevicePayloadVendor";

		String requestBody = JsonUtils.toJson(InsertDevicePayloadFactory.create(data));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postWithIOT(endpoint, requestBody);

		logResponse(response);

		response.then().statusCode(201).body("success", equalTo(true));
	}

	/**
	 * Refreshes Redis cache using provided pattern.
	 *
	 * Used after database updates when cache synchronization is required.
	 *
	 * @param baseUrl API Base URL
	 * @param pattern Redis key pattern
	 */
	public static void refreshApi(String baseUrl, String pattern) {

		final String endpoint = "/whms/cache/refresh";

		String requestBody = JsonUtils.toJson(PatternRequestFactory.create(pattern));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).post(endpoint, requestBody);

		logResponse(response);

		response.then().statusCode(200).body("success", equalTo(true));
	}

	/**
	 * Retrieves facility review analytics and rating trends.
	 *
	 * API: GET /whms/feedback/ratingReviewGraph
	 *
	 * @param baseUrl API base URL
	 * @param data    Facility details and authentication token
	 * @return Facility review response
	 */
	public static Response getFacilityReview(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/feedback/ratingReviewGraph";

		Map<String, Object> queryParams = Map.of("facility_id", data.get("facility_id"), "type", data.get("type"));

		logRequest(endpoint, "GET", queryParams);

		Response response = client(baseUrl).getClient(data.get("token"), queryParams, endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves Woloo host details by host id.
	 *
	 * API: GET /wolooHost/byId
	 *
	 * @param baseUrl API base URL
	 * @param data    Host information and token
	 * @return Host details response
	 */
	public static Response getWolooHostById(String baseUrl, Map<String, String> data) {

		final String endpoint = "/wolooHost/byId";

		Map<String, Object> queryParams = Map.of("id", data.get("woloo_id"));

		logRequest(endpoint, "GET", queryParams);

		Response response = client(baseUrl).getClient(data.get("token"), queryParams, endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves review list for a Woloo host.
	 *
	 * API: GET /wolooGuest/getReviewList
	 *
	 * @param baseUrl API base URL
	 * @param data    Host details and token
	 * @return Host review response
	 */
	public static Response getHostReviewList(String baseUrl, Map<String, String> data) {

		final String endpoint = "/wolooGuest/getReviewList";

		Map<String, Object> queryParams = Map.of("pageNumber", 1, "woloo_id", data.get("woloo_id"));

		logRequest(endpoint, "GET", queryParams);

		Response response = client(baseUrl).getClient(data.get("token"), queryParams, endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Updates Woloo host information.
	 *
	 * API: PATCH /wolooHost
	 *
	 * Performs business validation: - Status Code = 200 - Success = true - Expected
	 * success message
	 *
	 * @param baseUrl API base URL
	 * @param data    Updated host information
	 * @return Host update response
	 */
	public static Response updateHostData(String baseUrl, Map<String, String> data) {

		final String endpoint = "/wolooHost";

		String requestBody = JsonUtils.toJson(UpdateWolooHostRequestFactory.build(data));

		logRequest(endpoint, "PATCH", requestBody);

		Response response = client(baseUrl).patch(data.get("token"), endpoint, requestBody);

		logResponse(response);

		response.then().statusCode(200).body("success", equalTo(true));

		Assert.assertEquals(response.jsonPath().getString("results.MESSAGE"), "WOLOO  UPDATED SUCCESSFULLY",
				"Unexpected host update message");

		return response;
	}

	/**
	 * Retrieves supervisor dashboard summary.
	 *
	 * Dashboard contains: - Pending tasks - Ongoing tasks - Closure requests -
	 * Completed tasks
	 *
	 * API: GET /whms/users/supervisor_dashboard
	 *
	 * @param baseUrl API Base URL
	 * @param data    User authentication data
	 * @return Supervisor dashboard response
	 */
	public static Response supervisorDashboard(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/users/supervisor_dashboard";

		logRequest(endpoint, "GET", "No Query Params");

		Response response = client(baseUrl).getClientWithoutParams(data.get("token"), endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Updates FCM token for supervisor or janitor.
	 *
	 * API: PUT /whms/users/updateToken
	 *
	 * @param baseUrl API Base URL
	 * @param data    User token information
	 * @return Token update response
	 */
	public static Response updateToken(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/users/updateToken";

		String requestBody = JsonUtils.toJson(UpdateTokenRequestFactory.build(data));

		logRequest(endpoint, "PUT", requestBody);

		Response response = client(baseUrl).put(data.get("token"), endpoint, requestBody);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves all janitors for a specific client.
	 *
	 * API: POST /whms/users/getAllUser
	 *
	 * @param baseUrl API Base URL
	 * @param token   Authentication token
	 * @param data    Client details
	 * @return Janitor list response
	 */
	public static Response getAllJanitorList(String baseUrl, String token, Map<String, String> data) {

		final String endpoint = "/whms/users/getAllUser";

		String requestBody = JsonUtils.toJson(GetAllUserClientRequestFactory.build(data));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postClient(token, endpoint, requestBody);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves clusters assigned to supervisor.
	 *
	 * API: GET /whms/users/clusterListBySupervisorId
	 *
	 * @param baseUrl API Base URL
	 * @param data    Supervisor token
	 * @return Cluster list response
	 */
	public static Response clusterlistBySupervisor(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/users/clusterListBySupervisorId";

		logRequest(endpoint, "GET", "No Query Params");

		Response response = client(baseUrl).getClientWithoutParams(data.get("token"), endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves task dashboard for a specific janitor.
	 *
	 * API: POST /whms/taskAllocation/getTaskDashboard
	 *
	 * @param baseUrl API Base URL
	 * @param token   User token
	 * @param data    Dashboard filters
	 * @return Janitor dashboard response
	 */
	public static Response getJanitorDetailsTaskDashboard(String baseUrl, String token, Map<String, String> data) {

		final String endpoint = "/whms/taskAllocation/getTaskDashboard";

		String requestBody = JsonUtils.toJson(JanitorTaskDashboardRequestFactory.build(data));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postUser(token, endpoint, requestBody, data.get("language"));

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves all available clusters.
	 *
	 * API: GET /whms/users/clusterList
	 *
	 * @param baseUrl API Base URL
	 * @param data    User token
	 * @return Cluster list response
	 */
	public static Response getClusterlist(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/users/clusterList";

		logRequest(endpoint, "GET", "No Query Params");

		Response response = client(baseUrl).getClientWithoutParams(data.get("token"), endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves facilities for a given cluster.
	 *
	 * API: GET /whms/users/facilityListByClusterId
	 *
	 * @param baseUrl API Base URL
	 * @param data    Cluster details
	 * @return Facility list response
	 */
	public static Response getFacilityListByClusterId(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/users/facilityListByClusterId";

		Map<String, Object> queryParams = Map.of("cluster_id", data.get("cluster_id"));

		logRequest(endpoint, "GET", queryParams);

		Response response = client(baseUrl).getClient(data.get("token"), queryParams, endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves all tasks assigned to a janitor.
	 *
	 * API: GET /whms/taskAllocation/getAllTaskByJanitorId
	 *
	 * @param baseUrl API Base URL
	 * @param data    Janitor details
	 * @return Task list response
	 */
	public static Response getAllTaskbyJanitorId(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/taskAllocation/getAllTaskByJanitorId";

		Map<String, Object> queryParams = Map.of("janitor_id", data.get("janitor_id"));

		logRequest(endpoint, "GET", queryParams);

		Response response = client(baseUrl).getClient(data.get("token"), queryParams, endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Assigns or reassigns task allocation.
	 *
	 * Supports: - Assign - Reassign
	 *
	 * API: PUT /whms/taskAllocation/updateTaskAllocation
	 *
	 * @param baseUrl API Base URL
	 * @param data    Task allocation details
	 * @return Allocation update response
	 */
	public static Response updateTaskAllocation(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/taskAllocation/updateTaskAllocation";

		UpdateTaskAllocationRequest request = UpdateTaskAllocationRequestFactory.create(data);

		RequestSpecification apiRequest = given().header("x-woloo-token", data.get("token"))
				.multiPart("id", "[" + request.getId() + "]").multiPart("janitor_id", request.getJanitorId())
				.multiPart("start_time", request.getStartTime()).multiPart("end_time", request.getEndTime());

		if (Boolean.TRUE.equals(request.getAssign())) {
			apiRequest.multiPart("Assign", true).multiPart("task_template_id", request.getTaskTemplateId());
		}

		if (Boolean.TRUE.equals(request.getReassign())) {
			apiRequest.multiPart("Reassign", true);
		}

		logRequest(endpoint, "PUT", request);

		Response response = apiRequest.when().put(baseUrl + endpoint).then().extract().response();

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves submitted task details for closure validation.
	 *
	 * API: GET /whms/users/listOfSubmitedTask
	 *
	 * @param baseUrl API Base URL
	 * @param data    Allocation details
	 * @return Submitted task response
	 */
	public static Response getAllSubmitedTaskList(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/users/listOfSubmitedTask";

		Map<String, Object> queryParams = Map.of("allocation_id", data.get("allocation_ids"));

		logRequest(endpoint, "GET", queryParams);

		Response response = client(baseUrl).getClient(data.get("token"), queryParams, endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Updates task lifecycle status.
	 *
	 * Supported statuses: - ACCEPTED - ONGOING - REQUEST_FOR_CLOSURE - COMPLETED -
	 * REJECTED
	 *
	 * API: POST /whms/users/updateStatus
	 *
	 * @param baseUrl API Base URL
	 * @param token   User token
	 * @param data    Task details
	 * @param type    Task status type
	 * @return Status update response
	 */
	public static Response updateTaskStatus(String baseUrl, String token, Map<String, String> data, TaskType type) {

		final String endpoint = "/whms/users/updateStatus";

		String requestBody = JsonUtils.toJson(UpdateStatusRequestFactory.create(data, String.valueOf(type.getIndex())));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postUser(token, endpoint, requestBody, data.get("language"));

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves janitor details by user id.
	 *
	 * API: GET /whms/users/getUserByID
	 *
	 * @param baseUrl API Base URL
	 * @param data    Janitor information and authentication details
	 * @return User details response
	 */
	public static Response getUserbyId(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/users/getUserByID";

		Map<String, Object> queryParams = Map.of("id", data.get("janitor_id"));

		logRequest(endpoint, "GET", queryParams);

		Response response = client(baseUrl).getUser(data.get("token"), data.get("language"), queryParams, endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves all tasks assigned to the logged-in janitor.
	 *
	 * API: GET /whms/taskAllocation/getAllTaskByJanitorId
	 *
	 * @param baseUrl API Base URL
	 * @param data    Janitor authentication details
	 * @return Janitor task list response
	 */
	public static Response getAllTaskbyJanitor(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/taskAllocation/getAllTaskByJanitorId";

		logRequest(endpoint, "GET", "No Query Parameters");

		Response response = client(baseUrl).getUserWithoutParams(data.get("token"), endpoint, data.get("language"));

		logResponse(response);

		return response;
	}

	/**
	 * Marks janitor attendance.
	 *
	 * API: POST /whms/users/attendance
	 *
	 * Used before accepting or starting tasks.
	 *
	 * @param baseUrl API Base URL
	 * @param token   Janitor authentication token
	 * @param data    Attendance details
	 * @return Attendance response
	 */
	public static Response janitorAttendance(String baseUrl, String token, Map<String, String> data) {

		final String endpoint = "/whms/users/attendance";

		String requestBody = JsonUtils.toJson(AttendanceRequestFactory.create(data));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postUser(token, endpoint, requestBody, data.get("language"));

		logResponse(response);

		return response;
	}

	/**
	 * Retrieves information using template id.
	 *
	 * NOTE: Verify endpoint mapping because current endpoint is getUserByID while
	 * query parameter is template_id.
	 *
	 * @param baseUrl API Base URL
	 * @param data    Template information
	 * @return API response
	 */
	public static Response getAllTaskbyTemplateId(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/users/getUserByID";

		Map<String, Object> queryParams = Map.of("id", data.get("template_id"));

		logRequest(endpoint, "GET", queryParams);

		Response response = client(baseUrl).getUser(data.get("token"), data.get("language"), queryParams, endpoint);

		logResponse(response);

		return response;
	}

	/**
	 * Uploads janitor selfie or task completion image.
	 *
	 * Supported types: - selfie - task
	 *
	 * API: POST /whms/users/upload_image
	 *
	 * @param baseUrl API Base URL
	 * @param data    Upload details
	 * @return Upload response
	 */
	public static Response uploadImage(String baseUrl, Map<String, String> data) {

		final String endpoint = "/whms/users/upload_image";

		UploadImageRequest request = UploadImageRequestFactory.create(data);

		logRequest(endpoint, "MULTIPART POST", request);

		Response response = given().header("x-woloo-token", data.get("token"))
				.header("accept-language", data.get("language")).multiPart("type", request.getType())
				.multiPart("id", request.getId()).multiPart("remarks", request.getRemarks())
				.multiPart("image", request.getImage()).when().post(baseUrl + endpoint).then().extract().response();

		logResponse(response);

		return response;
	}

	/**
	 * Submits janitor task checklist and responses.
	 *
	 * API: POST /whms/users/submitTask
	 *
	 * @param baseUrl API Base URL
	 * @param token   User authentication token
	 * @param data    Task submission details
	 * @return Task submission response
	 */
	public static Response submitTask(String baseUrl, String token, Map<String, String> data) {

		final String endpoint = "/whms/users/submitTask";

		String requestBody = JsonUtils.toJson(SubmitTaskRequestFactory.create(data));

		logRequest(endpoint, "POST", requestBody);

		Response response = client(baseUrl).postUser(token, endpoint, requestBody, data.get("language"));

		logResponse(response);

		return response;
	}
}

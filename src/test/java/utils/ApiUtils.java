package utils;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;

import enums.TaskStatus;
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
import factory.TaskByCategoryRequestFactory;
import factory.TaskDashboardRequestFactory;
import factory.UpdateStatusRequestFactory;
import factory.UpdateTaskAllocationRequestFactory;
import factory.UpdateTokenRequestFactory;
import factory.UpdateWolooHostRequestFactory;
import factory.UploadImageRequestFactory;
import httpClients.ApiClient;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import factory.InsertDevicePayloadFactory;
import factory.JanitorTaskDashboardRequestFactory;
import requestModel.LoginRoleRequest;
import requestModel.OtpVerifyRequest;
import factory.PatternRequestFactory;
import factory.SubmitTaskRequestFactory;
import requestModel.SendOtpRequest;
import requestModel.UpdateTaskAllocationRequest;
import requestModel.UploadImageRequest;
import util.JsonUtils;
import validators.LoginResponseValidator;
import validators.RoleResponseValidator;
import validators.SendOtpResponseValidator;

public class ApiUtils {

	public static String generateMobileNumber() {
		return "5" + (long) (Math.random() * 1_000_000_000L);
	}

	public static Response login(String baseUrl, String mobileNo, String expectedRole, Integer roleId) {
		String mobile = (mobileNo == null || mobileNo.isBlank()) ? generateMobileNumber() : mobileNo;

		Map<String, String> role = getRole(baseUrl, mobile, expectedRole);

		return getStrategy(role.get("role"), baseUrl, mobile, roleId);
	}

	private static Map<String, String> getRole(String baseUrl, String mobile, String expectedRole) {

		/* ================= ENDPOINT ================= */

		String endpoint = baseUrl + "/whms/clients/getLoginUserRole";

		/* ================= REQUEST BODY ================= */

		LoginRoleRequest request = new LoginRoleRequest(Long.parseLong(mobile));

		String requestBody = JsonUtils.toJson(request);

		/* ================= HEADERS ================= */

		Map<String, String> headers = Map.of("Content-Type", "application/json");

		/* ================= REQUEST LOG ================= */

		ApiExtentLogger.logRequest(endpoint, "POST", headers.toString(), requestBody);

		/* ================= API CALL ================= */

		Response response = given().contentType(ContentType.JSON).body(requestBody)

				.when().post(endpoint);

		/* ================= RESPONSE LOG ================= */

		ApiExtentLogger.logResponse(response);

		/* ================= ASSERTIONS ================= */

		Assert.assertEquals(response.statusCode(), 200, "Unexpected status code");

		String role = response.jsonPath().getString("results.role");

		Assert.assertNotNull(role, "Role missing in response");

		/* ================= BUSINESS VALIDATION ================= */

		RoleResponseValidator.validate(response, expectedRole);

		return Map.of("role", role);
	}

	private static Response getStrategy(String role, String baseUrl, String mobile, Integer roleId) {
		if (role == null) {
			throw new RuntimeException("Role cannot be null");
		}

		role = role.toLowerCase();

		if (role.contains("client") || role.contains("host")) {
			return clientLogin(baseUrl, mobile, roleId);
		} else if (role.contains("supervisor") || role.contains("janitor")) {
			return userLogin(baseUrl, mobile);
		} else {
			throw new RuntimeException("Invalid role: " + role);
		}
	}

	public static Response clientLogin(String baseUrl, String mobile, Integer roleId) {

		Map<String, String> otpData = sendOtpClient(baseUrl, mobile);
		return verifyOtpClient(baseUrl, otpData.get("requestId"), roleId, mobile);
	}

	public static Response userLogin(String baseUrl, String mobile) {

		Map<String, String> otpData = sendOtpUser(baseUrl, mobile);
		return verifyOtpUser(baseUrl, otpData.get("requestId"));
	}

	private static Map<String, String> sendOtpClient(String baseUrl, String mobile) {
		Response response = given().contentType(ContentType.JSON).body(JsonUtils.toJson(new SendOtpRequest(mobile)))
				.post(baseUrl + "/wolooGuest/sendOTPForClient");

		ApiExtentLogger.logResponse(response);
		String requestId = response.jsonPath().getString("results.request_id");
		Assert.assertNotNull(requestId, "request_id missing");

		SendOtpResponseValidator.validate(response);
		return Map.of("requestId", requestId);
	}

	private static Response verifyOtpClient(String baseUrl, String requestId, Integer roleId, String mobile) {

		Response response = given().contentType(ContentType.JSON)
				.body(JsonUtils.toJson(new OtpVerifyRequest(requestId, "1234")))
				.post(baseUrl + "/wolooGuest/verifyOTPForClient");

		ApiExtentLogger.logResponse(response);
		LoginResponseValidator.validate(response, roleId, mobile);

		return response;
	}

	private static Map<String, String> sendOtpUser(String baseUrl, String mobile) {

		Response response = given().contentType(ContentType.JSON).body(JsonUtils.toJson(new SendOtpRequest(mobile)))
				.post(baseUrl + "/whms/users/sendOTP");

		ApiExtentLogger.logResponse(response);
		SendOtpResponseValidator.validate(response);

		String requestId = response.jsonPath().getString("results.request_id");
		Assert.assertNotNull(requestId, "request_id missing");

		return Map.of("requestId", requestId);
	}

	private static Response verifyOtpUser(String baseUrl, String requestId) {

		Response response = given().contentType(ContentType.JSON)
				.body(JsonUtils.toJson(new OtpVerifyRequest(requestId, "1234")))
				.post(baseUrl + "/whms/users/verifyOTP");

		ApiExtentLogger.logResponse(response);

		return response;
	}

	public static Response verifySignUp(String baseUrl, int clientUserId, String mobile, String roleId) {
		ApiClient client = new ApiClient(baseUrl);
		String body = JsonUtils
				.toJson(ClientSignUpRequestFactory.create(clientUserId, 10, mobile, null, roleId, false));// Integer.parseInt(role_id)

		Response response = client.postWithClientAuth("/whms/clients/clientSignUp", body);
		ApiExtentLogger.logResponse(response);

		return response;
	}

	public static Response getUserId(String baseUrl, String token, String userId) {
		ApiClient client = new ApiClient(baseUrl);
		Map<String, Object> queryParams = new HashMap<>();
		queryParams.put("user_id", userId);

		Response response = client.getClient(token, queryParams, "/whms/users/client");

		ApiExtentLogger.logResponse(response);

		return response;
	}

	public static Response getSubscriptionExpiryApi(String baseUrl, String token, String id) {
		ApiClient client = new ApiClient(baseUrl);
		Map<String, Object> queryParams = new HashMap<>();
		queryParams.put("id", id);

		Response response = client.getClient(token, queryParams, "/whms/plans/getSubscriptionExpiry");
		Assert.assertEquals(response.statusCode(), 201, "Get Subscirption API failed");

		ApiExtentLogger.logResponse(response);
		Boolean success = response.jsonPath().getBoolean("success");
		Assert.assertTrue(success, "Success flag is false");

		return response;
	}

	public static Response getFacilityApi(String baseUrl, String token, Integer id) {
		ApiClient client = new ApiClient(baseUrl);
		String body = JsonUtils.toJson(GetFacilitiesRequestFactory.create(id, 1));

		Response response = client.postClient(token, "/whms/facilities/getFacilities", body);
		ApiExtentLogger.logResponse(response);
//		Assert.assertEquals(response.statusCode(), 200, "Get Facilities API failed");
//		Boolean success = response.jsonPath().getBoolean("success");
//		Assert.assertTrue(success, "Success flag is false");
		return response;
	}

	public static Response getFacilityTypeApi(String baseUrl, String token, String clientId) {
		ApiClient client = new ApiClient(baseUrl);
		Map<String, Object> queryParams = new HashMap<>();
		queryParams.put("client_id", clientId);

		Response response = client.getClient(token, queryParams, "/whms/facilities/facilityType");
		ApiExtentLogger.logResponse(response);
//		Assert.assertEquals(response.statusCode(), 200, "Get Facility client ID API failed");
		return response;
	}

	public static Response getTaskByCategory(String baseUrl, String category, String clientId, String token) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(TaskByCategoryRequestFactory.create(category, clientId));

		Response response = client.postClient(token, "/whms/task/byCategory", body);
		ApiExtentLogger.logResponse(response);
//		Assert.assertEquals(response.statusCode(), 200, "Get Task By category API failed");

		return response;
	}

	public static Response getSupervisorCheckApi(String baseUrl, String token, String clientId) {
		ApiClient client = new ApiClient(baseUrl);
		Map<String, Object> queryParams = new HashMap<>();
		queryParams.put("client_id", clientId);

		Response response = client.getClient(token, queryParams, "/whms/clients/supervisorCheck");
		ApiExtentLogger.logResponse(response);
		Assert.assertEquals(response.statusCode(), 200, "Get SupervisorCheck client ID API failed");
		return response;
	}

	public static Response getUsersLanguagesApi(String baseUrl, String token) {
		ApiClient client = new ApiClient(baseUrl);

		Response response = client.getClientWithoutParams(token, "/whms/users/getLanguages");
		ApiExtentLogger.logResponse(response);
		Assert.assertEquals(response.statusCode(), 200, "Get Languages API failed");
		return response;
	}

	public static Response checkMobileApi(String baseUrl, String token, Integer roleId, String mobile) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(CheckMobileRequestFactory.create(roleId, mobile));
		Response response = client.postClient(token, "/whms/users/checkMobile", body);

		ApiExtentLogger.logResponse(response);
		Assert.assertEquals(response.statusCode(), 200, "Check mobile API failed");
		return response;
	}

	public static Response clientFullSetup(String baseUrl, Map<String, String> data, String token) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(ClientFullSetupRequestFactory.create(data));

		System.out.println("REQUEST:");
		System.out.println(body);

		Response response = client.postClient(token, "/whms/clients/client-full-setup", body);
		ApiExtentLogger.logResponse(response);
		System.out.println("RESPONSE:");
		response.prettyPrint();
		Assert.assertEquals(response.statusCode(), 201, "Client setup API failed");
		return response;
	}

	public static Response getAllUser(String baseUrl, Integer roleId, String token) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(GetAllUserRequestFactory.create(roleId));

		Response response = client.postClient(token, "/whms/users/getAllUser", body);
		ApiExtentLogger.logResponse(response);
		System.out.println("RESPONSE:");
		response.prettyPrint();
		Assert.assertEquals(response.statusCode(), 200, "Client setup API failed");
		return response;
	}

	public static Response getTaskDashboard(String baseUrl, String token, Map<String, String> data,
			Map<String, String> janitorsId) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(TaskDashboardRequestFactory.create(data, janitorsId));

		System.out.println("REQUEST:");
		System.out.println(body);

		Response response = client.postClient(token, "/whms/taskAllocation/getTaskDashboard", body);
		ApiExtentLogger.logResponse(response);
		System.out.println("RESPONSE:");
		response.prettyPrint();

		Assert.assertEquals(response.statusCode(), 200, "Task Dashboard API failed");

		return response;
	}

	public static Response getJanitorByFacility(String baseUrl, String token, String clientId, String facilityId) {
		ApiClient client = new ApiClient(baseUrl);
		Map<String, Object> queryParams = new HashMap<>();
		queryParams.put("client_id", clientId);
		queryParams.put("facility_id", facilityId);

		Response response = client.getClient(token, queryParams, "/whms/facilities/getJanitorsByFacility");
		ApiExtentLogger.logResponse(response);
		Assert.assertEquals(response.statusCode(), 200, "Get Facility Janitor API failed");

		return response;
	}

	public static Response getUser(String baseUrl, String token, Map<String, String> data) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(GetUserRequestFactory.create(data));

		System.out.println("REQUEST:");
		System.out.println(body);

		Response response = client.postClient(token, "/whms/users/getAllUser", body);
		ApiExtentLogger.logResponse(response);

		System.out.println("RESPONSE:");
		response.prettyPrint();

		Assert.assertEquals(response.statusCode(), 200, "Get All User API failed");

		return response;
	}

	public static Response clientFullSetupTask(String baseUrl, Map<String, String> data, String token) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(ClientFullSetupRequestTaskFactory.create(data));

		System.out.println("REQUEST:");
		System.out.println(body);

		Response response = client.postClient(token, "/whms/clients/client-full-setup", body);

		ApiExtentLogger.logResponse(response);

		System.out.println("RESPONSE:");
		response.prettyPrint();

		Assert.assertEquals(response.statusCode(), 201, "Client setup API failed");

		return response;
	}

	public static Response clientFullSetupFacility(String baseUrl, Map<String, String> data, String token) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(ClientFullSetupRequestFacilityFactory.create(data));

		System.out.println("REQUEST:");
		System.out.println(body);

		Response response = client.postClient(token, "/whms/clients/client-full-setup", body);

		ApiExtentLogger.logResponse(response);

		System.out.println("RESPONSE:");
		response.prettyPrint();

		Assert.assertEquals(response.statusCode(), 201, "Client setup API failed");

		return response;
	}

	public static Response addPayment(String baseUrl, Map<String, String> data, String token) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(AddPaymentSubscriptionFactory.create(data));

		System.out.println("REQUEST:");
		System.out.println(body);

		Response response = client.postClient(token, "/whms/payment/addPaymentSubscriptions", body);

		ApiExtentLogger.logResponse(response);

		System.out.println("RESPONSE:");
		response.prettyPrint();

		return response;
	}

	public static Response getIotDashboardData(String baseUrl, Map<String, String> data, String token) {
		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(GetIotDashboardFactory.create(data));

		System.out.println("REQUEST:");
		System.out.println(body);

		Response response = client.postClient(token, "/whms/iot/getIotDashboardData", body);

		ApiExtentLogger.logResponse(response);

		System.out.println("RESPONSE:");
		response.prettyPrint();

		return response;
	}

	public static void postAndValidate(String baseUrl, Map<String, String> data) {

		ApiClient client = new ApiClient(baseUrl);
		String body = JsonUtils.toJson(InsertDevicePayloadFactory.create(data));

		System.out.println(body);

		Response response = client.postWithIOT("/whms/iot/insertDevicePayloadVendor", body);

		ApiExtentLogger.logResponse(response);

		response.then().statusCode(201).body("success", equalTo(true));

		System.out.println(response.asPrettyString());

	}

	public static void refreshApi(String baseUrl, String data) {
		ApiClient client = new ApiClient(baseUrl);
		String redisBody = JsonUtils.toJson(PatternRequestFactory.create(data));

		Response redisResponse = client.post("/whms/cache/refresh", redisBody);

		ApiExtentLogger.logResponse(redisResponse);

		redisResponse.then().statusCode(200).body("success", equalTo(true));
	}

	public static Response getFacilityReview(String baseUrl, Map<String, String> data) {
		ApiClient client = new ApiClient(baseUrl);
		Map<String, Object> queryParams = new HashMap<>();

		queryParams.put("facility_id", data.get("facility_id"));
		queryParams.put("type", data.get("type"));

		Response response = client.getClient(data.get("token"), queryParams, "/whms/feedback/ratingReviewGraph");
		ApiExtentLogger.logResponse(response);

		System.out.println(response.asPrettyString());

		return response;
	}

	public static Response getWolooHostById(String baseUrl, Map<String, String> data) {
		ApiClient client = new ApiClient(baseUrl);
		Map<String, Object> queryParams = new HashMap<>();
		queryParams.put("id", data.get("woloo_id"));

		Response response = client.getClient(data.get("token"), queryParams, "/wolooHost/byId");
		ApiExtentLogger.logResponse(response);

		System.out.println(response.asPrettyString());

		return response;
	}

	public static Response getHostReviewList(String baseUrl, Map<String, String> data) {

		ApiClient client = new ApiClient(baseUrl);
		Map<String, Object> queryParams = new HashMap<>();
		queryParams.put("pageNumber", "1");
		queryParams.put("woloo_id", data.get("woloo_id"));

		Response response = client.getClient(data.get("token"), queryParams, "/wolooGuest/getReviewList");
		ApiExtentLogger.logResponse(response);

		System.out.println(response.asPrettyString());

		return response;
	}

	public static Response updateHostData(String baseUrl, Map<String, String> data) {
		ApiClient client = new ApiClient(baseUrl);
		String body = JsonUtils.toJson(UpdateWolooHostRequestFactory.build(data));

		Response response = client.patch(data.get("token"), "/wolooHost", body);

		ApiExtentLogger.logResponse(response);

		response.then().statusCode(200).body("success", equalTo(true));
		Assert.assertEquals(response.jsonPath().getString("results.MESSAGE"), "WOLOO  UPDATED SUCCESSFULLY",
				"Not a valid Message");
		return response;
	}

	public static Response supervisorDashboard(String baseUrl, Map<String, String> data) {
		ApiClient client = new ApiClient(baseUrl);

		Response response = client.getClientWithoutParams(data.get("token"), "/whms/users/supervisor_dashboard");
		ApiExtentLogger.logResponse(response);

		System.out.println(response.asPrettyString());

		return response;
	}

	public static Response updateToken(String baseUrl, Map<String, String> data) {
		ApiClient client = new ApiClient(baseUrl);
		String body = JsonUtils.toJson(UpdateTokenRequestFactory.build(data));

		Response response = client.put(data.get("token"), "/whms/users/updateToken", body);

		ApiExtentLogger.logResponse(response);

		return response;
	}

	public static Response getAllJanitorList(String baseUrl, String token, Map<String, String> data) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(GetAllUserClientRequestFactory.build(data));

		System.out.println("REQUEST:");
		System.out.println(body);

		Response response = client.postClient(token, "/whms/users/getAllUser", body);
		ApiExtentLogger.logResponse(response);

		response.prettyPrint();

		return response;
	}

	public static Response clusterlistBySupervisor(String baseUrl, Map<String, String> data) {
		ApiClient client = new ApiClient(baseUrl);
		Response response = client.getClientWithoutParams(data.get("token"), "/whms/users/clusterListBySupervisorId");
		ApiExtentLogger.logResponse(response);

		System.out.println(response.asPrettyString());

		return response;
	}

	public static Response getJanitorDetailsTaskDashboard(String baseUrl, String token, Map<String, String> data) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(JanitorTaskDashboardRequestFactory.build(data));

		System.out.println("REQUEST:");
		System.out.println(body);

		Response response = client.postUser(token, "/whms/taskAllocation/getTaskDashboard", body, data.get("language"));
		ApiExtentLogger.logResponse(response);
		System.out.println("RESPONSE:");
		response.prettyPrint();

		return response;
	}

	public static Response getClusterlist(String baseUrl, Map<String, String> data) {
		ApiClient client = new ApiClient(baseUrl);
		Response response = client.getClientWithoutParams(data.get("token"), "/whms/users/clusterList");
		ApiExtentLogger.logResponse(response);

		System.out.println(response.asPrettyString());

		return response;
	}

	public static Response getFacilityListByClusterId(String baseUrl, Map<String, String> data) {

		ApiClient client = new ApiClient(baseUrl);
		Map<String, Object> queryParams = new HashMap<>();

		queryParams.put("cluster_id", data.get("cluster_id"));

		Response response = client.getClient(data.get("token"), queryParams, "/whms/users/facilityListByClusterId");
		ApiExtentLogger.logResponse(response);

		System.out.println(response.asPrettyString());

		return response;
	}

	public static Response getAllTaskbyJanitorId(String baseUrl, Map<String, String> data) {

		ApiClient client = new ApiClient(baseUrl);
		Map<String, Object> queryParams = new HashMap<>();

		queryParams.put("janitor_id", data.get("janitor_id"));

		Response response = client.getClient(data.get("token"), queryParams,
				"/whms/taskAllocation/getAllTaskByJanitorId");
		ApiExtentLogger.logResponse(response);

		System.out.println(response.asPrettyString());

		return response;
	}

	public static Response updateTaskAllocation(String baseUrl, Map<String, String> data) {

		UpdateTaskAllocationRequest request = UpdateTaskAllocationRequestFactory.create(data);

		RequestSpecification apiRequest = given().header("x-woloo-token", data.get("token"))

				// COMMON MULTIPARTS

				.multiPart("id", "[" + request.getId() + "]")

				.multiPart("janitor_id", request.getJanitorId())

				.multiPart("start_time", request.getStartTime())

				.multiPart("end_time", request.getEndTime());

		// ASSIGN FLOW

		if (Boolean.TRUE.equals(request.getAssign())) {

			apiRequest.multiPart("Assign", true).multiPart("task_template_id", request.getTaskTemplateId());
		}

		// REASSIGN FLOW

		if (Boolean.TRUE.equals(request.getReassign())) {

			apiRequest.multiPart("Reassign", true);
		}

		Response response = apiRequest.when().put(baseUrl + "/whms/taskAllocation/updateTaskAllocation").then()
				.extract().response();

		ApiExtentLogger.logResponse(response);

		return response;
	}

	public static Response getAllSubmitedTaskList(String baseUrl, Map<String, String> data) {

		ApiClient client = new ApiClient(baseUrl);
		Map<String, Object> queryParams = new HashMap<>();

		queryParams.put("allocation_id", data.get("allocation_ids"));

		Response response = client.getClient(data.get("token"), queryParams, "/whms/users/listOfSubmitedTask");
		ApiExtentLogger.logResponse(response);

		System.out.println(response.asPrettyString());

		return response;
	}

	public static Response updateTaskStatus(String baseUrl, String token, Map<String, String> data, TaskType type) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(UpdateStatusRequestFactory.create(data, String.valueOf(type.getIndex())));

		System.out.println("REQUEST:");
		System.out.println(body);

		Response response = client.postUser(token, "/whms/users/updateStatus", body, data.get("language"));
		ApiExtentLogger.logResponse(response);
		System.out.println("RESPONSE:");
		response.prettyPrint();

		return response;
	}

	public static Response getUserbyId(String baseUrl, Map<String, String> data) {

		ApiClient client = new ApiClient(baseUrl);
		Map<String, Object> queryParams = new HashMap<>();

		queryParams.put("id", data.get("janitor_id"));

		Response response = client.getUser(data.get("token"), data.get("language"), queryParams,
				"/whms/users/getUserByID");
		ApiExtentLogger.logResponse(response);

		System.out.println(response.asPrettyString());

		return response;
	}

	public static Response getAllTaskbyJanitor(String baseUrl, Map<String, String> data) {

		ApiClient client = new ApiClient(baseUrl);

		Response response = client.getUserWithoutParams(data.get("token"), "/whms/taskAllocation/getAllTaskByJanitorId",
				data.get("language"));
		ApiExtentLogger.logResponse(response);

		System.out.println(response.asPrettyString());

		return response;
	}

	public static Response janitorAttendance(String baseUrl, String token, Map<String, String> data) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(AttendanceRequestFactory.create(data));

		System.out.println("REQUEST:");
		System.out.println(body);

		Response response = client.postUser(token, "/whms/users/attendance", body, data.get("language"));
		ApiExtentLogger.logResponse(response);
		System.out.println("RESPONSE:");
		response.prettyPrint();

		return response;
	}

	public static Response getAllTaskbyTemplateId(String baseUrl, Map<String, String> data) {

		ApiClient client = new ApiClient(baseUrl);
		Map<String, Object> queryParams = new HashMap<>();

		queryParams.put("id", data.get("template_id"));

		Response response = client.getUser(data.get("token"), data.get("language"), queryParams,
				"/whms/users/getUserByID");
		ApiExtentLogger.logResponse(response);

		response.asPrettyString();

		return response;
	}

	public static Response uploadImage(String baseUrl, Map<String, String> data) {

		UploadImageRequest request = UploadImageRequestFactory.create(data);

		Response response = given().header("x-woloo-token", data.get("token"))
				.header("accept-language", data.get("language")).multiPart("type", request.getType())
				.multiPart("id", request.getId()).multiPart("remarks", request.getRemarks())
				.multiPart("image", request.getImage()).when().post(baseUrl + "/whms/users/upload_image").then()
				.extract().response();

		ApiExtentLogger.logResponse(response);

		response.prettyPrint();
		return response;
	}

	public static Response submitTask(String baseUrl, String token, Map<String, String> data) {

		ApiClient client = new ApiClient(baseUrl);

		String body = JsonUtils.toJson(SubmitTaskRequestFactory.create(data));

		System.out.println("REQUEST:");
		System.out.println(body);

		Response response = client.postUser(token, "/whms/users/submitTask", body, data.get("language"));
		ApiExtentLogger.logResponse(response);
		System.out.println("RESPONSE:");
		response.prettyPrint();

		return response;
	}
}

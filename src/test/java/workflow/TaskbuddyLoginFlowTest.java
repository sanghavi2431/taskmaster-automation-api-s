package workflow;

import java.util.Map;

import enums.TaskStatus;
import enums.TaskType;
import io.restassured.response.Response;
import utils.ApiUtilsFactory;
import utils.ExtentReportManager;
import validator.TaskAllocationUtils;
import validators_Janitor.AttendanceValidator;
import validators_Janitor.GetUserByIdValidator;
import validators_Janitor.SubmitTaskValidator;
import validators_Janitor.UploadImageValidator;
import validators_supervisor.JanitorDetailsTaskDashboardValidator;
import validators_supervisor.JanitorTaskListValidator;
import validators_supervisor.UpdateStatusValidator;
import validators_supervisor.VerifyOtpSupervisorValidator;

public final class TaskbuddyLoginFlowTest {

	private static final String BASE_URL = "https://staging-api.woloo.in/api";

	private TaskbuddyLoginFlowTest() {
	}

	public static void janitorTaskFlow(Map<String, String> data) {

		ExtentReportManager.info("Taskbuddy Task Completion Flow");

		JanitorContext context = initializeJanitor(data);

		validateJanitorProfile(data);

		Response taskList = loadJanitorTasks(context, data);

		loadTaskDetails(taskList, data);

		markAttendance(context, data);

		updateAndValidateTaskStatus(context, data, TaskType.ACCEPTED, TaskStatus.ACCEPTED);

		uploadImage(data, "selfie");

		submitTask(context, data);

		updateAndValidateTaskStatus(context, data, TaskType.ONGOING, TaskStatus.ONGOING);

		uploadImage(data, "task");

		updateAndValidateTaskStatus(context, data, TaskType.REQUEST_FOR_CLOSURE, TaskStatus.REQUEST_FOR_CLOSURE);

		ExtentReportManager.pass("Taskbuddy Task Completion Flow Completed");
	}

	// =====================================================
	// LOGIN
	// =====================================================

	private static JanitorContext initializeJanitor(Map<String, String> data) {

		Response loginResponse = ApiUtilsFactory.userLogin(BASE_URL, data.get("janitor_mobile"));

		VerifyOtpSupervisorValidator.validate(loginResponse, data.get("janitor_name"), data.get("janitor_mobile"), 1);

		JanitorContext context = new JanitorContext();

		context.setToken(loginResponse.jsonPath().getString("results.token"));

		context.setFcmToken(loginResponse.jsonPath().getString("results.fcm_token"));

		context.setJanitorId(loginResponse.jsonPath().getInt("results.id"));

		context.setClientId(loginResponse.jsonPath().getInt("results.client_id"));

		data.put("token", context.getToken());

		data.put("client_id", String.valueOf(context.getClientId()));

		data.put("fcm_token", context.getFcmToken());

		data.put("janitor_id", String.valueOf(context.getJanitorId()));

		return context;
	}

	// =====================================================
	// USER VALIDATION
	// =====================================================

	private static void validateJanitorProfile(Map<String, String> data) {

		Response getUser = ApiUtilsFactory.getUserbyId(BASE_URL, data);

		GetUserByIdValidator.validate(getUser, data);
	}

	// =====================================================
	// TASK LOADING
	// =====================================================

	private static Response loadJanitorTasks(JanitorContext context, Map<String, String> data) {

		Response dashboard = ApiUtilsFactory.getJanitorDetailsTaskDashboard(BASE_URL, context.getToken(), data);

		JanitorDetailsTaskDashboardValidator.validate(dashboard);

		Response taskList = ApiUtilsFactory.getAllTaskbyJanitor(BASE_URL, data);

		JanitorTaskListValidator.validate(taskList);

		return taskList;
	}

	private static void loadTaskDetails(Response taskList, Map<String, String> data) {

		data.put("facility_name", data.get("facility_name_language"));

		Map<String, Integer> taskDetails = TaskAllocationUtils.fetchJanitorTaskDetails(taskList, data);

		data.put("allocation_ids", String.valueOf(taskDetails.get("taskAllocationId")));

		data.put("task_template_id", String.valueOf(taskDetails.get("taskTemplateId")));

		data.put("facility_id", String.valueOf(taskDetails.get("facility_id")));
	}

	// =====================================================
	// ATTENDANCE
	// =====================================================

	private static void markAttendance(JanitorContext context, Map<String, String> data) {

		Response attendance = ApiUtilsFactory.janitorAttendance(BASE_URL, context.getToken(), data);

		AttendanceValidator.validateAttendance(attendance, data);
	}

	// =====================================================
	// IMAGE
	// =====================================================

	private static void uploadImage(Map<String, String> data, String imageType) {

		data.put("image_type", imageType);

		Response upload = ApiUtilsFactory.uploadImage(BASE_URL, data);

		UploadImageValidator.validateUploadImage(upload, data);
	}

	// =====================================================
	// TASK SUBMISSION
	// =====================================================

	private static void submitTask(JanitorContext context, Map<String, String> data) {

		Response response = ApiUtilsFactory.submitTask(BASE_URL, context.getToken(), data);

		SubmitTaskValidator.validateSubmitTask(response, data);
	}

	// =====================================================
	// STATUS MANAGEMENT
	// =====================================================

	private static void updateAndValidateTaskStatus(JanitorContext context, Map<String, String> data, TaskType taskType,
			TaskStatus expectedStatus) {

		Response updateStatus = ApiUtilsFactory.updateTaskStatus(BASE_URL, context.getToken(), data, taskType);

		UpdateStatusValidator.validate(updateStatus, data, taskType);

		Response taskList = ApiUtilsFactory.getAllTaskbyJanitor(BASE_URL, data);

		JanitorTaskListValidator.validate(taskList);

		TaskAllocationUtils.validateJanitorTaskStatus(taskList, data.get("facility_name"), data.get("janitor_id"),
				data.get("start_time"), data.get("allocation_ids"), expectedStatus.getStatus());
	}
}
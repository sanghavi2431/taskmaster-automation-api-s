package workflow;

import java.util.Map;

import enums.TaskStatus;
import enums.TaskType;
import io.restassured.response.Response;
import utils.ApiUtilsFactory;
import utils.ExtentReportManager;
import validator.GetAllUserValidator;
import validator.TaskAllocationUtils;
import validators_supervisor.ClusterListBySupervisorIdValidator;
import validators_supervisor.ClusterListValidator;
import validators_supervisor.FacilityListByClusterIdValidator;
import validators_supervisor.GetAllUserByClientIdValidator;
import validators_supervisor.JanitorDetailsTaskDashboardValidator;
import validators_supervisor.JanitorTaskListValidator;
import validators_supervisor.SubmittedTaskAllocationValidator;
import validators_supervisor.SupervisorDashboardValidator;
import validators_supervisor.UpdateStatusValidator;
import validators_supervisor.UpdateTaskAllocationValidator;
import validators_supervisor.VerifyOtpSupervisorValidator;

public final class SupervisorTaskValidationFlow {

	private static final String BASE_URL = "https://staging-api.woloo.in/api";

	private SupervisorTaskValidationFlow() {
	}

	// =====================================================
	// TASK REASSIGN FLOW
	// =====================================================

	public static void supervisorTaskAssignFlow(Map<String, String> data) {

		ExtentReportManager.info("Supervisor Reassign Task Flow");

		SupervisorContext context = initializeSupervisor(data);

		Response dashboard = getValidatedDashboard(data);

		loadCluster(context, data);

		loadJanitor(context, data, data.get("janitor1_name"), data.get("janitor1_mobile"));

		loadTaskDetails(dashboard, data, TaskStatus.PENDING);

		validateJanitorDetails(context, data);

		validateClusterAndFacility(data);

		validateJanitorTaskList(data);

		reassignTask(data);

		validateUpdatedAssignment(data);

		ExtentReportManager.pass("Supervisor Reassign Task Flow Completed");
	}

	// =====================================================
	// ACCEPT CLOSURE FLOW
	// =====================================================

	public static void supervisorValidateClosureTask(Map<String, String> data) {

		ExtentReportManager.info("Supervisor Closure Task Validation");

		SupervisorContext context = initializeSupervisor(data);

		Response dashboard = getValidatedDashboard(data);

		loadJanitor(context, data, data.get("janitor_name"), data.get("janitor_mobile"));

		loadTaskDetails(dashboard, data, TaskStatus.REQUEST_FOR_CLOSURE);

		validateSubmittedTasks(data);

		approveTask(context.getToken(), data);

		validateCompletedTask(data);

		ExtentReportManager.pass("Supervisor Closure Validation Completed");
	}

	// =====================================================
	// Reject CLOSURE FLOW
	// =====================================================

	public static void supervisorRejectClosureTask(Map<String, String> data) {

		ExtentReportManager.info("Supervisor Closure Task Validation");

		SupervisorContext context = initializeSupervisor(data);

		Response dashboard = getValidatedDashboard(data);

		loadJanitor(context, data, data.get("janitor_name"), data.get("janitor_mobile"));

		loadTaskDetails(dashboard, data, TaskStatus.REQUEST_FOR_CLOSURE);

		validateSubmittedTasks(data);

		rejectTask(context.getToken(), data);

		validateRejectedTask(data);

		ExtentReportManager.pass("Supervisor Closure Validation Completed");
	}

	// =====================================================
	// COMMON METHODS
	// =====================================================

	private static SupervisorContext initializeSupervisor(Map<String, String> data) {

		Response loginResponse = ApiUtilsFactory.userLogin(BASE_URL, data.get("supervisor_mobile"));

		VerifyOtpSupervisorValidator.validate(loginResponse, data.get("supervisor_name"), data.get("supervisor_mobile"),
				2);

		SupervisorContext context = new SupervisorContext();

		context.setToken(loginResponse.jsonPath().getString("results.token"));

		context.setFcmToken(loginResponse.jsonPath().getString("results.fcm_token"));

		context.setClientId(loginResponse.jsonPath().getInt("results.client_id"));

		data.put("token", context.getToken());

		data.put("client_id", String.valueOf(context.getClientId()));

		data.put("fcm_token", context.getFcmToken());

		return context;
	}

	private static Response getValidatedDashboard(Map<String, String> data) {

		Response dashboard = ApiUtilsFactory.supervisorDashboard(BASE_URL, data);

		SupervisorDashboardValidator.validate(dashboard);

		return dashboard;
	}

	private static void loadCluster(SupervisorContext context, Map<String, String> data) {

		Response cluster = ApiUtilsFactory.clusterlistBySupervisor(BASE_URL, data);

		ClusterListBySupervisorIdValidator.validate(cluster);

		Integer clusterId = cluster.jsonPath().getInt("results[0].cluster_id");

		context.setClusterId(clusterId);

		data.put("cluster_id", String.valueOf(clusterId));
	}

	private static void loadJanitor(SupervisorContext context, Map<String, String> data, String janitorName,
			String janitorMobile) {

		Response janitorList = ApiUtilsFactory.getAllJanitorList(BASE_URL, context.getToken(), data);

		GetAllUserByClientIdValidator.validate(janitorList);

		Integer janitorId = GetAllUserValidator.getJanitorIdByNameAndMobile(janitorList, janitorName, janitorMobile);

		context.setJanitorId(janitorId);

		data.put("janitor_id", String.valueOf(janitorId));
	}

	private static void loadTaskDetails(Response dashboard, Map<String, String> data, TaskStatus taskStatus) {

		Map<String, Integer> taskDetails = TaskAllocationUtils.fetchTaskDetails(dashboard, data,
				taskStatus.getStatus());

		data.put("allocation_ids", String.valueOf(taskDetails.get("taskAllocationId")));

		data.put("task_template_id", String.valueOf(taskDetails.get("taskTemplateId")));
	}

	// =====================================================
	// TASK ASSIGN FLOW HELPERS
	// =====================================================

	private static void validateJanitorDetails(SupervisorContext context, Map<String, String> data) {

		Response janitorDashboard = ApiUtilsFactory.getJanitorDetailsTaskDashboard(BASE_URL, context.getToken(), data);

		JanitorDetailsTaskDashboardValidator.validate(janitorDashboard);
	}

	private static void validateClusterAndFacility(Map<String, String> data) {

		Response clusterList = ApiUtilsFactory.getClusterlist(BASE_URL, data);

		ClusterListValidator.validate(clusterList, data);

		Response facilityList = ApiUtilsFactory.getFacilityListByClusterId(BASE_URL, data);

		FacilityListByClusterIdValidator.validate(facilityList);
	}

	private static void validateJanitorTaskList(Map<String, String> data) {

		Response taskList = ApiUtilsFactory.getAllTaskbyJanitorId(BASE_URL, data);

		JanitorTaskListValidator.validate(taskList);
	}

	private static void reassignTask(Map<String, String> data) {

		Response assignTask = ApiUtilsFactory.updateTaskAllocation(BASE_URL, data);

		UpdateTaskAllocationValidator.validate(assignTask);
	}

	private static void validateUpdatedAssignment(Map<String, String> data) {

		Response updatedDashboard = ApiUtilsFactory.supervisorDashboard(BASE_URL, data);

		SupervisorDashboardValidator.validate(updatedDashboard);

		TaskAllocationUtils.validateTaskDetails(updatedDashboard, data.get("janitor1_name"), data.get("facility_name"),
				data.get("janitor_id"), data.get("task1_start"), data.get("allocation_ids"),
				TaskStatus.PENDING.getStatus());
	}

	// =====================================================
	// CLOSURE FLOW HELPERS
	// =====================================================

	private static void validateSubmittedTasks(Map<String, String> data) {

		Response submittedTasks = ApiUtilsFactory.getAllSubmitedTaskList(BASE_URL, data);

		SubmittedTaskAllocationValidator.validate(submittedTasks, data);
	}

	private static void approveTask(String token, Map<String, String> data) {

		Response response = ApiUtilsFactory.updateTaskStatus(BASE_URL, token, data, TaskType.COMPLETED);

		UpdateStatusValidator.validate(response, data, TaskType.COMPLETED);
	}

	private static void rejectTask(String token, Map<String, String> data) {

		Response response = ApiUtilsFactory.updateTaskStatus(BASE_URL, token, data, TaskType.REJECTED);

		UpdateStatusValidator.validate(response, data, TaskType.REJECTED);
	}

	private static void validateCompletedTask(Map<String, String> data) {

		Response dashboard = ApiUtilsFactory.supervisorDashboard(BASE_URL, data);

		SupervisorDashboardValidator.validate(dashboard);

		TaskAllocationUtils.validateJanitorTaskStatus(dashboard, data.get("facility_name"), data.get("janitor_id"),
				data.get("start_time"), data.get("allocation_ids"), TaskStatus.COMPLETED.getStatus());
	}

	private static void validateRejectedTask(Map<String, String> data) {

		Response dashboard = ApiUtilsFactory.supervisorDashboard(BASE_URL, data);

		SupervisorDashboardValidator.validate(dashboard);

		TaskAllocationUtils.validateJanitorTaskStatus(dashboard, data.get("facility_name"), data.get("janitor_id"),
				data.get("start_time"), data.get("allocation_ids"), TaskStatus.REJECTED.getStatus());
	}
}
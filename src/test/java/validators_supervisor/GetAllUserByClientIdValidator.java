package validators_supervisor;

import java.time.LocalDateTime;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelSupervisor.GetAllUserByClientIdResponse;
import responseModelSupervisor.GetAllUserByClientIdResponse.Results;
import responseModelSupervisor.GetAllUserByClientIdResponse.TaskTime;
import responseModelSupervisor.GetAllUserByClientIdResponse.User;
import validators.SchemaValidator;

public final class GetAllUserByClientIdValidator {

	private GetAllUserByClientIdValidator() {
	}

	public static void validate(Response response) {

		// =====================================================
		// STATUS CODE
		// =====================================================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// =====================================================
		// SCHEMA VALIDATION
		// =====================================================

		SchemaValidator.validate(response, "schemas/get-all-user-clientid-schema.json");

		// =====================================================
		// RESPONSE DESERIALIZATION
		// =====================================================

		GetAllUserByClientIdResponse apiResponse =

				response.as(GetAllUserByClientIdResponse.class);

		// =====================================================
		// SUCCESS VALIDATION
		// =====================================================

		Assert.assertTrue(apiResponse.getSuccess(), "Success flag false");

		Results results = apiResponse.getResults();

		Assert.assertNotNull(results, "Results null");

		Assert.assertNotNull(results.getData(), "Data null");

		Assert.assertEquals(results.getData().size(), results.getTotal().intValue(), "Total count mismatch");

		// =====================================================
		// USER VALIDATIONS
		// =====================================================

		for (User user : results.getData()) {

			validateUser(user);
		}
	}

	// =====================================================
	// USER VALIDATION
	// =====================================================

	private static void validateUser(User user) {

		Assert.assertTrue(user.getId() > 0, "Invalid user id");

		validateNotBlank(user.getName(), "name");

		Assert.assertTrue(user.getMobile().matches("\\d{10}"), "Invalid mobile");

		Assert.assertTrue(user.getGender().equalsIgnoreCase("Male") || user.getGender().equalsIgnoreCase("Female"),
				"Invalid gender");

		Assert.assertNotNull(user.getStatus(), "Status null");

		Assert.assertTrue(user.getClusterId() > 0, "Invalid cluster_id");

		validateNotBlank(user.getClusterName(), "cluster_name");

		validateNotBlank(user.getBaseUrl(), "base_url");

		Assert.assertTrue(

				user.getBaseUrl().startsWith("https://"),

				"Invalid base_url");

		Assert.assertTrue(user.getTaskTimes().size() >= 0, "task_times null");

		Assert.assertTrue(user.getTotal() > 0, "Invalid total");

		Assert.assertNotNull(user.getIsClientIsSupervisor(), "isClientIsSupervisor null");
		Assert.assertNotNull(user.getIsPresent(), "isPresent null");

		// =====================================================
		// TASK VALIDATION
		// =====================================================

		for (TaskTime task : user.getTaskTimes()) {

			validateTask(task);
		}

		// =====================================================
		// BUSINESS RULES
		// =====================================================

		validateBusinessRules(user);
	}

	// =====================================================
	// TASK VALIDATION
	// =====================================================

	private static void validateTask(TaskTime task) {

		Assert.assertNotNull(task.getDays(), "days null");

		Assert.assertFalse(task.getDays().isEmpty(), "days empty");

		task.getDays().forEach(day -> {

			Assert.assertTrue(day.equalsIgnoreCase("Monday") || day.equalsIgnoreCase("Tuesday")
					|| day.equalsIgnoreCase("Wednesday") || day.equalsIgnoreCase("Thursday")
					|| day.equalsIgnoreCase("Friday") || day.equalsIgnoreCase("Saturday")
					|| day.equalsIgnoreCase("Sunday"), "Invalid day");
		});

		Assert.assertTrue(task.getTaskId() > 0, "Invalid task_id");

		validateDateTime(task.getStartTime(), "start_time");

		validateDateTime(task.getEndTime(), "end_time");

		Assert.assertNotNull(task.getTaskNames(), "task_names null");

		Assert.assertFalse(task.getTaskNames().isEmpty(), "task_names empty");

		task.getTaskNames().forEach(taskName -> {

			Assert.assertFalse(taskName.isBlank(), "Blank task name");
		});

		validateNotBlank(task.getFacilityName(), "facility_name");

		validateNotBlank(task.getFacilityType(), "facility_type");
	}

	// =====================================================
	// BUSINESS RULES
	// =====================================================

	private static void validateBusinessRules(User user) {

		// =========================================
		// CLUSTER NAME FORMAT
		// =========================================

		Assert.assertTrue(

				user.getClusterName().startsWith("CLUST"),

				"Invalid cluster name format");

		// =========================================
		// ACTIVE USER VALIDATION
		// =========================================

		Assert.assertTrue(user.getStatus(), "Inactive user");

		// =========================================
		// TOTAL VALIDATION
		// =========================================

//		Assert.assertTrue(user.getTotal() >= user.getTaskTimes().size(), "Invalid total count");

		// =========================================
		// SUPERVISOR FLAG VALIDATION
		// =========================================

		Assert.assertFalse(user.getIsClientIsSupervisor(), "User should not be supervisor");
	}

	// =====================================================
	// COMMON STRING VALIDATION
	// =====================================================

	private static void validateNotBlank(String value, String fieldName) {

		Assert.assertNotNull(value, fieldName + " null");

		Assert.assertFalse(value.isBlank(), fieldName + " blank");
	}

	// =====================================================
	// DATETIME VALIDATION
	// =====================================================

	private static void validateDateTime(String value, String fieldName) {

		try {

			LocalDateTime.parse(value);

		} catch (Exception e) {

			Assert.fail(fieldName + " invalid datetime");
		}
	}
}

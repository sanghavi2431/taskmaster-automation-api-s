package validators;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.GetAllUserResponse;
import responseModelAdmin.GetAllUserResponse.TaskTime;
import responseModelAdmin.GetAllUserResponse.User;
import validator.GenericValidator;

public final class GetAllUserResponseValidator {

	private GetAllUserResponseValidator() {
	}

	public static void validate(Response response, Map<String, String> data) {

		// =====================================
		// STATUS CODE
		// =====================================

		GenericValidator.validateStatusCode(response, 200);

		// =====================================
		// SCHEMA
		// =====================================

		SchemaValidator.validate(response, "schemas/getAllUser-response-schema.json");

		// =====================================
		// DESERIALIZE
		// =====================================

		GetAllUserResponse allUserResponse = response.as(GetAllUserResponse.class);

		// =====================================
		// SUCCESS
		// =====================================

		Assert.assertTrue(allUserResponse.isSuccess(), "Success flag is false");

		// =====================================
		// RESULTS
		// =====================================

		Assert.assertNotNull(allUserResponse.getResults(), "Results object is null");

		List<User> users = allUserResponse.getResults().getData();

		Assert.assertNotNull(users, "Users list is null");

		Assert.assertFalse(users.isEmpty(), "Users list is empty");

		// =====================================
		// TOTAL
		// =====================================

		Assert.assertEquals(allUserResponse.getResults().getTotal(),

				users.size(),

				"User total mismatch");

		// =====================================
		// VALIDATE EACH USER
		// =====================================

		for (User user : users) {

			// ================================
			// USER ID
			// ================================

			GenericValidator.validatePositive(user.getId(), "User ID");

			// ================================
			// NAME
			// ================================

			GenericValidator.validateNotEmpty(user.getName(), "User name");

			// ================================
			// MOBILE
			// ================================

			GenericValidator.validateNotEmpty(user.getMobile(), "Mobile");

			Assert.assertTrue(user.getMobile().matches("\\d{10}"),

					"Invalid mobile number");

			// ================================
			// STATUS
			// ================================

			Assert.assertTrue(user.getStatus(), "User status is false");

			// ================================
			// TOTAL TASKS
			// ================================

			Assert.assertEquals(user.getTotal(),

					users.size(),

					"User total mismatch");

			// ================================
			// TASK TIMES
			// ================================

			List<TaskTime> taskTimes = user.getTaskTimes();

			Assert.assertNotNull(taskTimes, "Task times is null");

			Assert.assertFalse(taskTimes.isEmpty(), "Task times empty");

			for (TaskTime task : taskTimes) {

				// ============================
				// TASK ID
				// ============================

				GenericValidator.validatePositive(task.getTaskId(), "Task ID");

				// ============================
				// DAYS
				// ============================

				Assert.assertNotNull(task.getDays(), "Days list is null");

				Assert.assertFalse(task.getDays().isEmpty(), "Days list is empty");

				// ============================
				// TASK NAMES
				// ============================

				Assert.assertNotNull(task.getTaskNames(), "Task names null");

				Assert.assertFalse(task.getTaskNames().isEmpty(), "Task names empty");

				// ============================
				// START TIME
				// ============================

				GenericValidator.validateNotEmpty(task.getStartTime(), "Start time");

				// ============================
				// END TIME
				// ============================

				GenericValidator.validateNotEmpty(task.getEndTime(), "End time");

				// ============================
				// FACILITY NAME
				// ============================

				GenericValidator.validateNotEmpty(task.getFacilityName(), "Facility name");

				Assert.assertEquals(task.getFacilityName(),

						data.get("facility_name"),

						"Facility name mismatch");

				// ============================
				// FACILITY TYPE
				// ============================

				GenericValidator.validateNotEmpty(task.getFacilityType(), "Facility type");

				Assert.assertEquals(task.getFacilityType(),

						data.get("facility_type"),

						"Facility type mismatch");
			}
		}
	}
}
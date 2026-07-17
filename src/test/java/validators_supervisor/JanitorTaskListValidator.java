package validators_supervisor;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Set;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelSupervisor.JanitorTaskListResponse;
import responseModelSupervisor.JanitorTaskListResponse.TaskData;
import validators.SchemaValidator;

public final class JanitorTaskListValidator {

	private static final Set<String> VALID_STATUSES = Set.of(

			"Pending", "Accepted", "Ongoing", "Completed", "Rejected", "Request for closure");

	private JanitorTaskListValidator() {
	}

	// =====================================================

	public static void validate(Response response) {

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		SchemaValidator.validate(response, "schemas/janitor-task-list-schema.json");

		JanitorTaskListResponse apiResponse = response.as(JanitorTaskListResponse.class);

		Assert.assertNotNull(apiResponse);

		Assert.assertTrue(apiResponse.getSuccess(), "Success false");

		Assert.assertNotNull(apiResponse.getResults(), "Results null");

		// =====================================================
		// HANDLE EMPTY RESPONSE
		// =====================================================

		if (apiResponse.getResults().isEmpty()) {

			System.out.println("No task data available");

			return;
		}

		// =====================================================
		// VALIDATE DYNAMIC TASKS
		// =====================================================

		for (TaskData task :

		apiResponse.getResults()) {

			validateTask(task);
		}
	}

	// =====================================================

	private static void validateTask(TaskData task) {

		Assert.assertTrue(task.getTaskAllocationId() > 0);

		Assert.assertTrue(task.getJanitorId() > 0);

		Assert.assertTrue(task.getFacilityId() > 0);

		Assert.assertTrue(task.getTemplateId() > 0);

		Assert.assertTrue(task.getLocationId() > 0);

		Assert.assertFalse(task.getFacilityName().isBlank());

		Assert.assertFalse(task.getTemplateName().isBlank());

		Assert.assertFalse(task.getTaskDescription().isBlank());

		Assert.assertFalse(task.getLocation().isBlank());

		Assert.assertFalse(task.getBlockName().isBlank());

		Assert.assertTrue(task.getEstimatedTime() >= 0);

		Assert.assertTrue(task.getTotalTasks() >= 0);

		Assert.assertTrue(task.getBooths() >= 0);

		Assert.assertTrue(task.getFloorNumber() >= 0);

		Assert.assertTrue(VALID_STATUSES.contains(task.getStatus()),

				"Invalid status : " + task.getStatus());

//		Assert.assertEquals(task.getStatus(), task.getTranslatedStatus(),
//
//				"Translated status mismatch");

		validateDate(task.getDate());

		validateTime(task.getStartTime());

		validateTime(task.getEndTime());
	}

	// =====================================================

	private static void validateDate(String date) {

		try {

			LocalDate parsedDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("dd-MM-yyyy"));

			Assert.assertEquals(parsedDate, LocalDate.now(),"date field is not displaying current date");

		} catch (Exception e) {

			Assert.fail("Invalid date : " + date);
		}
	}

	// =====================================================

	private static void validateTime(String time) {

		Assert.assertTrue(

				time.matches("^(0[1-9]|1[0-2]):[0-5][0-9] (AM|PM)$"),

				"Invalid time format : " + time);
	}
}

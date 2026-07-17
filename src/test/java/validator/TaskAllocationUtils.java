package validator;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;

public final class TaskAllocationUtils {

	private TaskAllocationUtils() {
	}

	// =====================================================

	public static Map<String, Integer> fetchTaskDetails(Response response, Map<String, String> data, String status) {

		Assert.assertNotNull(response);

		Assert.assertNotNull(response.jsonPath().getList("results"));

		List<Map<String, Object>> tasks = response.jsonPath().getList("results");

		for (Map<String, Object> task : tasks) {

			boolean janitorMatched =

					task.get("janitor_id").toString().equalsIgnoreCase(data.get("janitor_id").trim());

			boolean facilityMatched =

					task.get("facility_name").toString().equalsIgnoreCase(data.get("facility_name").trim());

			boolean statusMatched =

					task.get("status").toString().equalsIgnoreCase(status);

			boolean requestTypeMatched =

					task.get("request_type").toString().equalsIgnoreCase(data.get("task_type").trim());

			boolean startTimeMatched =

					task.get("start_time").toString()
							.equalsIgnoreCase(DateTimeUtils.get12HourTime(data.get("start_time")).trim());

			// =================================================

			if (janitorMatched && facilityMatched && statusMatched && requestTypeMatched && startTimeMatched) {

				Map<String, Integer> value = new HashMap<>();

				value.put("taskAllocationId", (Integer) task.get("task_allocation_id"));

				value.put("taskTemplateId", (Integer) task.get("template_id"));

				value.put("janitorId", (Integer) task.get("janitor_id"));

				return value;
			}
		}

		Assert.fail(

				"No matching task found for : " + data.get("janitor_id"));

		return null;
	}

	public static Map<String, Integer> fetchJanitorTaskDetails(Response response, Map<String, String> data) {

		Assert.assertNotNull(response);

		Assert.assertNotNull(response.jsonPath().getList("results"));

		List<Map<String, Object>> tasks = response.jsonPath().getList("results");

		for (Map<String, Object> task : tasks) {

			boolean facilityMatched =

					task.get("facility_name").toString().equalsIgnoreCase(data.get("facility_name").trim());

			boolean statusMatched =

					task.get("status").toString().equalsIgnoreCase(data.get("task_status"));

			boolean requestTypeMatched =

					task.get("request_type").toString().equalsIgnoreCase(data.get("task_type").trim());

			boolean startTimeMatched =

					task.get("start_time").toString()
							.equalsIgnoreCase(DateTimeUtils.get12HourTime(data.get("start_time")).trim());

			// =================================================

			if (facilityMatched && statusMatched && requestTypeMatched && startTimeMatched) {

				Map<String, Integer> value = new HashMap<>();

				value.put("taskAllocationId", (Integer) task.get("task_allocation_id"));

				value.put("taskTemplateId", (Integer) task.get("template_id"));

				value.put("facility_id", (Integer) task.get("facility_id"));

				return value;
			}
		}

		Assert.fail(

				"No matching task found for : " + data.get("janitor1_name"));

		return null;
	}

	public static void validateTaskDetails(Response response, String expectedJanitorName, String expectedFacilityName,
			String expectedJanitorId, String expectedStartTime, String expectedTaskAllocationId, String taskStatus) {

		// =====================================================
		// BASIC RESPONSE VALIDATION
		// =====================================================

		Assert.assertNotNull(response, "Response is null");

		List<Map<String, Object>> tasks = response.jsonPath().getList("results");

		Assert.assertNotNull(tasks, "Results list is null");

		Assert.assertFalse(tasks.isEmpty(), "Results list is empty");

		// =====================================================
		// FIND MATCHING TASK
		// =====================================================

		for (Map<String, Object> task : tasks) {

			String actualTaskAllocationId = String.valueOf(task.get("task_allocation_id"));

			// =================================================

			if (actualTaskAllocationId.equals(expectedTaskAllocationId)) {

				// =============================================
				// JANITOR NAME
				// =============================================

				String actualJanitorName = String.valueOf(task.get("janitor_name"));

				Assert.assertEquals(actualJanitorName, expectedJanitorName, "Invalid janitor name");

				// =============================================
				// FACILITY NAME
				// =============================================

				String actualFacilityName = String.valueOf(task.get("facility_name"));

				Assert.assertEquals(actualFacilityName.trim(), expectedFacilityName.trim(), "Invalid facility name");

				// =============================================
				// JANITOR ID
				// =============================================

				String actualJanitorId = String.valueOf(task.get("janitor_id"));

				Assert.assertEquals(actualJanitorId, expectedJanitorId, "Invalid janitor id");

				// =============================================
				// START TIME
				// =============================================

				String actualStartTime = String.valueOf(task.get("start_time"));

				String expectedFormattedTime = DateTimeUtils.get12HourTime(expectedStartTime);
				System.out.println(actualStartTime + expectedFormattedTime);

				Assert.assertEquals(actualStartTime.trim(), expectedFormattedTime.trim(), "Invalid task start time");

				Assert.assertTrue(task.get("status").toString().equalsIgnoreCase(taskStatus), "Not a valid status");
				// =============================================
				// MATCH FOUND
				// =============================================

				return;
			}
		}

	}

	public static void validateJanitorTaskStatus(Response response, String expectedFacilityName,
			String expectedJanitorId, String expectedStartTime, String expectedTaskAllocationId, String taskStatus) {

		// =====================================================
		// BASIC RESPONSE VALIDATION
		// =====================================================

		Assert.assertNotNull(response, "Response is null");

		List<Map<String, Object>> tasks = response.jsonPath().getList("results");

		Assert.assertNotNull(tasks, "Results list is null");

		Assert.assertFalse(tasks.isEmpty(), "Results list is empty");

		// =====================================================
		// FIND MATCHING TASK
		// =====================================================

		for (Map<String, Object> task : tasks) {

			String actualTaskAllocationId = String.valueOf(task.get("task_allocation_id"));

			// =================================================

			if (actualTaskAllocationId.equals(expectedTaskAllocationId)) {

				// =============================================
				// FACILITY NAME
				// =============================================

				String actualFacilityName = String.valueOf(task.get("facility_name"));
				Assert.assertEquals(actualFacilityName.trim(), expectedFacilityName.trim(), "Invalid facility name");

				// =============================================
				// JANITOR ID
				// =============================================

				String actualJanitorId = String.valueOf(task.get("janitor_id"));

				Assert.assertEquals(actualJanitorId, expectedJanitorId, "Invalid janitor id");

				// =============================================
				// START TIME
				// =============================================

				String actualStartTime = String.valueOf(task.get("start_time"));

				String expectedFormattedTime = DateTimeUtils.get12HourTime(expectedStartTime);
				System.out.println(actualStartTime + expectedFormattedTime);

				Assert.assertEquals(actualStartTime.trim(), expectedFormattedTime.trim(), "Invalid task start time");

				Assert.assertTrue(task.get("status").toString().equalsIgnoreCase(taskStatus), "Not a valid status");
				// =============================================
				// MATCH FOUND
				// =============================================

				return;
			}
		}

	}
}
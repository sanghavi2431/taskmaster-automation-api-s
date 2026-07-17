package validator;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import responseModelSupervisor.GetAllUserByClientIdResponse;
import responseModelSupervisor.GetAllUserByClientIdResponse.User;

public class GetAllUserValidator {
	public static void validateTaskDashboard(Response response, Response setupResponse, Map<String, String> data) {

		JsonPath dashboard = response.jsonPath();

		JsonPath setup = setupResponse.jsonPath();

		// =========================================
		// SUCCESS
		// =========================================

		Assert.assertTrue(dashboard.getBoolean("success"), "Success flag mismatch");

		// =========================================
		// TOTAL COUNT
		// =========================================

		int expectedJanitorCount = Integer.parseInt(data.get("janitor_total"));

		int actualTotal = dashboard.getInt("results.total");

		Assert.assertEquals(actualTotal, expectedJanitorCount, "Total count mismatch");

		// =========================================
		// EXPECTED JANITOR IDS
		// =========================================

		List<Integer> expectedJanitorIds = setup.getList("results.janitor_ids");

		// =========================================
		// DATA ARRAY
		// =========================================

		List<Map<String, Object>> janitors = dashboard.getList("results.data");

		Assert.assertEquals(janitors.size(), expectedJanitorCount, "Janitor data size mismatch");

		// =========================================
		// LOOP JANITORS
		// =========================================

		for (int i = 0; i < janitors.size(); i++) {

			// =====================================
			// JANITOR ID
			// =====================================

			Integer janitorId = dashboard.getInt("results.data[" + i + "].id");

			Assert.assertTrue(expectedJanitorIds.contains(janitorId),

					"Unexpected janitor ID");

			// =====================================
			// NAME
			// =====================================

			String name = dashboard.getString("results.data[" + i + "].name");

			Assert.assertNotNull(name, "Name is null");

			Assert.assertFalse(name.trim().isEmpty(), "Name is empty");

			// =====================================
			// MOBILE
			// =====================================

			String mobile = dashboard.getString("results.data[" + i + "].mobile");

			Assert.assertNotNull(mobile, "Mobile null");

			Assert.assertEquals(mobile.length(), 10, "Invalid mobile");

			// =====================================
			// TASK TIMES
			// =====================================

			List<Map<String, Object>> taskTimes = dashboard.getList("results.data[" + i + "].task_times");

			Integer total = dashboard.getInt("results.data[" + i + "].total");

			Assert.assertEquals(Integer.parseInt(data.get("janitor_count")), total.intValue(), "Task count mismatch");

			// =====================================
			// LOOP TASK TIMES
			// =====================================

			for (int j = 0; j < taskTimes.size(); j++) {

				// ================================
				// TASK ID
				// ================================

				Integer taskId = dashboard.getInt("results.data[" + i + "].task_times[" + j + "].task_id");

				Assert.assertTrue(taskId > 0, "Invalid task ID");

				// ================================
				// DAYS
				// ================================

				List<String> days = dashboard.getList("results.data[" + i + "].task_times[" + j + "].days");

				Assert.assertFalse(days.isEmpty(), "Days empty");

				// ================================
				// TASK NAMES
				// ================================

				List<String> taskNames = dashboard.getList("results.data[" + i + "].task_times[" + j + "].task_names");

				Assert.assertFalse(taskNames.isEmpty(), "Task names empty");

				// ================================
				// FACILITY NAME
				// ================================

				String facilityName = dashboard
						.getString("results.data[" + i + "].task_times[" + j + "].facility_name");

				Assert.assertEquals(facilityName, data.get("facility_name"), "Facility name mismatch");

				// ================================
				// FACILITY TYPE
				// ================================

				String facilityType = dashboard
						.getString("results.data[" + i + "].task_times[" + j + "].facility_type");

				Assert.assertEquals(facilityType, data.get("facility_type"), "Facility type mismatch");

				// ================================
				// START TIME
				// ================================

				String startTime = dashboard.getString("results.data[" + i + "].task_times[" + j + "].start_time");

				Assert.assertNotNull(startTime, "Start time null");

				// ================================
				// END TIME
				// ================================

				String endTime = dashboard.getString("results.data[" + i + "].task_times[" + j + "].end_time");

				Assert.assertNotNull(endTime, "End time null");
			}
		}
	}

	public static Integer getJanitorIdByNameAndMobile(Response response, String expectedName, String expectedMobile) {

		List<Map<String, Object>> janitors = response.jsonPath().getList("results.data");

		for (Map<String, Object> janitor : janitors) {

			String actualName = janitor.get("name").toString();

			String actualMobile = janitor.get("mobile").toString();

			if (actualName.equalsIgnoreCase(expectedName)

					&&

					actualMobile.equals(expectedMobile)) {

				return (Integer) janitor.get("id");
			}
		}

		Assert.fail("Janitor not found for Name : " + expectedName + " and Mobile : " + expectedMobile);

		return null;
	}

	public static Map<String, Integer> getJanitorIds(Response response, Map<String, String> data) {

		List<Map<String, Object>> janitors = response.jsonPath().getList("results.data");

		Map<String, Integer> janitorIdMap = new HashMap<>();

		int janitorCount = Integer.parseInt(data.get("janitor_count"));

		for (int i = 1; i <= janitorCount; i++) {

			String janitorKey = "janitor" + i;

			String expectedType = data.get(janitorKey + "_type");

			// =====================================
			// ONLY VALIDATE NEW JANITORS
			// =====================================

			if ("existing".equalsIgnoreCase(expectedType)) {

				String expectedName = data.get(janitorKey + "_name");

				String expectedMobile = data.get(janitorKey + "_mobile");

				boolean found = false;

				for (Map<String, Object> janitor : janitors) {

					String actualName = janitor.get("name").toString();

					String actualMobile = janitor.get("mobile").toString();

					if (actualName.equalsIgnoreCase(expectedName)

							&&

							actualMobile.equals(expectedMobile)) {

						Integer janitorId = (Integer) janitor.get("id");

						janitorIdMap.put(janitorKey, janitorId);

						found = true;

						break;
					}
				}

				Assert.assertTrue(found,

						"Janitor not found : " + expectedName + " / " + expectedMobile);
			}
		}

		return janitorIdMap;
	}

	public static Integer getJanitorId(

			GetAllUserByClientIdResponse response, String expectedName, String expectedMobile) {

		Assert.assertNotNull(response);

		Assert.assertNotNull(response.getResults());

		Assert.assertNotNull(response.getResults().getData());

		for (User user :

		response.getResults().getData()) {

			boolean nameMatched = user.getName().trim().equalsIgnoreCase(expectedName.trim());

			boolean mobileMatched = user.getMobile().trim().equals(expectedMobile.trim());

			if (nameMatched && mobileMatched) {

				return user.getId();
			}
		}

		Assert.fail(

				"No janitor found for name=" + expectedName + " mobile=" + expectedMobile);

		return null;
	}
}
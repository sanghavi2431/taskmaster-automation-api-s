package validators_supervisor;

import java.time.Instant;
import java.util.List;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelSupervisor.JanitorGetTaskDashboardResponse;
import responseModelSupervisor.JanitorGetTaskDashboardResponse.AttendanceMonitoring;
import responseModelSupervisor.JanitorGetTaskDashboardResponse.JanitorEfficiency;
import responseModelSupervisor.JanitorGetTaskDashboardResponse.Results;
import responseModelSupervisor.JanitorGetTaskDashboardResponse.TaskMonitoring;
import responseModelSupervisor.JanitorGetTaskDashboardResponse.TaskStatusDistribution;
import responseModelSupervisor.JanitorGetTaskDashboardResponse.TotalRewardsPoints;
import validators.SchemaValidator;

public final class JanitorDetailsTaskDashboardValidator {

	private JanitorDetailsTaskDashboardValidator() {
	}

	public static void validate(Response response) {

		// =====================================================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// =====================================================

		SchemaValidator.validate(response, "schemas/janitor-get-task-dashboard-schema.json");

		// =====================================================

		JanitorGetTaskDashboardResponse dashboardResponse = response.as(JanitorGetTaskDashboardResponse.class);

		Assert.assertTrue(dashboardResponse.getSuccess(), "Success flag false");

		Results results = dashboardResponse.getResults();

		Assert.assertNotNull(results, "Results null");

		validateJanitorEfficiency(results.getJanitorEfficiency());

		validateTaskStatus(results.getTaskStatusDistribution());

		validateRewardPoints(results.getTotalRewardsPoints());

		validateTaskMonitoring(results.getTaskMonitoring());

		validateAttendance(results.getAttendanceMonitoring());

		validateWahScoreUrl(results.getWahScoreUrl());

		validateBusinessRules(results);
		Assert.assertNotNull(results.getStartTime(), "Not empty");
		Assert.assertNotNull(results.getEndTime(), "Not empty");
		
	}

	// =====================================================

	private static void validateJanitorEfficiency(JanitorEfficiency efficiency) {

		Assert.assertNotNull(efficiency);

		Assert.assertEquals(efficiency.getUnit(), "facility", "Not a valid Unit");

		Assert.assertEquals(efficiency.getCategory().size(), efficiency.getTotalTask().size(),
				"Facility count mismatch");

		Assert.assertEquals(efficiency.getClosedTask().size(), efficiency.getTotalTask().size(),
				"Closed task count mismatch");

		efficiency.getTotalTask().forEach(task -> {
			Assert.assertTrue(task.matches("\\d+"));
		});

		efficiency.getClosedTask().forEach(task -> {
			Assert.assertTrue(task.matches("\\d+"));
		});

		efficiency.getCategory().forEach(category -> {
			Assert.assertFalse(category.isBlank());
		});
	}

	// =====================================================

	private static void validateTaskStatus(TaskStatusDistribution status) {

		Assert.assertNotNull(status);

		validateNumeric(status.getPendingCount());

		validateNumeric(status.getAcceptedCount());

		validateNumeric(status.getOngoingCount());

		validateNumeric(status.getCompletedCount());

		validateNumeric(status.getClosureCount());

		validateNumeric(status.getRejectedCount());

		validatePercentage(status.getCompletedPercentage());

		validatePercentage(status.getPendingPercentage());

		validatePercentage(status.getAcceptedPercentage());

		validatePercentage(status.getOngoingPercentage());

		validatePercentage(status.getClosurePercentage());

		validatePercentage(status.getRejectedPercentage());
	}

	// =====================================================

	private static void validateRewardPoints(TotalRewardsPoints rewards) {

		Assert.assertNotNull(rewards);

		Assert.assertEquals(rewards.getKey(), "Total Points Earned");

		Assert.assertTrue(rewards.getValue() >= 0);
	}

	// =====================================================

	private static void validateTaskMonitoring(List<TaskMonitoring> tasks) {

		Assert.assertNotNull(tasks);

		for (TaskMonitoring task : tasks) {

			Assert.assertTrue(task.getAllocationId() > 0);

			Assert.assertTrue(task.getTemplateId() > 0);

			validateInstant(task.getStartTime());

			Assert.assertFalse(task.getJanitorName().isBlank());

			Assert.assertFalse(task.getTaskNames().isEmpty());

			Assert.assertFalse(task.getTaskTemplateName().isBlank());

			Assert.assertTrue(task.getStatus().equalsIgnoreCase("Pending")
					|| task.getStatus().equalsIgnoreCase("Accepted") || task.getStatus().equalsIgnoreCase("On going")
					|| task.getStatus().equalsIgnoreCase("Completed") || task.getStatus().equalsIgnoreCase("Rejected")
					|| task.getStatus().equalsIgnoreCase("RequestForClosure"));
		}
	}

	// =====================================================

	private static void validateAttendance(AttendanceMonitoring attendance) {

		Assert.assertNotNull(attendance);

		Assert.assertTrue(attendance.getAttendancePercentage().matches("\\d+(\\.\\d+)?"),
				"Invalid attendance percentage");
	}

	// =====================================================

	private static void validateWahScoreUrl(String url) {

		Assert.assertNotNull(url);

		Assert.assertTrue(url.startsWith("https://"), "Invalid WAH score URL");
	}

	// =====================================================

	private static void validateBusinessRules(Results results) {

		JanitorEfficiency efficiency = results.getJanitorEfficiency();

		TaskStatusDistribution status = results.getTaskStatusDistribution();

		int pending = Integer.parseInt(status.getPendingCount());

		int accepted = Integer.parseInt(status.getAcceptedCount());

		int ongoing = Integer.parseInt(status.getOngoingCount());

		int completed = Integer.parseInt(status.getCompletedCount());

		int closure = Integer.parseInt(status.getClosureCount());

		int rejected = Integer.parseInt(status.getRejectedCount());

		int totalCalculated = pending + accepted + ongoing + completed + closure + rejected;
		int totalClosurePendingTask= pending + accepted + ongoing + closure + rejected;

		int actualTotal = 0;

		for (String task : efficiency.getTotalTask()) {

			actualTotal += Integer.parseInt(task);
		}

		Assert.assertEquals(totalCalculated, actualTotal, "Task distribution mismatch");

		int percentageTotal = extractPercentage(status.getPendingPercentage())
				+ extractPercentage(status.getAcceptedPercentage()) + extractPercentage(status.getOngoingPercentage())
				+ extractPercentage(status.getCompletedPercentage()) + extractPercentage(status.getClosurePercentage())
				+ extractPercentage(status.getRejectedPercentage());

		Assert.assertTrue(percentageTotal >= 0 && percentageTotal <= 101, "Percentage total mismatch");

		Assert.assertTrue(results.getTaskMonitoring().size() == actualTotal, "Invalid task monitoring size");

		Assert.assertEquals(results.getTaskClosurePending().intValue(), totalClosurePendingTask,"Total task closure count is wrong");
		if (actualTotal == 0) {

			Assert.assertTrue(results.getTaskMonitoring().isEmpty());
			Assert.assertTrue(efficiency.getCategory().isEmpty());
			Assert.assertTrue(efficiency.getClosedTask().isEmpty());
			Assert.assertEquals(results.getTaskClosurePending().intValue(), 0);
		}
	}

	// =====================================================

	private static int extractPercentage(String value) {

		return Integer.parseInt(value.replace("%", ""));
	}

	// =====================================================

	private static void validateNumeric(String value) {

		Assert.assertTrue(value.matches("\\d+"), "Invalid numeric value");
	}

	// =====================================================

	private static void validatePercentage(String value) {

		Assert.assertTrue(value.matches("\\d+%"), "Invalid percentage");
	}

	// =====================================================

	private static void validateInstant(String value) {

		try {

			Instant.parse(value);

		} catch (Exception e) {

			Assert.fail("Invalid ISO datetime");
		}
	}
}
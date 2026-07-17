package validators_supervisor;

import java.util.List;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelSupervisor.ClusterListBySupervisorIdResponse;
import responseModelSupervisor.ClusterListBySupervisorIdResponse.Result;
import validators.SchemaValidator;

public final class ClusterListBySupervisorIdValidator {

	private ClusterListBySupervisorIdValidator() {
	}

	public static void validate(Response response) {

		// =====================================================
		// STATUS CODE
		// =====================================================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// =====================================================
		// SCHEMA VALIDATION
		// =====================================================

		SchemaValidator.validate(response, "schemas/cluster-list-by-supervisorid-schema.json");

		// =====================================================
		// DESERIALIZATION
		// =====================================================

		ClusterListBySupervisorIdResponse apiResponse =

				response.as(ClusterListBySupervisorIdResponse.class);

		// =====================================================
		// SUCCESS VALIDATION
		// =====================================================

		Assert.assertTrue(apiResponse.getSuccess(), "Success flag false");

		// =====================================================
		// RESULTS VALIDATION
		// =====================================================

		List<Result> results = apiResponse.getResults();

		Assert.assertNotNull(results, "Results null");

		Assert.assertFalse(results.isEmpty(), "Results empty");

		// =====================================================
		// CLUSTER VALIDATION
		// =====================================================

		for (Result result : results) {

			validateCluster(result);
		}
	}

	// =====================================================
	// CLUSTER VALIDATION
	// =====================================================

	private static void validateCluster(Result result) {

		// =====================================================
		// CLUSTER ID
		// =====================================================

		Assert.assertTrue(result.getClusterId() > 0, "Invalid cluster_id");

		// =====================================================
		// CLUSTER NAME
		// =====================================================

		validateNotBlank(result.getClusterName(), "cluster_name");

		Assert.assertTrue(

				result.getClusterName().startsWith("CLUST"),

				"Invalid cluster_name format");

		// =====================================================
		// PINCODE
		// =====================================================

		if (result.getPincode() != null) {

			Assert.assertTrue(

					String.valueOf(result.getPincode()).matches("\\d{6}"),

					"Invalid pincode");
		}

		// =====================================================
		// TASK COUNTS VALIDATION
		// =====================================================

		validateNumericString(result.getPendingTasks(), "pending_tasks");

		validateNumericString(result.getCompletedTasks(), "completed_tasks");

		validateNumericString(result.getOngoingTasks(), "ongoing_tasks");

		validateNumericString(result.getAcceptedTasks(), "accepted_tasks");

		validateNumericString(result.getReopenTasks(), "reopen_tasks");

		validateNumericString(result.getRequestforclosuerTasks(), "requestforclosuer_tasks");

		validateNumericString(result.getRejectsTasks(), "rejects_tasks");

		validateNumericString(result.getTotalTasks(), "total_tasks");

		// =====================================================
		// BUSINESS VALIDATIONS
		// =====================================================

		validateBusinessRules(result);
	}

	// =====================================================
	// BUSINESS RULE VALIDATIONS
	// =====================================================

	private static void validateBusinessRules(Result result) {

		int pending = Integer.parseInt(result.getPendingTasks());

		int completed = Integer.parseInt(result.getCompletedTasks());

		int ongoing = Integer.parseInt(result.getOngoingTasks());

		int accepted = Integer.parseInt(result.getAcceptedTasks());

		int reopen = Integer.parseInt(result.getReopenTasks());

		int closure = Integer.parseInt(result.getRequestforclosuerTasks());

		int rejected = Integer.parseInt(result.getRejectsTasks());

		int total = Integer.parseInt(result.getTotalTasks());

		// =====================================================
		// TOTAL TASK VALIDATION
		// =====================================================

		int calculatedTotal =

				pending + completed + ongoing + accepted + reopen + closure + rejected;

		Assert.assertEquals(

				calculatedTotal,

				total,

				"Task count mismatch");

		// =====================================================
		// NEGATIVE VALUE VALIDATION
		// =====================================================

		Assert.assertTrue(total >= 0, "Negative total_tasks");

		// =====================================================
		// PENDING TASK VALIDATION
		// =====================================================

		Assert.assertTrue(pending >= 0, "Negative pending_tasks");

		// =====================================================
		// COMPLETED TASK VALIDATION
		// =====================================================

		Assert.assertTrue(completed >= 0, "Negative completed_tasks");
	}

	// =====================================================
	// COMMON STRING VALIDATION
	// =====================================================

	private static void validateNotBlank(String value, String fieldName) {

		Assert.assertNotNull(value, fieldName + " null");

		Assert.assertFalse(value.isBlank(), fieldName + " blank");
	}

	// =====================================================
	// NUMERIC STRING VALIDATION
	// =====================================================

	private static void validateNumericString(String value, String fieldName) {

		validateNotBlank(value, fieldName);

		Assert.assertTrue(

				value.matches("\\d+"),

				fieldName + " is not numeric");
	}
}

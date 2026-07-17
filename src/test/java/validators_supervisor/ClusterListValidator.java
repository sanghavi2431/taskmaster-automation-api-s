package validators_supervisor;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelSupervisor.ClusterListResponse;
import responseModelSupervisor.ClusterListResponse.ClusterData;
import validators.SchemaValidator;

public final class ClusterListValidator {

	private ClusterListValidator() {
	}

	// =====================================================

	public static void validate(Response response, Map<String, String> data) {

		// =====================================================
		// STATUS CODE VALIDATION
		// =====================================================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// =====================================================
		// SCHEMA VALIDATION
		// =====================================================

		SchemaValidator.validate(response, "schemas/cluster-list-schema.json");

		// =====================================================
		// RESPONSE MODEL
		// =====================================================

		ClusterListResponse clusterResponse = response.as(ClusterListResponse.class);
		Assert.assertNotNull(clusterResponse, "Response model null");

		// =====================================================
		// SUCCESS VALIDATION
		// =====================================================

		Assert.assertTrue(clusterResponse.getSuccess(), "Success flag false");

		// =====================================================
		// RESULTS VALIDATION
		// =====================================================

		List<ClusterData> clusters = clusterResponse.getResults();

		Assert.assertNotNull(clusters, "Results null");

		validateClusters(clusters, data);
	}

	// =====================================================

	private static void validateClusters(List<ClusterData> clusters, Map<String, String> data) {

//		Set<Integer> uniqueClusterIds = new HashSet<>();

		for (ClusterData cluster : clusters) {

			// =================================================
			// CLUSTER ID VALIDATION
			// =================================================

			Assert.assertNotNull(cluster.getClusterId(), "Cluster ID null");

			Assert.assertTrue(cluster.getClusterId() > 0, "Invalid cluster ID");

			Assert.assertEquals(String.valueOf(cluster.getClusterId()), data.get("cluster_id"), "Cluster id is not correct");

			// =================================================
			// DUPLICATE VALIDATION
			// =================================================

//			Assert.assertTrue(uniqueClusterIds.add(cluster.getClusterId()), "Duplicate cluster ID found");

			// =================================================
			// CLUSTER NAME VALIDATION
			// =================================================

			Assert.assertNotNull(cluster.getClusterName(), "Cluster name null");

			Assert.assertFalse(cluster.getClusterName().isBlank(), "Cluster name empty");

			// =================================================
			// BUSINESS FORMAT VALIDATION
			// =================================================

			Assert.assertTrue(cluster.getClusterName().startsWith("CLUST"), "Invalid cluster name prefix");

			Assert.assertTrue(cluster.getClusterName().contains(data.get("clientMobileNo")),
					"Cluster name format invalid");
		}
	}
}

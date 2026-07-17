package validators;

import java.util.List;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.FacilityReviewResponse;
import validator.GenericValidator;

public final class FacilityReviewValidator {

	private FacilityReviewValidator() {
	}

	public static void validate(Response response) {

		// =====================================
		// STATUS
		// =====================================

		Assert.assertEquals(response.statusCode(), 201);

		// =====================================
		// SCHEMA
		// =====================================

		SchemaValidator.validate(

				response,

				"schemas/facility-review-response-schema.json");

		// =====================================
		// DESERIALIZE
		// =====================================

		FacilityReviewResponse reviewResponse =

				response.as(FacilityReviewResponse.class);

		// =====================================
		// SUCCESS
		// =====================================

		Assert.assertTrue(reviewResponse.getSuccess());

		// =====================================
		// RESULTS
		// =====================================

		FacilityReviewResponse.Results results = reviewResponse.getResults();

		Assert.assertNotNull(results);

		// =====================================
		// WAH SCORE URL
		// =====================================

		Assert.assertTrue(

				results.getWahScoreUrl().startsWith("https://woloo-prod.s3.ap-south-1.amazonaws.com/Cibil_Images/fair.png"),

				"Invalid WAH score URL");

		// =====================================
		// GRAPH DATA
		// =====================================

		List<FacilityReviewResponse.GraphData> graphDataList = results.getGraphData();

		Assert.assertFalse(graphDataList.isEmpty());

		for (FacilityReviewResponse.GraphData graph : graphDataList) {

			validateGraphData(graph);
		}
	}

	// =====================================================
	// GRAPH DATA
	// =====================================================

	private static void validateGraphData(FacilityReviewResponse.GraphData graph) {

		// =====================================
		// FACILITY NAME
		// =====================================

		Assert.assertNotNull(graph.getFacilityName());

		Assert.assertFalse(graph.getFacilityName().isBlank());

		// =====================================
		// RATING ARRAY
		// =====================================

		List<Integer> ratings = graph.getRating();

		Assert.assertEquals(ratings.size(), 5);

		Assert.assertEquals(ratings, List.of(1, 2, 3, 4, 5));

		// =====================================
		// DATA ARRAY
		// =====================================

		List<Integer> data = graph.getData();

		Assert.assertEquals(data.size(), 5);

		int totalReviews = data.stream().mapToInt(Integer::intValue).sum();

		// =====================================
		// COMMENTS
		// =====================================

		List<FacilityReviewResponse.Comment> comments = graph.getComments();

		// =====================================
		// NO REVIEWS SCENARIO
		// =====================================

		if (totalReviews == 0) {

			Assert.assertTrue(comments.isEmpty());

			Assert.assertTrue(

					graph.getAvgRating().toString().isBlank());

			return;
		}

		// =====================================
		// REVIEWS AVAILABLE
		// =====================================

		Assert.assertEquals(comments.size(), totalReviews,

				"Comments count mismatch");

		validateAverageRating(graph, data);

		for (FacilityReviewResponse.Comment comment : comments) {

			validateComment(comment);
		}
	}

	// =====================================================
	// AVG RATING VALIDATION
	// =====================================================

	private static void validateAverageRating(

			FacilityReviewResponse.GraphData graph,

			List<Integer> data) {

		double weightedTotal = 0;

		int totalCount = 0;

		for (int i = 0; i < data.size(); i++) {

			weightedTotal += (i + 1) * data.get(i);

			totalCount += data.get(i);
		}

		double expectedAvg = weightedTotal / totalCount;

		double actualAvg = Double.parseDouble(graph.getAvgRating().toString());

		Assert.assertEquals(actualAvg, expectedAvg,

				0.5,

				"Average rating mismatch");
	}

	// =====================================================
	// COMMENT VALIDATION
	// =====================================================

	private static void validateComment(FacilityReviewResponse.Comment comment) {

		Assert.assertTrue(comment.getId() > 0);

		Assert.assertNotNull(comment.getGuestName());

		Assert.assertFalse(comment.getGuestName().isBlank());

		Assert.assertTrue(

				comment.getRating() >= 1 && comment.getRating() <= 5,

				"Invalid rating");

		Assert.assertTrue(comment.getFacilityId() > 0);

		GenericValidator.validateIsoDateTime(comment.getCreatedAt(), "created_at");

		Assert.assertNotNull(comment.getImprovementTags());
	}
}
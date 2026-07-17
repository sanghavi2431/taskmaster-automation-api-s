package validators_Janitor;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelJanitor.GetUserByIdResponse;
import responseModelJanitor.GetUserByIdResponse.Cluster;
import responseModelJanitor.GetUserByIdResponse.Results;
import validators.SchemaValidator;

public final class GetUserByIdValidator {

	private GetUserByIdValidator() {
	}

	// =====================================================

	public static void validate(Response response, Map<String, String> data) {

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		SchemaValidator.validate(response, "schemas/get-user-by-id-schema.json");

		GetUserByIdResponse apiResponse = response.as(GetUserByIdResponse.class);

		Assert.assertNotNull(apiResponse, "Response model is null");

		Assert.assertTrue(apiResponse.getSuccess(), "Success flag is false");

		Results results = apiResponse.getResults();

		Assert.assertNotNull(results, "Results object is null");

		validateBasicDetails(results, data);

		validateGender(results);

		validateStatus(results);

		validateLanguageCodes(results.getLanguageCodes());

		validateClusters(results.getCluster());

		validateImages(results);

		validateBaseUrl(results.getBaseUrl());
	}

	// =====================================================

	private static void validateBasicDetails(Results results, Map<String, String> data) {

		Assert.assertNotNull(results.getMobile());
		Assert.assertTrue(results.getMobile().matches("\\d{10}"), "Invalid mobile number");

		Assert.assertFalse(results.getFirstName().isBlank(), "First name empty");

		Assert.assertTrue(results.getRoleId() > 0, "Invalid role id");

		Assert.assertTrue(results.getClientId() > 0, "Invalid client id");

		// Dynamic Validation

		if (data.containsKey("mobile")) {

			Assert.assertEquals(results.getMobile(), data.get("janitor_mobile"), "Mobile mismatch");
		}

		if (data.containsKey("first_name")) {

			Assert.assertEquals(results.getFirstName(), data.get("janitor_name"), "First name mismatch");
		}

		if (data.containsKey("client_id")) {

			Assert.assertEquals(String.valueOf(results.getClientId()), data.get("client_id"), "Client id mismatch");
		}
	}

	// =====================================================

	private static void validateGender(Results results) {

		Assert.assertNotNull(results.getGender(), "Gender object null");

		Assert.assertNotNull(results.getGender().getLabel());

		Assert.assertTrue(results.getGender().getLabel().equalsIgnoreCase("Male")
				|| results.getGender().getLabel().equalsIgnoreCase("Female"), "Invalid gender label");

		Assert.assertTrue(results.getGender().getValue() == 0 || results.getGender().getValue() == 1,
				"Invalid gender value");
	}

	// =====================================================

	private static void validateStatus(Results results) {

		Assert.assertNotNull(results.getStatus());

		Assert.assertEquals(results.getStatus().getLabel(), "ACTIVE", "Invalid status label");

		Assert.assertTrue(results.getStatus().getValue(), "User inactive");
	}

	// =====================================================

	private static void validateLanguageCodes(List<String> languageCodes) {

		Assert.assertNotNull(languageCodes, "Language codes null");

		Assert.assertFalse(languageCodes.isEmpty(), "Language codes empty");

		for (String language : languageCodes) {

			Assert.assertFalse(language.isBlank(), "Language code empty");
		}
	}

	// =====================================================

	private static void validateClusters(List<Cluster> clusters) {

		Assert.assertNotNull(clusters, "Cluster list null");

		Assert.assertFalse(clusters.isEmpty(), "Cluster list empty");

		for (Cluster cluster : clusters) {

			Assert.assertTrue(cluster.getValue() > 0, "Invalid cluster id");

			Assert.assertFalse(cluster.getLabel().isBlank(), "Cluster label empty");
		}
	}

	// =====================================================

	private static void validateImages(Results results) {

		if (results.getPanImage() != null) {

			Assert.assertNotNull(results.getPanImage());
		}

		if (results.getAadharImage() != null) {

			Assert.assertNotNull(results.getAadharImage());
		}

		if (results.getWishCertificateImage() != null) {

			Assert.assertNotNull(results.getWishCertificateImage());
		}
	}

	// =====================================================

	private static void validateBaseUrl(String baseUrl) {

		Assert.assertNotNull(baseUrl, "Base URL null");

		Assert.assertTrue(baseUrl.startsWith("https://"), "Invalid base URL");
	}
}
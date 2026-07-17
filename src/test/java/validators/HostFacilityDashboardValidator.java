package validators;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import validator.GenericValidator;

public final class HostFacilityDashboardValidator {

	private HostFacilityDashboardValidator() {
	}

	public static void validate(Response response, Map<String, String> data) {

		// =====================================
		// STATUS CODE
		// =====================================

		Assert.assertEquals(

				response.statusCode(), 200,

				"Invalid status code");

		// =====================================
		// SCHEMA VALIDATION
		// =====================================

		SchemaValidator.validate(

				response,

				"schemas/host-facility-review-response-schema.json");

		// =====================================
		// SUCCESS
		// =====================================

		Assert.assertTrue(

				response.jsonPath().getBoolean("success"),

				"Success flag false");

		// =====================================
		// ROOT RESULTS
		// =====================================

		Map<String, Object> results =

				response.jsonPath().getMap("results");

		Assert.assertNotNull(results, "Results null");

		// =====================================
		// BASIC FIELD VALIDATIONS
		// =====================================

		validateBasicFields(results, data);

		// =====================================
		// IMAGE VALIDATION
		// =====================================

		validateImages(results);

		// =====================================
		// GEO VALIDATION
		// =====================================

		validateGeoCoordinates(results, data);

		// =====================================
		// DATE VALIDATION
		// =====================================

		validateDateFields(results);

		// =====================================
		// STATUS OBJECTS
		// =====================================

		validateStatusObjects(results, data);

		// =====================================
		// DASHBOARD DATA
		// =====================================

		validateDashboardData(results);

		// =====================================
		// COINS VALIDATION
		// =====================================

		validateCoins(results);

		// =====================================
		// EXPIRY DATE
		// =====================================

		validateExpiry(results);
	}

	// =====================================================
	// BASIC FIELDS
	// =====================================================

	private static void validateBasicFields(Map<String, Object> results, Map<String, String> data) {

		Assert.assertTrue(Integer.parseInt(results.get("id").toString()) > 0, "Invalid host id");

		Assert.assertEquals(Integer.parseInt(results.get("id").toString()), Integer.parseInt(data.get("client_id")),
				"Invalid client id");

		Assert.assertTrue(Integer.parseInt(results.get("user_id").toString()) > 0, "Invalid user id");

		Assert.assertEquals(Integer.parseInt(results.get("user_id").toString()), Integer.parseInt(data.get("userId")),
				"Invalid host user id");

		Assert.assertFalse(results.get("code").toString().isBlank(), "Code empty");

		Assert.assertTrue(results.get("code").toString().startsWith("WH"), "Invalid host code");

		Assert.assertFalse(results.get("name").toString().isBlank(), "Name empty");

		Assert.assertEquals(results.get("name").toString(), data.get("facility_name"), "Invalid  host name");

		Assert.assertFalse(results.get("title").toString().isBlank(), "Title empty");

		Assert.assertEquals(results.get("title").toString(), data.get("facility_title"), "Invalid  host title");

		Assert.assertFalse(results.get("opening_hours").toString().isBlank(), "Opening hours empty");

		Assert.assertFalse(results.get("city").toString().isBlank(), "City empty");

		Assert.assertEquals(results.get("city").toString(), data.get("city"), "Invalid  host city name");

		Assert.assertFalse(results.get("address").toString().isBlank(), "Address empty");

		Assert.assertEquals(results.get("address").toString(), data.get("address"), "Invalid  host address");

		Assert.assertTrue(Integer.parseInt(results.get("rating").toString()) >= 1
				&& Integer.parseInt(results.get("rating").toString()) <= 5, "Invalid rating");

		Assert.assertEquals(Integer.parseInt(results.get("rating").toString()), Integer.parseInt(data.get("rating")),
				"Invalid  host rating");

		String mobile = results.get("mobile").toString();

		Assert.assertTrue(mobile.matches("\\d{10}"), "Invalid mobile");

		Assert.assertEquals(mobile, data.get("clientMobileNo"), "Invalid  host mobile number");

		int pincode = Integer.parseInt(results.get("pincode").toString());

		Assert.assertTrue(String.valueOf(pincode).matches("\\d{6}"), "Invalid pincode");

		Assert.assertEquals(pincode, Integer.parseInt(data.get("pincode")), "Invalid  host pincode");
	}

	// =====================================================
	// IMAGE VALIDATION
	// =====================================================

	private static void validateImages(Map<String, Object> results) {

		List<String> images = (List<String>) results.get("image");

		Assert.assertNotNull(images, "Images list null");

		Assert.assertFalse(images.isEmpty(), "Images empty");

		for (String image : images) {

			Assert.assertNotNull(image, "Image path null");

			Assert.assertFalse(image.isBlank(), "Image path blank");

			Assert.assertTrue(image.contains("Images/WolooHost"), "Invalid image path: " + image);

			Assert.assertTrue(image.matches(".*\\.(png|jpg|jpeg|webp)$"), "Invalid image extension: " + image);
		}
	}

	// =====================================================
	// GEO VALIDATION
	// =====================================================

	private static void validateGeoCoordinates(Map<String, Object> results, Map<String, String> data) {

		double lat = Double.parseDouble(results.get("lat").toString());

		double lng = Double.parseDouble(results.get("lng").toString());

		Assert.assertEquals(lat, Double.parseDouble(data.get("lat")), "Invalid  host lat");

		Assert.assertEquals(lng, Double.parseDouble(data.get("lng")), "Invalid  host lng");

		Assert.assertTrue(lat >= -90 && lat <= 90, "Invalid latitude");

		Assert.assertTrue(lng >= -180 && lng <= 180, "Invalid longitude");
	}

	// =====================================================
	// DATE VALIDATION
	// =====================================================

	private static void validateDateFields(Map<String, Object> results) {

		GenericValidator.validateIsoDateTime(results.get("created_at").toString(), "created_at");

		GenericValidator.validateIsoDateTime(results.get("updated_at").toString(), "updated_at");
	}

	// =====================================================
	// STATUS OBJECT VALIDATION
	// =====================================================

	private static void validateStatusObjects(Map<String, Object> results, Map<String, String> data) {

		validateLabelValueObject(results, "status", data);

		validateLabelValueObject(results, "restaurant", data);

		validateLabelValueObject(results, "is_safe_space", data);

		validateLabelValueObject(results, "is_covid_free", data);

		validateLabelValueObject(results, "is_clean_and_hygiene", data);

		validateLabelValueObject(results, "is_sanitary_pads_available", data);

		validateLabelValueObject(results, "is_makeup_room_available", data);

		validateLabelValueObject(results, "is_coffee_available", data);

		validateLabelValueObject(results, "is_sanitizer_available", data);

		validateLabelValueObject(results, "is_feeding_room", data);

		validateLabelValueObject(results, "is_wheelchair_accessible", data);

		validateLabelValueObject(results, "is_washroom", data);

		validateLabelValueObject(results, "is_premium", data);

		validateLabelValueObject(results, "is_franchise", data);

		validateLabelValueObject(results, "segregated", data);
	}

	// =====================================================
	// LABEL VALUE OBJECT
	// =====================================================

	private static void validateLabelValueObject(Map<String, Object> results, String fieldName,
			Map<String, String> data) {

		Map<String, Object> object = (Map<String, Object>) results.get(fieldName);

		Assert.assertNotNull(object, fieldName + " null");

		Assert.assertTrue(object.containsKey("label"));

		Assert.assertTrue(object.containsKey("value"));

		Assert.assertFalse(object.get("label").toString().isBlank(), fieldName + " label empty");

		int value = Integer.parseInt(object.get("value").toString());

		Assert.assertTrue(value == 0 || value == 1 || value == -1, fieldName + " invalid value");

		if (object.get("label").toString().equals("ACTIVE") || object.get("label").toString().equals("YES")
				|| object.get("label").toString().equals("Restaurant")
				|| object.get("label").toString().equals("Powder Room")
				|| object.get("label").toString().equals("Other")) {
			Assert.assertEquals(value, Integer.parseInt(data.get(fieldName)), "value is not matched");
		}

		else {
			Assert.assertEquals(value, Integer.parseInt(data.get(fieldName)), "value is not matched");
		}
	}

	// =====================================================
	// DASHBOARD VALIDATION
	// =====================================================

	private static void validateDashboardData(Map<String, Object> results) {

		Map<String, Object> dashboard = (Map<String, Object>) results.get("hostDashboardData");

		Assert.assertNotNull(dashboard);

		Assert.assertFalse(dashboard.get("wah_score").toString().isBlank());

		Assert.assertTrue(dashboard.get("wah_score_image").toString().startsWith("https://"),
				"Not a valid WAH Score Image url");

		Assert.assertTrue(dashboard.get("wah_score_colour").toString().startsWith("#"), "Invalid color");

		validateWalkInData(dashboard, "walk_ins_last_1Hr");

		validateWalkInData(dashboard, "walk_ins_last_3Hr");

		validateWalkInData(dashboard, "walk_ins_last_6Hr");
	}

	// =====================================================
	// WALK IN DATA
	// =====================================================

	private static void validateWalkInData(Map<String, Object> dashboard, String fieldName) {

		Map<String, Object> walkin =

				(Map<String, Object>) dashboard.get(fieldName);

		Assert.assertNotNull(walkin);

		int currentCount = Integer.parseInt(walkin.get("currentCount").toString());

		int previousCount = Integer.parseInt(walkin.get("previousCount").toString());

		int percentageChange = Integer.parseInt(walkin.get("percentageChange").toString());

		Assert.assertTrue(currentCount >= 0);

		Assert.assertTrue(previousCount >= 0);

		Assert.assertTrue(percentageChange >= -100);
	}

	// =====================================================
	// COINS VALIDATION
	// =====================================================

	private static void validateCoins(Map<String, Object> results) {

		int hostCoins =

				Integer.parseInt(results.get("HostDashboardTotalCoins").toString());

		int clientCoins =

				Integer.parseInt(results.get("clientCoins").toString());

		Assert.assertTrue(hostCoins >= 0);

		Assert.assertTrue(clientCoins >= 0);
	}

	// =====================================================
	// EXPIRY VALIDATION
	// =====================================================

	private static void validateExpiry(Map<String, Object> results) {

		Object expiry = results.get("expiry_date");

		if (expiry == null) {
			return;
		}

		GenericValidator.validateIsoDateTime(expiry.toString(), "expiry_date");

	}
}
package validators;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public final class IotDashboardValidator {

	private IotDashboardValidator() {
	}

	private static final List<String> EXPECTED_TIME_RANGES = List.of("0-3", "3-6", "6-9", "9-12", "12-15", "15-18",
			"18-21", "21-24");

	// =====================================================
	// MAIN VALIDATOR
	// =====================================================

	public static void validate(Response response, Map<String, String> data) {

		JsonPath json = response.jsonPath();

		// =====================================
		// STATUS CODE
		// =====================================

		Assert.assertEquals(response.statusCode(), 201, "Invalid status code");

		// =====================================
		// SCHEMA VALIDATION
		// =====================================

		SchemaValidator.validate(response, "schemas/iot-dashboard-response-schema.json");

		// =====================================
		// SUCCESS FLAG
		// =====================================

		Assert.assertTrue(json.getBoolean("success"), "Success flag false");

		// =====================================
		// RESULTS
		// =====================================

		Map<String, Object> results = json.getMap("results");

		Assert.assertNotNull(results, "Results object null");

		// =====================================
		// IOT CONFIGURED
		// =====================================

		validateBooleanField(json.get("results.isIotDeviceConfigured"), data.get("isIotDeviceConfigured"),
				"isIotDeviceConfigured");

		// =====================================
		// DEVICE OFF
		// =====================================

		validateBooleanField(json.get("results.isdeviceOff"), data.get("isDeviceOff"), "isDeviceOff");

		// =====================================
		// AMMONIA UNIT
		// =====================================

		Assert.assertEquals(json.getString("results.ammonia_unit"), "ppb", "Invalid ammonia unit");

		// =====================================
		// SECTION VALIDATIONS
		// =====================================

		validateGaugeGraphData(json, data);

		validateRangeOfPPM(json, data);

		validateAvgPPMTimeRange(json);

		validatePeriodComparison(json, data);

		validateSummary(json);

		validateHourlyData(json);

		validateAlertTrend(json, data);
	}

	// =====================================================
	// GAUGE GRAPH
	// =====================================================

	private static void validateGaugeGraphData(JsonPath json, Map<String, String> data) {

		Map<String, Object> gauge = json.getMap("results.gauge_graph_data");

		Assert.assertNotNull(gauge, "Gauge graph data null");

		Object avgAmonia = gauge.get("avg_amonia");

		if (avgAmonia == null) {

			Assert.assertEquals(String.valueOf(gauge.get("condition")), "", "Condition should be empty");

			Assert.assertEquals(String.valueOf(gauge.get("ppm_max_value")), "", "ppm_max_value should be empty");

			Assert.assertEquals(String.valueOf(gauge.get("ppm_max_time")), "", "ppm_max_time should be empty");

			Assert.assertNull(gauge.get("pcd_max"), "pcd_max should be null");

			return;
		}

		validateDynamicField(gauge.get("avg_amonia"), data.get("avg_amonia"), "avg_amonia");

		validateDynamicField(gauge.get("pcd_max"), data.get("pcd_max"), "pcd_max");

		validateDynamicField(gauge.get("condition"), data.get("condition"), "condition");

		validateDynamicField(gauge.get("ppm_max_value"), data.get("ppm_max_value"), "ppm_max_value");

		validateDynamicField(gauge.get("ppm_max_time"), data.get("ppm_max_time"), "ppm_max_time");
	}

	// =====================================================
	// RANGE OF PPM
	// =====================================================

	private static void validateRangeOfPPM(JsonPath json, Map<String, String> data) {

		Map<String, Object> rangeMap = json.getMap("results.range_of_ppm");

		Assert.assertNotNull(rangeMap, "range_of_ppm null");

//		validateDynamicField(rangeMap.get("healthy_min"), data.get("healthy_min"), "healthy_min");
//
//		validateDynamicField(rangeMap.get("healthy_max"), data.get("healthy_max"), "healthy_max");
//
//		validateDynamicField(rangeMap.get("moderate_min"), data.get("moderate_min"), "moderate_min");
//
//		validateDynamicField(rangeMap.get("moderate_max"), data.get("moderate_max"), "moderate_max");
//
//		validateDynamicField(rangeMap.get("unhealthy_min"), data.get("unhealthy_min"), "unhealthy_min");
//
//		validateDynamicField(rangeMap.get("unhealthy_max"), data.get("unhealthy_max"), "unhealthy_max");
	}

	// =====================================================
	// AVG PPM TIME RANGE
	// =====================================================

	private static void validateAvgPPMTimeRange(JsonPath json) {

		List<Map<String, Object>> ranges = json.getList("results.avgppm_time_range");

		Assert.assertNotNull(ranges, "avgppm_time_range null");

		Assert.assertEquals(ranges.size(), EXPECTED_TIME_RANGES.size(), "Invalid time range count");

		Set<String> actualRanges = new HashSet<>();

		for (Map<String, Object> range : ranges) {

			String timeRange = String.valueOf(range.get("time_range"));

			Assert.assertTrue(EXPECTED_TIME_RANGES.contains(timeRange), "Unexpected time range: " + timeRange);

			actualRanges.add(timeRange);
		}

		Assert.assertEquals(actualRanges.size(), EXPECTED_TIME_RANGES.size(), "Duplicate or missing time ranges");
	}

	// =====================================================
	// PERIOD COMPARISON
	// =====================================================

	private static void validatePeriodComparison(JsonPath json, Map<String, String> data) {

		Map<String, Object> comparison = json.getMap("results.avgppm_period_comparison");

		Assert.assertNotNull(comparison, "Comparison data null");

		validateDynamicField(comparison.get("current_ppm_avg"), data.get("current_ppm_avg"), "current_ppm_avg");

		validateDynamicField(comparison.get("previous_ppm_avg"), data.get("previous_ppm_avg"), "previous_ppm_avg");

		validateDynamicField(comparison.get("ppm_avg_diff_pct"), data.get("ppm_avg_diff_pct"), "ppm_avg_diff_pct");

		validateDynamicField(comparison.get("current_pcd_max"), data.get("current_pcd_max"), "current_pcd_max");

		validateDynamicField(comparison.get("previous_pcd_max"), data.get("previous_pcd_max"), "previous_pcd_max");

		validateDynamicField(comparison.get("pcd_max_diff_pct"), data.get("pcd_max_diff_pct"), "pcd_max_diff_pct");
	}

	// =====================================================
	// SUMMARY
	// =====================================================

	private static void validateSummary(JsonPath json) {

		Map<String, Object> summary = json.getMap("results.summary");

		Assert.assertNotNull(summary, "Summary null");

		Assert.assertFalse(summary.isEmpty(), "Summary empty");
	}

	// =====================================================
	// HOURLY DATA
	// =====================================================

	private static void validateHourlyData(JsonPath json) {

		List<Map<String, Object>> hourlyData = json.getList("results.hourlydata");

		Assert.assertNotNull(hourlyData, "Hourly data null");

		Assert.assertEquals(hourlyData.size(), 24, "Hourly data should contain 24 records");

		for (Map<String, Object> item : hourlyData) {

			Assert.assertNotNull(item.get("time_range"), "time_range null");
		}
	}

	// =====================================================
	// ALERT TREND
	// =====================================================

	private static void validateAlertTrend(JsonPath json, Map<String, String> data) {

		Map<String, Object> trend = json.getMap("results.today_vs_yesterday_alert_trend");

		Assert.assertNotNull(trend, "Alert trend null");

		Object percentage = trend.get("percentage_difference");

		Assert.assertNotNull(percentage, "percentage_difference null");

		String percentageValue = percentage.toString();

		if (!"No Data".equalsIgnoreCase(percentageValue)) {

			validateDynamicField(trend.get("today_count"), data.get("today_count"), "today_count");

			validateDynamicField(trend.get("yesterday_count"), data.get("yesterday_count"), "yesterday_count");

			validateDynamicField(trend.get("percentage_difference"), data.get("alert_percentage_difference"),
					"percentage_difference");

			validateDynamicField(trend.get("alert_status"), data.get("alert_status"), "alert_status");

			validateDynamicField(trend.get("arrow_direction"), data.get("alert_arrow_direction"), "arrow_direction");
		}
	}

	// =====================================================
	// GENERIC VALIDATOR
	// =====================================================

	private static void validateDynamicField(Object actual, String expected, String fieldName) {

		// Expected NULL
		if (expected == null || expected.trim().isEmpty() || expected.equalsIgnoreCase("null")) {

			Assert.assertNull(actual, fieldName + " should be null");

			return;
		}

		// Actual should exist
		Assert.assertNotNull(actual, fieldName + " should not be null");

		String actualValue = actual.toString().trim();

		expected = expected.trim();

		// Numeric validation
		try {

			BigDecimal actualNumber = new BigDecimal(actualValue);

			BigDecimal expectedNumber = new BigDecimal(expected);

			Assert.assertEquals(actualNumber.compareTo(expectedNumber), 0, fieldName + " numeric mismatch");

		} catch (Exception e) {

			// String validation fallback
			Assert.assertEquals(actualValue, expected, fieldName + " value mismatch");
		}
	}

	// =====================================================
	// BOOLEAN VALIDATOR
	// =====================================================

	private static void validateBooleanField(Object actual, String expected, String fieldName) {

		Assert.assertNotNull(actual, fieldName + " should not be null");

		Assert.assertEquals(Boolean.parseBoolean(actual.toString()), Boolean.parseBoolean(expected),
				fieldName + " mismatch");
	}
}
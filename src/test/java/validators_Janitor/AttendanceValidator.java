package validators_Janitor;

import java.util.List;
import java.util.Map;
import org.testng.Assert;

import io.restassured.response.Response;
import responseModelJanitor.AttendanceResponse;
import validator.GenericValidator;
import validators.SchemaValidator;

public final class AttendanceValidator {

	private AttendanceValidator() {
	}

	// =====================================================

	public static void validateAttendance(

			Response response,

			Map<String, String> data) {

		Assert.assertEquals(response.statusCode(), 200);

		// ===========================================
		// SCHEMA
		// ===========================================

		SchemaValidator.validate(response, "schemas/attendance-schema.json");

		// ===========================================
		// RESPONSE MODEL
		// ===========================================

		AttendanceResponse attendanceResponse = response.as(AttendanceResponse.class);

		Assert.assertTrue(attendanceResponse.getSuccess());

		Assert.assertNotNull(attendanceResponse.getResults());

		validateResults(attendanceResponse, data);
	}

	// =====================================================

	private static void validateResults(

			AttendanceResponse response,

			Map<String, String> data) {

		AttendanceResponse.Results results = response.getResults();

		// ===========================================
		// MESSAGE
		// ===========================================

		Assert.assertNotNull(results.getMessage());

		Assert.assertFalse(results.getMessage().isBlank());

		Assert.assertTrue(results.getMessage().contains("successfully"));

		// ===========================================
		// ATTENDANCE
		// ===========================================

		Assert.assertNotNull(results.getAttendance());

		validateAttendanceObject(results.getAttendance(), data);
	}

	// =====================================================

	private static void validateAttendanceObject(

			AttendanceResponse.Attendance attendance,

			Map<String, String> data) {

		AttendanceResponse.LastAttendance lastAttendance = attendance.getLastAttendance();

		Assert.assertNotNull(lastAttendance);

		// ===========================================
		// TYPE
		// ===========================================

		Assert.assertEquals(lastAttendance.getType(), data.get("attendance_type"));

		// ===========================================
		// TIME
		// ===========================================

		Assert.assertNotNull(lastAttendance.getTime());

		GenericValidator.validateIsoDateTime(lastAttendance.getTime(),"time");

		// ===========================================
		// LOCATION
		// ===========================================

		List<Double> location = lastAttendance.getLocation();

		Assert.assertNotNull(location);

		Assert.assertEquals(location.size(), 2);

		double expectedLat = Double.parseDouble(data.get("latitude"));

		double expectedLng = Double.parseDouble(data.get("longitude"));

		Assert.assertEquals(location.get(0), expectedLat);

		Assert.assertEquals(location.get(1), expectedLng);

		// ===========================================
		// LAST ATTENDANCE DATE
		// ===========================================

		Assert.assertNotNull(attendance.getLastAttendanceDate());

		GenericValidator.validateIsoDateTime(attendance.getLastAttendanceDate(), "last_attendance_date");
		
	}
}

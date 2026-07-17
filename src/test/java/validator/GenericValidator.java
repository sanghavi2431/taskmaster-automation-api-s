package validator;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;

import io.restassured.response.Response;

public final class GenericValidator {

	private GenericValidator() {
	}

	public static void validateStatusCode(Response response, int expectedStatusCode) {

		Assert.assertEquals(response.statusCode(), expectedStatusCode, "Status code mismatch");
	}

	public static void validateSuccess(Response response) {

		Assert.assertTrue(response.jsonPath().getBoolean("success"),

				"Success flag mismatch");
	}

	public static void validateBoolean(Response response, String path, Boolean expected) {

		Assert.assertEquals(response.jsonPath().getBoolean(path),

				expected,

				path + " mismatch");
	}

	public static void validatePositive(Integer value, String fieldName) {

		Assert.assertNotNull(value, fieldName + " is null");

		Assert.assertTrue(value > 0, fieldName + " should be greater than zero");
	}

	public static void validateNotNull(Object value, String fieldName) {

		Assert.assertNotNull(value, fieldName + " is null");
	}

	public static void validateNotEmpty(String value, String fieldName) {

		validateNotNull(value, fieldName);

		Assert.assertFalse(value.trim().isEmpty(), fieldName + " is empty");
	}

	public static void validateIsoDateTime(String dateTime, String fieldName) {

		Assert.assertNotNull(dateTime, fieldName + " is null");

		Assert.assertFalse(dateTime.trim().isEmpty(), fieldName + " is empty");

		try {

			Instant.parse(dateTime);

		} catch (Exception e) {

			Assert.fail("Invalid date");
		}
	}

	public static void validateCurrentDate(String actualDate, String pattern, String fieldName) {

		try {

			LocalDate parsedDate =

					LocalDate.parse(actualDate, DateTimeFormatter.ofPattern(pattern));

			Assert.assertEquals(

					parsedDate,

					LocalDate.now(),

					fieldName + " is not current date");

		} catch (Exception e) {

			Assert.fail(fieldName + " invalid date format");
		}
	}

}
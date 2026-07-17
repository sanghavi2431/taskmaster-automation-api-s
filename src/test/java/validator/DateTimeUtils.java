package validator;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class DateTimeUtils {

	private DateTimeUtils() {
	}

	// =====================================================
	// INPUT FORMAT
	// =====================================================

	private static final DateTimeFormatter INPUT_FORMAT =

			DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	// =====================================================
	// OUTPUT DATE FORMAT
	// =====================================================

	private static final DateTimeFormatter DATE_FORMAT =

			DateTimeFormatter.ofPattern("dd-MM-yyyy");

	// =====================================================
	// OUTPUT 12-HOUR TIME FORMAT
	// =====================================================

	private static final DateTimeFormatter TIME_12H_FORMAT =

			DateTimeFormatter.ofPattern("hh:mm a",Locale.ENGLISH);

	// =====================================================
	// OUTPUT 24-HOUR FORMAT
	// =====================================================

	private static final DateTimeFormatter TIME_24H_FORMAT =

			DateTimeFormatter.ofPattern("HH:mm:ss");

	// =====================================================
	// GET ONLY DATE
	// =====================================================

	public static String getDate(String dateTime) {

		LocalDateTime localDateTime =

				LocalDateTime.parse(dateTime, INPUT_FORMAT);

		return localDateTime.format(DATE_FORMAT).toUpperCase();
	}

	// =====================================================
	// GET 12-HOUR TIME
	// =====================================================

	public static String get12HourTime(String dateTime) {

		LocalDateTime localDateTime =

				LocalDateTime.parse(dateTime, INPUT_FORMAT);

		return localDateTime.format(TIME_12H_FORMAT);
	}

	// =====================================================
	// GET 24-HOUR TIME
	// =====================================================

	public static String get24HourTime(String dateTime) {

		LocalDateTime localDateTime =

				LocalDateTime.parse(dateTime, INPUT_FORMAT);

		return localDateTime.format(TIME_24H_FORMAT);
	}
}

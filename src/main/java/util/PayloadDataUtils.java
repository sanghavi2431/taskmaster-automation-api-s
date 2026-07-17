package util;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class PayloadDataUtils {

	private PayloadDataUtils() {
	}

	public static String get(Map<String, String> data, String key) {

		return data.getOrDefault(key, "").trim();
	}

	public static Integer getInt(Map<String, String> data, String key) {

		String value = get(data, key);

		return value.isEmpty() ? 0 : Integer.parseInt(value);
	}

	public static Boolean getBoolean(Map<String, String> data, String key) {

		return Boolean.parseBoolean(get(data, key).toLowerCase());
	}

	public static List<Integer> getIntegerList(Map<String, String> data, String key) {

		String value = get(data, key);

		if (value.isEmpty()) {
			return List.of();
		}

		return Arrays.stream(value.split(",")).map(String::trim).map(Integer::parseInt).toList();
	}

	public static List<String> getStringList(Map<String, String> data, String key) {

		String value = get(data, key);

		if (value.isEmpty()) {
			return List.of();
		}

		return Arrays.stream(value.split(",")).map(String::trim).toList();
	}
}
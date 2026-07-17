package factory;

import java.util.List;
import java.util.Map;

import requestModel.AttendanceRequest;

public final class AttendanceRequestFactory {

	private AttendanceRequestFactory() {
	}

	// =====================================================

	public static AttendanceRequest create(Map<String, String> data) {

		AttendanceRequest request = new AttendanceRequest();

		// =================================================
		// ATTENDANCE TYPE
		// =================================================

		request.setType(data.get("attendance_type").trim());

		// =================================================
		// LOCATION
		// =================================================

		request.setLocation(

				List.of(

						Double.parseDouble(data.get("latitude")),

						Double.parseDouble(data.get("longitude"))));

		return request;
	}
}
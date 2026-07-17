package factory;

import java.util.Map;

import requestModel.UpdateWolooHostRequest;

public final class UpdateWolooHostRequestFactory {

	private UpdateWolooHostRequestFactory() {
	}

	public static UpdateWolooHostRequest build(Map<String, String> data) {

		UpdateWolooHostRequest request = new UpdateWolooHostRequest();

		request.setMobile(data.get("clientMobileNo"));

		request.setAddress(data.get("address"));

		request.setCity(data.get("city"));

		request.setIsCleanAndHygiene(parseInteger(data.get("is_clean_and_hygiene")));

		request.setSegregated(parseInteger(data.get("segregated")));

		request.setIsCoffeeAvailable(parseInteger(data.get("is_coffee_available")));

		request.setIsSafeSpace(parseInteger(data.get("is_safe_space")));

		request.setIsWheelchairAccessible(parseInteger(data.get("is_wheelchair_accessible")));

		request.setRestaurant(parseInteger(data.get("restaurant")));

		request.setIsSanitaryPadsAvailable(parseInteger(data.get("is_sanitary_pads_available")));

		request.setIsMakeupRoomAvailable(parseInteger(data.get("is_makeup_room_available")));

		request.setIsSanitizerAvailable(parseInteger(data.get("is_sanitizer_available")));

		request.setIsFeedingRoom(parseInteger(data.get("is_feeding_room")));

		request.setIsWashroom(parseInteger(data.get("is_washroom")));

		request.setIsPremium(parseInteger(data.get("is_premium")));

		request.setIsFranchise(parseInteger(data.get("is_franchise")));

		request.setIsCovidFree(parseInteger(data.get("is_covid_free")));

		request.setLat(data.get("lat"));

		request.setLng(data.get("lng"));

		return request;
	}

	// =====================================================
	// GENERIC INTEGER PARSER
	// =====================================================

	private static Integer parseInteger(String value) {

		return value == null || value.isBlank() ? null : Integer.parseInt(value);
	}
}
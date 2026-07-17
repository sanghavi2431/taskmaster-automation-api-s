package factory;

import java.util.Map;

import requestModel.GetUserRequest;

public final class GetUserRequestFactory {

	private GetUserRequestFactory() {
	}

	public static GetUserRequest create(Map<String, String> data) {

		GetUserRequest request = new GetUserRequest();

		request.setFacilityId(Integer.parseInt(data.get("facility_id")));

		request.setRoleId(Integer.parseInt(data.get("buddyRoleId")));

		return request;
	}
}
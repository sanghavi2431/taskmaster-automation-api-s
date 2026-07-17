package factory;

import java.util.Map;

import requestModel.GetAllUserClientRequest;

public final class GetAllUserClientRequestFactory {

	private GetAllUserClientRequestFactory() {
	}

	public static GetAllUserClientRequest build(Map<String, String> data) {

		GetAllUserClientRequest request = new GetAllUserClientRequest();

		request.setClientId(Integer.parseInt(data.get("client_id")));

		request.setRoleId(Integer.parseInt(data.get("buddyRoleId")));

		return request;
	}
}

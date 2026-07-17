package factory;

import requestModel.GetAllUserRequest;

public final class GetAllUserRequestFactory {

	private GetAllUserRequestFactory() {
	}

	public static GetAllUserRequest create(Integer roleId) {

		GetAllUserRequest request = new GetAllUserRequest();

		request.setRoleId(roleId);

		return request;
	}
}
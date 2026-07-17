package factory;

import requestModel.CheckMobileRequest;

public final class CheckMobileRequestFactory {

	private CheckMobileRequestFactory() {
	}

	public static CheckMobileRequest create(Integer roleId, String mobile) {

		CheckMobileRequest request = new CheckMobileRequest();

		request.setRoleId(roleId);

		request.setMobile(mobile);

		return request;
	}
}
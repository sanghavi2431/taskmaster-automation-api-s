	package validator;

import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;

public final class LoginValidator {

	private LoginValidator() {
	}

//	public static void validate(Response response, Map<String, String> data) {
//
//		Assert.assertEquals(response.statusCode(), 200, "Login API failed");
//
//		Integer actualRoleId = response.jsonPath().getInt("results.role_id");
//
//		String actualMobile = response.jsonPath().getString("results.mobile");
//
//		Assert.assertEquals(actualRoleId, Integer.parseInt(data.get("clientRoleId")), "Role ID mismatch");
//
//		Assert.assertEquals(actualMobile, data.get("clientMobileNo"), "Mobile mismatch");
//	}

	public static void validate(Response response, Map<String, String> data) {

		GenericValidator.validateStatusCode(response, 200);

		GenericValidator.validateSuccess(response);

		String token = response.jsonPath().getString("results.token");

		Integer roleId = response.jsonPath().getInt("results.role_id");

		Integer userId = response.jsonPath().getInt("results.user_id");

		String mobile = response.jsonPath().getString("results.mobile");

		GenericValidator.validateNotEmpty(token, "Token");

		GenericValidator.validatePositive(userId, "User ID");

		Assert.assertEquals(roleId.intValue(),

				Integer.parseInt(data.get("clientRoleId")),

				"Role ID mismatch");

		Assert.assertEquals(mobile, data.get("clientMobileNo"), "Mobile mismatch");
	}
}
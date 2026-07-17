package validators;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.RoleResponse;

public final class RoleResponseValidator {

	private RoleResponseValidator() {
	}

	public static void validate(Response response, String expectedRole) {

		// ===== STATUS =====

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// ===== SCHEMA =====

		SchemaValidator.validate(response, "schemas/role-response-schema.json");

		// ===== DESERIALIZE =====

		RoleResponse roleResponse = response.as(RoleResponse.class);

		// ===== BUSINESS VALIDATION =====

		Assert.assertTrue(roleResponse.isSuccess(), "Success flag is false");

		Assert.assertNotNull(roleResponse.getResults(), "Results object is null");

		Assert.assertNotNull(roleResponse.getResults().getRole(), "Role is null");

		Assert.assertFalse(roleResponse.getResults().getRole().isBlank(), "Role is blank");

		Assert.assertEquals(roleResponse.getResults().getRole(), expectedRole, "Role mismatch");
	}
}
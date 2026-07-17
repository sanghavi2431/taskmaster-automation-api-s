package validators;

import java.util.Base64;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.LoginResponse;

public final class LoginResponseValidator {

	private LoginResponseValidator() {
	}

	public static void validate(Response response, Integer expectedRoleId, String expectedMobile) {

		// ================= STATUS =================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// ================= SCHEMA =================

		SchemaValidator.validate(response, "schemas/login-response-schema.json");

		// ================= DESERIALIZE =================

		LoginResponse login = response.as(LoginResponse.class);

		Assert.assertTrue(login.isSuccess(), "Success flag is false");

		Assert.assertNotNull(login.getResults(), "Results object is null");

		LoginResponse.Results results = login.getResults();

		// ================= ID =================

		Assert.assertNotNull(results.getId(), "ID is null");

		Assert.assertTrue(results.getId() > 0, "Invalid ID");

		// ================= USER ID =================

		Assert.assertNotNull(results.getUserId(), "User ID is null");

		Assert.assertTrue(results.getUserId() > 0, "Invalid User ID");
		
		Assert.assertEquals(results.getId(), results.getUserId(), "Both Id shhould be equal");
		// ================= ROLE =================

		Assert.assertEquals(results.getRoleId(), expectedRoleId, "Role mismatch");

		// ================= MOBILE =================

		Assert.assertEquals(results.getMobile(), expectedMobile, "Mobile mismatch");

		// ================= TOKEN =================

		validateJwt(results.getToken());

		validateJwt(results.getMedusaToken());

		// ================= SHOP PASSWORD =================

		Assert.assertNotNull(results.getShopPassword(), "Shop password null");

		Assert.assertTrue(results.getShopPassword().contains(":"), "Invalid shop password format");

		// ================= FACILITY TYPE =================

		Assert.assertNotNull(results.getFacilityType(), "facility type null");// facility type needs to be handle

		// ================= ACCESS =================

		Assert.assertTrue(results.getRolesAccess().contains("/client"), "Client access missing");

		Assert.assertTrue(results.getPermissions().contains("Module"), "Permissions malformed");

		// ================= MEDUSA =================

		Assert.assertEquals(results.getMedusaSyncStatus(), "ok", "Medusa sync failed");

		// ================= REGION =================

		Assert.assertTrue(results.getRegionId().startsWith("reg_"), "Invalid region ID");

		// ================= CART =================

		Assert.assertTrue(results.getCartId().startsWith("cart_"), "Invalid cart ID");
	}

	// =============================================

	private static void validateJwt(String token) {

		Assert.assertNotNull(token);

		String[] parts = token.split("\\.");

		Assert.assertEquals(parts.length, 3, "Invalid JWT format");

		try {

			Base64.getUrlDecoder().decode(parts[1]);

		} catch (Exception e) {

			Assert.fail("JWT payload decode failed");
		}
	}
}
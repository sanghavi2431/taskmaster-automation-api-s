package validators;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.ClientUserResponse;

public final class ClientUserResponseValidator {

	private ClientUserResponseValidator() {
	}

	public static void validate(Response response, String expectedMobile, boolean onboard) {

		// ================= STATUS =================

		Assert.assertEquals(response.statusCode(), 200, "Invalid status code");

		// ================= SCHEMA =================

		SchemaValidator.validate(response, "schemas/client-user-schema.json");

		// ================= DESERIALIZE =================

		ClientUserResponse clientResponse = response.as(ClientUserResponse.class);

		// ================= SUCCESS =================

		Assert.assertTrue(clientResponse.isSuccess(), "Success flag is false");

		// ================= RESULTS =================

		Assert.assertNotNull(clientResponse.getResults(), "Results object is null");

		// ================= CLIENT =================

		Assert.assertNotNull(clientResponse.getResults().getClient(), "Client object is null");

		// ================= LABEL =================

		Assert.assertEquals(clientResponse.getResults().getClient().getLabel(), expectedMobile,
				"Client label mismatch");

		// ================= VALUE =================

		Assert.assertNotNull(clientResponse.getResults().getClient().getValue(), "Client value is null");

		Assert.assertTrue(clientResponse.getResults().getClient().getValue() > 0, "Invalid client value");

//		Assert.assertEquals(clientResponse.getResults().getClient().getValue(), expectedClientValue,
//				"Client value mismatch");

		// ================= CHECKPOINTS =================

		Assert.assertNotNull(clientResponse.getResults().getCheckpoints(), "Checkpoints object is null");

		// ================= ONBOARD =================

		Assert.assertEquals(clientResponse.getResults().isOnboardComplete(), onboard,"Onboarding is failing");

		// ================= FACILITY REF =================

		Assert.assertNull(clientResponse.getResults().getFacilityRef(), "Facility ref should be null");
	}
}
package validators;

import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.ClientSignupExistingResponse;
import validator.GenericValidator;

public final class ClientSignupExistingValidator {

	private ClientSignupExistingValidator() {
	}

	public static void validate(Response response, String expectedMobile) {

		// =====================================
		// STATUS CODE
		// =====================================

		Assert.assertEquals(response.statusCode(), 201,

				"Invalid status code");

		// =====================================
		// SCHEMA VALIDATION
		// =====================================

		SchemaValidator.validate(

				response,

				"schemas/client-signup-existing-schema.json");

		// =====================================
		// DESERIALIZE
		// =====================================

		ClientSignupExistingResponse signup =

				response.as(ClientSignupExistingResponse.class);

		// =====================================
		// SUCCESS
		// =====================================

		Assert.assertTrue(

				signup.getSuccess(),

				"Success flag false");

		// =====================================
		// RESULTS
		// =====================================

		Assert.assertNotNull(

				signup.getResults(),

				"Results object null");

		ClientSignupExistingResponse.Results results =

				signup.getResults();

		// =====================================
		// CLIENT ID
		// =====================================

		Assert.assertNotNull(

				results.getId(),

				"Client ID null");

		Assert.assertTrue(

				results.getId() > 0,

				"Invalid client ID");

		// =====================================
		// CLIENT TYPE ID
		// =====================================

		Assert.assertNotNull(

				results.getClientTypeId(),

				"Client type ID null");

		Assert.assertTrue(

				results.getClientTypeId() > 0,

				"Invalid client type ID");

		// =====================================
		// STATUS
		// =====================================

		Assert.assertTrue(

				results.getStatus(),

				"Client status false");

		// =====================================
		// CLIENT USER ID
		// =====================================

		Assert.assertNotNull(

				results.getClientUserId(),

				"Client user ID null");

		Assert.assertTrue(

				results.getClientUserId() > 0,

				"Invalid client user ID");

		// =====================================
		// MOBILE
		// =====================================

		Assert.assertEquals(

				results.getMobile(),

				expectedMobile,

				"Mobile mismatch");

		Assert.assertEquals(

				results.getMobile().length(),

				10,

				"Invalid mobile length");

		// =====================================
		// DATE VALIDATION
		// =====================================

		GenericValidator.validateIsoDateTime(results.getCreatedAt(), "created_at");

		GenericValidator.validateIsoDateTime(results.getUpdatedAt(), "updated_at");

		GenericValidator.validateIsoDateTime(results.getExpiryDate(), "expiry_date");

		// =====================================
		// CHECKPOINT
		// =====================================

		Map<String, Boolean> checkpoint =

				results.getCheckpoint();

		Assert.assertNotNull(

				checkpoint,

				"Checkpoint null");

		Assert.assertEquals(

				checkpoint.size(),

				10,

				"Checkpoint count mismatch");

		// =====================================
		// CHECK ALL CHECKPOINT KEYS
		// =====================================

		String[] keys = {

				"block", "shift", "client", "cluster", "janitor", "facility", "location", "supervisor", "templateMap",
				"task_template" };

		for (String key : keys) {

			Assert.assertTrue(

					checkpoint.containsKey(key),

					"Missing checkpoint key : " + key);

			Assert.assertNotNull(

					checkpoint.get(key),

					"Checkpoint value null : " + key);
		}

		// =====================================
		// WOLOO POINTS
		// =====================================

		Assert.assertNotNull(

				results.getWolooPoints(),

				"Woloo points null");

		Assert.assertTrue(

				results.getWolooPoints() >= 0,

				"Invalid woloo points");

		// =====================================
		// REQUIRES TASK IMAGE
		// =====================================

		Assert.assertNotNull(

				results.getRequiresTaskImage(),

				"requires_task_image null");
	}
}
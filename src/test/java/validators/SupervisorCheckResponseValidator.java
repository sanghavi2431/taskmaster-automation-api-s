package validators;

import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.SupervisorCheckResponse;
import validator.GenericValidator;

public final class SupervisorCheckResponseValidator {

	private SupervisorCheckResponseValidator() {
	}

	public static void validate(Response response, Map<String, String> data) {

		// =====================================
		// STATUS CODE
		// =====================================

		GenericValidator.validateStatusCode(response, 200);

		// =====================================
		// SCHEMA VALIDATION
		// =====================================

		SchemaValidator.validate(response, "schemas/supervisorCheck-response-schema.json");

		// =====================================
		// DESERIALIZATION
		// =====================================

		SupervisorCheckResponse supervisorResponse = response.as(SupervisorCheckResponse.class);

		// =====================================
		// SUCCESS FLAG
		// =====================================

		Assert.assertTrue(supervisorResponse.isSuccess(), "Success flag is false");

		// =====================================
		// RESULTS
		// =====================================

		Assert.assertNotNull(supervisorResponse.getResults(), "Results object is null");

		// =====================================
		// isClientSupervisor
		// =====================================

		Boolean actualSupervisorStatus = supervisorResponse.getResults().getIsClientSupervisor();

		Assert.assertNotNull(actualSupervisorStatus, "isClientSupervisor is null");

		// =====================================
		// EXPECTED VALUE
		// =====================================

		Boolean expectedSupervisorStatus = Boolean.parseBoolean(data.get("isSelfAssign").toLowerCase());

		Assert.assertEquals(actualSupervisorStatus, expectedSupervisorStatus, "Supervisor status mismatch");
	}
}
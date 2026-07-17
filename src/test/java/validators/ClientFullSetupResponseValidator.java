package validators;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.ClientFullSetupResponse;
import validator.GenericValidator;

public final class ClientFullSetupResponseValidator {

	private ClientFullSetupResponseValidator() {
	}

	public static void validate(Response response, Map<String, String> data, Integer expectedClientId) {

		// =====================================
		// STATUS CODE
		// =====================================

		GenericValidator.validateStatusCode(response, 201);

		// =====================================
		// SCHEMA VALIDATION
		// =====================================

		SchemaValidator.validate(response, "schemas/clientFullSetup-response-schema.json");

		// =====================================
		// DESERIALIZATION
		// =====================================

		ClientFullSetupResponse setupResponse = response.as(ClientFullSetupResponse.class);

		// =====================================
		// SUCCESS FLAG
		// =====================================

		Assert.assertTrue(setupResponse.isSuccess(), "Success flag is false");

		// =====================================
		// RESULTS
		// =====================================

		Assert.assertNotNull(setupResponse.getResults(), "Results object is null");

		// =====================================
		// CLIENT ID
		// =====================================

		Assert.assertEquals(setupResponse.getResults().getClientId(),

				expectedClientId,

				"Client ID mismatch");

		// =====================================
		// FACILITY ID
		// =====================================

		GenericValidator.validatePositive(setupResponse.getResults().getFacilityId(),

				"Facility ID");

		// =====================================
		// LOCATION ID
		// =====================================

		GenericValidator.validatePositive(setupResponse.getResults().getLocationId(),

				"Location ID");

		// =====================================
		// CLUSTER ID
		// =====================================

		GenericValidator.validatePositive(setupResponse.getResults().getClusterId(),

				"Cluster ID");

		// =====================================
		// SUPERVISOR ID
		// =====================================

		if (Boolean.parseBoolean(data.get("isSupervisorCreation").toLowerCase()) && Boolean.parseBoolean(data.get("isFacilityCreation").toLowerCase())) {

			GenericValidator.validatePositive(setupResponse.getResults().getSupervisorId(),

					"Supervisor ID");
		}

		// =====================================
		// JANITOR IDS
		// ONLY NEW JANITORS RETURNED
		// =====================================

		List<Integer> janitorIds = setupResponse.getResults().getJanitorIds();

		int expectedNewJanitors = 0;

		int janitorCount = Integer.parseInt(data.get("janitor_count"));

		for (int i = 1; i <= janitorCount; i++) {

			String type = data.get("janitor" + i + "_type");

			if ("new".equalsIgnoreCase(type)) {

				expectedNewJanitors++;
			}
		}

		Assert.assertEquals(janitorIds.size(), expectedNewJanitors, "Janitor ID count mismatch");

		for (Integer janitorId : janitorIds) {

			GenericValidator.validatePositive(janitorId, "Janitor ID");
		}

		// =====================================
		// JANITOR REF MAP
		// =====================================

		Map<String, Integer> janitorRefMap = setupResponse.getResults().getJanitorRefMap();

		Assert.assertNotNull(janitorRefMap, "Janitor ref map is null");

		Assert.assertFalse(janitorRefMap.isEmpty(), "Janitor ref map is empty");

		Assert.assertEquals(janitorRefMap.size(), janitorCount, "Janitor ref map count mismatch");

		// =====================================
		// TASK TEMPLATE IDS
		// =====================================

		List<String> templateIds = setupResponse.getResults().getTaskTemplateIds();

		int expectedTaskCount = Integer.parseInt(data.get("task_count"));

		Assert.assertEquals(templateIds.size(), expectedTaskCount, "Task template count mismatch");

		for (String templateId : templateIds) {

			GenericValidator.validateNotEmpty(templateId, "Template ID");
		}

		// =====================================
		// SHIFT ID
		// =====================================

		GenericValidator.validatePositive(setupResponse.getResults().getShiftId(),

				"Shift ID");

		// =====================================
		// AUTO TASK MAPPING ROWS
		// =====================================

		Assert.assertEquals(setupResponse.getResults().getAutoTaskMappingRows(),

				expectedTaskCount,

				"Auto task mapping rows mismatch");
	}
}
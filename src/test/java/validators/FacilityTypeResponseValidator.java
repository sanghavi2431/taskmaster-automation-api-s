package validators;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.FacilityTypeResponse;
import responseModelAdmin.FacilityTypeResponse.FacilityType;
import validator.GenericValidator;

public final class FacilityTypeResponseValidator {

	private FacilityTypeResponseValidator() {
	}

	public static void validate(Response response) {

		// =====================================
		// STATUS CODE
		// =====================================

		GenericValidator.validateStatusCode(response, 200);

		// =====================================
		// SCHEMA VALIDATION
		// =====================================

		SchemaValidator.validate(response, "schemas/facilityType-response-schema.json");

		// =====================================
		// DESERIALIZATION
		// =====================================

		FacilityTypeResponse facilityResponse = response.as(FacilityTypeResponse.class);

		// =====================================
		// SUCCESS FLAG
		// =====================================

		Assert.assertTrue(facilityResponse.isSuccess(), "Success flag is false");

		// =====================================
		// RESULTS
		// =====================================

		List<FacilityType> facilities = facilityResponse.getResults();

		Assert.assertNotNull(facilities, "Facility type list is null");

		Assert.assertFalse(facilities.isEmpty(), "Facility type list is empty");

		// =====================================
		// EXPECTED FACILITY TYPES
		// =====================================

		List<String> expectedTypes = Arrays.asList("Home", "Restaurant", "Office", "Others");

		// =====================================
		// VALIDATE EACH FACILITY TYPE
		// =====================================

		for (FacilityType facility : facilities) {

			// ================================
			// TYPE NAME
			// ================================

			String typeName = facility.getTypeName();

			GenericValidator.validateNotEmpty(typeName, "Type name");

			Assert.assertTrue(expectedTypes.contains(typeName), "Unexpected facility type: " + typeName);

			// ================================
			// IMAGE URL
			// ================================

			String imageUrl = facility.getImageUrl();

			GenericValidator.validateNotEmpty(imageUrl, "Image URL");

			Assert.assertTrue(imageUrl.startsWith("https://"), "Invalid image URL");

			Assert.assertTrue(imageUrl.contains(".png"), "Invalid image format");

			// ================================
			// SOURCE
			// ================================

			String source = facility.getSource();

			GenericValidator.validateNotEmpty(source, "Source");

			Assert.assertEquals(source, "master", "Source mismatch");
		}

		// =====================================
		// TOTAL COUNT
		// =====================================

		Assert.assertEquals(facilities.size(), expectedTypes.size(), "Facility type count mismatch");
	}
}
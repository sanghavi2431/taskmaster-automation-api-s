package validators;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.GetLanguagesResponse;
import responseModelAdmin.GetLanguagesResponse.Language;
import validator.GenericValidator;

public final class GetLanguagesResponseValidator {

	private GetLanguagesResponseValidator() {
	}

	public static void validate(Response response) {

		// =====================================
		// STATUS CODE
		// =====================================

		GenericValidator.validateStatusCode(response, 200);

		// =====================================
		// SCHEMA VALIDATION
		// =====================================

		SchemaValidator.validate(response, "schemas/getLanguages-response-schema.json");

		// =====================================
		// DESERIALIZATION
		// =====================================

		GetLanguagesResponse languageResponse = response.as(GetLanguagesResponse.class);

		// =====================================
		// SUCCESS FLAG
		// =====================================

		Assert.assertTrue(languageResponse.isSuccess(), "Success flag is false");

		// =====================================
		// RESULTS
		// =====================================

		List<Language> languages = languageResponse.getResults();

		Assert.assertNotNull(languages, "Language list is null");

		Assert.assertFalse(languages.isEmpty(), "Language list is empty");

		// =====================================
		// EXPECTED LANGUAGE CODES
		// =====================================

		List<String> expectedCodes = Arrays.asList("mr", "en", "hi", "te", "kn");

		// =====================================
		// VALIDATE EACH LANGUAGE
		// =====================================

		for (Language language : languages) {

			// ================================
			// LANGUAGE CODE
			// ================================

			String code = language.getLanguageCode();

			GenericValidator.validateNotEmpty(code, "Language code");

			Assert.assertTrue(expectedCodes.contains(code), "Unexpected language code: " + code);

			// ================================
			// ENGLISH NAME
			// ================================

			GenericValidator.validateNotEmpty(language.getLanguageNameEn(), "English language name");

			// ================================
			// NATIVE NAME
			// ================================

			GenericValidator.validateNotEmpty(language.getLanguageNameNative(), "Native language name");
		}

		// =====================================
		// RESPONSE COUNT
		// =====================================

		Assert.assertEquals(languages.size(), expectedCodes.size(), "Language count mismatch");
	}
}
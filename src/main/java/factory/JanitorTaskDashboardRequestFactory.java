package factory;

import java.util.Map;

import org.testng.Assert;

import requestModel.JanitorTaskDashboardRequest;

public final class JanitorTaskDashboardRequestFactory {

	private JanitorTaskDashboardRequestFactory() {
	}

	public static JanitorTaskDashboardRequest build(Map<String, String> data) {

//		validateMandatoryFields(data);

		JanitorTaskDashboardRequest request = new JanitorTaskDashboardRequest();

		request.setType(data.get("type").trim());

		request.setJanitorId(data.get("janitor_id").trim());

		return request;
	}

	// =====================================================
	// FIELD VALIDATIONS
	// =====================================================

	private static void validateMandatoryFields(Map<String, String> data) {

		// =====================================================
		// TYPE VALIDATION
		// =====================================================

		Assert.assertNotNull(data.get("type"), "type is null");

		Assert.assertFalse(data.get("type").isBlank(), "type is blank");

		Assert.assertTrue(

				data.get("type").equalsIgnoreCase("today")

						||

						data.get("type").equalsIgnoreCase("This Week")

						||

						data.get("type").equalsIgnoreCase("This Month"),

				"Invalid type");

		// =====================================================
		// JANITOR ID VALIDATION
		// =====================================================

		Assert.assertNotNull(data.get("janitor_id"), "janitor_id is null");

		Assert.assertFalse(data.get("janitor_id").isBlank(), "janitor_id is blank");

		Assert.assertTrue(

				data.get("janitor_id").matches("\\d+"),

				"Invalid janitor_id");

		Assert.assertTrue(

				Integer.parseInt(data.get("janitor_id")) > 0,

				"janitor_id should be greater than zero");
	}
}

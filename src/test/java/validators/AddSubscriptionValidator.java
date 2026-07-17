package validators;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.restassured.response.Response;
import responseModelAdmin.AddSubscriptionResponse;
import validator.GenericValidator;

public final class AddSubscriptionValidator {

	private AddSubscriptionValidator() {
	}

	public static void validate(Response response, Map<String, String> data) {

		// =====================================
		// STATUS CODE
		// =====================================

		Assert.assertEquals(

				response.statusCode(), 200,

				"Invalid status code");

		// =====================================
		// SCHEMA VALIDATION
		// =====================================

		SchemaValidator.validate(

				response,

				"schemas/add-subscription-response-schema.json");

		// =====================================
		// DESERIALIZE
		// =====================================

		AddSubscriptionResponse subscriptionResponse =

				response.as(AddSubscriptionResponse.class);

		// =====================================
		// SUCCESS
		// =====================================

		Assert.assertTrue(

				subscriptionResponse.getSuccess(),

				"Success flag false");

		// =====================================
		// RESULTS
		// =====================================

		Assert.assertNotNull(

				subscriptionResponse.getResults(),

				"Results object null");

		AddSubscriptionResponse.Results results = subscriptionResponse.getResults();

		// =====================================
		// MESSAGE
		// =====================================

		Assert.assertEquals(

				results.getMessage(),

				"Facilities subscribed successfully",

				"Message mismatch");

		// =====================================
		// ORDER ID
		// =====================================

		Assert.assertNotNull(

				results.getOrderId(),

				"Order ID null");

		Assert.assertFalse(

				results.getOrderId().trim().isEmpty(),

				"Order ID empty");

		Assert.assertTrue(

				results.getOrderId().startsWith("order_"),

				"Invalid order ID");

		// =====================================
		// PAYMENT ID
		// =====================================

		Assert.assertNotNull(

				results.getPaymentId(),

				"Payment ID null");

		Assert.assertFalse(

				results.getPaymentId().trim().isEmpty(),

				"Payment ID empty");

		Assert.assertTrue(

				results.getPaymentId().startsWith("pay_"),

				"Invalid payment ID");

		// =====================================
		// TRANSACTION ID
		// =====================================

		Assert.assertNotNull(

				results.getTransactionId(),

				"Transaction ID null");

		Assert.assertTrue(

				results.getTransactionId() > 0,

				"Invalid transaction ID");

		// =====================================
		// SUBSCRIPTIONS
		// =====================================

		List<AddSubscriptionResponse.Subscription> subscriptions = results.getSubscriptions();

		Assert.assertNotNull(

				subscriptions,

				"Subscriptions null");

		int expectedFacilityCount = Integer.parseInt(data.get("facility_count"));

		Assert.assertEquals(

				subscriptions.size(),

				expectedFacilityCount,

				"Subscription count mismatch");

		// =====================================
		// FACILITY VALIDATION
		// =====================================

		for (int i = 0; i < subscriptions.size(); i++) {

			AddSubscriptionResponse.Subscription subscription = subscriptions.get(i);

			// ================================
			// SUBSCRIPTION ID
			// ================================

			Assert.assertNotNull(

					subscription.getId(),

					"Subscription ID null");

			Assert.assertTrue(

					subscription.getId() > 0,

					"Invalid subscription ID");

			// ================================
			// FACILITY ID
			// ================================

			Integer expectedFacilityId =

					Integer.parseInt(

							data.get("facility" + (i + 1) + "_id"));

			Assert.assertEquals(

					subscription.getFacilityId(),

					expectedFacilityId,

					"Facility ID mismatch");

			// ================================
			// START DATE
			// ================================
			GenericValidator.validateIsoDateTime(subscription.getStartDate(), "start_date");

			// ================================
			// END DATE
			// ================================

			GenericValidator.validateIsoDateTime(subscription.getEndDate(), "end_date");

		}
	}

}
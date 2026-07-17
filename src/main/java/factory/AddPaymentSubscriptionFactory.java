package factory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import requestModel.AddPaymentSubscriptionRequest;

public class AddPaymentSubscriptionFactory {

	private AddPaymentSubscriptionFactory() {
	}

	public static AddPaymentSubscriptionRequest create(Map<String, String> data) {

		AddPaymentSubscriptionRequest request = new AddPaymentSubscriptionRequest();

		// =====================================
		// ROOT
		// =====================================

		request.setClientId(

				Integer.parseInt(data.get("client_id")));

		request.setDurationType(data.get("duration_type"));

		request.setDurationCount(

				Integer.parseInt(data.get("duration_count")));

		request.setTotalAmount(

				Integer.parseInt(data.get("total_amount")));

		// =====================================
		// FACILITIES
		// =====================================

		int facilityCount = Integer.parseInt(data.get("facility_count"));

		List<AddPaymentSubscriptionRequest.Facility> facilities = new ArrayList<>();

		for (int i = 1; i <= facilityCount; i++) {

			AddPaymentSubscriptionRequest.Facility facility = new AddPaymentSubscriptionRequest.Facility();

			facility.setFacilityId(

					Integer.parseInt(data.get("facility" + i + "_id")));

			facility.setPlanId(

					Integer.parseInt(data.get("facility" + i + "_plan_id")));

			facilities.add(facility);
		}

		request.setFacilities(facilities);

		return request;
	}
}
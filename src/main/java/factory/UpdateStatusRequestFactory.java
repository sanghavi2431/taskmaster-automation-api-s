package factory;

import java.util.Map;

import requestModel.UpdateStatusRequest;

public final class UpdateStatusRequestFactory {

	private UpdateStatusRequestFactory() {
	}

	// =====================================================

	public static UpdateStatusRequest create(

			Map<String, String> data, String status) {

		UpdateStatusRequest request = new UpdateStatusRequest();

		// =====================================================
		// TASK ALLOCATION ID
		// =====================================================

		request.setId(

				data.get("allocation_ids").trim());

		// =====================================================
		// STATUS
		// =====================================================

		request.setStatus(

				status);

		return request;
	}
}

package factory;

import java.io.File;
import java.util.Map;

import requestModel.UploadImageRequest;

public final class UploadImageRequestFactory {

	private UploadImageRequestFactory() {
	}

	// =====================================================

	public static UploadImageRequest create(Map<String, String> data) {

		UploadImageRequest request = new UploadImageRequest();

		// ==========================================
		// TYPE
		// ==========================================

		request.setType(data.get("image_type").trim());

		// ==========================================
		// TASK ALLOCATION ID
		// ==========================================

		request.setId(

				Integer.parseInt(data.get("allocation_ids")));

		// ==========================================
		// REMARKS
		// ==========================================

		request.setRemarks(data.get("remarks").trim());

		// ==========================================
		// IMAGE
		// ==========================================

		request.setImage(

				new File(data.get("image_path").trim()));

		return request;
	}
}
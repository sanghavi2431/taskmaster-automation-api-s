package factory;

import requestModel.TaskByCategoryRequest;

public final class TaskByCategoryRequestFactory {

	private TaskByCategoryRequestFactory() {
	}

	public static TaskByCategoryRequest create(String category, String clientId) {

		TaskByCategoryRequest request = new TaskByCategoryRequest();

		request.setCategory(category);

		request.setClientId(clientId);

		return request;
	}
}
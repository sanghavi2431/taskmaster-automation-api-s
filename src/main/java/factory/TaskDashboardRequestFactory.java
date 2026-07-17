package factory;

import java.util.Map;

import requestModel.TaskDashboardRequest;

import static util.PayloadDataUtils.*;

public final class TaskDashboardRequestFactory {

	private TaskDashboardRequestFactory() {
	}

	public static TaskDashboardRequest create(Map<String, String> data, Map<String, String> janitorData) {

		TaskDashboardRequest request = new TaskDashboardRequest();

		request.setType(get(data, "type"));

		request.setClientId(getInt(data, "client_id"));

		request.setFacilityId(getInt(data, "facility_id"));

		request.setJanitorId(get(janitorData, "janitor_id"));

		return request;
	}
}

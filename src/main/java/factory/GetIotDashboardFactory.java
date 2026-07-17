package factory;

import java.util.Map;

import requestModel.GetIotDashboardRequest;

public final class GetIotDashboardFactory {

    private GetIotDashboardFactory() {
    }

    public static GetIotDashboardRequest create(
            Map<String, String> data) {

        GetIotDashboardRequest request =
                new GetIotDashboardRequest();

        // =====================================
        // FACILITY ID
        // =====================================

        request.setFacilityId(

                Integer.parseInt(
                        data.get("facility_id")));

        // =====================================
        // TYPE
        // =====================================

        request.setType(
                data.get("type"));

        return request;
    }
}
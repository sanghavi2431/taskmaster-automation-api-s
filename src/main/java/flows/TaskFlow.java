package flows;

import client.ApiClient;
import enums.UserRole;
import io.restassured.response.Response;
import java.util.Map;

public class TaskFlow {

    ApiClient api = new ApiClient();

    public void execute() {

        // Admin action
        api.post(UserRole.ADMIN, "/users/updateStatus",
                Map.of("id", "472636", "status", "2"))
           .then().statusCode(200);

        // Supervisor view
        Response sup = api.get(UserRole.SUPERVISOR, "/users/supervisor_dashboard");
        sup.then().statusCode(200);

        // Janitor access
        api.get(UserRole.JANITOR, "/users/getUserByID?id=1588")
           .then().statusCode(200);

        // Host validation
        api.get(UserRole.HOST, "/wolooHost/byId?id=445989")
           .then().statusCode(200);
    }
}
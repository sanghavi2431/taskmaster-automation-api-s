package auth;

import core.SpecBuilder;
import static io.restassured.RestAssured.given;
import java.util.Map;

public class HostPostLoginHandler implements PostLoginHandler {

    public void handle(String token) {

        given()
            .spec(SpecBuilder.getBaseSpec())
            .header("x-woloo-token", token)
            .body(Map.of(
                    "client_user_id", "110383",
                    "client_type_id", 10,
                    "mobile", "2222220440",
                    "role_id", "16",
                    "facilityCreation", false
            ))
            .post("/clients/clientSignUp");
    }
}
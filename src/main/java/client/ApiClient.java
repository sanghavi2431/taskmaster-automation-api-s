package client;

import enums.UserRole;
import auth.TokenManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import java.util.Map;

public class ApiClient {

    public Response post(UserRole role, String endpoint, Object body) {
        return RestAssured.given()
                .header("x-woloo-token", TokenManager.getToken(role))
                .body(body)
                .post(endpoint);
    }

    public Response get(UserRole role, String endpoint) {
        return RestAssured.given()
                .header("x-woloo-token", TokenManager.getToken(role))
                .get(endpoint);
    }

    public Response get(UserRole role, String endpoint, Map<String, Object> params) {
        return RestAssured.given()
                .header("x-woloo-token", TokenManager.getToken(role))
                .queryParams(params)
                .get(endpoint);
    }
}
package client;

import core.SpecBuilder;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import java.util.Map;

public class AuthClient {

    public Response sendOtpUser(String mobile) {
        return given()
                .spec(SpecBuilder.getBaseSpec())
                .body(Map.of("mobileNumber", mobile))
                .post("/users/sendOTP");
    }

    public Response verifyOtpUser(String requestId, String otp) {
        return given()
                .spec(SpecBuilder.getBaseSpec())
                .body(Map.of("request_id", requestId, "otp", otp))
                .post("/users/verifyOTP");
    }

    public Response sendOtpClient(String mobile) {
        return given()
                .spec(SpecBuilder.getBaseSpec())
                .body(Map.of("mobileNumber", mobile))
                .post("/wolooGuest/sendOTPForClient");
    }

    public Response verifyOtpClient(String requestId, String otp) {
        return given()
                .spec(SpecBuilder.getBaseSpec())
                .body(Map.of("request_id", requestId, "otp", otp))
                .post("/wolooGuest/verifyOTPForClient");
    }
}
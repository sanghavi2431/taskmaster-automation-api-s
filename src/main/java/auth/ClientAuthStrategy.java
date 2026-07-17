package auth;

import client.AuthClient;
import io.restassured.response.Response;

public class ClientAuthStrategy implements AuthStrategy {

    AuthClient client = new AuthClient();

    public String login(String mobile) {

        Response otp = client.sendOtpClient(mobile);
        String requestId = otp.jsonPath().getString("results.request_id");

        Response verify = client.verifyOtpClient(requestId, "1234");

        return verify.jsonPath().getString("results.token");
    }
}
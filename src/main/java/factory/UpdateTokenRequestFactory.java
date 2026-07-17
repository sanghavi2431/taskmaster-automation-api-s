package factory;


import java.util.Map;

import org.testng.Assert;

import requestModel.UpdateTokenRequest;

public final class UpdateTokenRequestFactory {

    private UpdateTokenRequestFactory() {
    }

    public static UpdateTokenRequest build(
            Map<String, String> data) {

        validateMandatoryFields(data);

        UpdateTokenRequest request =
                new UpdateTokenRequest();

        request.setToken(
                data.get("fcm_token").trim());

        return request;
    }

    // =====================================================
    // FIELD VALIDATIONS
    // =====================================================

    private static void validateMandatoryFields(
            Map<String, String> data) {

        Assert.assertNotNull(
                data.get("token"),
                "Token is null");

        Assert.assertFalse(
                data.get("token").isBlank(),
                "Token is blank");

        Assert.assertTrue(

                data.get("token").length() >= 50,

                "Invalid FCM token length");
    }
}

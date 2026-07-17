package workflow;

import java.util.Map;

import io.restassured.response.Response;
import utils.ApiUtilsFactory;
import utils.ExtentReportManager;
import validator.FacilityValidator;
import validator.GetAllUserValidator;
import validator.LoginValidator;
import validators.AddSubscriptionValidator;
import validators.ClientFullSetupResponseValidator;
import validators.ClientSignupExistingValidator;
import validators.ClientUserResponseValidator;
import validators.GetAllUserResponseValidator;

public final class ClientFacilityCreationFlow {

    private static final String BASE_URL = "https://staging-api.woloo.in/api";

    private ClientFacilityCreationFlow() {
    }

    public static void addNewFacility(Map<String, String> data) {

        ExtentReportManager.info("Starting Client Facility Creation Flow");

        ClientContext context = initializeClient(data);

        loadFacility(data, context);

        data.put("facility_id", String.valueOf(context.getFacilityId()));
        data.put("cluster_id", String.valueOf(context.getClusterId()));

        Response allUsers = ApiUtilsFactory.getAllUser(
                BASE_URL,
                Integer.parseInt(data.get("buddyRoleId")),
                context.getToken());

        Map<String, Integer> janitorIds =
                GetAllUserValidator.getJanitorIds(allUsers, data);

        janitorIds.forEach(
                (key, value) ->
                        data.put(key + "_id", String.valueOf(value)));

        GetAllUserResponseValidator.validate(allUsers, data);

        Response setupResponse =
                ApiUtilsFactory.clientFullSetupFacility(
                        BASE_URL,
                        data,
                        context.getToken());

        Integer facilityId =
                setupResponse.jsonPath().getInt("results.facility_id");

        data.put("facility1_id", String.valueOf(facilityId));

        ClientFullSetupResponseValidator.validate(
                setupResponse,
                data,
                context.getClientId());

        addSubscriptionPayment(data, context.getToken());

        ExtentReportManager.pass(
                "Client Facility Creation Flow completed");
    }

    public static void updateFacilitySubscriptionPayment(
            Map<String, String> data) {

        ExtentReportManager.info(
                "Updating Facility Subscription");

        ClientContext context = initializeClient(data);

        Response facilityResponse = loadFacility(data, context);

        boolean isFreeTrial =
                FacilityValidator.getFreeTrialStatus(
                        facilityResponse,
                        data.get("facility_name"),
                        data.get("facility_type"));

        if (isFreeTrial) {

            data.put("facility1_id",
                    String.valueOf(context.getFacilityId()));

            data.put("cluster_id",
                    String.valueOf(context.getClusterId()));

            addSubscriptionPayment(
                    data,
                    context.getToken());

            ExtentReportManager.pass(
                    "Subscription payment added successfully");
        } else {

            ExtentReportManager.info(
                    "Facility is already subscribed. Payment skipped.");
        }
    }

    // =====================================================
    // PRIVATE METHODS
    // =====================================================

	private static ClientContext initializeClient(
            Map<String, String> data) {

        Response loginResponse = ApiUtilsFactory.login(
                BASE_URL,
                data.get("clientMobileNo"),
                data.get("role"),
                Integer.parseInt(data.get("clientRoleId")));

        LoginValidator.validate(loginResponse, data);

        ClientContext context = new ClientContext();

        String token =
                loginResponse.jsonPath().getString("results.token");

        Integer userId =
                loginResponse.jsonPath().getInt("results.user_id");

        context.setToken(token);
        context.setUserId(userId);

        data.put("token", token);
        data.put("userId", String.valueOf(userId));

        Response signUpResponse =
                ApiUtilsFactory.verifySignUp(
                        BASE_URL,
                        userId,
                        data.get("clientMobileNo"),
                        null);

        ClientSignupExistingValidator.validate(
                signUpResponse,
                data.get("clientMobileNo"));

        Response userResponse =
                ApiUtilsFactory.getUserId(
                        BASE_URL,
                        token,
                        String.valueOf(userId));

        Integer clientId =
                userResponse.jsonPath().getInt("results.client.value");

        context.setClientId(clientId);

        data.put("client_id",
                String.valueOf(clientId));

        ClientUserResponseValidator.validate(
                userResponse,
                data.get("clientMobileNo"),
                Boolean.parseBoolean(
                        data.get("isOnboardComplete")));

        return context;
    }

    private static Response loadFacility(
            Map<String, String> data,
            ClientContext context) {

        Response facilityResponse =
                ApiUtilsFactory.getFacilityApi(
                        BASE_URL,
                        context.getToken(),
                        context.getClientId());

        Map<String, Object> facility =
                FacilityValidator.getFacilityByNameAndType(
                        facilityResponse,
                        data.get("facility_name"),
                        data.get("facility_type"));

        context.setFacilityId(
                ((Number) facility.get("id")).intValue());

        context.setClusterId(
                ((Number) facility.get("cluster_id")).intValue());

        return facilityResponse;
    }

    private static void addSubscriptionPayment(
            Map<String, String> data,
            String token) {

        Response paymentResponse =
                ApiUtilsFactory.addPayment(
                        BASE_URL,
                        data,
                        token);

        AddSubscriptionValidator.validate(
                paymentResponse,
                data);
    }
}
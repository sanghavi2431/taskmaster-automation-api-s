package core;

import enums.UserRole;
import auth.TokenManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class SpecBuilder {

    public static RequestSpecification getBaseSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigLoader.get("base.url"))
                .addHeader("Content-Type", "application/json")
                .build();
    }

    public static RequestSpecification getRequestSpec(UserRole role) {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigLoader.get("base.url"))
                .addHeader("Content-Type", "application/json")
                .addHeader("accept-language", "en")
                .addHeader("x-woloo-token", TokenManager.getToken(role))
                .build();
    }
}
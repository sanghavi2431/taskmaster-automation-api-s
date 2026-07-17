package httpClients;

import java.util.Map;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public final class ApiClient {

	private static final String CLIENT_API_KEY = "k45GQj8FtKt0NR074UfFyvCEPAfJBzxY";

	private static final String IOT_API_KEY = "eHDgroph0FZW7zMAkByPXrZykkE69SlH";

	private static final String DEFAULT_LANGUAGE = "en";

	private final String baseUrl;

	public ApiClient(String baseUrl) {
		this.baseUrl = baseUrl;
	}

	// =====================================================
	// BASE REQUEST
	// =====================================================

	private RequestSpecification baseRequest() {

		return RestAssured.given()
				.spec(new RequestSpecBuilder().setBaseUri(baseUrl).setContentType(ContentType.JSON).build());
	}

	// =====================================================
	// AUTH REQUESTS
	// =====================================================

	private RequestSpecification tokenRequest(String token) {

		return tokenRequest(token, DEFAULT_LANGUAGE);
	}

	private RequestSpecification tokenRequest(String token, String language) {

		return baseRequest().header("x-woloo-token", token).header("accept-language", language);
	}

	private RequestSpecification apiKeyRequest(String apiKey) {

		return baseRequest().header("x-api-key", apiKey);
	}

	// =====================================================
	// EXECUTION HELPERS
	// =====================================================

	private Response extract(Response response) {

		return response.then().extract().response();
	}

	// =====================================================
	// CLIENT AUTH
	// =====================================================

	public Response postWithClientAuth(String endpoint, String body) {

		return extract(apiKeyRequest(CLIENT_API_KEY).body(body).post(endpoint));
	}

	// =====================================================
	// IOT AUTH
	// =====================================================

	public Response postWithIOT(String endpoint, String body) {

		return extract(apiKeyRequest(IOT_API_KEY).body(body).post(endpoint));
	}

	// =====================================================
	// POST
	// =====================================================

	public Response postClient(String token, String endpoint, String body) {

		return extract(tokenRequest(token).body(body).post(endpoint));
	}

	public Response postUser(String token, String endpoint, String body, String language) {

		return extract(tokenRequest(token, language).body(body).post(endpoint));
	}

	public Response post(String endpoint, String body) {

		return extract(baseRequest().body(body).post(endpoint));
	}

	// =====================================================
	// GET
	// =====================================================

	public Response getClient(String token, Map<String, Object> queryParams, String endpoint) {

		return extract(tokenRequest(token).queryParams(queryParams).get(endpoint));
	}

	public Response getClientWithoutParams(String token, String endpoint) {

		return extract(tokenRequest(token).get(endpoint));
	}

	public Response getUser(String token, String language, Map<String, Object> queryParams, String endpoint) {

		return extract(tokenRequest(token, language).queryParams(queryParams).get(endpoint));
	}

	public Response getUserWithoutParams(String token, String endpoint, String language) {

		return extract(tokenRequest(token, language).get(endpoint));
	}

	// =====================================================
	// PATCH
	// =====================================================

	public Response patch(String token, String endpoint, String body) {

		return extract(tokenRequest(token).body(body).patch(endpoint));
	}

	// =====================================================
	// PUT
	// =====================================================

	public Response put(String token, String endpoint, String body) {

		return extract(tokenRequest(token).body(body).put(endpoint));
	}
}
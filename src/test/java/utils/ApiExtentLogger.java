package utils;

import io.restassured.response.Response;

public class ApiExtentLogger {

	private ApiExtentLogger() {
	}

	/* ================= REQUEST ================= */

	public static void logRequest(String endpoint, String method, String headers, String requestBody) {

		String requestLog =

				"<b>ENDPOINT:</b> " + endpoint + "<br>" + "<b>METHOD:</b> " + method + "<br><br>" +

						"<b>HEADERS:</b>" + "<pre>" + headers + "</pre><br>" +

						"<b>REQUEST BODY:</b>" + "<pre>" + requestBody + "</pre>";

		ExtentReportManager.info(requestLog);
	}

	/* ================= RESPONSE ================= */

	public static void logResponse(Response response) {

		String responseLog =

				"<b>STATUS CODE:</b> " + response.getStatusCode() + "<br><br>" +

						"<b>RESPONSE TIME:</b> " + response.time() + " ms<br><br>" +

						"<b>RESPONSE BODY:</b>" + "<pre>" + response.getBody().asPrettyString() + "</pre>";

		ExtentReportManager.info(responseLog);
	}
}
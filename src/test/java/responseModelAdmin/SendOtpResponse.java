package responseModelAdmin;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SendOtpResponse {

	@JsonProperty("results")
	private Results results;

	@JsonProperty("success")
	private boolean success;

	// ===== GETTERS =====

	public boolean isSuccess() {
		return success;
	}

	public Results getResults() {
		return results;
	}

	// ===== SETTERS =====

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public void setResults(Results results) {
		this.results = results;
	}

	// ===== INNER CLASS =====

	public static class Results {

		@JsonProperty("request_id")
		private String request_id;

		// ===== GETTERS =====

		public String getRequest_id() {
			return request_id;
		}

		// ===== SETTERS =====

		public void setRequest_id(String request_id) {
			this.request_id = request_id;
		}
	}
}
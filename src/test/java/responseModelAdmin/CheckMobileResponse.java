package responseModelAdmin;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CheckMobileResponse {

	@JsonProperty("results")
	private Results results;

	@JsonProperty("success")
	private boolean success;

	// =========================================
	// RESULTS
	// =========================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Results {

		@JsonProperty("available")
		private Boolean available;

		@JsonProperty("message")
		private String message;

		public Boolean getAvailable() {
			return available;
		}

		public void setAvailable(Boolean available) {

			this.available = available;
		}

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {

			this.message = message;
		}
	}

	// =========================================
	// ROOT GETTERS & SETTERS
	// =========================================

	public Results getResults() {
		return results;
	}

	public void setResults(Results results) {

		this.results = results;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {

		this.success = success;
	}
}
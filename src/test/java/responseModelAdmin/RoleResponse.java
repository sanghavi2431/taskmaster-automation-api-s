package responseModelAdmin;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RoleResponse {

	@JsonProperty("results")
	private Results results;

	@JsonProperty("success")
	private boolean success;

	// ===== GETTERS =====

	public Results getResults() {
		return results;
	}

	public boolean isSuccess() {
		return success;
	}

	// ===== SETTERS =====

	public void setResults(Results results) {
		this.results = results;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	// ===== INNER CLASS =====

	public static class Results {

		@JsonProperty("role")
		private String role;

		// ===== GETTERS =====

		public String getRole() {
			return role;
		}

		// ===== SETTERS =====

		public void setRole(String role) {
			this.role = role;
		}
	}
}
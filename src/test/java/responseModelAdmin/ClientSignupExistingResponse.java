package responseModelAdmin;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ClientSignupExistingResponse {

	@JsonProperty("results")
	private Results results;

	@JsonProperty("success")
	private Boolean success;

	// =========================================
	// RESULTS
	// =========================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Results {

		@JsonProperty("id")
		private Integer id;

		@JsonProperty("client_type_id")
		private Integer clientTypeId;

		@JsonProperty("client_name")
		private String clientName;

		@JsonProperty("status")
		private Boolean status;

		@JsonProperty("created_at")
		private String createdAt;

		@JsonProperty("updated_at")
		private String updatedAt;

		@JsonProperty("client_user_id")
		private Integer clientUserId;

		@JsonProperty("plan_id")
		private Integer planId;

		@JsonProperty("expiry_date")
		private String expiryDate;

		@JsonProperty("checkpoint")
		private Map<String, Boolean> checkpoint;

		@JsonProperty("email")
		private String email;

		@JsonProperty("mobile")
		private String mobile;

		@JsonProperty("org_name")
		private String orgName;

		@JsonProperty("woloo_points")
		private Integer wolooPoints;

		@JsonProperty("requires_task_image")
		private Boolean requiresTaskImage;

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public Integer getClientTypeId() {
			return clientTypeId;
		}

		public void setClientTypeId(Integer clientTypeId) {
			this.clientTypeId = clientTypeId;
		}

		public String getClientName() {
			return clientName;
		}

		public void setClientName(String clientName) {
			this.clientName = clientName;
		}

		public Boolean getStatus() {
			return status;
		}

		public void setStatus(Boolean status) {
			this.status = status;
		}

		public String getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(String createdAt) {
			this.createdAt = createdAt;
		}

		public String getUpdatedAt() {
			return updatedAt;
		}

		public void setUpdatedAt(String updatedAt) {
			this.updatedAt = updatedAt;
		}

		public Integer getClientUserId() {
			return clientUserId;
		}

		public void setClientUserId(Integer clientUserId) {
			this.clientUserId = clientUserId;
		}

		public Integer getPlanId() {
			return planId;
		}

		public void setPlanId(Integer planId) {
			this.planId = planId;
		}

		public String getExpiryDate() {
			return expiryDate;
		}

		public void setExpiryDate(String expiryDate) {
			this.expiryDate = expiryDate;
		}

		public Map<String, Boolean> getCheckpoint() {
			return checkpoint;
		}

		public void setCheckpoint(Map<String, Boolean> checkpoint) {

			this.checkpoint = checkpoint;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getMobile() {
			return mobile;
		}

		public void setMobile(String mobile) {
			this.mobile = mobile;
		}

		public String getOrgName() {
			return orgName;
		}

		public void setOrgName(String orgName) {
			this.orgName = orgName;
		}

		public Integer getWolooPoints() {
			return wolooPoints;
		}

		public void setWolooPoints(Integer wolooPoints) {
			this.wolooPoints = wolooPoints;
		}

		public Boolean getRequiresTaskImage() {
			return requiresTaskImage;
		}

		public void setRequiresTaskImage(Boolean requiresTaskImage) {

			this.requiresTaskImage = requiresTaskImage;
		}
	}

	// =========================================
	// ROOT
	// =========================================

	public Results getResults() {
		return results;
	}

	public void setResults(Results results) {
		this.results = results;
	}

	public Boolean getSuccess() {
		return success;
	}

	public void setSuccess(Boolean success) {
		this.success = success;
	}
}
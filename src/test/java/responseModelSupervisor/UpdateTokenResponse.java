package responseModelSupervisor;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateTokenResponse {

	@JsonProperty("results")
	private List<Result> results;

	@JsonProperty("success")
	private Boolean success;

	// =====================================================

	public List<Result> getResults() {
		return results;
	}

	public void setResults(List<Result> results) {
		this.results = results;
	}

	public Boolean getSuccess() {
		return success;
	}

	public void setSuccess(Boolean success) {
		this.success = success;
	}

	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Result {

		@JsonProperty("id")
		private Integer id;

		@JsonProperty("name")
		private String name;

		@JsonProperty("start_time")
		private String startTime;

		@JsonProperty("end_time")
		private String endTime;

		@JsonProperty("gender")
		private String gender;

		@JsonProperty("mobile")
		private String mobile;

		@JsonProperty("status")
		private Boolean status;

		@JsonProperty("role_id")
		private Integer roleId;

		@JsonProperty("address")
		private String address;

		@JsonProperty("city")
		private String city;

		@JsonProperty("documents")
		private Object documents;

		@JsonProperty("email")
		private String email;

		@JsonProperty("client")
		private Object client;

		@JsonProperty("fcm_token")
		private String fcmToken;

		@JsonProperty("client_id")
		private Integer clientId;

		@JsonProperty("password")
		private String password;

		@JsonProperty("rolesaccess")
		private Object rolesaccess;

		@JsonProperty("permissions")
		private Object permissions;

		@JsonProperty("profile_image")
		private Object profileImage;

		@JsonProperty("language_codes")
		private List<String> languageCodes;

		// =====================================================

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getStartTime() {
			return startTime;
		}

		public void setStartTime(String startTime) {
			this.startTime = startTime;
		}

		public String getEndTime() {
			return endTime;
		}

		public void setEndTime(String endTime) {
			this.endTime = endTime;
		}

		public String getGender() {
			return gender;
		}

		public void setGender(String gender) {
			this.gender = gender;
		}

		public String getMobile() {
			return mobile;
		}

		public void setMobile(String mobile) {
			this.mobile = mobile;
		}

		public Boolean getStatus() {
			return status;
		}

		public void setStatus(Boolean status) {
			this.status = status;
		}

		public Integer getRoleId() {
			return roleId;
		}

		public void setRoleId(Integer roleId) {
			this.roleId = roleId;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public String getCity() {
			return city;
		}

		public void setCity(String city) {
			this.city = city;
		}

		public Object getDocuments() {
			return documents;
		}

		public void setDocuments(Object documents) {
			this.documents = documents;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public Object getClient() {
			return client;
		}

		public void setClient(Object client) {
			this.client = client;
		}

		public String getFcmToken() {
			return fcmToken;
		}

		public void setFcmToken(String fcmToken) {
			this.fcmToken = fcmToken;
		}

		public Integer getClientId() {
			return clientId;
		}

		public void setClientId(Integer clientId) {
			this.clientId = clientId;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public Object getRolesaccess() {
			return rolesaccess;
		}

		public void setRolesaccess(Object rolesaccess) {
			this.rolesaccess = rolesaccess;
		}

		public Object getPermissions() {
			return permissions;
		}

		public void setPermissions(Object permissions) {
			this.permissions = permissions;
		}

		public Object getProfileImage() {
			return profileImage;
		}

		public void setProfileImage(Object profileImage) {
			this.profileImage = profileImage;
		}

		public List<String> getLanguageCodes() {
			return languageCodes;
		}

		public void setLanguageCodes(List<String> languageCodes) {
			this.languageCodes = languageCodes;
		}
	}
}

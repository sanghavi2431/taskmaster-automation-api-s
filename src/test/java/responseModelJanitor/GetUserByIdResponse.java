package responseModelJanitor;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GetUserByIdResponse {

	@JsonProperty("results")
	private Results results;

	@JsonProperty("success")
	private Boolean success;

	// =====================================================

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

	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Results {

		@JsonProperty("start_time")
		private String startTime;

		@JsonProperty("end_time")
		private String endTime;

		@JsonProperty("gender")
		private LabelValueInteger gender;

		@JsonProperty("mobile")
		private String mobile;

		@JsonProperty("address")
		private String address;

		@JsonProperty("city")
		private String city;

		@JsonProperty("profile_image")
		private String profileImage;

		@JsonProperty("status")
		private LabelValueBoolean status;

		@JsonProperty("role_id")
		private Integer roleId;

		@JsonProperty("email")
		private String email;

		@JsonProperty("client_id")
		private Integer clientId;

		@JsonProperty("language_codes")
		private List<String> languageCodes;

		@JsonProperty("client_name")
		private LabelValueInteger clientName;

		@JsonProperty("first_name")
		private String firstName;

		@JsonProperty("last_name")
		private String lastName;

		@JsonProperty("pan_image")
		private String panImage;

		@JsonProperty("aadhar_image")
		private String aadharImage;

		@JsonProperty("wish_certificate_image")
		private String wishCertificateImage;

		@JsonProperty("cluster")
		private List<Cluster> cluster;

		@JsonProperty("base_url")
		private String baseUrl;

		// =================================================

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

		public LabelValueInteger getGender() {
			return gender;
		}

		public void setGender(LabelValueInteger gender) {
			this.gender = gender;
		}

		public String getMobile() {
			return mobile;
		}

		public void setMobile(String mobile) {
			this.mobile = mobile;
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

		public String getProfileImage() {
			return profileImage;
		}

		public void setProfileImage(String profileImage) {
			this.profileImage = profileImage;
		}

		public LabelValueBoolean getStatus() {
			return status;
		}

		public void setStatus(LabelValueBoolean status) {
			this.status = status;
		}

		public Integer getRoleId() {
			return roleId;
		}

		public void setRoleId(Integer roleId) {
			this.roleId = roleId;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public Integer getClientId() {
			return clientId;
		}

		public void setClientId(Integer clientId) {
			this.clientId = clientId;
		}

		public List<String> getLanguageCodes() {
			return languageCodes;
		}

		public void setLanguageCodes(List<String> languageCodes) {
			this.languageCodes = languageCodes;
		}

		public LabelValueInteger getClientName() {
			return clientName;
		}

		public void setClientName(LabelValueInteger clientName) {
			this.clientName = clientName;
		}

		public String getFirstName() {
			return firstName;
		}

		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}

		public String getLastName() {
			return lastName;
		}

		public void setLastName(String lastName) {
			this.lastName = lastName;
		}

		public String getPanImage() {
			return panImage;
		}

		public void setPanImage(String panImage) {
			this.panImage = panImage;
		}

		public String getAadharImage() {
			return aadharImage;
		}

		public void setAadharImage(String aadharImage) {
			this.aadharImage = aadharImage;
		}

		public String getWishCertificateImage() {
			return wishCertificateImage;
		}

		public void setWishCertificateImage(String wishCertificateImage) {
			this.wishCertificateImage = wishCertificateImage;
		}

		public List<Cluster> getCluster() {
			return cluster;
		}

		public void setCluster(List<Cluster> cluster) {
			this.cluster = cluster;
		}

		public String getBaseUrl() {
			return baseUrl;
		}

		public void setBaseUrl(String baseUrl) {
			this.baseUrl = baseUrl;
		}
	}

	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class LabelValueInteger {

		@JsonProperty("label")
		private String label;

		@JsonProperty("value")
		private Integer value;

		public String getLabel() {
			return label;
		}

		public void setLabel(String label) {
			this.label = label;
		}

		public Integer getValue() {
			return value;
		}

		public void setValue(Integer value) {
			this.value = value;
		}
	}

	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class LabelValueBoolean {

		@JsonProperty("label")
		private String label;

		@JsonProperty("value")
		private Boolean value;

		public String getLabel() {
			return label;
		}

		public void setLabel(String label) {
			this.label = label;
		}

		public Boolean getValue() {
			return value;
		}

		public void setValue(Boolean value) {
			this.value = value;
		}
	}

	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Cluster {

		@JsonProperty("value")
		private Integer value;

		@JsonProperty("label")
		private String label;

		public Integer getValue() {
			return value;
		}

		public void setValue(Integer value) {
			this.value = value;
		}

		public String getLabel() {
			return label;
		}

		public void setLabel(String label) {
			this.label = label;
		}
	}
}

package responseModelAdmin;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class FacilityTypeResponse {

	@JsonProperty("results")
	private List<FacilityType> results;

	@JsonProperty("success")
	private boolean success;

	// =========================================
	// FACILITY TYPE
	// =========================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class FacilityType {

		@JsonProperty("type_name")
		private String typeName;

		@JsonProperty("image_url")
		private String imageUrl;

		@JsonProperty("source")
		private String source;

		public String getTypeName() {
			return typeName;
		}

		public void setTypeName(String typeName) {
			this.typeName = typeName;
		}

		public String getImageUrl() {
			return imageUrl;
		}

		public void setImageUrl(String imageUrl) {
			this.imageUrl = imageUrl;
		}

		public String getSource() {
			return source;
		}

		public void setSource(String source) {
			this.source = source;
		}
	}

	// =========================================
	// ROOT GETTERS & SETTERS
	// =========================================

	public List<FacilityType> getResults() {
		return results;
	}

	public void setResults(List<FacilityType> results) {
		this.results = results;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}
}
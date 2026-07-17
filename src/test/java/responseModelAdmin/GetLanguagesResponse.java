package responseModelAdmin;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GetLanguagesResponse {

	@JsonProperty("results")
	private List<Language> results;

	@JsonProperty("success")
	private boolean success;

	// =========================================
	// LANGUAGE
	// =========================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Language {

		@JsonProperty("language_code")
		private String languageCode;

		@JsonProperty("language_name_en")
		private String languageNameEn;

		@JsonProperty("language_name_native")
		private String languageNameNative;

		public String getLanguageCode() {
			return languageCode;
		}

		public void setLanguageCode(String languageCode) {

			this.languageCode = languageCode;
		}

		public String getLanguageNameEn() {
			return languageNameEn;
		}

		public void setLanguageNameEn(String languageNameEn) {

			this.languageNameEn = languageNameEn;
		}

		public String getLanguageNameNative() {
			return languageNameNative;
		}

		public void setLanguageNameNative(String languageNameNative) {

			this.languageNameNative = languageNameNative;
		}
	}

	// =========================================
	// ROOT GETTERS & SETTERS
	// =========================================

	public List<Language> getResults() {
		return results;
	}

	public void setResults(List<Language> results) {

		this.results = results;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {

		this.success = success;
	}
}
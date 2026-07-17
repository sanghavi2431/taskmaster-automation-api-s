package responseModelJanitor;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SubmitTaskResponse {

    @JsonProperty("results")
    private String results;

    @JsonProperty("success")
    private Boolean success;

    // ==========================================

    public String getResults() {
        return results;
    }

    public void setResults(String results) {
        this.results = results;
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }
}

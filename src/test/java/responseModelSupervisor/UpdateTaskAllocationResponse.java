package responseModelSupervisor;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateTaskAllocationResponse {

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

        @JsonProperty("message")
        private String message;

        // =====================================================

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}

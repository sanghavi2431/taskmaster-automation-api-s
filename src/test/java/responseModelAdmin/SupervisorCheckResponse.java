package responseModelAdmin;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SupervisorCheckResponse {

    @JsonProperty("results")
    private Results results;

    @JsonProperty("success")
    private boolean success;

    // =========================================
    // RESULTS
    // =========================================

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Results {

        @JsonProperty("isClientSupervisor")
        private Boolean isClientSupervisor;

        public Boolean getIsClientSupervisor() {
            return isClientSupervisor;
        }

        public void setIsClientSupervisor(
                Boolean isClientSupervisor) {

            this.isClientSupervisor =
                    isClientSupervisor;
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
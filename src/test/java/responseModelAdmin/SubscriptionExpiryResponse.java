package responseModelAdmin;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SubscriptionExpiryResponse {

    @JsonProperty("results")
    private Results results;

    @JsonProperty("success")
    private boolean success;

    // =========================================
    // RESULTS
    // =========================================

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Results {

        @JsonProperty("client_id")
        private Integer clientId;

        @JsonProperty("expiry_date")
        private String expiryDate;

        @JsonProperty("plan_id")
        private Integer planId;

        @JsonProperty("facilities")
        private List<Facility> facilities;

        public Integer getClientId() {
            return clientId;
        }

        public void setClientId(Integer clientId) {
            this.clientId = clientId;
        }

        public String getExpiryDate() {
            return expiryDate;
        }

        public void setExpiryDate(String expiryDate) {
            this.expiryDate = expiryDate;
        }

        public Integer getPlanId() {
            return planId;
        }

        public void setPlanId(Integer planId) {
            this.planId = planId;
        }

        public List<Facility> getFacilities() {
            return facilities;
        }

        public void setFacilities(
                List<Facility> facilities) {

            this.facilities = facilities;
        }
    }

    // =========================================
    // FACILITY
    // =========================================

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Facility {

        @JsonProperty("id")
        private Integer id;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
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

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}
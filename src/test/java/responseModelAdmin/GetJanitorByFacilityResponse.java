package responseModelAdmin;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GetJanitorByFacilityResponse {

    @JsonProperty("results")
    private List<Janitor> results;

    @JsonProperty("success")
    private boolean success;

    // =========================================
    // JANITOR
    // =========================================

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Janitor {

        @JsonProperty("client_id")
        private Integer clientId;

        @JsonProperty("facility_id")
        private Integer facilityId;

        @JsonProperty("janitor_id")
        private Integer janitorId;

        @JsonProperty("janitor_name")
        private String janitorName;

        public Integer getClientId() {
            return clientId;
        }

        public void setClientId(Integer clientId) {
            this.clientId = clientId;
        }

        public Integer getFacilityId() {
            return facilityId;
        }

        public void setFacilityId(Integer facilityId) {
            this.facilityId = facilityId;
        }

        public Integer getJanitorId() {
            return janitorId;
        }

        public void setJanitorId(Integer janitorId) {
            this.janitorId = janitorId;
        }

        public String getJanitorName() {
            return janitorName;
        }

        public void setJanitorName(String janitorName) {
            this.janitorName = janitorName;
        }
    }

    // =========================================
    // ROOT
    // =========================================

    public List<Janitor> getResults() {
        return results;
    }

    public void setResults(List<Janitor> results) {
        this.results = results;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}
package responseModelSupervisor;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class FacilityListByClusterIdResponse {

    @JsonProperty("results")
    private List<FacilityData> results;

    @JsonProperty("success")
    private Boolean success;

    // =====================================================

    public List<FacilityData> getResults() {
        return results;
    }

    public void setResults(List<FacilityData> results) {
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
    public static class FacilityData {

        @JsonProperty("id")
        private Integer id;

        @JsonProperty("facility_name")
        private String facilityName;

        // =====================================================

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getFacilityName() {
            return facilityName;
        }

        public void setFacilityName(String facilityName) {
            this.facilityName = facilityName;
        }
    }
}

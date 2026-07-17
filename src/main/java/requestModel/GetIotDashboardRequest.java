package requestModel;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetIotDashboardRequest {

    @JsonProperty("facility_id")
    private Integer facilityId;

    @JsonProperty("type")
    private String type;

    // =========================================
    // GETTERS & SETTERS
    // =========================================

    public Integer getFacilityId() {
        return facilityId;
    }

    public void setFacilityId(
            Integer facilityId) {

        this.facilityId = facilityId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
package requestModel;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class JanitorTaskDashboardRequest {

    @JsonProperty("type")
    private String type;

    @JsonProperty("janitor_id")
    private String janitorId;

    // =====================================================
    // GETTERS & SETTERS
    // =====================================================

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getJanitorId() {
        return janitorId;
    }

    public void setJanitorId(String janitorId) {
        this.janitorId = janitorId;
    }
}

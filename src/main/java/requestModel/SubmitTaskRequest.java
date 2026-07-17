package requestModel;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SubmitTaskRequest {

    @JsonProperty("allocation_id")
    private String allocationId;

    @JsonProperty("data")
    private List<TaskData> data;

    // ==========================================

    public String getAllocationId() {
        return allocationId;
    }

    public void setAllocationId(String allocationId) {
        this.allocationId = allocationId;
    }

    public List<TaskData> getData() {
        return data;
    }

    public void setData(List<TaskData> data) {
        this.data = data;
    }
   
}
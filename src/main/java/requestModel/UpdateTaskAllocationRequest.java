package requestModel;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateTaskAllocationRequest {

    @JsonProperty("id")
    private String id;

    @JsonProperty("janitor_id")
    private Integer janitorId;

    @JsonProperty("start_time")
    private String startTime;

    @JsonProperty("end_time")
    private String endTime;

    @JsonProperty("Assign")
    private Boolean assign;

    @JsonProperty("Reassign")
    private Boolean reassign;

    @JsonProperty("task_template_id")
    private Integer taskTemplateId;

    // =====================================================

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getJanitorId() {
        return janitorId;
    }

    public void setJanitorId(Integer janitorId) {
        this.janitorId = janitorId;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public Boolean getAssign() {
        return assign;
    }

    public void setAssign(Boolean assign) {
        this.assign = assign;
    }

    public Boolean getReassign() {
        return reassign;
    }

    public void setReassign(Boolean reassign) {
        this.reassign = reassign;
    }

    public Integer getTaskTemplateId() {
        return taskTemplateId;
    }

    public void setTaskTemplateId(Integer taskTemplateId) {
        this.taskTemplateId = taskTemplateId;
    }
}
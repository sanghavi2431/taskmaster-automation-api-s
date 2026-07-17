package requestModel;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClientFullSetupTaskRequest {

    @JsonProperty("isFacilityCreation")
    private Boolean isFacilityCreation;

    @JsonProperty("client_id")
    private Integer clientId;

    @JsonProperty("location")
    private String location;

    @JsonProperty("facility_name")
    private String facilityName;

    @JsonProperty("facility_type")
    private String facilityType;

    @JsonProperty("isSupervisorCreation")
    private Boolean isSupervisorCreation;

    @JsonProperty("isJanitorCreation")
    private Boolean isJanitorCreation;

    @JsonProperty("isTaskCreation")
    private Boolean isTaskCreation;

    @JsonProperty("cluster_id")
    private Integer clusterId;

    @JsonProperty("facility_id")
    private Integer facilityId;

    @JsonProperty("supervisor")
    private Supervisor supervisor;

    @JsonProperty("template")
    private Template template;

    // =========================================
    // SUPERVISOR
    // =========================================

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Supervisor {

        @JsonProperty("role_id")
        private Integer roleId;

        @JsonProperty("first_name")
        private String firstName;

        @JsonProperty("mobile")
        private Integer mobile;

        @JsonProperty("gender")
        private String gender;

        @JsonProperty("isSelfAssign")
        private Boolean isSelfAssign;

        public Integer getRoleId() {
            return roleId;
        }

        public void setRoleId(Integer roleId) {
            this.roleId = roleId;
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public Integer getMobile() {
            return mobile;
        }

        public void setMobile(Integer mobile) {
            this.mobile = mobile;
        }

        public String getGender() {
            return gender;
        }

        public void setGender(String gender) {
            this.gender = gender;
        }

        public Boolean getIsSelfAssign() {
            return isSelfAssign;
        }

        public void setIsSelfAssign(Boolean isSelfAssign) {
            this.isSelfAssign = isSelfAssign;
        }
    }

    // =========================================
    // TEMPLATE
    // =========================================

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Template {

        @JsonProperty("janitors")
        private List<Janitor> janitors;

        @JsonProperty("tasks")
        private List<Task> tasks;

        @JsonProperty("assignments")
        private List<Assignment> assignments;

        @JsonProperty("shift_time")
        private String shiftTime;

        @JsonProperty("facility_ref")
        private String facilityRef;

        public List<Janitor> getJanitors() {
            return janitors;
        }

        public void setJanitors(List<Janitor> janitors) {
            this.janitors = janitors;
        }

        public List<Task> getTasks() {
            return tasks;
        }

        public void setTasks(List<Task> tasks) {
            this.tasks = tasks;
        }

        public List<Assignment> getAssignments() {
            return assignments;
        }

        public void setAssignments(
                List<Assignment> assignments) {

            this.assignments = assignments;
        }

        public String getShiftTime() {
            return shiftTime;
        }

        public void setShiftTime(String shiftTime) {
            this.shiftTime = shiftTime;
        }

        public String getFacilityRef() {
            return facilityRef;
        }

        public void setFacilityRef(String facilityRef) {
            this.facilityRef = facilityRef;
        }
    }

    // =========================================
    // JANITOR
    // =========================================

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Janitor {

        @JsonProperty("temp_id")
        private String tempId;

        @JsonProperty("type")
        private String type;

        @JsonProperty("janitor_id")
        private Integer janitorId;

        @JsonProperty("data")
        private JanitorData data;

        public String getTempId() {
            return tempId;
        }

        public void setTempId(String tempId) {
            this.tempId = tempId;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Integer getJanitorId() {
            return janitorId;
        }

        public void setJanitorId(Integer janitorId) {
            this.janitorId = janitorId;
        }

        public JanitorData getData() {
            return data;
        }

        public void setData(JanitorData data) {
            this.data = data;
        }
    }

    // =========================================
    // JANITOR DATA
    // =========================================

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class JanitorData {

        @JsonProperty("first_name")
        private String firstName;

        @JsonProperty("mobile")
        private String mobile;

        @JsonProperty("gender")
        private String gender;

        @JsonProperty("language_codes")
        private List<String> languageCodes;

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public String getGender() {
            return gender;
        }

        public void setGender(String gender) {
            this.gender = gender;
        }

        public List<String> getLanguageCodes() {
            return languageCodes;
        }

        public void setLanguageCodes(
                List<String> languageCodes) {

            this.languageCodes = languageCodes;
        }
    }

    // =========================================
    // TASK
    // =========================================

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Task {

        @JsonProperty("template_id")
        private String templateId;

        @JsonProperty("task_ids")
        private List<Integer> taskIds;

        @JsonProperty("days")
        private List<String> days;

        @JsonProperty("start_time")
        private String startTime;

        @JsonProperty("end_time")
        private String endTime;

        @JsonProperty("estimated_time")
        private String estimatedTime;

        public String getTemplateId() {
            return templateId;
        }

        public void setTemplateId(String templateId) {
            this.templateId = templateId;
        }

        public List<Integer> getTaskIds() {
            return taskIds;
        }

        public void setTaskIds(List<Integer> taskIds) {
            this.taskIds = taskIds;
        }

        public List<String> getDays() {
            return days;
        }

        public void setDays(List<String> days) {
            this.days = days;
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

        public String getEstimatedTime() {
            return estimatedTime;
        }

        public void setEstimatedTime(String estimatedTime) {
            this.estimatedTime = estimatedTime;
        }
    }

    // =========================================
    // ASSIGNMENT
    // =========================================

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Assignment {

        @JsonProperty("janitor_ref")
        private String janitorRef;

        @JsonProperty("template_ref")
        private List<String> templateRef;

        public String getJanitorRef() {
            return janitorRef;
        }

        public void setJanitorRef(String janitorRef) {
            this.janitorRef = janitorRef;
        }

        public List<String> getTemplateRef() {
            return templateRef;
        }

        public void setTemplateRef(
                List<String> templateRef) {

            this.templateRef = templateRef;
        }
    }

    // =========================================
    // ROOT GETTERS & SETTERS
    // =========================================

    public Boolean getIsFacilityCreation() {
        return isFacilityCreation;
    }

    public void setIsFacilityCreation(
            Boolean isFacilityCreation) {

        this.isFacilityCreation = isFacilityCreation;
    }

    public Integer getClientId() {
        return clientId;
    }

    public void setClientId(Integer clientId) {
        this.clientId = clientId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getFacilityName() {
        return facilityName;
    }

    public void setFacilityName(String facilityName) {
        this.facilityName = facilityName;
    }

    public String getFacilityType() {
        return facilityType;
    }

    public void setFacilityType(String facilityType) {
        this.facilityType = facilityType;
    }

    public Boolean getIsSupervisorCreation() {
        return isSupervisorCreation;
    }

    public void setIsSupervisorCreation(
            Boolean isSupervisorCreation) {

        this.isSupervisorCreation =
                isSupervisorCreation;
    }

    public Boolean getIsJanitorCreation() {
        return isJanitorCreation;
    }

    public void setIsJanitorCreation(
            Boolean isJanitorCreation) {

        this.isJanitorCreation = isJanitorCreation;
    }

    public Boolean getIsTaskCreation() {
        return isTaskCreation;
    }

    public void setIsTaskCreation(
            Boolean isTaskCreation) {

        this.isTaskCreation = isTaskCreation;
    }

    public Integer getClusterId() {
        return clusterId;
    }

    public void setClusterId(Integer clusterId) {
        this.clusterId = clusterId;
    }

    public Integer getFacilityId() {
        return facilityId;
    }

    public void setFacilityId(Integer facilityId) {
        this.facilityId = facilityId;
    }

    public Supervisor getSupervisor() {
        return supervisor;
    }

    public void setSupervisor(Supervisor supervisor) {
        this.supervisor = supervisor;
    }

    public Template getTemplate() {
        return template;
    }

    public void setTemplate(Template template) {
        this.template = template;
    }
}
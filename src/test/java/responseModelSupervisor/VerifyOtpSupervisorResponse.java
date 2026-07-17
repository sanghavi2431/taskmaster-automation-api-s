package responseModelSupervisor;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class VerifyOtpSupervisorResponse {

    @JsonProperty("results")
    private Results results;

    @JsonProperty("success")
    private Boolean success;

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

        @JsonProperty("id")
        private Integer id;

        @JsonProperty("name")
        private String name;

        @JsonProperty("mobile")
        private String mobile;

        @JsonProperty("role_id")
        private Integer roleId;

        @JsonProperty("email")
        private String email;

        @JsonProperty("client")
        private Object client;

        @JsonProperty("fcm_token")
        private String fcmToken;

        @JsonProperty("client_id")
        private Integer clientId;

        @JsonProperty("client_name")
        private String clientName;

        @JsonProperty("expiry_date")
        private String expiryDate;

        @JsonProperty("plan_id")
        private Integer planId;

        @JsonProperty("checkpoint")
        private Checkpoint checkpoint;

        @JsonProperty("token")
        private String token;

        @JsonProperty("rolesaccess")
        private List<Object> rolesaccess;

        @JsonProperty("permissions")
        private List<Object> permissions;

        @JsonProperty("language_codes")
        private List<String> languageCodes;

        // =========================================

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public Integer getRoleId() {
            return roleId;
        }

        public void setRoleId(Integer roleId) {
            this.roleId = roleId;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public Object getClient() {
            return client;
        }

        public void setClient(Object client) {
            this.client = client;
        }

        public String getFcmToken() {
            return fcmToken;
        }

        public void setFcmToken(String fcmToken) {
            this.fcmToken = fcmToken;
        }

        public Integer getClientId() {
            return clientId;
        }

        public void setClientId(Integer clientId) {
            this.clientId = clientId;
        }

        public String getClientName() {
            return clientName;
        }

        public void setClientName(String clientName) {
            this.clientName = clientName;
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

        public Checkpoint getCheckpoint() {
            return checkpoint;
        }

        public void setCheckpoint(Checkpoint checkpoint) {
            this.checkpoint = checkpoint;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }

        public List<Object> getRolesaccess() {
            return rolesaccess;
        }

        public void setRolesaccess(List<Object> rolesaccess) {
            this.rolesaccess = rolesaccess;
        }

        public List<Object> getPermissions() {
            return permissions;
        }

        public void setPermissions(List<Object> permissions) {
            this.permissions = permissions;
        }

        public List<String> getLanguageCodes() {
            return languageCodes;
        }

        public void setLanguageCodes(List<String> languageCodes) {
            this.languageCodes = languageCodes;
        }
    }

    // =====================================================

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Checkpoint {

        @JsonProperty("block")
        private Boolean block;

        @JsonProperty("shift")
        private Boolean shift;

        @JsonProperty("client")
        private Boolean client;

        @JsonProperty("cluster")
        private Boolean cluster;

        @JsonProperty("janitor")
        private Boolean janitor;

        @JsonProperty("facility")
        private Boolean facility;

        @JsonProperty("location")
        private Boolean location;

        @JsonProperty("supervisor")
        private Boolean supervisor;

        @JsonProperty("templateMap")
        private Boolean templateMap;

        @JsonProperty("task_template")
        private Boolean taskTemplate;

        // =========================================

        public Boolean getBlock() {
            return block;
        }

        public void setBlock(Boolean block) {
            this.block = block;
        }

        public Boolean getShift() {
            return shift;
        }

        public void setShift(Boolean shift) {
            this.shift = shift;
        }

        public Boolean getClient() {
            return client;
        }

        public void setClient(Boolean client) {
            this.client = client;
        }

        public Boolean getCluster() {
            return cluster;
        }

        public void setCluster(Boolean cluster) {
            this.cluster = cluster;
        }

        public Boolean getJanitor() {
            return janitor;
        }

        public void setJanitor(Boolean janitor) {
            this.janitor = janitor;
        }

        public Boolean getFacility() {
            return facility;
        }

        public void setFacility(Boolean facility) {
            this.facility = facility;
        }

        public Boolean getLocation() {
            return location;
        }

        public void setLocation(Boolean location) {
            this.location = location;
        }

        public Boolean getSupervisor() {
            return supervisor;
        }

        public void setSupervisor(Boolean supervisor) {
            this.supervisor = supervisor;
        }

        public Boolean getTemplateMap() {
            return templateMap;
        }

        public void setTemplateMap(Boolean templateMap) {
            this.templateMap = templateMap;
        }

        public Boolean getTaskTemplate() {
            return taskTemplate;
        }

        public void setTaskTemplate(Boolean taskTemplate) {
            this.taskTemplate = taskTemplate;
        }
    }
}

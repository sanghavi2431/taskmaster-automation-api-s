package responseModelAdmin;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ClientUserResponse {

    @JsonProperty("results")
    private Results results;

    @JsonProperty("success")
    private boolean success;

    // ================= GETTERS =================

    public boolean isSuccess() {
        return success;
    }

    public Results getResults() {
        return results;
    }

    // ================= SETTERS =================

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setResults(Results results) {
        this.results = results;
    }

    // ======================================================
    // ================= RESULTS CLASS ======================
    // ======================================================

    public static class Results {

        @JsonProperty("client")
        private Client client;

        @JsonProperty("checkpoints")
        private Checkpoints checkpoints;

        @JsonProperty("isOnboardComplete")
        private boolean onboardComplete;

        @JsonProperty("facility_ref")
        private Object facilityRef;

        // ================= GETTERS =================

        public Client getClient() {
            return client;
        }

        public Checkpoints getCheckpoints() {
            return checkpoints;
        }

        public boolean isOnboardComplete() {
            return onboardComplete;
        }

        public Object getFacilityRef() {
            return facilityRef;
        }

        // ================= SETTERS =================

        public void setClient(Client client) {
            this.client = client;
        }

        public void setCheckpoints(Checkpoints checkpoints) {
            this.checkpoints = checkpoints;
        }

        public void setOnboardComplete(boolean onboardComplete) {
            this.onboardComplete = onboardComplete;
        }

        public void setFacilityRef(Object facilityRef) {
            this.facilityRef = facilityRef;
        }
    }

    // ======================================================
    // ================= CLIENT CLASS =======================
    // ======================================================

    public static class Client {

        @JsonProperty("label")
        private String label;

        @JsonProperty("value")
        private Integer value;

        public String getLabel() {
            return label;
        }

        public Integer getValue() {
            return value;
        }

        public void setLabel(String label) {
            this.label = label;
        }

        public void setValue(Integer value) {
            this.value = value;
        }
    }

    // ======================================================
    // ================= CHECKPOINTS CLASS ==================
    // ======================================================

    public static class Checkpoints {

        @JsonProperty("block")
        private boolean block;

        @JsonProperty("shift")
        private boolean shift;

        @JsonProperty("client")
        private boolean client;

        @JsonProperty("cluster")
        private boolean cluster;

        @JsonProperty("janitor")
        private boolean janitor;

        @JsonProperty("facility")
        private boolean facility;

        @JsonProperty("location")
        private boolean location;

        @JsonProperty("supervisor")
        private boolean supervisor;

        @JsonProperty("templateMap")
        private boolean templateMap;

        @JsonProperty("task_template")
        private boolean taskTemplate;

        public boolean isBlock() {
            return block;
        }

        public boolean isShift() {
            return shift;
        }

        public boolean isClient() {
            return client;
        }

        public boolean isCluster() {
            return cluster;
        }

        public boolean isJanitor() {
            return janitor;
        }

        public boolean isFacility() {
            return facility;
        }

        public boolean isLocation() {
            return location;
        }

        public boolean isSupervisor() {
            return supervisor;
        }

        public boolean isTemplateMap() {
            return templateMap;
        }

        public boolean isTaskTemplate() {
            return taskTemplate;
        }

        public void setBlock(boolean block) {
            this.block = block;
        }

        public void setShift(boolean shift) {
            this.shift = shift;
        }

        public void setClient(boolean client) {
            this.client = client;
        }

        public void setCluster(boolean cluster) {
            this.cluster = cluster;
        }

        public void setJanitor(boolean janitor) {
            this.janitor = janitor;
        }

        public void setFacility(boolean facility) {
            this.facility = facility;
        }

        public void setLocation(boolean location) {
            this.location = location;
        }

        public void setSupervisor(boolean supervisor) {
            this.supervisor = supervisor;
        }

        public void setTemplateMap(boolean templateMap) {
            this.templateMap = templateMap;
        }

        public void setTaskTemplate(boolean taskTemplate) {
            this.taskTemplate = taskTemplate;
        }
    }
}
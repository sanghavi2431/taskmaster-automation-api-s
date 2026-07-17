package responseModelAdmin;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GetFacilitiesResponse {

    @JsonProperty("results")
    private Results results;

    @JsonProperty("success")
    private boolean success;

    // =========================================
    // RESULTS
    // =========================================

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Results {

        @JsonProperty("total")
        private Integer total;

        @JsonProperty("facilities")
        private List<Facility> facilities;

        public Integer getTotal() {
            return total;
        }

        public void setTotal(Integer total) {
            this.total = total;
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

        @JsonProperty("block_name")
        private String blockName;

        @JsonProperty("block_id")
        private Integer blockId;

        @JsonProperty("location_name")
        private String locationName;

        @JsonProperty("floor_number")
        private Integer floorNumber;

        @JsonProperty("client_name")
        private String clientName;

        @JsonProperty("facility_name")
        private String facilityName;

        @JsonProperty("facility_type")
        private String facilityType;

        @JsonProperty("description")
        private String description;

        @JsonProperty("shift_ids")
        private Object shiftIds;

        @JsonProperty("wah_score")
        private String wahScore;

        @JsonProperty("status")
        private Boolean status;

        @JsonProperty("no_of_booths")
        private Integer noOfBooths;

        @JsonProperty("created_at")
        private String createdAt;

        @JsonProperty("updated_at")
        private String updatedAt;

        @JsonProperty("cluster_id")
        private Integer clusterId;

        @JsonProperty("shifts")
        private List<Shift> shifts;

        @JsonProperty("subscription_status")
        private String subscriptionStatus;

        @JsonProperty("plan_id")
        private Integer planId;

        @JsonProperty("plan_name")
        private String planName;

        @JsonProperty("isFutureSubscription")
        private Boolean isFutureSubscription;

        @JsonProperty("isFreeTrial")
        private Boolean isFreeTrial;

        @JsonProperty("total")
        private String total;

        // GETTERS & SETTERS

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getBlockName() {
            return blockName;
        }

        public void setBlockName(String blockName) {
            this.blockName = blockName;
        }

        public Integer getBlockId() {
            return blockId;
        }

        public void setBlockId(Integer blockId) {
            this.blockId = blockId;
        }

        public String getLocationName() {
            return locationName;
        }

        public void setLocationName(
                String locationName) {

            this.locationName = locationName;
        }

        public Integer getFloorNumber() {
            return floorNumber;
        }

        public void setFloorNumber(
                Integer floorNumber) {

            this.floorNumber = floorNumber;
        }

        public String getClientName() {
            return clientName;
        }

        public void setClientName(
                String clientName) {

            this.clientName = clientName;
        }

        public String getFacilityName() {
            return facilityName;
        }

        public void setFacilityName(
                String facilityName) {

            this.facilityName = facilityName;
        }

        public String getFacilityType() {
            return facilityType;
        }

        public void setFacilityType(
                String facilityType) {

            this.facilityType = facilityType;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(
                String description) {

            this.description = description;
        }

        public Object getShiftIds() {
            return shiftIds;
        }

        public void setShiftIds(Object shiftIds) {
            this.shiftIds = shiftIds;
        }

        public String getWahScore() {
            return wahScore;
        }

        public void setWahScore(String wahScore) {
            this.wahScore = wahScore;
        }

        public Boolean getStatus() {
            return status;
        }

        public void setStatus(Boolean status) {
            this.status = status;
        }

        public Integer getNoOfBooths() {
            return noOfBooths;
        }

        public void setNoOfBooths(
                Integer noOfBooths) {

            this.noOfBooths = noOfBooths;
        }

        public String getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(
                String createdAt) {

            this.createdAt = createdAt;
        }

        public String getUpdatedAt() {
            return updatedAt;
        }

        public void setUpdatedAt(
                String updatedAt) {

            this.updatedAt = updatedAt;
        }

        public Integer getClusterId() {
            return clusterId;
        }

        public void setClusterId(
                Integer clusterId) {

            this.clusterId = clusterId;
        }

        public List<Shift> getShifts() {
            return shifts;
        }

        public void setShifts(
                List<Shift> shifts) {

            this.shifts = shifts;
        }

        public String getSubscriptionStatus() {
            return subscriptionStatus;
        }

        public void setSubscriptionStatus(
                String subscriptionStatus) {

            this.subscriptionStatus =
                    subscriptionStatus;
        }

        public Integer getPlanId() {
            return planId;
        }

        public void setPlanId(Integer planId) {
            this.planId = planId;
        }

        public String getPlanName() {
            return planName;
        }

        public void setPlanName(
                String planName) {

            this.planName = planName;
        }

        public Boolean getIsFutureSubscription() {
            return isFutureSubscription;
        }

        public void setIsFutureSubscription(
                Boolean isFutureSubscription) {

            this.isFutureSubscription =
                    isFutureSubscription;
        }

        public Boolean getIsFreeTrial() {
            return isFreeTrial;
        }

        public void setIsFreeTrial(
                Boolean isFreeTrial) {

            this.isFreeTrial = isFreeTrial;
        }

        public String getTotal() {
            return total;
        }

        public void setTotal(String total) {
            this.total = total;
        }
    }

    // =========================================
    // SHIFT
    // =========================================

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Shift {

        @JsonProperty("end_time")
        private String endTime;

        @JsonProperty("shift_id")
        private Integer shiftId;

        @JsonProperty("shift_name")
        private String shiftName;

        @JsonProperty("start_time")
        private String startTime;

        public String getEndTime() {
            return endTime;
        }

        public void setEndTime(String endTime) {
            this.endTime = endTime;
        }

        public Integer getShiftId() {
            return shiftId;
        }

        public void setShiftId(Integer shiftId) {
            this.shiftId = shiftId;
        }

        public String getShiftName() {
            return shiftName;
        }

        public void setShiftName(
                String shiftName) {

            this.shiftName = shiftName;
        }

        public String getStartTime() {
            return startTime;
        }

        public void setStartTime(
                String startTime) {

            this.startTime = startTime;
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
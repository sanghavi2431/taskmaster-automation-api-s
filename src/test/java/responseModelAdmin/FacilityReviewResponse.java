package responseModelAdmin;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class FacilityReviewResponse {

    @JsonProperty("results")
    private Results results;

    @JsonProperty("success")
    private Boolean success;

    // =========================================
    // RESULTS
    // =========================================

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Results {

        @JsonProperty("graphData")
        private List<GraphData> graphData;

        @JsonProperty("WAH_SCORE_URL")
        private String wahScoreUrl;

        public List<GraphData> getGraphData() {
            return graphData;
        }

        public void setGraphData(
                List<GraphData> graphData) {

            this.graphData = graphData;
        }

        public String getWahScoreUrl() {
            return wahScoreUrl;
        }

        public void setWahScoreUrl(
                String wahScoreUrl) {

            this.wahScoreUrl = wahScoreUrl;
        }
    }

    // =========================================
    // GRAPH DATA
    // =========================================

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class GraphData {

        @JsonProperty("facility_name")
        private String facilityName;

        @JsonProperty("rating")
        private List<Integer> rating;

        @JsonProperty("data")
        private List<Integer> data;

        @JsonProperty("comments")
        private List<Comment> comments;

        @JsonProperty("avg_rating")
        private Object avgRating;

        public String getFacilityName() {
            return facilityName;
        }

        public void setFacilityName(
                String facilityName) {

            this.facilityName = facilityName;
        }

        public List<Integer> getRating() {
            return rating;
        }

        public void setRating(
                List<Integer> rating) {

            this.rating = rating;
        }

        public List<Integer> getData() {
            return data;
        }

        public void setData(
                List<Integer> data) {

            this.data = data;
        }

        public List<Comment> getComments() {
            return comments;
        }

        public void setComments(
                List<Comment> comments) {

            this.comments = comments;
        }

        public Object getAvgRating() {
            return avgRating;
        }

        public void setAvgRating(
                Object avgRating) {

            this.avgRating = avgRating;
        }
    }

    // =========================================
    // COMMENTS
    // =========================================

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Comment {

        @JsonProperty("id")
        private Integer id;

        @JsonProperty("guest_name")
        private String guestName;

        @JsonProperty("mobile")
        private String mobile;

        @JsonProperty("comments")
        private String comments;

        @JsonProperty("rating")
        private Integer rating;

        @JsonProperty("facility_id")
        private Integer facilityId;

        @JsonProperty("created_at")
        private String createdAt;

        @JsonProperty("improvement_tags")
        private List<String> improvementTags;

        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }

        public String getGuestName() {
            return guestName;
        }

        public void setGuestName(
                String guestName) {

            this.guestName = guestName;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public String getComments() {
            return comments;
        }

        public void setComments(
                String comments) {

            this.comments = comments;
        }

        public Integer getRating() {
            return rating;
        }

        public void setRating(Integer rating) {
            this.rating = rating;
        }

        public Integer getFacilityId() {
            return facilityId;
        }

        public void setFacilityId(
                Integer facilityId) {

            this.facilityId = facilityId;
        }

        public String getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(
                String createdAt) {

            this.createdAt = createdAt;
        }

        public List<String> getImprovementTags() {
            return improvementTags;
        }

        public void setImprovementTags(
                List<String> improvementTags) {

            this.improvementTags = improvementTags;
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

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }
}
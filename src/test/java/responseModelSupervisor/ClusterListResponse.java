package responseModelSupervisor;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ClusterListResponse {

    @JsonProperty("results")
    private List<ClusterData> results;

    @JsonProperty("success")
    private Boolean success;

    // =====================================================

    public List<ClusterData> getResults() {
        return results;
    }

    public void setResults(List<ClusterData> results) {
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
    public static class ClusterData {

        @JsonProperty("cluster_id")
        private Integer clusterId;

        @JsonProperty("cluster_name")
        private String clusterName;

        // =====================================================

        public Integer getClusterId() {
            return clusterId;
        }

        public void setClusterId(Integer clusterId) {
            this.clusterId = clusterId;
        }

        public String getClusterName() {
            return clusterName;
        }

        public void setClusterName(String clusterName) {
            this.clusterName = clusterName;
        }
    }
}

package workflow;

public class ClientContext {

    private String token;
    private Integer userId;
    private Integer clientId;
    private Integer facilityId;
    private Integer clusterId;
    private Integer wolooId;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getClientId() {
        return clientId;
    }

    public void setClientId(Integer clientId) {
        this.clientId = clientId;
    }

    public Integer getFacilityId() {
        return facilityId;
    }

    public void setFacilityId(Integer facilityId) {
        this.facilityId = facilityId;
    }

    public Integer getClusterId() {
        return clusterId;
    }

    public void setClusterId(Integer clusterId) {
        this.clusterId = clusterId;
    }
    
    public Integer getWolooId() {
        return wolooId;
    }

    public void setWolooId(Integer wolooId) {
        this.wolooId = wolooId;
    }
}
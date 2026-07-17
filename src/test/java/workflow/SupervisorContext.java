package workflow;

public class SupervisorContext {

	private String token;
	private String fcmToken;
	private Integer clientId;
	private Integer clusterId;
	private Integer janitorId;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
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

	public Integer getClusterId() {
		return clusterId;
	}

	public void setClusterId(Integer clusterId) {
		this.clusterId = clusterId;
	}

	public Integer getJanitorId() {
		return janitorId;
	}

	public void setJanitorId(Integer janitorId) {
		this.janitorId = janitorId;
	}
}
package workflow;

public class JanitorContext {

	private String token;
	private String fcmToken;
	private Integer janitorId;
	private Integer clientId;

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

	public Integer getJanitorId() {
		return janitorId;
	}

	public void setJanitorId(Integer janitorId) {
		this.janitorId = janitorId;
	}

	public Integer getClientId() {
		return clientId;
	}

	public void setClientId(Integer clientId) {
		this.clientId = clientId;
	}
}
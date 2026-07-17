package requestModel;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaskDashboardRequest {

	@JsonProperty("type")
	private String type;

	@JsonProperty("client_id")
	private Integer clientId;

	@JsonProperty("facility_id")
	private Integer facilityId;

	@JsonProperty("janitor_id")
	private String janitorId;

	// =========================================
	// GETTERS & SETTERS
	// =========================================

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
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

	public String getJanitorId() {
		return janitorId;
	}

	public void setJanitorId(String janitorId) {
		this.janitorId = janitorId;
	}
}
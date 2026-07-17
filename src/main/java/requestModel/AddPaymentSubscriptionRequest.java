package requestModel;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AddPaymentSubscriptionRequest {

	@JsonProperty("client_id")
	private Integer clientId;

	@JsonProperty("duration_type")
	private String durationType;

	@JsonProperty("duration_count")
	private Integer durationCount;

	@JsonProperty("total_amount")
	private Integer totalAmount;

	@JsonProperty("facilities")
	private List<Facility> facilities;

	// =========================================
	// GETTERS & SETTERS
	// =========================================

	public Integer getClientId() {
		return clientId;
	}

	public void setClientId(Integer clientId) {
		this.clientId = clientId;
	}

	public String getDurationType() {
		return durationType;
	}

	public void setDurationType(String durationType) {

		this.durationType = durationType;
	}

	public Integer getDurationCount() {
		return durationCount;
	}

	public void setDurationCount(Integer durationCount) {

		this.durationCount = durationCount;
	}

	public Integer getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Integer totalAmount) {

		this.totalAmount = totalAmount;
	}

	public List<Facility> getFacilities() {
		return facilities;
	}

	public void setFacilities(List<Facility> facilities) {

		this.facilities = facilities;
	}

	// =========================================
	// FACILITY
	// =========================================

	@JsonInclude(JsonInclude.Include.NON_NULL)
	public static class Facility {

		@JsonProperty("facility_id")
		private Integer facilityId;

		@JsonProperty("plan_id")
		private Integer planId;

		public Integer getFacilityId() {
			return facilityId;
		}

		public void setFacilityId(Integer facilityId) {

			this.facilityId = facilityId;
		}

		public Integer getPlanId() {
			return planId;
		}

		public void setPlanId(Integer planId) {
			this.planId = planId;
		}
	}
}

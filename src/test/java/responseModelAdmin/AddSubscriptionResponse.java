package responseModelAdmin;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AddSubscriptionResponse {

	@JsonProperty("results")
	private Results results;

	@JsonProperty("success")
	private Boolean success;

	// =========================================
	// RESULTS
	// =========================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Results {

		@JsonProperty("message")
		private String message;

		@JsonProperty("order_id")
		private String orderId;

		@JsonProperty("payment_id")
		private String paymentId;

		@JsonProperty("transaction_id")
		private Integer transactionId;

		@JsonProperty("subscriptions")
		private List<Subscription> subscriptions;

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}

		public String getOrderId() {
			return orderId;
		}

		public void setOrderId(String orderId) {
			this.orderId = orderId;
		}

		public String getPaymentId() {
			return paymentId;
		}

		public void setPaymentId(String paymentId) {
			this.paymentId = paymentId;
		}

		public Integer getTransactionId() {
			return transactionId;
		}

		public void setTransactionId(Integer transactionId) {

			this.transactionId = transactionId;
		}

		public List<Subscription> getSubscriptions() {
			return subscriptions;
		}

		public void setSubscriptions(List<Subscription> subscriptions) {

			this.subscriptions = subscriptions;
		}
	}

	// =========================================
	// SUBSCRIPTION
	// =========================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Subscription {

		@JsonProperty("id")
		private Integer id;

		@JsonProperty("facility_id")
		private Integer facilityId;

		@JsonProperty("start_date")
		private String startDate;

		@JsonProperty("end_date")
		private String endDate;

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public Integer getFacilityId() {
			return facilityId;
		}

		public void setFacilityId(Integer facilityId) {

			this.facilityId = facilityId;
		}

		public String getStartDate() {
			return startDate;
		}

		public void setStartDate(String startDate) {

			this.startDate = startDate;
		}

		public String getEndDate() {
			return endDate;
		}

		public void setEndDate(String endDate) {

			this.endDate = endDate;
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
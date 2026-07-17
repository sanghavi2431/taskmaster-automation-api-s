package requestModel;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OtpVerifyRequest {

	 @JsonProperty("request_id")
	    private String requestId;

	    @JsonProperty("otp")
	    private String otp;
	    
	    public OtpVerifyRequest() {
	    }

	    public OtpVerifyRequest(String requestId, String otp) {
	        this.requestId = requestId;
	        this.otp = otp;
	    }

		public String getRequestId() {
			return requestId;
		}

		public void setRequestId(String requestId) {
			this.requestId = requestId;
		}

		public String getOtp() {
			return otp;
		}

		public void setOtp(String otp) {
			this.otp = otp;
		}

	    
}

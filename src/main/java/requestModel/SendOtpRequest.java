package requestModel;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SendOtpRequest {

	@JsonProperty("mobileNumber")
	private String mobileNumber;

	// Required by Jackson
	public SendOtpRequest() {
	}

	public SendOtpRequest(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
}

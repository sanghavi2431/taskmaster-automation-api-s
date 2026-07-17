package requestModel;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LoginRoleRequest {
	@JsonProperty("mobileno")
	private long mobileno;

    public LoginRoleRequest() {}

    public LoginRoleRequest(long mobileno) {
        this.mobileno = mobileno;
    }

    public long getMobileno() {
        return mobileno;
    }

    public void setMobileno(long mobileno) {
        this.mobileno = mobileno;
    }
}

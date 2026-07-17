package requestModel;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClientSignUpRequest {

    @JsonProperty("client_user_id")
    private int clientUserId;

    @JsonProperty("client_type_id")
    private int clientTypeId;

    @JsonProperty("mobile")
    private String mobile;

    @JsonProperty("pincode")
    private String pincode;

    @JsonProperty("role_id")
    private String roleId;

    @JsonProperty("facilityCreation")
    private boolean facilityCreation;

    // ===== Getters =====

    public int getClientUserId() {
        return clientUserId;
    }

    public int getClientTypeId() {
        return clientTypeId;
    }

    public String getMobile() {
        return mobile;
    }

    public String getPincode() {
        return pincode;
    }

    public String getRoleId() {
        return roleId;
    }

    public boolean isFacilityCreation() {
        return facilityCreation;
    }

    // ===== Setters =====

    public void setClientUserId(int clientUserId) {
        this.clientUserId = clientUserId;
    }

    public void setClientTypeId(int clientTypeId) {
        this.clientTypeId = clientTypeId;
    }

    public void setMobile(String mobile) {
        if (mobile == null || mobile.length() < 10)
            throw new IllegalArgumentException("Invalid mobile number");
        this.mobile = mobile;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }

    public void setFacilityCreation(boolean facilityCreation) {
        this.facilityCreation = facilityCreation;
    }
}
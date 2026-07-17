package requestModel;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckMobileRequest {

    @JsonProperty("role_id")
    private Integer roleId;

    @JsonProperty("mobile")
    private String mobile;

    // ================= GETTERS =================

    public Integer getRoleId() {
        return roleId;
    }

    public String getMobile() {
        return mobile;
    }

    // ================= SETTERS =================

    public void setRoleId(Integer roleId) {

        if (roleId == null || roleId <= 0) {

            throw new IllegalArgumentException(
                    "Invalid role ID");
        }

        this.roleId = roleId;
    }

    public void setMobile(String mobile) {

        if (mobile == null ||
            mobile.isBlank()) {

            throw new IllegalArgumentException(
                    "Mobile cannot be null or blank");
        }

        if (!mobile.matches("\\d{10}")) {

            throw new IllegalArgumentException(
                    "Invalid mobile number");
        }

        this.mobile = mobile;
    }
}
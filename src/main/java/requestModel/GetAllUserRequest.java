package requestModel;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetAllUserRequest {

    @JsonProperty("role_id")
    private Integer roleId;

    // ================= GETTERS =================

    public Integer getRoleId() {
        return roleId;
    }

    // ================= SETTERS =================

    public void setRoleId(Integer roleId) {

        if (roleId == null || roleId <= 0) {

            throw new IllegalArgumentException(
                    "Invalid role ID");
        }

        this.roleId = roleId;
    }
}
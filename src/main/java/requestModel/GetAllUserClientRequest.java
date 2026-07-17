package requestModel;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetAllUserClientRequest {

    @JsonProperty("client_id")
    private Integer clientId;

    @JsonProperty("role_id")
    private Integer roleId;

    // =====================================================
    // GETTERS & SETTERS
    // =====================================================

    public Integer getClientId() {
        return clientId;
    }

    public void setClientId(Integer clientId) {
        this.clientId = clientId;
    }

    public Integer getRoleId() {
        return roleId;
    }

    public void setRoleId(Integer roleId) {
        this.roleId = roleId;
    }
}

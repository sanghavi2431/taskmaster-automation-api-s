package requestModel;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateTokenRequest {

    @JsonProperty("token")
    private String token;

    // =====================================================
    // GETTERS & SETTERS
    // =====================================================

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
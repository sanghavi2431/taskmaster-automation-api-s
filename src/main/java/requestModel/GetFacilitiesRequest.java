package requestModel;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetFacilitiesRequest {

    @JsonProperty("client_id")
    private int clientId;

    @JsonProperty("isAll")
    private int isAll;

    // ===== Getters =====

    public int getClientId() {
        return clientId;
    }

    public int getIsAll() {
        return isAll;
    }

    // ===== Setters =====

    public void setClientId(int clientId) {
        if (clientId <= 0) {
            throw new IllegalArgumentException("client_id must be > 0");
        }
        this.clientId = clientId;
    }

    public void setIsAll(int isAll) {
        if (isAll != 0 && isAll != 1) {
            throw new IllegalArgumentException("isAll must be 0 or 1");
        }
        this.isAll = isAll;
    }
}
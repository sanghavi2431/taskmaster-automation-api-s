package requestModel;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaskByCategoryRequest {

    @JsonProperty("category")
    private String category;

    @JsonProperty("client_id")
    private String clientId;

    // ================= GETTERS =================

    public String getCategory() {
        return category;
    }

    public String getClientId() {
        return clientId;
    }

    // ================= SETTERS =================

    public void setCategory(String category) {

        if (category == null ||
            category.isBlank()) {

            throw new IllegalArgumentException(
                    "Category cannot be null or blank");
        }

        this.category = category;
    }

    public void setClientId(String clientId) {

        if (clientId == null ||
            clientId.isBlank()) {

            throw new IllegalArgumentException(
                    "Client ID cannot be null or blank");
        }

        this.clientId = clientId;
    }
}
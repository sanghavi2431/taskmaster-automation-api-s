package responseModelAdmin;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LoginResponse {

    @JsonProperty("results")
    private Results results;

    @JsonProperty("success")
    private boolean success;

    // ================= GETTERS =================

    public Results getResults() {
        return results;
    }

    public boolean isSuccess() {
        return success;
    }

    // ================= SETTERS =================

    public void setResults(Results results) {
        this.results = results;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    // =========================================================
    // ================= INNER RESULTS CLASS ===================
    // =========================================================

    public static class Results {

        @JsonProperty("id")
        private Integer id;

        @JsonProperty("name")
        private String name;

        @JsonProperty("role_id")
        private Integer roleId;

        @JsonProperty("email")
        private String email;

        @JsonProperty("mobile")
        private String mobile;

        @JsonProperty("shop_password")
        private String shopPassword;

        @JsonProperty("isRegister")
        private Integer register;

        @JsonProperty("pincode")
        private String pincode;

        @JsonProperty("city")
        private String city;

        @JsonProperty("address")
        private String address;

        @JsonProperty("woloo_id")
        private Integer wolooId;

        @JsonProperty("host_facility")
        private String hostFacility;

        @JsonProperty("host_location")
        private String hostLocation;

        @JsonProperty("host_city")
        private String hostCity;

        @JsonProperty("lat")
        private Double lat;

        @JsonProperty("lng")
        private Double lng;

        @JsonProperty("facility_type")
        private String facilityType;

        @JsonProperty("rolesAccess")
        private String rolesAccess;

        @JsonProperty("permissions")
        private String permissions;

        @JsonProperty("token")
        private String token;

        @JsonProperty("user_id")
        private Integer userId;

        @JsonProperty("medusa_token")
        private String medusaToken;

        @JsonProperty("region_id")
        private String regionId;

        @JsonProperty("cart_id")
        private String cartId;

        @JsonProperty("medusa_sync_status")
        private String medusaSyncStatus;

        // ================= GETTERS =================

        public Integer getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public Integer getRoleId() {
            return roleId;
        }

        public String getEmail() {
            return email;
        }

        public String getMobile() {
            return mobile;
        }

        public String getShopPassword() {
            return shopPassword;
        }

        public Integer getRegister() {
            return register;
        }

        public String getPincode() {
            return pincode;
        }

        public String getCity() {
            return city;
        }

        public String getAddress() {
            return address;
        }

        public Integer getWolooId() {
            return wolooId;
        }

        public String getHostFacility() {
            return hostFacility;
        }

        public String getHostLocation() {
            return hostLocation;
        }

        public String getHostCity() {
            return hostCity;
        }

        public Double getLat() {
            return lat;
        }

        public Double getLng() {
            return lng;
        }

        public String getFacilityType() {
            return facilityType;
        }

        public String getRolesAccess() {
            return rolesAccess;
        }

        public String getPermissions() {
            return permissions;
        }

        public String getToken() {
            return token;
        }

        public Integer getUserId() {
            return userId;
        }

        public String getMedusaToken() {
            return medusaToken;
        }

        public String getRegionId() {
            return regionId;
        }

        public String getCartId() {
            return cartId;
        }

        public String getMedusaSyncStatus() {
            return medusaSyncStatus;
        }

        // ================= SETTERS =================

        public void setId(Integer id) {
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setRoleId(Integer roleId) {
            this.roleId = roleId;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public void setShopPassword(String shopPassword) {
            this.shopPassword = shopPassword;
        }

        public void setRegister(Integer register) {
            this.register = register;
        }

        public void setPincode(String pincode) {
            this.pincode = pincode;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public void setWolooId(Integer wolooId) {
            this.wolooId = wolooId;
        }

        public void setHostFacility(String hostFacility) {
            this.hostFacility = hostFacility;
        }

        public void setHostLocation(String hostLocation) {
            this.hostLocation = hostLocation;
        }

        public void setHostCity(String hostCity) {
            this.hostCity = hostCity;
        }

        public void setLat(Double lat) {
            this.lat = lat;
        }

        public void setLng(Double lng) {
            this.lng = lng;
        }

        public void setFacilityType(String facilityType) {
            this.facilityType = facilityType;
        }

        public void setRolesAccess(String rolesAccess) {
            this.rolesAccess = rolesAccess;
        }

        public void setPermissions(String permissions) {
            this.permissions = permissions;
        }

        public void setToken(String token) {
            this.token = token;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }

        public void setMedusaToken(String medusaToken) {
            this.medusaToken = medusaToken;
        }

        public void setRegionId(String regionId) {
            this.regionId = regionId;
        }

        public void setCartId(String cartId) {
            this.cartId = cartId;
        }

        public void setMedusaSyncStatus(String medusaSyncStatus) {
            this.medusaSyncStatus = medusaSyncStatus;
        }
    }
}
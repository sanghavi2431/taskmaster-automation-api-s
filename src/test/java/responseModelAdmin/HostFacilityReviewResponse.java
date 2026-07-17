package responseModelAdmin;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class HostFacilityReviewResponse {

	@JsonProperty("success")
	private Boolean success;

	@JsonProperty("results")
	private Results results;

	// =====================================================
	// ROOT
	// =====================================================

	public Boolean getSuccess() {
		return success;
	}

	public void setSuccess(Boolean success) {
		this.success = success;
	}

	public Results getResults() {
		return results;
	}

	public void setResults(Results results) {
		this.results = results;
	}

	// =====================================================
	// RESULTS
	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Results {

		@JsonProperty("id")
		private Integer id;

		@JsonProperty("code")
		private String code;

		@JsonProperty("mobile")
		private String mobile;

		@JsonProperty("email")
		private String email;

		@JsonProperty("name")
		private String name;

		@JsonProperty("title")
		private String title;

		@JsonProperty("image")
		private List<String> image;

		@JsonProperty("opening_hours")
		private String openingHours;

		@JsonProperty("address")
		private String address;

		@JsonProperty("city")
		private String city;

		@JsonProperty("lat")
		private String lat;

		@JsonProperty("lng")
		private String lng;

		@JsonProperty("user_id")
		private Integer userId;

		@JsonProperty("description")
		private String description;

		@JsonProperty("is_new")
		private Integer isNew;

		@JsonProperty("created_at")
		private String createdAt;

		@JsonProperty("updated_at")
		private String updatedAt;

		@JsonProperty("deleted_at")
		private String deletedAt;

		@JsonProperty("pincode")
		private Integer pincode;

		@JsonProperty("recommended_by")
		private String recommendedBy;

		@JsonProperty("recommended_mobile")
		private String recommendedMobile;

		@JsonProperty("rating")
		private Integer rating;

		@JsonProperty("base_url")
		private String baseUrl;

		@JsonProperty("status")
		private LabelValue status;

		@JsonProperty("restaurant")
		private LabelValue restaurant;

		@JsonProperty("is_safe_space")
		private LabelValue isSafeSpace;

		@JsonProperty("is_covid_free")
		private LabelValue isCovidFree;

		@JsonProperty("is_clean_and_hygiene")
		private LabelValue isCleanAndHygiene;

		@JsonProperty("is_sanitary_pads_available")
		private LabelValue isSanitaryPadsAvailable;

		@JsonProperty("is_makeup_room_available")
		private LabelValue isMakeupRoomAvailable;

		@JsonProperty("is_coffee_available")
		private LabelValue isCoffeeAvailable;

		@JsonProperty("is_sanitizer_available")
		private LabelValue isSanitizerAvailable;

		@JsonProperty("is_feeding_room")
		private LabelValue isFeedingRoom;

		@JsonProperty("is_wheelchair_accessible")
		private LabelValue isWheelchairAccessible;

		@JsonProperty("is_washroom")
		private LabelValue isWashroom;

		@JsonProperty("is_premium")
		private LabelValue isPremium;

		@JsonProperty("is_franchise")
		private LabelValue isFranchise;

		@JsonProperty("segregated")
		private LabelValue segregated;

		@JsonProperty("host_owner")
		private String hostOwner;

		@JsonProperty("hostDashboardData")
		private HostDashboardData hostDashboardData;

		@JsonProperty("HostDashboardTotalCoins")
		private Integer hostDashboardTotalCoins;

		@JsonProperty("plan_id")
		private Integer planId;

		@JsonProperty("expiry_date")
		private String expiryDate;

		@JsonProperty("clientCoins")
		private Integer clientCoins;

		// =========================================
		// GETTERS & SETTERS
		// =========================================

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getCode() {
			return code;
		}

		public void setCode(String code) {
			this.code = code;
		}

		public String getMobile() {
			return mobile;
		}

		public void setMobile(String mobile) {
			this.mobile = mobile;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public List<String> getImage() {
			return image;
		}

		public void setImage(List<String> image) {
			this.image = image;
		}

		public String getOpeningHours() {
			return openingHours;
		}

		public void setOpeningHours(String openingHours) {
			this.openingHours = openingHours;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public String getCity() {
			return city;
		}

		public void setCity(String city) {
			this.city = city;
		}

		public String getLat() {
			return lat;
		}

		public void setLat(String lat) {
			this.lat = lat;
		}

		public String getLng() {
			return lng;
		}

		public void setLng(String lng) {
			this.lng = lng;
		}

		public Integer getUserId() {
			return userId;
		}

		public void setUserId(Integer userId) {
			this.userId = userId;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public Integer getIsNew() {
			return isNew;
		}

		public void setIsNew(Integer isNew) {
			this.isNew = isNew;
		}

		public String getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(String createdAt) {
			this.createdAt = createdAt;
		}

		public String getUpdatedAt() {
			return updatedAt;
		}

		public void setUpdatedAt(String updatedAt) {
			this.updatedAt = updatedAt;
		}

		public String getDeletedAt() {
			return deletedAt;
		}

		public void setDeletedAt(String deletedAt) {
			this.deletedAt = deletedAt;
		}

		public Integer getPincode() {
			return pincode;
		}

		public void setPincode(Integer pincode) {
			this.pincode = pincode;
		}

		public String getRecommendedBy() {
			return recommendedBy;
		}

		public void setRecommendedBy(String recommendedBy) {
			this.recommendedBy = recommendedBy;
		}

		public String getRecommendedMobile() {
			return recommendedMobile;
		}

		public void setRecommendedMobile(String recommendedMobile) {
			this.recommendedMobile = recommendedMobile;
		}

		public Integer getRating() {
			return rating;
		}

		public void setRating(Integer rating) {
			this.rating = rating;
		}

		public String getBaseUrl() {
			return baseUrl;
		}

		public void setBaseUrl(String baseUrl) {
			this.baseUrl = baseUrl;
		}

		public LabelValue getStatus() {
			return status;
		}

		public void setStatus(LabelValue status) {
			this.status = status;
		}

		public LabelValue getRestaurant() {
			return restaurant;
		}

		public void setRestaurant(LabelValue restaurant) {
			this.restaurant = restaurant;
		}

		public LabelValue getIsSafeSpace() {
			return isSafeSpace;
		}

		public void setIsSafeSpace(LabelValue isSafeSpace) {
			this.isSafeSpace = isSafeSpace;
		}

		public LabelValue getIsCovidFree() {
			return isCovidFree;
		}

		public void setIsCovidFree(LabelValue isCovidFree) {
			this.isCovidFree = isCovidFree;
		}

		public LabelValue getIsCleanAndHygiene() {
			return isCleanAndHygiene;
		}

		public void setIsCleanAndHygiene(LabelValue isCleanAndHygiene) {

			this.isCleanAndHygiene = isCleanAndHygiene;
		}

		public LabelValue getIsSanitaryPadsAvailable() {
			return isSanitaryPadsAvailable;
		}

		public void setIsSanitaryPadsAvailable(LabelValue isSanitaryPadsAvailable) {

			this.isSanitaryPadsAvailable = isSanitaryPadsAvailable;
		}

		public LabelValue getIsMakeupRoomAvailable() {
			return isMakeupRoomAvailable;
		}

		public void setIsMakeupRoomAvailable(LabelValue isMakeupRoomAvailable) {

			this.isMakeupRoomAvailable = isMakeupRoomAvailable;
		}

		public LabelValue getIsCoffeeAvailable() {
			return isCoffeeAvailable;
		}

		public void setIsCoffeeAvailable(LabelValue isCoffeeAvailable) {

			this.isCoffeeAvailable = isCoffeeAvailable;
		}

		public LabelValue getIsSanitizerAvailable() {
			return isSanitizerAvailable;
		}

		public void setIsSanitizerAvailable(LabelValue isSanitizerAvailable) {

			this.isSanitizerAvailable = isSanitizerAvailable;
		}

		public LabelValue getIsFeedingRoom() {
			return isFeedingRoom;
		}

		public void setIsFeedingRoom(LabelValue isFeedingRoom) {

			this.isFeedingRoom = isFeedingRoom;
		}

		public LabelValue getIsWheelchairAccessible() {
			return isWheelchairAccessible;
		}

		public void setIsWheelchairAccessible(LabelValue isWheelchairAccessible) {

			this.isWheelchairAccessible = isWheelchairAccessible;
		}

		public LabelValue getIsWashroom() {
			return isWashroom;
		}

		public void setIsWashroom(LabelValue isWashroom) {
			this.isWashroom = isWashroom;
		}

		public LabelValue getIsPremium() {
			return isPremium;
		}

		public void setIsPremium(LabelValue isPremium) {
			this.isPremium = isPremium;
		}

		public LabelValue getIsFranchise() {
			return isFranchise;
		}

		public void setIsFranchise(LabelValue isFranchise) {
			this.isFranchise = isFranchise;
		}

		public LabelValue getSegregated() {
			return segregated;
		}

		public void setSegregated(LabelValue segregated) {
			this.segregated = segregated;
		}

		public String getHostOwner() {
			return hostOwner;
		}

		public void setHostOwner(String hostOwner) {
			this.hostOwner = hostOwner;
		}

		public HostDashboardData getHostDashboardData() {
			return hostDashboardData;
		}

		public void setHostDashboardData(HostDashboardData hostDashboardData) {

			this.hostDashboardData = hostDashboardData;
		}

		public Integer getHostDashboardTotalCoins() {
			return hostDashboardTotalCoins;
		}

		public void setHostDashboardTotalCoins(Integer hostDashboardTotalCoins) {

			this.hostDashboardTotalCoins = hostDashboardTotalCoins;
		}

		public Integer getPlanId() {
			return planId;
		}

		public void setPlanId(Integer planId) {
			this.planId = planId;
		}

		public String getExpiryDate() {
			return expiryDate;
		}

		public void setExpiryDate(String expiryDate) {
			this.expiryDate = expiryDate;
		}

		public Integer getClientCoins() {
			return clientCoins;
		}

		public void setClientCoins(Integer clientCoins) {
			this.clientCoins = clientCoins;
		}
	}

	// =====================================================
	// LABEL VALUE
	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class LabelValue {

		@JsonProperty("label")
		private String label;

		@JsonProperty("value")
		private Integer value;

		public String getLabel() {
			return label;
		}

		public void setLabel(String label) {
			this.label = label;
		}

		public Integer getValue() {
			return value;
		}

		public void setValue(Integer value) {
			this.value = value;
		}
	}

	// =====================================================
	// HOST DASHBOARD DATA
	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class HostDashboardData {

		@JsonProperty("wah_score")
		private String wahScore;

		@JsonProperty("wah_score_image")
		private String wahScoreImage;

		@JsonProperty("wah_score_colour")
		private String wahScoreColour;

		@JsonProperty("walk_ins_last_1Hr")
		private WalkInData walkInsLast1Hr;

		@JsonProperty("walk_ins_last_3Hr")
		private WalkInData walkInsLast3Hr;

		@JsonProperty("walk_ins_last_6Hr")
		private WalkInData walkInsLast6Hr;

		public String getWahScore() {
			return wahScore;
		}

		public void setWahScore(String wahScore) {
			this.wahScore = wahScore;
		}

		public String getWahScoreImage() {
			return wahScoreImage;
		}

		public void setWahScoreImage(String wahScoreImage) {

			this.wahScoreImage = wahScoreImage;
		}

		public String getWahScoreColour() {
			return wahScoreColour;
		}

		public void setWahScoreColour(String wahScoreColour) {

			this.wahScoreColour = wahScoreColour;
		}

		public WalkInData getWalkInsLast1Hr() {
			return walkInsLast1Hr;
		}

		public void setWalkInsLast1Hr(WalkInData walkInsLast1Hr) {

			this.walkInsLast1Hr = walkInsLast1Hr;
		}

		public WalkInData getWalkInsLast3Hr() {
			return walkInsLast3Hr;
		}

		public void setWalkInsLast3Hr(WalkInData walkInsLast3Hr) {

			this.walkInsLast3Hr = walkInsLast3Hr;
		}

		public WalkInData getWalkInsLast6Hr() {
			return walkInsLast6Hr;
		}

		public void setWalkInsLast6Hr(WalkInData walkInsLast6Hr) {

			this.walkInsLast6Hr = walkInsLast6Hr;
		}
	}

	// =====================================================
	// WALK IN DATA
	// =====================================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class WalkInData {

		@JsonProperty("currentCount")
		private Integer currentCount;

		@JsonProperty("previousCount")
		private Integer previousCount;

		@JsonProperty("percentageChange")
		private Integer percentageChange;

		public Integer getCurrentCount() {
			return currentCount;
		}

		public void setCurrentCount(Integer currentCount) {
			this.currentCount = currentCount;
		}

		public Integer getPreviousCount() {
			return previousCount;
		}

		public void setPreviousCount(Integer previousCount) {
			this.previousCount = previousCount;
		}

		public Integer getPercentageChange() {
			return percentageChange;
		}

		public void setPercentageChange(Integer percentageChange) {

			this.percentageChange = percentageChange;
		}
	}
}
package requestModel;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateWolooHostRequest {

	@JsonProperty("mobile")
	private String mobile;

	@JsonProperty("address")
	private String address;

	@JsonProperty("city")
	private String city;

	@JsonProperty("is_clean_and_hygiene")
	private Integer isCleanAndHygiene;

	@JsonProperty("segregated")
	private Integer segregated;

	@JsonProperty("is_coffee_available")
	private Integer isCoffeeAvailable;

	@JsonProperty("is_safe_space")
	private Integer isSafeSpace;

	@JsonProperty("is_wheelchair_accessible")
	private Integer isWheelchairAccessible;

	@JsonProperty("restaurant")
	private Integer restaurant;

	@JsonProperty("is_sanitary_pads_available")
	private Integer isSanitaryPadsAvailable;

	@JsonProperty("is_makeup_room_available")
	private Integer isMakeupRoomAvailable;

	@JsonProperty("is_sanitizer_available")
	private Integer isSanitizerAvailable;

	@JsonProperty("is_feeding_room")
	private Integer isFeedingRoom;

	@JsonProperty("is_washroom")
	private Integer isWashroom;

	@JsonProperty("is_premium")
	private Integer isPremium;

	@JsonProperty("is_franchise")
	private Integer isFranchise;

	@JsonProperty("is_covid_free")
	private Integer isCovidFree;

	@JsonProperty("lat")
	private String lat;

	@JsonProperty("lng")
	private String lng;

	// =====================================================
	// GETTERS & SETTERS
	// =====================================================

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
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

	public Integer getIsCleanAndHygiene() {
		return isCleanAndHygiene;
	}

	public void setIsCleanAndHygiene(Integer isCleanAndHygiene) {

		this.isCleanAndHygiene = isCleanAndHygiene;
	}

	public Integer getSegregated() {
		return segregated;
	}

	public void setSegregated(Integer segregated) {
		this.segregated = segregated;
	}

	public Integer getIsCoffeeAvailable() {
		return isCoffeeAvailable;
	}

	public void setIsCoffeeAvailable(Integer isCoffeeAvailable) {

		this.isCoffeeAvailable = isCoffeeAvailable;
	}

	public Integer getIsSafeSpace() {
		return isSafeSpace;
	}

	public void setIsSafeSpace(Integer isSafeSpace) {

		this.isSafeSpace = isSafeSpace;
	}

	public Integer getIsWheelchairAccessible() {
		return isWheelchairAccessible;
	}

	public void setIsWheelchairAccessible(Integer isWheelchairAccessible) {

		this.isWheelchairAccessible = isWheelchairAccessible;
	}

	public Integer getRestaurant() {
		return restaurant;
	}

	public void setRestaurant(Integer restaurant) {
		this.restaurant = restaurant;
	}

	public Integer getIsSanitaryPadsAvailable() {
		return isSanitaryPadsAvailable;
	}

	public void setIsSanitaryPadsAvailable(Integer isSanitaryPadsAvailable) {

		this.isSanitaryPadsAvailable = isSanitaryPadsAvailable;
	}

	public Integer getIsMakeupRoomAvailable() {
		return isMakeupRoomAvailable;
	}

	public void setIsMakeupRoomAvailable(Integer isMakeupRoomAvailable) {

		this.isMakeupRoomAvailable = isMakeupRoomAvailable;
	}

	public Integer getIsSanitizerAvailable() {
		return isSanitizerAvailable;
	}

	public void setIsSanitizerAvailable(Integer isSanitizerAvailable) {

		this.isSanitizerAvailable = isSanitizerAvailable;
	}

	public Integer getIsFeedingRoom() {
		return isFeedingRoom;
	}

	public void setIsFeedingRoom(Integer isFeedingRoom) {

		this.isFeedingRoom = isFeedingRoom;
	}

	public Integer getIsWashroom() {
		return isWashroom;
	}

	public void setIsWashroom(Integer isWashroom) {
		this.isWashroom = isWashroom;
	}

	public Integer getIsPremium() {
		return isPremium;
	}

	public void setIsPremium(Integer isPremium) {
		this.isPremium = isPremium;
	}

	public Integer getIsFranchise() {
		return isFranchise;
	}

	public void setIsFranchise(Integer isFranchise) {

		this.isFranchise = isFranchise;
	}

	public Integer getIsCovidFree() {
		return isCovidFree;
	}

	public void setIsCovidFree(Integer isCovidFree) {

		this.isCovidFree = isCovidFree;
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
}
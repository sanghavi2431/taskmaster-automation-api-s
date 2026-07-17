package responseModelAdmin;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GetAllUserResponse {

	@JsonProperty("results")
	private Results results;

	@JsonProperty("success")
	private boolean success;

	// =========================================
	// RESULTS
	// =========================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Results {

		@JsonProperty("data")
		private List<User> data;

		@JsonProperty("total")
		private Integer total;

		public List<User> getData() {
			return data;
		}

		public void setData(List<User> data) {
			this.data = data;
		}

		public Integer getTotal() {
			return total;
		}

		public void setTotal(Integer total) {
			this.total = total;
		}
	}

	// =========================================
	// USER
	// =========================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class User {

		@JsonProperty("id")
		private Integer id;

		@JsonProperty("name")
		private String name;

		@JsonProperty("mobile")
		private String mobile;

		@JsonProperty("city")
		private String city;

		@JsonProperty("address")
		private String address;

		@JsonProperty("status")
		private Boolean status;

		@JsonProperty("email")
		private String email;

		@JsonProperty("task_times")
		private List<TaskTime> taskTimes;

		@JsonProperty("total")
		private Integer total;

		@JsonProperty("isClientIsSupervisor")
		private Boolean isClientIsSupervisor;

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getMobile() {
			return mobile;
		}

		public void setMobile(String mobile) {
			this.mobile = mobile;
		}

		public String getCity() {
			return city;
		}

		public void setCity(String city) {
			this.city = city;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public Boolean getStatus() {
			return status;
		}

		public void setStatus(Boolean status) {
			this.status = status;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public List<TaskTime> getTaskTimes() {
			return taskTimes;
		}

		public void setTaskTimes(List<TaskTime> taskTimes) {

			this.taskTimes = taskTimes;
		}

		public Integer getTotal() {
			return total;
		}

		public void setTotal(Integer total) {
			this.total = total;
		}

		public Boolean getIsClientIsSupervisor() {
			return isClientIsSupervisor;
		}

		public void setIsClientIsSupervisor(Boolean isClientIsSupervisor) {

			this.isClientIsSupervisor = isClientIsSupervisor;
		}
	}

	// =========================================
	// TASK TIME
	// =========================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class TaskTime {

		@JsonProperty("days")
		private List<String> days;

		@JsonProperty("task_id")
		private Integer taskId;

		@JsonProperty("end_time")
		private String endTime;

		@JsonProperty("start_time")
		private String startTime;

		@JsonProperty("task_names")
		private List<String> taskNames;

		@JsonProperty("facility_name")
		private String facilityName;

		@JsonProperty("facility_type")
		private String facilityType;

		public List<String> getDays() {
			return days;
		}

		public void setDays(List<String> days) {
			this.days = days;
		}

		public Integer getTaskId() {
			return taskId;
		}

		public void setTaskId(Integer taskId) {
			this.taskId = taskId;
		}

		public String getEndTime() {
			return endTime;
		}

		public void setEndTime(String endTime) {
			this.endTime = endTime;
		}

		public String getStartTime() {
			return startTime;
		}

		public void setStartTime(String startTime) {
			this.startTime = startTime;
		}

		public List<String> getTaskNames() {
			return taskNames;
		}

		public void setTaskNames(List<String> taskNames) {

			this.taskNames = taskNames;
		}

		public String getFacilityName() {
			return facilityName;
		}

		public void setFacilityName(String facilityName) {

			this.facilityName = facilityName;
		}

		public String getFacilityType() {
			return facilityType;
		}

		public void setFacilityType(String facilityType) {

			this.facilityType = facilityType;
		}
	}

	// =========================================
	// ROOT
	// =========================================

	public Results getResults() {
		return results;
	}

	public void setResults(Results results) {
		this.results = results;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}
}
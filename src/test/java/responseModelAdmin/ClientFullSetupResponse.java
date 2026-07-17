package responseModelAdmin;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ClientFullSetupResponse {

	@JsonProperty("results")
	private Results results;

	@JsonProperty("success")
	private boolean success;

	// =========================================
	// RESULTS
	// =========================================

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Results {

		@JsonProperty("client_id")
		private Integer clientId;

		@JsonProperty("facility_id")
		private Integer facilityId;

		@JsonProperty("location_id")
		private Integer locationId;

		@JsonProperty("cluster_id")
		private Integer clusterId;

		@JsonProperty("supervisor_id")
		private Integer supervisorId;

		@JsonProperty("janitor_ids")
		private List<Integer> janitorIds;

		@JsonProperty("janitor_ref_map")
		private Map<String, Integer> janitorRefMap;

		@JsonProperty("shift_id")
		private Integer shiftId;

		@JsonProperty("task_template_ids")
		private List<String> taskTemplateIds;

		@JsonProperty("auto_task_mapping_rows")
		private Integer autoTaskMappingRows;

		public Integer getClientId() {
			return clientId;
		}

		public void setClientId(Integer clientId) {
			this.clientId = clientId;
		}

		public Integer getFacilityId() {
			return facilityId;
		}

		public void setFacilityId(Integer facilityId) {
			this.facilityId = facilityId;
		}

		public Integer getLocationId() {
			return locationId;
		}

		public void setLocationId(Integer locationId) {
			this.locationId = locationId;
		}

		public Integer getClusterId() {
			return clusterId;
		}

		public void setClusterId(Integer clusterId) {
			this.clusterId = clusterId;
		}

		public Integer getSupervisorId() {
			return supervisorId;
		}

		public void setSupervisorId(Integer supervisorId) {
			this.supervisorId = supervisorId;
		}

		public List<Integer> getJanitorIds() {
			return janitorIds;
		}

		public void setJanitorIds(List<Integer> janitorIds) {

			this.janitorIds = janitorIds;
		}

		public Map<String, Integer> getJanitorRefMap() {
			return janitorRefMap;
		}

		public void setJanitorRefMap(Map<String, Integer> janitorRefMap) {

			this.janitorRefMap = janitorRefMap;
		}

		public Integer getShiftId() {
			return shiftId;
		}

		public void setShiftId(Integer shiftId) {
			this.shiftId = shiftId;
		}

		public List<String> getTaskTemplateIds() {
			return taskTemplateIds;
		}

		public void setTaskTemplateIds(List<String> taskTemplateIds) {

			this.taskTemplateIds = taskTemplateIds;
		}

		public Integer getAutoTaskMappingRows() {
			return autoTaskMappingRows;
		}

		public void setAutoTaskMappingRows(Integer autoTaskMappingRows) {

			this.autoTaskMappingRows = autoTaskMappingRows;
		}
	}

	// =========================================
	// ROOT GETTERS & SETTERS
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
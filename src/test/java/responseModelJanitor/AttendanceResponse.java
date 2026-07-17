package responseModelJanitor;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceResponse {

    @JsonProperty("results")
    private Results results;

    @JsonProperty("success")
    private Boolean success;

    public Results getResults() {
        return results;
    }

    public void setResults(Results results) {
        this.results = results;
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    // ===============================================

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Results {

        @JsonProperty("message")
        private String message;

        @JsonProperty("attendance")
        private Attendance attendance;

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public Attendance getAttendance() {
            return attendance;
        }

        public void setAttendance(Attendance attendance) {
            this.attendance = attendance;
        }
    }

    // ===============================================

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Attendance {

        @JsonProperty("last_attendance")
        private LastAttendance lastAttendance;

        @JsonProperty("last_attendance_date")
        private String lastAttendanceDate;

        public LastAttendance getLastAttendance() {
            return lastAttendance;
        }

        public void setLastAttendance(
                LastAttendance lastAttendance) {
            this.lastAttendance = lastAttendance;
        }

        public String getLastAttendanceDate() {
            return lastAttendanceDate;
        }

        public void setLastAttendanceDate(
                String lastAttendanceDate) {
            this.lastAttendanceDate = lastAttendanceDate;
        }
    }

    // ===============================================

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class LastAttendance {

        @JsonProperty("type")
        private String type;

        @JsonProperty("time")
        private String time;

        @JsonProperty("location")
        private List<Double> location;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

        public List<Double> getLocation() {
            return location;
        }

        public void setLocation(List<Double> location) {
            this.location = location;
        }
    }
}
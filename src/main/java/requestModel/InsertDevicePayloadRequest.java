package requestModel;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InsertDevicePayloadRequest {

    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("device_id")
    private String deviceId;

    @JsonProperty("node_name")
    private String nodeName;

    @JsonProperty("location")
    private String location;

    @JsonProperty("ist_datetime")
    private String istDatetime;

    @JsonProperty("ist_time")
    private String istTime;

    @JsonProperty("window_start")
    private String windowStart;

    @JsonProperty("humidity")
    private double humidity;
    
    @JsonProperty("temperature")
    private double temperature;

    @JsonProperty("temperature_unit")
    private String temperatureUnit;

    @JsonProperty("triggered_by")
    private String triggeredBy;

    @JsonProperty("parameters")
    private String parameters;

    @JsonProperty("is_operational_hours")
    private boolean operationalHours;

    @JsonProperty("alert_sequence")
    private int alertSequence;

    @JsonProperty("is_pch_alert")
    private String isPchAlert;

    @JsonProperty("tvoc")
    private Tvoc tvoc;

    @JsonProperty("tvoc_avg")
    private double tvocAvg;

    @JsonProperty("tvoc_max")
    private double tvocMax;

    @JsonProperty("tvoc_min")
    private double tvocMin;

    @JsonProperty("tvoc_consecutive_bad")
    private int tvocConsecutiveBad;

    @JsonProperty("pch")
    private Pch pch;

    @JsonProperty("pcd_max")
    private int pcdMax;

    @JsonProperty("pcd_consecutive_bad")
    private int pcdConsecutiveBad;

    @JsonProperty("pch_avg")
    private int pchAvg;

    @JsonProperty("pch_max")
    private int pchMax;

    @JsonProperty("pch_consecutive_bad")
    private int pchConsecutiveBad;

    @JsonProperty("pcd")
    private int pcd;

    // ===================== TVOC =====================

    public static class Tvoc {

        private double value;
        private String unit;
        private String condition;

        public double getValue() { return value; }
        public String getUnit() { return unit; }
        public String getCondition() { return condition; }

        public void setValue(double value) { this.value = value; }
        public void setUnit(String unit) { this.unit = unit; }
        public void setCondition(String condition) { this.condition = condition; }
    }

    // ===================== PCH =====================

    public static class Pch {

        private int value;
        private String unit;
        private String condition;

        @JsonProperty("pch_in")
        private int pchIn;

        @JsonProperty("pch_breach_count")
        private int pchBreachCount;

        @JsonProperty("threshold_breach_time")
        private String thresholdBreachTime;

        public int getValue() { return value; }
        public String getUnit() { return unit; }
        public String getCondition() { return condition; }
        public int getPchIn() { return pchIn; }
        public int getPchBreachCount() { return pchBreachCount; }
        public String getThresholdBreachTime() { return thresholdBreachTime; }

        public void setValue(int value) { this.value = value; }
        public void setUnit(String unit) { this.unit = unit; }
        public void setCondition(String condition) { this.condition = condition; }
        public void setPchIn(int pchIn) { this.pchIn = pchIn; }
        public void setPchBreachCount(int pchBreachCount) { this.pchBreachCount = pchBreachCount; }
        public void setThresholdBreachTime(String thresholdBreachTime) {
            this.thresholdBreachTime = thresholdBreachTime;
        }
    }

    // ===================== Getters & Setters =====================

    public void setClientId(String clientId) { this.clientId = clientId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    public void setNodeName(String nodeName) { this.nodeName = nodeName; }
    public void setLocation(String location) { this.location = location; }
    public void setIstDatetime(String istDatetime) { this.istDatetime = istDatetime; }
    public void setIstTime(String istTime) { this.istTime = istTime; }
    public void setWindowStart(String windowStart) { this.windowStart = windowStart; }
    public void setHumidity(double humidity) { this.humidity = humidity; }
    public void setTemperature(double temperature) { this.temperature = temperature; }
    public void setTemperatureUnit(String temperatureUnit) { this.temperatureUnit = temperatureUnit; }
    public void setTriggeredBy(String triggeredBy) { this.triggeredBy = triggeredBy; }
    public void setParameters(String parameters) { this.parameters = parameters; }
    public void setOperationalHours(boolean operationalHours) { this.operationalHours = operationalHours; }
    public void setAlertSequence(int alertSequence) { this.alertSequence = alertSequence; }
    public void setIsPchAlert(String isPchAlert) { this.isPchAlert = isPchAlert; }

    public void setTvoc(Tvoc tvoc) { this.tvoc = tvoc; }
    public void setTvocAvg(double tvocAvg) { this.tvocAvg = tvocAvg; }
    public void setTvocMax(double tvocMax) { this.tvocMax = tvocMax; }
    public void setTvocMin(double tvocMin) { this.tvocMin = tvocMin; }
    public void setTvocConsecutiveBad(int tvocConsecutiveBad) {
        this.tvocConsecutiveBad = tvocConsecutiveBad;
    }

    public void setPch(Pch pch) { this.pch = pch; }
    public void setPcdMax(int pcdMax) { this.pcdMax = pcdMax; }
    public void setPcdConsecutiveBad(int pcdConsecutiveBad) {
        this.pcdConsecutiveBad = pcdConsecutiveBad;
    }
    public void setPchAvg(int pchAvg) { this.pchAvg = pchAvg; }
    public void setPchMax(int pchMax) { this.pchMax = pchMax; }
    public void setPchConsecutiveBad(int pchConsecutiveBad) {
        this.pchConsecutiveBad = pchConsecutiveBad;
    }

    public void setPcd(int pcd) { this.pcd = pcd; }
}
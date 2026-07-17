package factory;

import java.util.Map;

import requestModel.InsertDevicePayloadRequest;
import requestModel.InsertDevicePayloadRequest.Pch;
import requestModel.InsertDevicePayloadRequest.Tvoc;


public final class InsertDevicePayloadFactory {

    private InsertDevicePayloadFactory() {}

    public static InsertDevicePayloadRequest create(Map<String, String> data) {

        InsertDevicePayloadRequest req =
                new InsertDevicePayloadRequest();

        req.setClientId(data.get("client_id"));
        req.setDeviceId(data.get("device_id"));
        req.setNodeName(data.get("node_name"));
        req.setLocation(data.get("location"));

        req.setIstDatetime(data.get("ist_datetime"));
        req.setIstTime(data.get("ist_time"));
        req.setWindowStart(data.get("window_start"));

        req.setHumidity(54.5);

        req.setTemperature(32.3);

        req.setTemperatureUnit("degrees celsius");

        req.setTriggeredBy(
                data.get("triggered_by"));

        req.setParameters("tvoc,pcd,pch");

        req.setOperationalHours(true);

        req.setAlertSequence(
                Integer.parseInt(data.get("alert_sequence")));

        req.setIsPchAlert("true");

        // ================= TVOC =================

        Tvoc tvoc = new Tvoc();

        tvoc.setValue(
                Double.parseDouble(data.get("tvoc_value")));

        tvoc.setUnit("ppm");

        tvoc.setCondition(
                data.get("tvoc_condition"));

        req.setTvoc(tvoc);

        req.setTvocAvg(
                Double.parseDouble(data.get("tvoc_value")));

        req.setTvocMax(0.0);

        req.setTvocMin(0.0);

        req.setTvocConsecutiveBad(
                Integer.parseInt(data.get("tvoc_consecutive_bad")));

        // ================= PCH =================

        Pch pch = new Pch();

        pch.setValue(
                Integer.parseInt(data.get("pch_value")));

        pch.setUnit("count");

        pch.setCondition(
                data.get("pch_condition"));

        pch.setPchIn(0);

        pch.setPchBreachCount(
                Integer.parseInt(data.get("pch_breach_count")));

        pch.setThresholdBreachTime(
                data.get("threshold_breach_time"));

        req.setPch(pch);

        req.setPcdMax(
                Integer.parseInt(data.get("pcd_max")));

        req.setPcdConsecutiveBad(
                Integer.parseInt(data.get("pcd_consecutive_bad")));

        req.setPchAvg(0);

        req.setPchMax(
                Integer.parseInt(data.get("pch_max")));

        req.setPchConsecutiveBad(
                Integer.parseInt(data.get("pch_consecutive_bad")));

        req.setPcd(
                Integer.parseInt(data.get("pcd_max")));

        return req;
    }
}
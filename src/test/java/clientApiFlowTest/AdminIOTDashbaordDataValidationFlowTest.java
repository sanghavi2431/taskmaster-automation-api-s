package clientApiFlowTest;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.ApiUtilsFactory;
import utils.ExcelUtil;
import workflow.IotDashboardDataValidationFlow;

public class AdminIOTDashbaordDataValidationFlowTest extends BaseTest {

	// ---------- FUNCTIONAL TEST ----------
	
	private static final String BASE_URL = "https://staging-api.woloo.in/api";

	@Test(groups = "sanity", dataProvider = "iotData",enabled = true)
	public void Tc01_insertDevicePayload_test(Map<String, String> data)
			throws EncryptedDocumentException, IOException, InterruptedException {
		ApiUtilsFactory.postAndValidate(BASE_URL, data);
		Thread.sleep(2000);
	}

	@Test(groups = "sanity", enabled = true)
	public void Tc02_insertDevicePayloadRefreshApitest()
			throws EncryptedDocumentException, IOException, InterruptedException {
		ApiUtilsFactory.refreshApi(BASE_URL, "iot_dashboard:*"); // iot_dashboard:*,report:* ,reportExcel:*
	}
	
	@Test(groups = "sanity", enabled = true)
	public void Tc03_taskRefreshApitest() throws EncryptedDocumentException, IOException, InterruptedException {
		ApiUtilsFactory.refreshApi(BASE_URL, "taskDashboardGraph:*");
	}
	
	@Test(dataProvider = "facility", enabled=false)
	public void Tc04_clientIotDataValidationTest(Map<String, String> data) {

		IotDashboardDataValidationFlow.executeTask(data);
	}
	

	@DataProvider(name = "iotData")
	public static Object[][] getFacilityIotData() throws Exception {

		List<Map<String, String>> data = ExcelUtil.getData("./src/test/resources/FacilityData.xlsx", "IOTInsertData");

		Object[][] result = new Object[data.size()][1];

		for (int i = 0; i < data.size(); i++) {
			result[i][0] = data.get(i);
		}

		return result;
	}
	
	@DataProvider(name = "facility")
	public static Object[][] getFacilityData() throws Exception {

		List<Map<String, String>> data = ExcelUtil.getData("./src/test/resources/FacilityData.xlsx", "IOTTestData");

		Object[][] result = new Object[data.size()][1];

		for (int i = 0; i < data.size(); i++) {
			result[i][0] = data.get(i);
		}

		return result;
	}
}

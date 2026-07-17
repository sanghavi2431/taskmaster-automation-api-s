package clientApiFlowTest;

import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utils.ExcelUtil;
import workflow.HostDashboardDataValidationFlow;

@Listeners(utils.ExtentTestListener.class)
public class HostDashboardValidationFlowTest {

	
	@Test(dataProvider = "Hostfacility")
	public void Tc01_hostClientDashboardValidationTest(Map<String, String> data) {

		HostDashboardDataValidationFlow.execute(data);
	}
	
	// ---------- FUNCTIONAL TEST ----------
	@DataProvider(name = "Hostfacility")
	public static Object[][] getHostFacilityData() throws Exception {

		List<Map<String, String>> data = ExcelUtil.getData("./src/test/resources/FacilityData.xlsx", "HostData");

		Object[][] result = new Object[data.size()][1];

		for (int i = 0; i < data.size(); i++) {
			result[i][0] = data.get(i);
		}

		return result;
	}

	
}

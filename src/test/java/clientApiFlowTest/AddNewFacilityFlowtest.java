package clientApiFlowTest;

import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.ExcelUtil;
import workflow.ClientFacilityCreationFlow;

public class AddNewFacilityFlowtest extends BaseTest{

	// ---------- FUNCTIONAL TEST ----------
	@DataProvider(name = "facility")
	public static Object[][] getFacilityData() throws Exception {

		List<Map<String, String>> data = ExcelUtil.getData("./src/test/resources/FacilityData.xlsx", "AddNewFacility");//FreeTrail, AddNewFacility

		Object[][] result = new Object[data.size()][1];

		for (int i = 0; i < data.size(); i++) {
			result[i][0] = data.get(i);
		}

		return result;
	}

	@Test(dataProvider = "facility")
	public void clientNewFacilitySetupTest(Map<String, String> data) {

		ClientFacilityCreationFlow.addNewFacility(data);
	}
	
	@Test(dataProvider = "facility", enabled=false)
	public void updateFreeTrailSubscriptionTest(Map<String, String> data) {

		ClientFacilityCreationFlow.updateFacilitySubscriptionPayment(data);
	}
}

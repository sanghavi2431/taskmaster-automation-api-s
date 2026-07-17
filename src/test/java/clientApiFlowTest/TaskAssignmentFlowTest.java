package clientApiFlowTest;

import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utils.ExcelUtil;
import workflow.ClientTaskAssignmentFlow;

@Listeners(utils.ExtentTestListener.class)
public class TaskAssignmentFlowTest {

	// ---------- FUNCTIONAL TEST ----------
	@DataProvider(name = "facility")
	public static Object[][] getFacilityData() throws Exception {

		List<Map<String, String>> data = ExcelUtil.getData("./src/test/resources/FacilityData.xlsx", "TaskSetup");

		Object[][] result = new Object[data.size()][1];

		for (int i = 0; i < data.size(); i++) {
			result[i][0] = data.get(i);
		}

		return result;
	}

	@Test(dataProvider = "facility")
	public void clientTaskSetupTest(Map<String, String> data) {

		ClientTaskAssignmentFlow.executeTask(data);
	}
}

package clientApiFlowTest;

import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utils.ExcelUtil;
import workflow.ClientOnboardingWorkflow;
import workflow.SupervisorTaskValidationFlow;
import workflow.TaskbuddyLoginFlowTest;

@Listeners(utils.ExtentTestListener.class)
public class ClientAccountSetupFlowTest {


	// ---------- FUNCTIONAL TEST ----------
	@DataProvider(name = "facility")
	public static Object[][] getFacilityData() throws Exception {

		List<Map<String, String>> data = ExcelUtil.getData("./src/test/resources/FacilityData.xlsx", "ClientSetup");

		Object[][] result = new Object[data.size()][1];

		for (int i = 0; i < data.size(); i++) {
			result[i][0] = data.get(i);
		}

		return result;
	}
	
	// ---------- FUNCTIONAL TEST ----------
		@DataProvider(name = "supervisor")
		public static Object[][] getSupervisorData() throws Exception {

			List<Map<String, String>> data = ExcelUtil.getData("./src/test/resources/FacilityData.xlsx", "SupervisorTask");

			Object[][] result = new Object[data.size()][1];

			for (int i = 0; i < data.size(); i++) {
				result[i][0] = data.get(i);
			}

			return result;
		}

	@Test(dataProvider = "facility", enabled= false)
	public void Tc01_clientAccountSetupTest(Map<String, String> data) {

		ClientOnboardingWorkflow.execute(data);
	}
	
	@Test(dataProvider = "supervisor",enabled= true)
	public void Tc02_supervisorLoginTest(Map<String, String> data) throws InterruptedException {

		Thread.sleep(1000);
		SupervisorTaskValidationFlow.supervisorTaskAssignFlow(data);
	}
	
	// ---------- FUNCTIONAL TEST ----------
		@DataProvider(name = "facilityTask")
		public static Object[][] getTaskData() throws Exception {

			List<Map<String, String>> data = ExcelUtil.getData("./src/test/resources/FacilityData.xlsx", "JanitorTask");

			Object[][] result = new Object[data.size()][1];

			for (int i = 0; i < data.size(); i++) {
				result[i][0] = data.get(i);
			}

			return result;
		}

		@Test(dataProvider = "facilityTask",enabled= true)
		public void Tc03_janitorTaskCompletionFlowTest(Map<String, String> data) throws InterruptedException {

			Thread.sleep(1000);
			TaskbuddyLoginFlowTest.janitorTaskFlow(data);
			
		}
		@Test(dataProvider = "facilityTask",enabled= true)
		public void Tc04_supervisorTaskValidationFlowTest(Map<String, String> data) throws InterruptedException {

			Thread.sleep(1000);
			SupervisorTaskValidationFlow.supervisorValidateClosureTask(data);
		}

}

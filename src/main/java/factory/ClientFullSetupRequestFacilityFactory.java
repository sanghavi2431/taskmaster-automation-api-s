package factory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import requestModel.ClientFullSetupFacilityRequest;
import requestModel.ClientFullSetupFacilityRequest.Assignment;
import requestModel.ClientFullSetupFacilityRequest.Janitor;
import requestModel.ClientFullSetupFacilityRequest.JanitorData;
import requestModel.ClientFullSetupFacilityRequest.Supervisor;
import requestModel.ClientFullSetupFacilityRequest.Task;
import requestModel.ClientFullSetupFacilityRequest.Template;


public final class ClientFullSetupRequestFacilityFactory {

	private ClientFullSetupRequestFacilityFactory() {
	}

	public static ClientFullSetupFacilityRequest create(Map<String, String> data) {

		ClientFullSetupFacilityRequest request = new ClientFullSetupFacilityRequest();

		// ROOT

		request.setIsFacilityCreation(Boolean.parseBoolean(data.get("isFacilityCreation")));

		request.setClientId(Integer.parseInt(data.get("client_id")));

		request.setLocation(data.get("location_new"));

		request.setFacilityName(data.get("facility_name_new"));

		request.setFacilityType(data.get("facility_type_new"));

		request.setIsSupervisorCreation(Boolean.parseBoolean(data.get("isSupervisorCreation")));

		request.setIsJanitorCreation(Boolean.parseBoolean(data.get("isJanitorCreation")));

		request.setIsTaskCreation(Boolean.parseBoolean(data.get("isTaskCreation")));

		request.setClusterId(Integer.parseInt(data.get("cluster_id")));

		// SUPERVISOR

		if (request.getIsSupervisorCreation()) {

			Supervisor supervisor = new Supervisor();

			supervisor.setRoleId(Integer.parseInt(data.get("supervisor_role_id")));

			supervisor.setFirstName(data.get("supervisor_name"));

			supervisor.setMobile(Long.parseLong(data.get("supervisor_mobile")));

			supervisor.setGender(data.get("supervisor_gender"));

			supervisor.setIsSelfAssign(Boolean.parseBoolean(data.get("isSelfAssign")));

			request.setSupervisor(supervisor);
		}

		// TEMPLATE

		Template template = new Template();

		template.setShiftTime(data.get("shift_time"));

		template.setFacilityRef("");

		// JANITORS

		List<Janitor> janitors = new ArrayList<>();

		int janitorCount = Integer.parseInt(data.get("janitor_count"));

		for (int i = 1; i <= janitorCount; i++) {

			Janitor janitor = new Janitor();

			janitor.setTempId("j" + i);

			String type = data.get("janitor" + i + "_type");

			janitor.setType(type);

			// EXISTING

			if ("existing".equalsIgnoreCase(type)) {

				janitor.setJanitorId(Integer.parseInt(data.get("janitor" + i + "_id")));
			}

			// NEW

			else {

				JanitorData janitorData = new JanitorData();

				janitorData.setFirstName(data.get("janitor" + i + "_name"));

				janitorData.setMobile(data.get("janitor" + i + "_mobile"));

				janitorData.setGender(data.get("janitor" + i + "_gender"));

				janitorData.setLanguageCodes(Arrays.asList(data.get("janitor" + i + "_languages").split(",")));

				janitor.setData(janitorData);
			}

			janitors.add(janitor);
		}

		template.setJanitors(janitors);

		// TASKS

		List<Task> tasks = new ArrayList<>();

		int taskCount = Integer.parseInt(data.get("task_count"));

		for (int i = 1; i <= taskCount; i++) {

			Task task = new Task();

			task.setTemplateId("t" + i);

			task.setTaskIds(

					Arrays.stream(data.get("task" + i + "_ids").split(","))

							.map(String::trim)

							.map(Integer::parseInt)

							.toList());

			task.setDays(

					Arrays.asList(

							data.get("task" + i + "_days").split(",")));

			task.setStartTime(data.get("task" + i + "_start"));

			task.setEndTime(data.get("task" + i + "_end"));

			task.setEstimatedTime(data.get("task" + i + "_estimated"));

			tasks.add(task);
		}

		template.setTasks(tasks);

		// ASSIGNMENTS

		List<Assignment> assignments = new ArrayList<>();

		for (int i = 1; i <= janitorCount; i++) {

			Assignment assignment = new Assignment();

			assignment.setJanitorRef("j" + i);

			assignment.setTemplateRef(Arrays.asList("t" + i));

			assignments.add(assignment);
		}

		template.setAssignments(assignments);

		request.setTemplate(template);

		return request;
	}
}

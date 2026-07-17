package factory;

import java.util.*;

import requestModel.ClientFullSetupRequest;
import requestModel.ClientFullSetupRequest.*;

import static util.PayloadDataUtils.*;

public final class ClientFullSetupRequestFactory {

	private ClientFullSetupRequestFactory() {
	}

	public static ClientFullSetupRequest create(Map<String, String> data) {

		ClientFullSetupRequest request = new ClientFullSetupRequest();

		request.setIsFacilityCreation(getBoolean(data, "isFacilityCreation"));

		request.setClientId(getInt(data, "client_id"));

		request.setLocation(get(data, "location"));

		request.setFacilityName(get(data, "facility_name"));

		request.setFacilityType(get(data, "facility_type"));

		request.setIsSupervisorCreation(getBoolean(data, "isSupervisorCreation"));

		request.setIsJanitorCreation(getBoolean(data, "isJanitorCreation"));

		request.setIsTaskCreation(getBoolean(data, "isTaskCreation"));

		// ================= SUPERVISOR =================

		Supervisor supervisor = new Supervisor();

		supervisor.setRoleId(getInt(data, "supervisor_role_id"));

		supervisor.setFirstName(get(data, "supervisor_first_name"));

		supervisor.setMobile(get(data, "supervisor_mobile"));

		supervisor.setGender(get(data, "supervisor_gender"));

		supervisor.setIsSelfAssign(Boolean.getBoolean("isSelfAssign"));

		request.setSupervisor(supervisor);

		// ================= JANITORS =================

		int janitorCount = getInt(data, "janitor_count");

		List<Janitor> janitors = new ArrayList<>();

		for (int i = 1; i <= janitorCount; i++) {

			JanitorData janitorData = new JanitorData();

			janitorData.setFirstName(get(data, "janitor" + i + "_name"));

			janitorData.setMobile(get(data, "janitor" + i + "_mobile"));

			janitorData.setGender(get(data, "janitor" + i + "_gender"));

			janitorData.setLanguageCodes(List.of(get(data, "janitor" + i + "_language")));

			Janitor janitor = new Janitor();

			janitor.setTempId("j" + i);

			janitor.setType(data.get("janitor"+i+"_type"));

			janitor.setData(janitorData);

			janitors.add(janitor);
		}

		// ================= TASKS =================

		int taskCount = getInt(data, "task_count");

		List<Task> tasks = new ArrayList<>();

		for (int i = 1; i <= taskCount; i++) {

			Task task = new Task();

			task.setTemplateId("t" + i);

			task.setTaskIds(getIntegerList(data, "task" + i + "_ids"));

			task.setDays(getStringList(data, "task" + i + "_days"));

			task.setStartTime(get(data, "task" + i + "_start"));

			task.setEndTime(get(data, "task" + i + "_end"));

			task.setEstimatedTime(get(data, "task" + i + "_estimated"));

			tasks.add(task);
		}

		// =================================================
		// ================= ASSIGNMENTS ===================
		// =================================================

		List<Assignment> assignments = new ArrayList<>();

		for (int i = 1; i <= janitorCount; i++) {

			Assignment assignment = new Assignment();

			assignment.setJanitorRef("j" + i);

			List<String> templateRefs = new ArrayList<>();

			for (int j = 1; j <= taskCount; j++) {

				templateRefs.add("t" + j);
			}

			assignment.setTemplateRef(templateRefs);

			assignments.add(assignment);
		}

		// =================================================
		// ================= TEMPLATE ======================
		// =================================================

		Template template = new Template();

		template.setJanitors(janitors);

		template.setTasks(tasks);

		template.setAssignments(assignments);

		template.setShiftTime(get(data, "shift_time"));

		template.setFacilityRef("");

		request.setTemplate(template);

		return request;
	}
}
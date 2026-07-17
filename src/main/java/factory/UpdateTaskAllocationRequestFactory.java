package factory;

import java.util.Map;

import requestModel.UpdateTaskAllocationRequest;

public final class UpdateTaskAllocationRequestFactory {

    private UpdateTaskAllocationRequestFactory() {
    }

    // =====================================================

    public static UpdateTaskAllocationRequest create(

            Map<String, String> data) {

        UpdateTaskAllocationRequest request =
                new UpdateTaskAllocationRequest();

        // =====================================================
        // COMMON FIELDS
        // =====================================================

        request.setId(

                data.get("allocation_ids")
                        .trim());

        request.setJanitorId(

                Integer.parseInt(
                        data.get("janitor_id")));

        request.setStartTime(

                data.get("task1_start")
                        .trim());

        request.setEndTime(

                data.get("task1_end")
                        .trim());

        // =====================================================
        // ASSIGN FLOW
        // =====================================================

        if ("assign".equalsIgnoreCase(
                data.get("action_type"))) {

            request.setAssign(true);

            request.setTaskTemplateId(

                    Integer.parseInt(
                            data.get("task_template_id")));
        }

        // =====================================================
        // REASSIGN FLOW
        // =====================================================

        else if ("reassign".equalsIgnoreCase(
                data.get("action_type"))) {

            request.setReassign(true);
        }

        return request;
    }
}
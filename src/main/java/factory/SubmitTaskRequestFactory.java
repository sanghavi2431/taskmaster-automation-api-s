package factory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import requestModel.SubmitTaskRequest;
import requestModel.TaskData;

public final class SubmitTaskRequestFactory {

    private SubmitTaskRequestFactory() {
    }

    // =====================================================

    public static SubmitTaskRequest create(
            Map<String, String> data) {

        SubmitTaskRequest request =
                new SubmitTaskRequest();

        request.setAllocationId(
                data.get("allocation_ids"));

        request.setData(
                buildTaskData(data));

        return request;
    }

    // =====================================================

    private static List<TaskData> buildTaskData(
            Map<String, String> data) {

        String[] taskIds =
                data.get("task_ids")
                        .split(",");

        String[] taskNames =
                data.get("task_names")
                        .split(",");

        Integer status =1;
//                Integer.parseInt(
//                        data.get("status"));

        if (taskIds.length != taskNames.length) {

            throw new IllegalArgumentException(

                    "Task IDs count and Task Names count must match");
        }

        List<TaskData> tasks =
                new ArrayList<>();

        for (int i = 0; i < taskIds.length; i++) {

            TaskData task =
                    new TaskData();

            task.setTaskId(
                    taskIds[i].trim());

            task.setTaskName(
                    taskNames[i].trim());

            task.setStatus(
                    status);

            tasks.add(task);
        }

        return tasks;
    }
}
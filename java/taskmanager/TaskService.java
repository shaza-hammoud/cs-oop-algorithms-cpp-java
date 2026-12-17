package taskmanager;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TaskService {
    private final Map<Integer, Task> store = new LinkedHashMap<>();

    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        if (store.containsKey(task.getId())) {
            throw new IllegalArgumentException("Duplicate task ID: " + task.getId());
        }
        store.put(task.getId(), task);
    }

    public void updateStatus(int taskId, TaskStatus nextStatus) {
        Task task = store.get(taskId);
        if (task == null) {
            throw new IllegalArgumentException("Task not found: " + taskId);
        }
        task.transitionTo(nextStatus);
    }

    public List<Task> filterByStatus(TaskStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Task status filter cannot be null.");
        }
        List<Task> result = new ArrayList<>();
        for (Task task : store.values()) {
            if (task.getStatus() == status) {
                result.add(task);
            }
        }
        return result;
    }

    public List<Task> listSortedByPriority() {
        List<Task> sorted = new ArrayList<>(store.values());
        sorted.sort(Comparator.comparing(Task::getPriority).reversed().thenComparingInt(Task::getId));
        return sorted;
    }
}

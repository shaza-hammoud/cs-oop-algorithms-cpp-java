package taskmanager;

import java.util.List;

public class TaskManagerApp {
    public static void main(String[] args) {
        TaskService service = new TaskService();
        service.addTask(new Task(1, "Draft SRS Functional Requirements", Priority.HIGH));
        service.addTask(new Task(2, "Review UML Sequence Diagram", Priority.MEDIUM));
        service.addTask(new Task(3, "Archive Sprint Notes", Priority.LOW));

        service.updateStatus(1, TaskStatus.IN_PROGRESS);
        service.updateStatus(2, TaskStatus.DONE);

        System.out.println("Tasks sorted by priority:");
        List<Task> all = service.listSortedByPriority();
        for (Task t : all) {
            System.out.println(" - " + t);
        }

        List<Task> done = service.filterByStatus(TaskStatus.DONE);
        if (done.size() != 1 || done.get(0).getId() != 2) {
            throw new AssertionError("Expected exactly task #2 in DONE state.");
        }
        System.out.println("TaskManagerApp verification passed.");
    }
}

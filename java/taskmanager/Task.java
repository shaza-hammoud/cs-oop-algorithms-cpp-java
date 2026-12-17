package taskmanager;

import java.util.Objects;

public class Task {
    private final int id;
    private final String title;
    private final Priority priority;
    private TaskStatus status;

    public Task(int id, String title, Priority priority) {
        if (id <= 0) {
            throw new IllegalArgumentException("Task ID must be positive.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title must not be blank.");
        }
        this.id = id;
        this.title = title.trim();
        this.priority = Objects.requireNonNull(priority, "Priority is required.");
        this.status = TaskStatus.PENDING;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Priority getPriority() {
        return priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void transitionTo(TaskStatus nextStatus) {
        if (nextStatus == null) {
            throw new IllegalArgumentException("Next status cannot be null.");
        }
        if (this.status == TaskStatus.DONE && nextStatus != TaskStatus.DONE) {
            throw new IllegalStateException("Completed task cannot transition out of DONE.");
        }
        this.status = nextStatus;
    }

    @Override
    public String toString() {
        return String.format("#%d [%s | %s] %s", id, priority, status, title);
    }
}

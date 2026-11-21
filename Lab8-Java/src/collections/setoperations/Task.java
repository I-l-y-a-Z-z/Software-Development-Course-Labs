package collections.setoperations;

import java.util.Objects;

/** Project and description are the identity. Do not edit them while a task is in a set. */
public class Task implements Comparable<Task> {
    public enum Status { NOT_YET_ASSIGNED, ASSIGNED, IN_PROGRESS }
    public enum Priority { HIGH, MEDIUM, LOW }
    private String assignee;
    private String project;
    private String description;
    private Status status;
    private Priority priority;
    public Task(String assignee, String project, String description, Status status, Priority priority) {
        this.assignee = Objects.requireNonNull(assignee);
        this.project = Objects.requireNonNull(project);
        this.description = Objects.requireNonNull(description);
        this.status = Objects.requireNonNull(status);
        this.priority = Objects.requireNonNull(priority);
    }
    public String getAssignee() { return assignee; }
    public String getProject() { return project; }
    public String getDescription() { return description; }
    public Status getStatus() { return status; }
    public Priority getPriority() { return priority; }
    public void setAssignee(String value) { assignee = Objects.requireNonNull(value); }
    public void setProject(String value) { project = Objects.requireNonNull(value); }
    public void setDescription(String value) { description = Objects.requireNonNull(value); }
    public void setStatus(Status value) { status = Objects.requireNonNull(value); }
    public void setPriority(Priority value) { priority = Objects.requireNonNull(value); }
    @Override public int compareTo(Task other) {
        int result = project.compareTo(other.project);
        return result != 0 ? result : description.compareTo(other.description);
    }
    @Override public boolean equals(Object other) {
        return other instanceof Task task && project.equals(task.project) && description.equals(task.description);
    }
    @Override public int hashCode() { return Objects.hash(project, description); }
    @Override public String toString() {
        return "%s / %s [%s, %s, %s]".formatted(project, description, assignee, status, priority);
    }
}

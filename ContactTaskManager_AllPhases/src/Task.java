public class Task {
    String title;
    int deadline;      // days from now
    String priority;   // "high", "medium", "low"
    int duration;      // hours the task takes (used by the Phase 4 dynamic programming part)

    public Task(String title, int deadline, String priority) {
        this(title, deadline, priority, 1);   // default: 1 hour
    }

    public Task(String title, int deadline, String priority, int duration) {
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
        this.duration = Math.max(1, duration);
    }

    @Override
    public String toString() {
        return title + " | Deadline: " + deadline + " days | Priority: " + priority;
    }
}

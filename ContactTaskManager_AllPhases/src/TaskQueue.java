import java.util.ArrayList;
import java.util.List;

public class TaskQueue {
    private List<Task> queue = new ArrayList<>();

    public void enqueue(Task item) {
        queue.add(item);
    }

    public Task dequeue() {
        if (queue.isEmpty()) return null;
        return queue.remove(0);
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * A simple directed graph representing task dependencies.
 * An edge from "A" -> "B" means: Task A must be completed before Task B.
 * Stored as an adjacency list: each task title maps to a list of tasks
 * that depend on it (i.e., tasks that come right after it).
 */
public class Graph {
    private Map<String, List<String>> adjacencyList = new HashMap<>();

    // Ensure a task exists in the graph, even if it has no dependencies yet
    public void addTask(String taskTitle) {
        adjacencyList.putIfAbsent(taskTitle, new ArrayList<>());
    }

    // Add a directed edge: "from" must be completed before "to"
    public void addDependency(String from, String to) {
        addTask(from);
        addTask(to);
        adjacencyList.get(from).add(to);
    }

    // BFS traversal starting from a given task — shows the order in which
    // dependent tasks become reachable, level by level
    public List<String> bfsTraversal(String startTask) {
        List<String> visitedOrder = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();

        if (!adjacencyList.containsKey(startTask)) {
            return visitedOrder; // task not found in graph
        }

        queue.add(startTask);
        visited.add(startTask);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            visitedOrder.add(current);

            for (String neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return visitedOrder;
    }

    public void printGraph() {
        for (Map.Entry<String, List<String>> entry : adjacencyList.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    // Returns the direct dependents of a task (its immediate neighbors in the adjacency list)
    public List<String> getNeighbors(String task) {
        return adjacencyList.getOrDefault(task, new ArrayList<>());
    }

    // Returns all task names currently in the graph
    public Set<String> getAllTasks() {
        return adjacencyList.keySet();
    }
}

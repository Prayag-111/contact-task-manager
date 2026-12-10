import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Phase 4 - Backtracking: finding every valid order to do tasks.
 *
 * Problem: some tasks depend on others (Phase 2 Graph: an edge A -> B means
 * "A must be done before B"). List every order in which ALL tasks can be done
 * without breaking a dependency.
 *
 * Backtracking idea - build an order one task at a time:
 *     1. CHOOSE   a task that is ready (all tasks it depends on are already done)
 *     2. EXPLORE  continue building the order with the remaining tasks
 *     3. UNDO     take the choice back (backtrack) and try the next ready task
 * When the order contains every task, it is a valid answer and is saved.
 * If the dependencies form a loop (A needs B, B needs A), no task is ever
 * ready, so no complete order exists and the result is empty.
 *
 * Phase links: uses the Graph from Phase 2 and the Merge Sort from Phase 3
 * (to try tasks in alphabetical order, so the results are always in the same order).
 */
public class TaskOrderBacktracking {

    public static final int DEFAULT_LIMIT = 1000;

    public static List<List<String>> findAllOrders(Graph graph) {
        return findAllOrders(graph, DEFAULT_LIMIT);
    }

    // limit stops the search early, because the number of orders can be huge (up to n!)
    public static List<List<String>> findAllOrders(Graph graph, int limit) {
        List<String> names = new ArrayList<>(graph.getAllTasks());
        List<String> tasks = SortingAlgorithms.mergeSort(names, (a, b) -> a.compareTo(b));

        // indegree = how many unfinished tasks each task is still waiting for
        Map<String, Integer> indegree = new HashMap<>();
        for (String t : tasks) {
            indegree.put(t, 0);
        }
        for (String t : tasks) {
            for (String next : graph.getNeighbors(t)) {
                indegree.put(next, indegree.get(next) + 1);
            }
        }

        List<List<String>> results = new ArrayList<>();
        backtrack(graph, tasks, indegree, new HashSet<>(), new ArrayList<>(), results, limit);
        return results;
    }

    private static void backtrack(Graph graph, List<String> tasks, Map<String, Integer> indegree,
                                  Set<String> used, List<String> current,
                                  List<List<String>> results, int limit) {
        if (results.size() >= limit) {
            return;
        }
        if (current.size() == tasks.size()) {
            results.add(new ArrayList<>(current));      // a complete valid order
            return;
        }

        for (String t : tasks) {
            if (!used.contains(t) && indegree.get(t) == 0) {
                // 1. CHOOSE t
                used.add(t);
                current.add(t);
                for (String next : graph.getNeighbors(t)) {
                    indegree.put(next, indegree.get(next) - 1);
                }

                // 2. EXPLORE the rest
                backtrack(graph, tasks, indegree, used, current, results, limit);

                // 3. UNDO the choice (backtrack)
                for (String next : graph.getNeighbors(t)) {
                    indegree.put(next, indegree.get(next) + 1);
                }
                current.remove(current.size() - 1);
                used.remove(t);
            }
        }
    }

    // Independent check used in testing: does this order respect every dependency?
    public static boolean isValidOrder(Graph graph, List<String> order) {
        Map<String, Integer> position = new HashMap<>();
        for (int i = 0; i < order.size(); i++) {
            position.put(order.get(i), i);
        }
        if (order.size() != graph.getAllTasks().size()) {
            return false;
        }
        for (String t : graph.getAllTasks()) {
            if (!position.containsKey(t)) {
                return false;
            }
            for (String next : graph.getNeighbors(t)) {
                if (!position.containsKey(next) || position.get(t) >= position.get(next)) {
                    return false;
                }
            }
        }
        return true;
    }

    // Readable text version, used by both the console demo and the GUI
    public static String format(List<List<String>> orders) {
        if (orders.isEmpty()) {
            return "No valid order exists (the dependencies form a loop).";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Found ").append(orders.size()).append(" valid order(s):\n");
        int number = 1;
        for (List<String> order : orders) {
            sb.append("  ").append(number++).append(". ").append(String.join(" -> ", order)).append("\n");
        }
        return sb.toString().trim();
    }
}

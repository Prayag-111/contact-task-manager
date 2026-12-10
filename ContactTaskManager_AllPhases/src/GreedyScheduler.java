import java.util.ArrayList;
import java.util.List;

/**
 * Phase 4 - Greedy technique: Task Scheduling (Job Sequencing with Deadlines).
 *
 * Problem: each task takes ONE day and must be done on or before its deadline.
 * Only one task can be done per day, so not every task may fit.
 * Goal: choose and place tasks so the total "profit" is as high as possible,
 * where profit comes from priority (high = 3, medium = 2, low = 1).
 *
 * Greedy idea:
 *   1. Consider tasks in order of highest profit first (ties: earliest deadline first).
 *   2. Put each task in the LATEST free day that is still on or before its deadline,
 *      which keeps earlier days open for other tasks.
 *   3. If no free day exists, skip the task.
 *
 * Phase 3 link: step 1 reuses SortingAlgorithms.mergeSort().
 */
public class GreedyScheduler {

    // Holds the outcome of one scheduling run
    public static class Result {
        public Task[] slots;                          // slots[day] = task done that day (index 0 unused)
        public List<Task> skipped = new ArrayList<>();
        public int totalProfit = 0;
        public int scheduledCount = 0;
    }

    // Priority -> profit
    public static int profitOf(Task t) {
        String p = t.priority.toLowerCase();
        if (p.equals("high")) return 3;
        if (p.equals("medium")) return 2;
        return 1;
    }

    public static Result schedule(List<Task> tasks) {
        int n = tasks.size();
        Result result = new Result();
        result.slots = new Task[n + 1];               // at most n useful days

        // Step 1: greedy order - highest profit first, then earliest deadline
        List<Task> ordered = SortingAlgorithms.mergeSort(tasks, (a, b) -> {
            int byProfit = profitOf(b) - profitOf(a);
            return byProfit != 0 ? byProfit : a.deadline - b.deadline;
        });

        // Steps 2-3: place each task in the latest free day <= its deadline
        for (Task t : ordered) {
            boolean placed = false;
            for (int day = Math.min(t.deadline, n); day >= 1; day--) {
                if (result.slots[day] == null) {
                    result.slots[day] = t;
                    result.totalProfit += profitOf(t);
                    result.scheduledCount++;
                    placed = true;
                    break;
                }
            }
            if (!placed) {
                result.skipped.add(t);
            }
        }
        return result;
    }

    // Readable text version, used by both the console demo and the GUI
    public static String format(Result r) {
        StringBuilder sb = new StringBuilder();
        sb.append("Schedule (one task per day):\n");
        if (r.scheduledCount == 0) {
            sb.append("  (nothing scheduled)\n");
        }
        for (int day = 1; day < r.slots.length; day++) {
            Task t = r.slots[day];
            if (t != null) {
                sb.append("  Day ").append(day).append(": ").append(t.title)
                  .append(" (").append(t.priority).append(", deadline ").append(t.deadline)
                  .append(", profit ").append(profitOf(t)).append(")\n");
            }
        }
        if (r.skipped.isEmpty()) {
            sb.append("Skipped: none\n");
        } else {
            sb.append("Skipped (no free day before deadline):\n");
            for (Task t : r.skipped) {
                sb.append("  ").append(t.title).append(" (").append(t.priority)
                  .append(", deadline ").append(t.deadline).append(")\n");
            }
        }
        sb.append("Scheduled: ").append(r.scheduledCount)
          .append(" | Total profit: ").append(r.totalProfit);
        return sb.toString();
    }
}

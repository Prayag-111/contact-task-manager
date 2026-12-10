import java.util.ArrayList;
import java.util.List;

/**
 * Phase 4 - Dynamic Programming: choosing the best tasks for a time budget
 * (the classic 0/1 knapsack problem).
 *
 * Problem: you have a limited number of hours. Each task costs its duration
 * (hours) and is worth its priority value (high = 3, medium = 2, low = 1).
 * Each task is either taken whole or left out. Choose the set of tasks with
 * the highest total value that fits in the budget.
 *
 * Why dynamic programming: trying every possible set of tasks grows as 2^n.
 * DP solves each small sub-problem once and reuses the answer:
 *     dp[i][c] = best total value using only the first i tasks with c hours available
 *
 * Each task has two choices:
 *     leave it out : dp[i][c] = dp[i-1][c]
 *     take it      : dp[i][c] = dp[i-1][c - duration] + value   (only if duration <= c)
 * and dp[i][c] keeps the larger of the two.
 */
public class KnapsackScheduler {

    public static class Result {
        public List<Task> chosen = new ArrayList<>();
        public List<Task> notChosen = new ArrayList<>();
        public int budget = 0;
        public int totalValue = 0;
        public int hoursUsed = 0;
    }

    public static Result select(List<Task> tasks, int budget) {
        int n = tasks.size();
        budget = Math.max(0, budget);
        Result result = new Result();
        result.budget = budget;

        // Step 1: fill the table
        int[][] dp = new int[n + 1][budget + 1];
        for (int i = 1; i <= n; i++) {
            Task t = tasks.get(i - 1);
            int weight = t.duration;
            int value = GreedyScheduler.profitOf(t);

            for (int c = 0; c <= budget; c++) {
                dp[i][c] = dp[i - 1][c];                          // leave the task out
                if (weight <= c && dp[i - 1][c - weight] + value > dp[i][c]) {
                    dp[i][c] = dp[i - 1][c - weight] + value;     // take the task
                }
            }
        }
        result.totalValue = dp[n][budget];

        // Step 2: walk backwards through the table to find which tasks were taken
        int c = budget;
        for (int i = n; i >= 1; i--) {
            Task t = tasks.get(i - 1);
            if (dp[i][c] != dp[i - 1][c]) {
                result.chosen.add(0, t);
                result.hoursUsed += t.duration;
                c -= t.duration;
            } else {
                result.notChosen.add(0, t);
            }
        }
        return result;
    }

    // Readable text version, used by both the console demo and the GUI
    public static String format(Result r) {
        StringBuilder sb = new StringBuilder();
        sb.append("Budget: ").append(r.budget).append(" hours\n");
        sb.append("Chosen tasks:\n");
        if (r.chosen.isEmpty()) {
            sb.append("  (none)\n");
        }
        for (Task t : r.chosen) {
            sb.append("  ").append(t.title).append(" (").append(t.priority).append(", ")
              .append(t.duration).append("h, value ").append(GreedyScheduler.profitOf(t)).append(")\n");
        }
        sb.append("Not chosen:\n");
        if (r.notChosen.isEmpty()) {
            sb.append("  (none)\n");
        }
        for (Task t : r.notChosen) {
            sb.append("  ").append(t.title).append(" (").append(t.priority).append(", ")
              .append(t.duration).append("h, value ").append(GreedyScheduler.profitOf(t)).append(")\n");
        }
        sb.append("Hours used: ").append(r.hoursUsed).append(" of ").append(r.budget)
          .append(" | Total value: ").append(r.totalValue);
        return sb.toString();
    }
}

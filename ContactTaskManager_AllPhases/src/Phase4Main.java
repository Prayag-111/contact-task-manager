import java.util.ArrayList;
import java.util.List;

/*
 * Personal Contact & Task Manager
 * Phase 4: Basic Algorithmic Problem Solving
 * ------------------------------------------------
 * Entry point for Phase 4 - run this file to execute the demo.
 *
 * Covers three techniques, each applied to the project's own data:
 * - Part A: Greedy               - schedule tasks by deadline and priority (GreedyScheduler)
 * - Part B: Dynamic Programming  - pick the best tasks for a time budget (KnapsackScheduler)
 * - Part C: Backtracking         - find every valid task order given dependencies (TaskOrderBacktracking)
 * Final testing: several use-cases per technique, each with a PASS/FAIL check
 */

public class Phase4Main {

    static int passed = 0, failed = 0;

    static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("  [PASS] " + name); }
        else           { failed++; System.out.println("  [FAIL] " + name); }
    }

    public static void main(String[] args) {
        partAGreedy();
        partBDynamicProgramming();
        partCBacktracking();

        System.out.println("\n=== Test summary: " + passed + " passed, " + failed + " failed ===");
    }

    // =========================================================
    // PART A: GREEDY - task scheduling with deadlines
    // =========================================================
    static void partAGreedy() {
        System.out.println("##### PART A: GREEDY (task scheduling) #####");

        System.out.println("\n=== A1: Mixed workload ===");
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("Submit report", 5, "high"));
        tasks.add(new Task("Buy groceries", 2, "low"));
        tasks.add(new Task("Call client", 1, "high"));
        tasks.add(new Task("Fix bug", 3, "medium"));
        tasks.add(new Task("Review PR", 4, "medium"));
        tasks.add(new Task("Update docs", 2, "medium"));
        tasks.add(new Task("Team meeting", 1, "low"));

        GreedyScheduler.Result r1 = GreedyScheduler.schedule(tasks);
        System.out.println(GreedyScheduler.format(r1));
        check("5 tasks scheduled", r1.scheduledCount == 5);
        check("2 tasks skipped", r1.skipped.size() == 2);
        check("total profit is 12", r1.totalProfit == 12);
        check("Day 1 is 'Call client'", r1.slots[1].title.equals("Call client"));
        check("Day 5 is 'Submit report'", r1.slots[5].title.equals("Submit report"));

        System.out.println("\n=== A2: Empty task list ===");
        GreedyScheduler.Result r2 = GreedyScheduler.schedule(new ArrayList<>());
        System.out.println(GreedyScheduler.format(r2));
        check("nothing scheduled", r2.scheduledCount == 0 && r2.totalProfit == 0);

        System.out.println("\n=== A3: All tasks due on day 1 ===");
        List<Task> sameDay = new ArrayList<>();
        sameDay.add(new Task("A", 1, "low"));
        sameDay.add(new Task("B", 1, "high"));
        sameDay.add(new Task("C", 1, "medium"));
        GreedyScheduler.Result r3 = GreedyScheduler.schedule(sameDay);
        System.out.println(GreedyScheduler.format(r3));
        check("only the high-priority task is kept", r3.scheduledCount == 1 && r3.slots[1].title.equals("B"));
        check("total profit is 3", r3.totalProfit == 3);

        System.out.println("\n=== A4: Every task fits ===");
        List<Task> allFit = new ArrayList<>();
        allFit.add(new Task("A", 1, "low"));
        allFit.add(new Task("B", 2, "high"));
        allFit.add(new Task("C", 3, "medium"));
        GreedyScheduler.Result r4 = GreedyScheduler.schedule(allFit);
        System.out.println(GreedyScheduler.format(r4));
        check("all 3 scheduled, none skipped", r4.scheduledCount == 3 && r4.skipped.isEmpty());
        check("total profit is 6", r4.totalProfit == 6);

        System.out.println("\nWhy greedy: taking the highest-profit task first and placing it as late as");
        System.out.println("possible never blocks a better choice. Cost: O(n log n) sort + O(n^2) placement.");
    }

    // =========================================================
    // PART B: DYNAMIC PROGRAMMING - knapsack (best tasks for a time budget)
    // =========================================================
    static void partBDynamicProgramming() {
        System.out.println("\n\n##### PART B: DYNAMIC PROGRAMMING (time-budget knapsack) #####");

        System.out.println("\n=== B1: Five tasks, 6-hour budget ===");
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("Submit report", 5, "high", 3));
        tasks.add(new Task("Buy groceries", 2, "low", 1));
        tasks.add(new Task("Call client", 1, "high", 2));
        tasks.add(new Task("Fix bug", 3, "medium", 4));
        tasks.add(new Task("Review PR", 4, "medium", 2));

        KnapsackScheduler.Result r1 = KnapsackScheduler.select(tasks, 6);
        System.out.println(KnapsackScheduler.format(r1));
        check("total value is 7", r1.totalValue == 7);
        check("uses exactly 6 hours", r1.hoursUsed == 6);
        check("3 tasks chosen", r1.chosen.size() == 3);
        check("'Fix bug' is left out", r1.notChosen.stream().anyMatch(t -> t.title.equals("Fix bug")));

        System.out.println("\n=== B2: Best set is not 'highest value first' ===");
        List<Task> tricky = new ArrayList<>();
        tricky.add(new Task("A", 1, "high", 5));
        tricky.add(new Task("B", 1, "medium", 3));
        tricky.add(new Task("C", 1, "medium", 3));
        KnapsackScheduler.Result r2 = KnapsackScheduler.select(tricky, 6);
        System.out.println(KnapsackScheduler.format(r2));
        check("picks B and C (value 4) instead of A alone (value 3)",
              r2.totalValue == 4 && r2.chosen.size() == 2);

        System.out.println("\n=== B3: Zero budget ===");
        KnapsackScheduler.Result r3 = KnapsackScheduler.select(tasks, 0);
        System.out.println(KnapsackScheduler.format(r3));
        check("nothing chosen", r3.chosen.isEmpty() && r3.totalValue == 0);

        System.out.println("\n=== B4: Budget large enough for everything ===");
        KnapsackScheduler.Result r4 = KnapsackScheduler.select(tasks, 100);
        System.out.println(KnapsackScheduler.format(r4));
        check("all 5 chosen, total value 11", r4.chosen.size() == 5 && r4.totalValue == 11);

        System.out.println("\nWhy DP: trying every set of tasks takes 2^n steps; the table solves each");
        System.out.println("small sub-problem once. Cost: O(n x budget).");
    }

    // =========================================================
    // PART C: BACKTRACKING - every valid task order
    // =========================================================
    static void partCBacktracking() {
        System.out.println("\n\n##### PART C: BACKTRACKING (valid task orders) #####");

        System.out.println("\n=== C1: Project dependency graph (from Phase 2) ===");
        Graph g = new Graph();
        g.addDependency("Design", "Development");
        g.addDependency("Development", "Testing");
        g.addDependency("Development", "Documentation");
        g.addDependency("Testing", "Deployment");
        g.addDependency("Documentation", "Deployment");
        List<List<String>> orders = TaskOrderBacktracking.findAllOrders(g);
        System.out.println(TaskOrderBacktracking.format(orders));
        check("2 valid orders found", orders.size() == 2);
        boolean allValid = true;
        for (List<String> o : orders) {
            if (!TaskOrderBacktracking.isValidOrder(g, o)) allValid = false;
        }
        check("every order respects the dependencies", allValid);
        check("every order starts with Design and ends with Deployment",
              orders.stream().allMatch(o -> o.get(0).equals("Design") && o.get(o.size() - 1).equals("Deployment")));

        System.out.println("\n=== C2: Circular dependency (A needs B, B needs A) ===");
        Graph loop = new Graph();
        loop.addDependency("A", "B");
        loop.addDependency("B", "A");
        List<List<String>> none = TaskOrderBacktracking.findAllOrders(loop);
        System.out.println(TaskOrderBacktracking.format(none));
        check("no valid order exists", none.isEmpty());

        System.out.println("\n=== C3: One task, no dependencies ===");
        Graph single = new Graph();
        single.addTask("Only task");
        List<List<String>> one = TaskOrderBacktracking.findAllOrders(single);
        System.out.println(TaskOrderBacktracking.format(one));
        check("exactly 1 order", one.size() == 1);

        System.out.println("\n=== C4: Three independent tasks (any order works) ===");
        Graph free = new Graph();
        free.addTask("X");
        free.addTask("Y");
        free.addTask("Z");
        List<List<String>> six = TaskOrderBacktracking.findAllOrders(free);
        System.out.println(TaskOrderBacktracking.format(six));
        check("3! = 6 orders", six.size() == 6);

        System.out.println("\nWhy backtracking: it builds an order step by step and undoes a choice to try");
        System.out.println("the alternatives. Worst case grows as n! (no dependencies at all).");
    }
}

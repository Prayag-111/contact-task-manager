# Personal Contact & Task Manager

A Java project built phase by phase, following the course's Data Structures
& Algorithms roadmap. **This single folder contains ALL phases** — there is
no need for separate zips or folders per phase.

## Quick Reference: Which File = Which Phase?

| File                          | Phase   | What it does                                      |
|--------------------------------|---------|-----------------------------------------------------|
| `Contact.java`                 | Phase 1 | Contact data record                                 |
| `Task.java`                    | Phase 1 | Task data record                                    |
| `Node.java`                    | Phase 1 | Linked list node                                    |
| `LinkedList.java`              | Phase 1 | Custom linked list (insert/delete/traverse)         |
| `UndoStack.java`                | Phase 1 | Stack — powers the undo feature                     |
| `TaskQueue.java`                | Phase 1 | Queue — FIFO task processing                        |
| `ExpressionChecker.java`        | Phase 1 | Stack-based balanced-parentheses checker            |
| `ContactTaskManager.java`       | Phase 1 | Ties everything together                            |
| `Main.java`                     | Phase 1 | ▶ **RUN THIS for the Phase 1 console demo**         |
| `TreeNode.java`                 | Phase 2 | Generic binary tree node                            |
| `BinaryTree.java`               | Phase 2 | Binary tree + inorder/preorder/postorder traversals |
| `ContactBST.java`               | Phase 2 | Binary Search Tree of contacts, sorted by name      |
| `Graph.java`                    | Phase 2 | Task dependency graph (adjacency list) + BFS        |
| `Phase2Main.java`               | Phase 2 | ▶ **RUN THIS for the Phase 2 console demo**         |
| `SortingAlgorithms.java`        | Phase 3 | Insertion Sort and Merge Sort                       |
| `SearchAlgorithms.java`         | Phase 3 | Linear Search and Binary Search                     |
| `Phase3Main.java`               | Phase 3 | ▶ **RUN THIS for the Phase 3 console demo**         |
| `GreedyScheduler.java`          | Phase 4 | Greedy: task scheduling with deadlines             |
| `KnapsackScheduler.java`        | Phase 4 | Dynamic programming: best tasks for a time budget   |
| `TaskOrderBacktracking.java`    | Phase 4 | Backtracking: every valid task order given dependencies |
| `Phase4Main.java`               | Phase 4 | ▶ **RUN THIS for the Phase 4 console demo**         |
| `GUI.java`                      | Dashboard (optional, not part of official phases) | ▶ **RUN THIS for the visual dashboard** |
| `dashboard.html` (in the project root, next to `src`) | Web dashboard (optional) | ▶ **Double-click to open in your browser**. A web version of the interface with matching tabs, no Java needed |

The ▶ entry-point files (`Main`, `Phase2Main`, `Phase3Main`, `Phase4Main`) each
have a comment block at the top stating which phase they cover. For every
other file, use the table above.

## How to Run in VS Code

1. Install the **Extension Pack for Java** (by Microsoft), if you haven't already.
2. Open this `ContactTaskManager` folder in VS Code (`File → Open Folder...`).
3. Wait for the bottom status bar to show **"Java: Ready"**.
4. Open one of the four ▶ files above (`Main.java`, `Phase2Main.java`,
   `Phase3Main.java`, or `GUI.java`) and click the **Run** button above
   `public static void main` — or press `F5` and pick the matching entry
   from the dropdown.

## What Each Phase Covers (Course Content Mapping)

### Phase 1 — Linear Data Structures (CLO1)
| Requirement                  | Where it lives                                  |
|-------------------------------|--------------------------------------------------|
| Input data definitions        | `Contact.java`, `Task.java`                      |
| Linked list for storage       | `Node.java`, `LinkedList.java`                   |
| Insert / delete / traverse    | Methods inside `LinkedList.java`                 |
| Stack (undo)                  | `UndoStack.java`                                 |
| Queue (task order)            | `TaskQueue.java`                                 |
| Simple expression handling    | `ExpressionChecker.java`                         |

### Phase 2 — Hierarchical and Graph Structures (CLO2)
| Requirement                          | Where it lives                          |
|----------------------------------------|------------------------------------------|
| Binary tree for structured storage     | `TreeNode.java`, `BinaryTree.java`       |
| Tree traversals (in/pre/postorder)     | Methods inside `BinaryTree.java`         |
| Binary Search Tree for efficient access| `ContactBST.java`                        |
| Basic graph representation             | `Graph.java` (adjacency list)            |
| Simple traversal (BFS)                 | `Graph.bfsTraversal()`                   |

### Phase 3 — Searching and Sorting Operations (CLO2)
| Requirement                     | Where it lives                                    |
|-----------------------------------|----------------------------------------------------|
| Linear search                     | `SearchAlgorithms.linearSearch()`                  |
| Binary search                     | `SearchAlgorithms.binarySearch()`                  |
| Sorting techniques                | `SortingAlgorithms.insertionSort()` and `.mergeSort()` |
| Performance comparison            | Printed at the end of `Phase3Main.java`            |
| Integrated into project workflow  | "Search & Sort (Phase 3)" tab in `GUI.java`        |

**Performance notes:**
- Linear Search: O(n) — works on any list, sorted or not.
- Binary Search: O(log n) — much faster, but the list MUST be sorted first.
- Insertion Sort: O(n²) worst case — simple, good for small/nearly-sorted lists.
- Merge Sort: O(n log n) — more efficient for larger, unordered lists.

### GUI Dashboard (optional, not part of the official course phases)
`GUI.java` provides a Swing-based desktop interface with 6 tabs:
- **Contacts (Phase 1)** — add, delete, undo, and view contacts
- **Tasks (Phase 1)** — add, delete, process next (queue), and view tasks. Each task has an optional *Duration in hours* (blank = 1), used by the DP tab
- **Trees (Phase 2)** — BST-sorted contacts; binary tree traversals of task titles
- **Graph (Phase 2)** — task dependency graph + BFS from any task
- **Search & Sort (Phase 3)** — sort/search real Contact and Task data
- **Problem Solving (Phase 4)** — one tab with three buttons: *Greedy* (schedule your tasks by deadline and priority), *DP* (pick the best tasks that fit a time budget in hours) and *Backtracking* (list every valid order for the demo dependency graph)

### Phase 4 — Basic Algorithmic Problem Solving (CLO3)
Three techniques, each applied to the project's own data:

| Technique | Problem solved | Where it lives |
|---|---|---|
| **Greedy** | Schedule tasks by deadline and priority, one task per day | `GreedyScheduler.schedule()` |
| **Dynamic programming** | Pick the best set of tasks that fits a time budget (0/1 knapsack) | `KnapsackScheduler.select()` |
| **Backtracking** | List every valid order to do tasks that depend on each other | `TaskOrderBacktracking.findAllOrders()` |

| Requirement                         | Where it lives                                         |
|---------------------------------------|---------------------------------------------------------|
| Integrated into the application flow  | the "Problem Solving (Phase 4)" tab in `GUI.java` (uses the tasks you enter); also reuses `SortingAlgorithms.mergeSort()` (Phase 3) and `Graph` (Phase 2) |
| Final testing and demonstration of use-cases | `Phase4Main.java` — 12 use-cases with 23 PASS/FAIL checks |

**Greedy:** each task takes one day and must be done by its deadline; profit
comes from priority (high 3, medium 2, low 1). Take the highest-profit task
first (ties: earliest deadline) and place it on the latest free day on or
before its deadline; skip it if none is free.

**Dynamic programming:** each task costs its duration (hours) and is worth its
priority value. A table `dp[i][c]` stores the best value using the first `i`
tasks with `c` hours available; each task is either left out or taken.

**Backtracking:** build an order one task at a time: choose a task that is
ready (everything it depends on is done), explore the rest, then undo the choice
and try the next one. A loop in the dependencies gives no valid order.

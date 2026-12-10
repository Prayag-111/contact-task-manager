import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Personal Contact & Task Manager - GUI Dashboard
 * -------------------------------------------------
 * A Swing-based interface covering:
 *   Tab 1: Contacts   (Phase 1 - Linked List, Stack undo)
 *   Tab 2: Tasks      (Phase 1 - Linked List, Queue processing)
 *   Tab 3: Trees      (Phase 2 - Binary Tree traversals, Contact BST)
 *   Tab 4: Graph      (Phase 2 - Task dependency graph + BFS)
 *
 * Run this file's main() to launch the window.
 */
public class GUI extends JFrame {

    private final ContactTaskManager manager = new ContactTaskManager();

    // ---- Contacts tab components ----
    private JTextField nameField, phoneField, emailField, deleteNameField;
    private JTextArea contactsArea;

    // ---- Tasks tab components ----
    private JTextField titleField, deadlineField, priorityField, durationField, deleteTitleField;
    private JTextArea tasksArea;

    // ---- Trees tab components ----
    private JTextArea treeArea;

    // ---- Graph tab components ----
    private JTextField bfsStartField;
    private JTextArea graphArea;

    // ---- Search & Sort tab components (Phase 3) ----
    private JTextArea searchSortArea;
    private JTextField binarySearchNameField, linearSearchTitleField;

    // ---- Problem Solving tab components (Phase 4) ----
    private JTextArea phase4Area;
    private JTextField dpBudgetField;

    public GUI() {
        setTitle("Personal Contact & Task Manager — Phases 1-4 Demo");
        setSize(780, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Contacts (Phase 1)", buildContactsTab());
        tabs.addTab("Tasks (Phase 1)", buildTasksTab());
        tabs.addTab("Trees (Phase 2)", buildTreesTab());
        tabs.addTab("Graph (Phase 2)", buildGraphTab());
        tabs.addTab("Search & Sort (Phase 3)", buildSearchSortTab());
        tabs.addTab("Problem Solving (Phase 4)", buildPhase4Tab());

        add(tabs);
    }

    // ==========================================================
    // TAB 1: CONTACTS
    // ==========================================================
    private JPanel buildContactsTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        nameField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();
        deleteNameField = new JTextField();

        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Phone:"));
        form.add(phoneField);
        form.add(new JLabel("Email:"));
        form.add(emailField);
        form.add(new JLabel("Delete by name:"));
        form.add(deleteNameField);

        JButton addBtn = new JButton("Add Contact");
        JButton deleteBtn = new JButton("Delete Contact");
        JButton undoBtn = new JButton("Undo Last Delete");
        JButton refreshBtn = new JButton("Refresh List");

        JPanel buttons = new JPanel(new GridLayout(1, 4, 5, 5));
        buttons.add(addBtn);
        buttons.add(deleteBtn);
        buttons.add(undoBtn);
        buttons.add(refreshBtn);

        contactsArea = new JTextArea();
        contactsArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(contactsArea);

        JPanel top = new JPanel(new BorderLayout(5, 5));
        top.add(buildHeader("Phase 1 — Linked List storage, Stack-based undo"), BorderLayout.NORTH);
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        addBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            if (name.isEmpty()) {
                showError("Name cannot be empty.");
                return;
            }
            manager.addContact(name, phone, email);
            nameField.setText("");
            phoneField.setText("");
            emailField.setText("");
            refreshContacts();
        });

        deleteBtn.addActionListener(e -> {
            String name = deleteNameField.getText().trim();
            if (name.isEmpty()) {
                showError("Enter a name to delete.");
                return;
            }
            manager.deleteContact(name);
            deleteNameField.setText("");
            refreshContacts();
        });

        undoBtn.addActionListener(e -> {
            manager.undo();
            refreshContacts();
        });

        refreshBtn.addActionListener(e -> refreshContacts());

        return panel;
    }

    private void refreshContacts() {
        StringBuilder sb = new StringBuilder();
        List<Contact> contacts = manager.contacts.traverse();
        if (contacts.isEmpty()) {
            sb.append("(no contacts yet)");
        } else {
            for (Contact c : contacts) {
                sb.append(c).append("\n");
            }
        }
        contactsArea.setText(sb.toString());
    }

    // ==========================================================
    // TAB 2: TASKS
    // ==========================================================
    private JPanel buildTasksTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        titleField = new JTextField();
        deadlineField = new JTextField();
        priorityField = new JTextField();
        durationField = new JTextField();
        deleteTitleField = new JTextField();

        form.add(new JLabel("Title:"));
        form.add(titleField);
        form.add(new JLabel("Deadline (days):"));
        form.add(deadlineField);
        form.add(new JLabel("Priority (high/medium/low):"));
        form.add(priorityField);
        form.add(new JLabel("Duration in hours (optional, default 1):"));
        form.add(durationField);
        form.add(new JLabel("Delete by title:"));
        form.add(deleteTitleField);

        JButton addBtn = new JButton("Add Task");
        JButton deleteBtn = new JButton("Delete Task");
        JButton processBtn = new JButton("Process Next (Queue)");
        JButton refreshBtn = new JButton("Refresh List");

        JPanel buttons = new JPanel(new GridLayout(1, 4, 5, 5));
        buttons.add(addBtn);
        buttons.add(deleteBtn);
        buttons.add(processBtn);
        buttons.add(refreshBtn);

        tasksArea = new JTextArea();
        tasksArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(tasksArea);

        JPanel top = new JPanel(new BorderLayout(5, 5));
        top.add(buildHeader("Phase 1 — Linked List storage, Queue-based FIFO processing"), BorderLayout.NORTH);
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        addBtn.addActionListener(e -> {
            String title = titleField.getText().trim();
            String deadlineText = deadlineField.getText().trim();
            String priority = priorityField.getText().trim();
            if (title.isEmpty() || deadlineText.isEmpty() || priority.isEmpty()) {
                showError("All task fields are required.");
                return;
            }
            int deadline;
            try {
                deadline = Integer.parseInt(deadlineText);
            } catch (NumberFormatException ex) {
                showError("Deadline must be a whole number of days.");
                return;
            }
            int duration = 1;
            String durationText = durationField.getText().trim();
            if (!durationText.isEmpty()) {
                try {
                    duration = Integer.parseInt(durationText);
                } catch (NumberFormatException ex) {
                    showError("Duration must be a whole number of hours.");
                    return;
                }
            }
            manager.addTask(title, deadline, priority, duration);
            titleField.setText("");
            deadlineField.setText("");
            priorityField.setText("");
            durationField.setText("");
            refreshTasks();
        });

        deleteBtn.addActionListener(e -> {
            String title = deleteTitleField.getText().trim();
            if (title.isEmpty()) {
                showError("Enter a title to delete.");
                return;
            }
            manager.deleteTask(title);
            deleteTitleField.setText("");
            refreshTasks();
        });

        processBtn.addActionListener(e -> {
            manager.processNextTask();
            refreshTasks();
        });

        refreshBtn.addActionListener(e -> refreshTasks());

        return panel;
    }

    private void refreshTasks() {
        StringBuilder sb = new StringBuilder();
        List<Task> tasks = manager.tasks.traverse();
        if (tasks.isEmpty()) {
            sb.append("(no tasks yet)");
        } else {
            for (Task t : tasks) {
                sb.append(t).append("\n");
            }
        }
        tasksArea.setText(sb.toString());
    }

    // ==========================================================
    // TAB 3: TREES (Phase 2)
    // ==========================================================
    private JPanel buildTreesTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton bstBtn = new JButton("Show Contacts Sorted by Name (BST Inorder)");
        JButton binaryTreeBtn = new JButton("Show Task Titles in Binary Tree (In/Pre/Post)");

        JPanel buttons = new JPanel(new GridLayout(1, 2, 5, 5));
        buttons.add(bstBtn);
        buttons.add(binaryTreeBtn);

        JPanel top = new JPanel(new BorderLayout(5, 5));
        top.add(buildHeader("Phase 2 — Binary Tree traversals & Binary Search Tree"), BorderLayout.NORTH);
        top.add(buttons, BorderLayout.CENTER);

        treeArea = new JTextArea();
        treeArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(treeArea);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        bstBtn.addActionListener(e -> {
            ContactBST bst = new ContactBST();
            for (Contact c : manager.contacts.traverse()) {
                bst.insert(c);
            }
            StringBuilder sb = new StringBuilder("Contacts sorted by name (BST inorder):\n\n");
            List<Contact> sorted = bst.inorderTraversal();
            if (sorted.isEmpty()) {
                sb.append("(add some contacts first, in the Contacts tab)");
            } else {
                for (Contact c : sorted) {
                    sb.append(c).append("\n");
                }
            }
            treeArea.setText(sb.toString());
        });

        binaryTreeBtn.addActionListener(e -> {
            BinaryTree<String> tree = new BinaryTree<>();
            for (Task t : manager.tasks.traverse()) {
                tree.insert(t.title);
            }
            StringBuilder sb = new StringBuilder("Task titles stored in a Binary Tree:\n\n");
            if (manager.tasks.traverse().isEmpty()) {
                sb.append("(add some tasks first, in the Tasks tab)");
            } else {
                sb.append("Inorder:   ").append(tree.inorderTraversal()).append("\n");
                sb.append("Preorder:  ").append(tree.preorderTraversal()).append("\n");
                sb.append("Postorder: ").append(tree.postorderTraversal()).append("\n");
            }
            treeArea.setText(sb.toString());
        });

        return panel;
    }

    // ==========================================================
    // TAB 4: GRAPH (Phase 2)
    // ==========================================================
    private JPanel buildGraphTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel info = new JLabel(
            "<html>Demo dependency graph is preloaded:<br>" +
            "Design &rarr; Development &rarr; Testing / Documentation &rarr; Deployment</html>");

        JPanel headerBlock = new JPanel();
        headerBlock.setLayout(new BoxLayout(headerBlock, BoxLayout.Y_AXIS));
        headerBlock.add(buildHeader("Phase 2 — Graph (adjacency list) + BFS traversal"));
        headerBlock.add(info);

        JPanel top = new JPanel(new BorderLayout(5, 5));
        JPanel bfsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bfsStartField = new JTextField("Design", 15);
        JButton bfsBtn = new JButton("Run BFS from this task");
        bfsPanel.add(new JLabel("Start task:"));
        bfsPanel.add(bfsStartField);
        bfsPanel.add(bfsBtn);

        top.add(headerBlock, BorderLayout.NORTH);
        top.add(bfsPanel, BorderLayout.SOUTH);

        graphArea = new JTextArea();
        graphArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(graphArea);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        Graph graph = buildDemoGraph();

        bfsBtn.addActionListener(e -> {
            String start = bfsStartField.getText().trim();
            if (start.isEmpty()) {
                showError("Enter a task name to start BFS from.");
                return;
            }
            StringBuilder sb = new StringBuilder("Graph structure (adjacency list):\n");
            sb.append(graphToText(graph));
            sb.append("\nBFS traversal starting from '").append(start).append("':\n");
            List<String> bfsResult = graph.bfsTraversal(start);
            sb.append(bfsResult.isEmpty() ? "(task not found in graph)" : bfsResult.toString());
            graphArea.setText(sb.toString());
        });

        // Show initial state immediately
        graphArea.setText("Graph structure (adjacency list):\n" + graphToText(graph));

        return panel;
    }

    private Graph buildDemoGraph() {
        Graph graph = new Graph();
        graph.addDependency("Design", "Development");
        graph.addDependency("Development", "Testing");
        graph.addDependency("Development", "Documentation");
        graph.addDependency("Testing", "Deployment");
        graph.addDependency("Documentation", "Deployment");
        return graph;
    }

    // Rebuilds the adjacency list as readable text for the GUI (uses the real neighbor data,
    // not a BFS result, since BFS returns ALL reachable nodes, not just direct dependents)
    private String graphToText(Graph graph) {
        StringBuilder sb = new StringBuilder();
        for (String task : graph.getAllTasks()) {
            sb.append(task).append(" -> ").append(graph.getNeighbors(task)).append("\n");
        }
        return sb.toString();
    }

    // ==========================================================
    // TAB 5: SEARCH & SORT (Phase 3)
    // ==========================================================
    private JPanel buildSearchSortTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.add(buildHeader("Phase 3 — Insertion Sort, Merge Sort, Linear Search, Binary Search"));

        // --- Sorting buttons ---
        JPanel sortPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        JButton insertionSortBtn = new JButton("Sort Tasks by Deadline (Insertion Sort)");
        JButton mergeSortBtn = new JButton("Sort Contacts by Name (Merge Sort)");
        sortPanel.add(insertionSortBtn);
        sortPanel.add(mergeSortBtn);

        // --- Search controls ---
        JPanel searchPanel = new JPanel(new GridLayout(2, 3, 5, 5));
        linearSearchTitleField = new JTextField();
        binarySearchNameField = new JTextField();
        JButton linearSearchBtn = new JButton("Linear Search Task by Title");
        JButton binarySearchBtn = new JButton("Binary Search Contact by Name");

        searchPanel.add(new JLabel("Task title:"));
        searchPanel.add(linearSearchTitleField);
        searchPanel.add(linearSearchBtn);
        searchPanel.add(new JLabel("Contact name:"));
        searchPanel.add(binarySearchNameField);
        searchPanel.add(binarySearchBtn);

        top.add(sortPanel);
        top.add(Box.createVerticalStrut(10));
        top.add(searchPanel);

        searchSortArea = new JTextArea();
        searchSortArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(searchSortArea);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        insertionSortBtn.addActionListener(e -> {
            List<Task> taskList = manager.tasks.traverse();
            if (taskList.isEmpty()) {
                showError("Add some tasks first, in the Tasks tab.");
                return;
            }
            StringBuilder sb = new StringBuilder("Before: " + taskList + "\n\n");
            SortingAlgorithms.insertionSort(taskList, (a, b) -> a.deadline - b.deadline);
            sb.append("After (sorted by deadline):\n");
            for (Task t : taskList) sb.append(t).append("\n");
            searchSortArea.setText(sb.toString());
        });

        mergeSortBtn.addActionListener(e -> {
            List<Contact> contactList = manager.contacts.traverse();
            if (contactList.isEmpty()) {
                showError("Add some contacts first, in the Contacts tab.");
                return;
            }
            StringBuilder sb = new StringBuilder("Before: " + contactList + "\n\n");
            List<Contact> sorted = SortingAlgorithms.mergeSort(
                    contactList, (a, b) -> a.name.compareToIgnoreCase(b.name));
            sb.append("After (sorted by name):\n");
            for (Contact c : sorted) sb.append(c).append("\n");
            searchSortArea.setText(sb.toString());
        });

        linearSearchBtn.addActionListener(e -> {
            String title = linearSearchTitleField.getText().trim();
            if (title.isEmpty()) {
                showError("Enter a task title to search for.");
                return;
            }
            Task found = SearchAlgorithms.linearSearch(
                    manager.tasks.traverse(), t -> t.title.equalsIgnoreCase(title));
            searchSortArea.setText("Linear Search result for '" + title + "':\n"
                    + (found != null ? found.toString() : "Not found"));
        });

        binarySearchBtn.addActionListener(e -> {
            String name = binarySearchNameField.getText().trim();
            if (name.isEmpty()) {
                showError("Enter a contact name to search for.");
                return;
            }
            List<Contact> contactList = manager.contacts.traverse();
            if (contactList.isEmpty()) {
                showError("Add some contacts first, in the Contacts tab.");
                return;
            }
            // Binary search REQUIRES sorted data - sort first, then search
            List<Contact> sorted = SortingAlgorithms.mergeSort(
                    contactList, (a, b) -> a.name.compareToIgnoreCase(b.name));
            Contact target = new Contact(name, "", "");
            Contact found = SearchAlgorithms.binarySearch(
                    sorted, target, (a, b) -> a.name.compareToIgnoreCase(b.name));
            searchSortArea.setText("Binary Search result for '" + name + "' (list sorted first):\n"
                    + (found != null ? found.toString() : "Not found"));
        });

        return panel;
    }

    // ==========================================================
    // TAB 6: PROBLEM SOLVING (Phase 4) - Greedy, Dynamic Programming, Backtracking
    // ==========================================================
    private JPanel buildPhase4Tab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.add(buildHeader("Phase 4 - Greedy, Dynamic Programming and Backtracking on your tasks"));
        top.add(new JLabel("<html>Priority value: high = 3, medium = 2, low = 1. "
                + "Add your tasks first in the Tasks tab (each task can have a duration in hours).</html>"));
        top.add(Box.createVerticalStrut(8));

        JPanel row1 = new JPanel(new GridLayout(1, 2, 5, 5));
        JButton greedyBtn = new JButton("Greedy: Build Schedule (one task per day)");
        JButton backtrackBtn = new JButton("Backtracking: Find All Valid Task Orders");
        row1.add(greedyBtn);
        row1.add(backtrackBtn);
        top.add(row1);
        top.add(Box.createVerticalStrut(6));

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dpBudgetField = new JTextField("6", 6);
        JButton dpBtn = new JButton("DP: Pick Best Tasks");
        row2.add(new JLabel("Time budget (hours, for DP):"));
        row2.add(dpBudgetField);
        row2.add(dpBtn);
        top.add(row2);

        phase4Area = new JTextArea();
        phase4Area.setEditable(false);
        JScrollPane scroll = new JScrollPane(phase4Area);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        greedyBtn.addActionListener(e -> {
            List<Task> taskList = manager.tasks.traverse();
            if (taskList.isEmpty()) {
                showError("Add some tasks first, in the Tasks tab.");
                return;
            }
            phase4Area.setText("GREEDY - schedule tasks (one per day, each by its deadline, highest priority first)\n\n"
                    + GreedyScheduler.format(GreedyScheduler.schedule(taskList)));
        });

        dpBtn.addActionListener(e -> {
            List<Task> taskList = manager.tasks.traverse();
            if (taskList.isEmpty()) {
                showError("Add some tasks first, in the Tasks tab.");
                return;
            }
            int budget;
            try {
                budget = Integer.parseInt(dpBudgetField.getText().trim());
            } catch (NumberFormatException ex) {
                showError("Time budget must be a whole number of hours.");
                return;
            }
            phase4Area.setText("DYNAMIC PROGRAMMING - best tasks for a time budget (knapsack)\n\n"
                    + KnapsackScheduler.format(KnapsackScheduler.select(taskList, budget)));
        });

        backtrackBtn.addActionListener(e -> {
            Graph graph = buildDemoGraph();
            phase4Area.setText("BACKTRACKING - every valid order for the demo dependency graph\n"
                    + "(Design -> Development -> Testing / Documentation -> Deployment)\n\n"
                    + TaskOrderBacktracking.format(TaskOrderBacktracking.findAllOrders(graph)));
        });

        return panel;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    // Small header shown at the top of each tab, describing what it demonstrates
    private JLabel buildHeader(String text) {
        JLabel label = new JLabel(text);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 12f));
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        return label;
    }

    // ==========================================================
    // ENTRY POINT
    // ==========================================================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GUI gui = new GUI();
            gui.setVisible(true);
        });
    }
}

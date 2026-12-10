/*
 * Personal Contact & Task Manager
 * Phase 2: Hierarchical and Graph Structures
 * ------------------------------------------------
 * Entry point for Phase 2 - run this file to execute the demo.
 *
 * Covers:
 * - Binary tree for structured data storage
 * - Tree traversals: inorder, preorder, postorder
 * - Binary Search Tree for efficient contact lookup
 * - Basic graph representation (adjacency list) for task dependencies
 * - Simple traversal (BFS) over the graph
 */

public class Phase2Main {
    public static void main(String[] args) {

        // ---------- 1. Binary Tree: structured storage + traversals ----------
        System.out.println("=== Binary Tree Demo ===");
        BinaryTree<String> taskTree = new BinaryTree<>();
        taskTree.insert("Submit report");
        taskTree.insert("Buy groceries");
        taskTree.insert("Call client");
        taskTree.insert("Fix bug");
        taskTree.insert("Review PR");

        System.out.println("Inorder:   " + taskTree.inorderTraversal());
        System.out.println("Preorder:  " + taskTree.preorderTraversal());
        System.out.println("Postorder: " + taskTree.postorderTraversal());

        // ---------- 2. Binary Search Tree: efficient contact lookup ----------
        System.out.println("\n=== Contact BST Demo ===");
        ContactBST contactTree = new ContactBST();
        contactTree.insert(new Contact("Priya Nair", "9123456789", "priya@mail.com"));
        contactTree.insert(new Contact("Aiden Fernandez", "9876543210", "aiden@mail.com"));
        contactTree.insert(new Contact("Zoya Khan", "9988776655", "zoya@mail.com"));
        contactTree.insert(new Contact("Manoj Kumar", "9090909090", "manoj@mail.com"));

        System.out.println("Contacts sorted by name (inorder traversal):");
        for (Contact c : contactTree.inorderTraversal()) {
            System.out.println(c);
        }

        Contact found = contactTree.search("Zoya Khan");
        System.out.println("\nSearch result for 'Zoya Khan': " + (found != null ? found : "Not found"));

        Contact notFound = contactTree.search("Rahul Sharma");
        System.out.println("Search result for 'Rahul Sharma': " + (notFound != null ? notFound : "Not found"));

        // ---------- 3. Graph: task dependencies + BFS ----------
        System.out.println("\n=== Task Dependency Graph Demo ===");
        Graph dependencyGraph = new Graph();

        // "Design" must happen before "Development"; "Development" before "Testing"; etc.
        dependencyGraph.addDependency("Design", "Development");
        dependencyGraph.addDependency("Development", "Testing");
        dependencyGraph.addDependency("Development", "Documentation");
        dependencyGraph.addDependency("Testing", "Deployment");
        dependencyGraph.addDependency("Documentation", "Deployment");

        System.out.println("Graph structure (adjacency list):");
        dependencyGraph.printGraph();

        System.out.println("\nBFS traversal starting from 'Design':");
        System.out.println(dependencyGraph.bfsTraversal("Design"));
    }
}

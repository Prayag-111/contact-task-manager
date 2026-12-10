/*
 * Personal Contact & Task Manager
 * Phase 1: Linear Data Structures Implementation
 * ------------------------------------------------
 * Entry point - run this file (Main.java) to execute the demo.
 *
 * Covers:
 * - Defining input data (Contact / Task records)
 * - Linked List for data storage
 * - Basic operations: insert, delete, traverse
 * - Stack (used for Undo feature)
 * - Queue (used for Task processing order)
 * - Simple expression handling using a stack (balanced parentheses check)
 */

public class Main {
    public static void main(String[] args) {
        ContactTaskManager manager = new ContactTaskManager();

        // Add contacts
        manager.addContact("Aiden Fernandez", "9876543210", "aiden@mail.com");
        manager.addContact("Priya Nair", "9123456789", "priya@mail.com");

        // Add tasks
        manager.addTask("Submit report", 3, "high");
        manager.addTask("Buy groceries", 7, "low");

        // Show current state
        manager.showContacts();
        manager.showTasks();

        // Delete a contact and undo it
        manager.deleteContact("Priya Nair");
        manager.undo();
        manager.showContacts();

        // Process tasks from the queue
        manager.processNextTask();
        manager.processNextTask();
        manager.processNextTask(); // queue empty now

        // Test expression balance checker
        String expr = "(priority=high AND (deadline<7))";
        System.out.println("\nExpression '" + expr + "' balanced? " + ExpressionChecker.isBalanced(expr));
    }
}

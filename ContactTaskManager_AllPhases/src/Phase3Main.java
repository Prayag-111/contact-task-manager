import java.util.ArrayList;
import java.util.List;

/*
 * Personal Contact & Task Manager
 * Phase 3: Searching and Sorting Operations
 * ------------------------------------------------
 * Entry point for Phase 3 - run this file to execute the demo.
 *
 * Covers:
 * - Linear search and binary search
 * - Sorting techniques: Insertion Sort and Merge Sort
 * - Conceptual performance comparison
 * - Integration into the project workflow (sorting/searching Tasks and Contacts)
 */

public class Phase3Main {
    public static void main(String[] args) {

        // ---------- Set up sample data ----------
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("Submit report", 5, "high"));
        tasks.add(new Task("Buy groceries", 2, "low"));
        tasks.add(new Task("Call client", 1, "high"));
        tasks.add(new Task("Fix bug", 3, "medium"));
        tasks.add(new Task("Review PR", 4, "medium"));

        List<Contact> contacts = new ArrayList<>();
        contacts.add(new Contact("Priya Nair", "9123456789", "priya@mail.com"));
        contacts.add(new Contact("Aiden Fernandez", "9876543210", "aiden@mail.com"));
        contacts.add(new Contact("Zoya Khan", "9988776655", "zoya@mail.com"));
        contacts.add(new Contact("Manoj Kumar", "9090909090", "manoj@mail.com"));

        // ---------- 1. Sorting: Insertion Sort on Tasks by deadline ----------
        System.out.println("=== Insertion Sort: Tasks by Deadline ===");
        System.out.println("Before: " + tasks);
        SortingAlgorithms.insertionSort(tasks, (a, b) -> a.deadline - b.deadline);
        System.out.println("After:  " + tasks);

        // ---------- 2. Sorting: Merge Sort on Contacts by name ----------
        System.out.println("\n=== Merge Sort: Contacts by Name ===");
        System.out.println("Before: " + contacts);
        List<Contact> sortedContacts = SortingAlgorithms.mergeSort(
                contacts, (a, b) -> a.name.compareToIgnoreCase(b.name));
        System.out.println("After:  " + sortedContacts);

        // ---------- 3. Linear Search: find a task by title (unsorted-safe) ----------
        System.out.println("\n=== Linear Search: Find Task by Title ===");
        Task foundTask = SearchAlgorithms.linearSearch(tasks, t -> t.title.equals("Fix bug"));
        System.out.println("Search for 'Fix bug': " + (foundTask != null ? foundTask : "Not found"));

        // ---------- 4. Binary Search: find a contact by name (requires sorted list) ----------
        System.out.println("\n=== Binary Search: Find Contact by Name ===");
        Contact target = new Contact("Zoya Khan", "", "");
        Contact foundContact = SearchAlgorithms.binarySearch(
                sortedContacts, target, (a, b) -> a.name.compareToIgnoreCase(b.name));
        System.out.println("Search for 'Zoya Khan': " + (foundContact != null ? foundContact : "Not found"));

        Contact missing = new Contact("Rahul Sharma", "", "");
        Contact notFound = SearchAlgorithms.binarySearch(
                sortedContacts, missing, (a, b) -> a.name.compareToIgnoreCase(b.name));
        System.out.println("Search for 'Rahul Sharma': " + (notFound != null ? notFound : "Not found"));

        // ---------- 5. Conceptual performance comparison ----------
        System.out.println("\n=== Conceptual Performance Comparison ===");
        System.out.println("Linear Search : O(n)      - checks every item, works on unsorted data");
        System.out.println("Binary Search : O(log n)  - much faster, but REQUIRES sorted data first");
        System.out.println("Insertion Sort: O(n^2)    - simple, efficient for small/nearly-sorted lists");
        System.out.println("Merge Sort    : O(n log n)- more efficient for larger, unordered lists");
        System.out.println("\nWorkflow used here: sort with Merge Sort -> then Binary Search is valid.");
        System.out.println("Using Binary Search WITHOUT sorting first would give incorrect results.");
    }
}

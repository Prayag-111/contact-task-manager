public class ContactTaskManager {
    LinkedList<Contact> contacts = new LinkedList<>();
    LinkedList<Task> tasks = new LinkedList<>();
    UndoStack undoStack = new UndoStack();
    TaskQueue taskQueue = new TaskQueue();

    // ---- Contact operations ----
    public void addContact(String name, String phone, String email) {
        Contact contact = new Contact(name, phone, email);
        contacts.insert(contact);
        System.out.println("Added contact: " + contact);
    }

    public void deleteContact(String name) {
        Contact deleted = contacts.delete(c -> c.name.equals(name));
        if (deleted != null) {
            undoStack.push(new Object[]{"contact", deleted});
            System.out.println("Deleted contact: " + deleted);
        } else {
            System.out.println("Contact '" + name + "' not found.");
        }
    }

    // ---- Task operations ----
    public void addTask(String title, int deadline, String priority) {
        Task task = new Task(title, deadline, priority);
        tasks.insert(task);
        taskQueue.enqueue(task);
        System.out.println("Added task: " + task);
    }

    public void addTask(String title, int deadline, String priority, int duration) {
        Task task = new Task(title, deadline, priority, duration);
        tasks.insert(task);
        taskQueue.enqueue(task);
        System.out.println("Added task: " + task);
    }

    public void deleteTask(String title) {
        Task deleted = tasks.delete(t -> t.title.equals(title));
        if (deleted != null) {
            undoStack.push(new Object[]{"task", deleted});
            System.out.println("Deleted task: " + deleted);
        } else {
            System.out.println("Task '" + title + "' not found.");
        }
    }

    // ---- Undo operation ----
    public void undo() {
        Object[] lastDeleted = undoStack.pop();
        if (lastDeleted == null) {
            System.out.println("Nothing to undo.");
            return;
        }
        String kind = (String) lastDeleted[0];
        if (kind.equals("contact")) {
            Contact c = (Contact) lastDeleted[1];
            contacts.insert(c);
            System.out.println("Restored contact: " + c);
        } else if (kind.equals("task")) {
            Task t = (Task) lastDeleted[1];
            tasks.insert(t);
            System.out.println("Restored task: " + t);
        }
    }

    // ---- Process tasks in FIFO order ----
    public void processNextTask() {
        Task task = taskQueue.dequeue();
        if (task != null) {
            System.out.println("Processing task: " + task);
        } else {
            System.out.println("No tasks in queue.");
        }
    }

    // ---- Display ----
    public void showContacts() {
        System.out.println("\n--- Contacts ---");
        for (Contact c : contacts.traverse()) {
            System.out.println(c);
        }
    }

    public void showTasks() {
        System.out.println("\n--- Tasks ---");
        for (Task t : tasks.traverse()) {
            System.out.println(t);
        }
    }
}

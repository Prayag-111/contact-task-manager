import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class LinkedList<T> {
    Node<T> head;

    // Insert a new node at the end of the list
    public void insert(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node<T> current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Delete the first node matching the given condition; returns deleted data or null
    public T delete(Predicate<T> matchFunc) {
        Node<T> current = head;
        Node<T> previous = null;

        while (current != null) {
            if (matchFunc.test(current.data)) {
                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }
                return current.data;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }

    // Traverse and return all items in order
    public List<T> traverse() {
        List<T> items = new ArrayList<>();
        Node<T> current = head;
        while (current != null) {
            items.add(current.data);
            current = current.next;
        }
        return items;
    }

    // Linear search: return first matching item
    public T search(Predicate<T> matchFunc) {
        Node<T> current = head;
        while (current != null) {
            if (matchFunc.test(current.data)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
}

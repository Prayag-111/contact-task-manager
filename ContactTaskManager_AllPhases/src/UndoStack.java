import java.util.ArrayList;
import java.util.List;

public class UndoStack {
    private List<Object[]> stack = new ArrayList<>();

    // item is stored as {kind, data} e.g. {"contact", contactObj}
    public void push(Object[] item) {
        stack.add(item);
    }

    public Object[] pop() {
        if (stack.isEmpty()) return null;
        return stack.remove(stack.size() - 1);
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }
}

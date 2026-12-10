import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

/**
 * Generic searching algorithms.
 */
public class SearchAlgorithms {

    /**
     * Linear Search — checks every item one by one until a match is found.
     * Works on ANY list, sorted or not.
     * Time complexity: O(n).
     */
    public static <T> T linearSearch(List<T> list, Predicate<T> matchFunc) {
        for (T item : list) {
            if (matchFunc.test(item)) {
                return item;
            }
        }
        return null;
    }

    /**
     * Binary Search — repeatedly halves the search range.
     * REQUIRES the list to already be sorted according to the same comparator.
     * Time complexity: O(log n).
     */
    public static <T> T binarySearch(List<T> sortedList, T target, Comparator<T> comparator) {
        int low = 0;
        int high = sortedList.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            T midItem = sortedList.get(mid);
            int comparison = comparator.compare(midItem, target);

            if (comparison == 0) {
                return midItem;
            } else if (comparison < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null; // not found
    }
}

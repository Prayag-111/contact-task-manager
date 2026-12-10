import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Generic sorting algorithms, written from scratch (not using Collections.sort).
 * Both work on any List<T> given a Comparator<T> to decide ordering.
 */
public class SortingAlgorithms {

    /**
     * Insertion Sort — good for small or nearly-sorted lists.
     * Sorts the list IN PLACE.
     * Time complexity: O(n^2) worst case, O(n) best case (already sorted).
     */
    public static <T> void insertionSort(List<T> list, Comparator<T> comparator) {
        for (int i = 1; i < list.size(); i++) {
            T key = list.get(i);
            int j = i - 1;

            while (j >= 0 && comparator.compare(list.get(j), key) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    /**
     * Merge Sort — consistent performance, good for larger lists.
     * Returns a NEW sorted list (does not modify the original).
     * Time complexity: O(n log n) in all cases.
     */
    public static <T> List<T> mergeSort(List<T> list, Comparator<T> comparator) {
        if (list.size() <= 1) {
            return new ArrayList<>(list);
        }

        int mid = list.size() / 2;
        List<T> left = mergeSort(new ArrayList<>(list.subList(0, mid)), comparator);
        List<T> right = mergeSort(new ArrayList<>(list.subList(mid, list.size())), comparator);

        return merge(left, right, comparator);
    }

    private static <T> List<T> merge(List<T> left, List<T> right, Comparator<T> comparator) {
        List<T> merged = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (comparator.compare(left.get(i), right.get(j)) <= 0) {
                merged.add(left.get(i));
                i++;
            } else {
                merged.add(right.get(j));
                j++;
            }
        }

        // Add any remaining elements
        while (i < left.size()) {
            merged.add(left.get(i));
            i++;
        }
        while (j < right.size()) {
            merged.add(right.get(j));
            j++;
        }

        return merged;
    }
}

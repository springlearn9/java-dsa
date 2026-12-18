package dsa09.heap;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class TopKElements {
    public static List<Integer> largest(int[] values, int k) {
        if (k < 0 || k > values.length) {
            throw new IllegalArgumentException("k must be between 0 and array length");
        }
        if (k == 0) {
            return List.of();
        }
        PriorityQueue<Integer> largest = new PriorityQueue<>();
        for (int value : values) {
            largest.add(value);
            if (largest.size() > k) {
                largest.remove();
            }
        }
        List<Integer> result = new ArrayList<>(largest);
        result.sort(Comparator.reverseOrder());
        return result;
    }

    public static void main(String[] args) {
        System.out.println(largest(new int[]{3, 1, 5, 12, 2, 11}, 3)); // [12, 11, 5]
    }
}

package dsa05.queues;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class SlidingWindowMaximum {
    public static int[] maxima(int[] values, int windowSize) {
        if (windowSize < 1 || windowSize > values.length) {
            throw new IllegalArgumentException("Invalid window size");
        }
        int[] result = new int[values.length - windowSize + 1];
        Deque<Integer> candidates = new ArrayDeque<>();
        for (int right = 0; right < values.length; right++) {
            while (!candidates.isEmpty() && candidates.peekFirst() <= right - windowSize) {
                candidates.removeFirst();
            }
            while (!candidates.isEmpty() && values[candidates.peekLast()] <= values[right]) {
                candidates.removeLast();
            }
            candidates.addLast(right);
            if (right >= windowSize - 1) {
                result[right - windowSize + 1] = values[candidates.peekFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(maxima(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3)));
    }
}

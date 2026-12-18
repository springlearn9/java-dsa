package dsa05.queues;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class FirstNegativeInWindow {
    public static int[] firstNegatives(int[] values, int windowSize) {
        if (windowSize < 1 || windowSize > values.length) {
            throw new IllegalArgumentException("Invalid window size");
        }
        int[] result = new int[values.length - windowSize + 1];
        Deque<Integer> negatives = new ArrayDeque<>();
        for (int right = 0; right < values.length; right++) {
            while (!negatives.isEmpty() && negatives.peekFirst() <= right - windowSize) {
                negatives.removeFirst();
            }
            if (values[right] < 0) {
                negatives.addLast(right);
            }
            if (right >= windowSize - 1) {
                result[right - windowSize + 1] = negatives.isEmpty()
                        ? 0 : values[negatives.peekFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(firstNegatives(new int[]{12, -1, -7, 8, 15, 30}, 3)));
    }
}

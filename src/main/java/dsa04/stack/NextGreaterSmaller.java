package dsa04.stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class NextGreaterSmaller {
    public static int[] nextGreaterIndices(int[] values) {
        return nextIndices(values, true);
    }

    public static int[] nextSmallerIndices(int[] values) {
        return nextIndices(values, false);
    }

    private static int[] nextIndices(int[] values, boolean greater) {
        int[] result = new int[values.length];
        Arrays.fill(result, -1);
        Deque<Integer> candidates = new ArrayDeque<>();
        for (int i = values.length - 1; i >= 0; i--) {
            while (!candidates.isEmpty() && (greater
                    ? values[candidates.peek()] <= values[i]
                    : values[candidates.peek()] >= values[i])) {
                candidates.pop();
            }
            if (!candidates.isEmpty()) {
                result[i] = candidates.peek();
            }
            candidates.push(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] values = {4, 5, 2, 10};
        System.out.println(Arrays.toString(nextGreaterIndices(values))); // [1, 3, 3, -1]
        System.out.println(Arrays.toString(nextSmallerIndices(values))); // [2, 2, -1, -1]
    }
}

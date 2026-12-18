package dsa05.queues;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeOptimization {
    public static int shortestSubarrayAtLeast(int[] values, long target) {
        long[] prefix = new long[values.length + 1];
        for (int i = 0; i < values.length; i++) {
            prefix[i + 1] = prefix[i] + values[i];
        }
        int best = values.length + 1;
        Deque<Integer> increasing = new ArrayDeque<>();
        for (int end = 0; end < prefix.length; end++) {
            while (!increasing.isEmpty() && prefix[end] - prefix[increasing.peekFirst()] >= target) {
                best = Math.min(best, end - increasing.removeFirst());
            }
            while (!increasing.isEmpty() && prefix[increasing.peekLast()] >= prefix[end]) {
                increasing.removeLast();
            }
            increasing.addLast(end);
        }
        return best == values.length + 1 ? -1 : best;
    }

    public static void main(String[] args) {
        System.out.println(shortestSubarrayAtLeast(new int[]{2, -1, 2}, 3)); // 3
    }
}

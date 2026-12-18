package learning;

import dsa05.queues.CircularQueue;
import dsa05.queues.DequeOptimization;
import dsa05.queues.FirstNegativeInWindow;
import dsa05.queues.SlidingWindowMaximum;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class QueuesTest {
    @Test
    void windowsExpireOldCandidates() {
        assertArrayEquals(new int[]{3, 3, 5, 5, 6, 7},
                SlidingWindowMaximum.maxima(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3));
        assertArrayEquals(new int[]{-1, -1, -7, 0},
                FirstNegativeInWindow.firstNegatives(new int[]{12, -1, -7, 8, 15, 30}, 3));
        assertArrayEquals(new int[]{2, 2}, SlidingWindowMaximum.maxima(new int[]{2, 2, 2}, 2));
        assertArrayEquals(new int[]{0}, FirstNegativeInWindow.firstNegatives(new int[]{0}, 1));
        assertThrows(IllegalArgumentException.class, () -> SlidingWindowMaximum.maxima(new int[]{1}, 2));
        assertThrows(IllegalArgumentException.class, () -> FirstNegativeInWindow.firstNegatives(new int[0], 1));
    }

    @Test
    void optimizedDequeWorksWithNegativesAndNonpositiveTargets() {
        assertEquals(3, DequeOptimization.shortestSubarrayAtLeast(new int[]{2, -1, 2}, 3));
        assertEquals(3, DequeOptimization.shortestSubarrayAtLeast(new int[]{84, -37, 32, 40, 95}, 167));
        assertEquals(-1, DequeOptimization.shortestSubarrayAtLeast(new int[]{1, 2}, 10));
        assertEquals(-1, DequeOptimization.shortestSubarrayAtLeast(new int[0], 0));
        assertEquals(1, DequeOptimization.shortestSubarrayAtLeast(new int[]{-2, -1}, -1));
    }

    @Test
    void allDequeAlgorithmsAgreeWithBruteForce() {
        Random random = new Random(5);
        for (int trial = 0; trial < 100; trial++) {
            int[] values = random.ints(1 + random.nextInt(12), -10, 11).toArray();
            long target = random.nextInt(25) - 5;
            int shortest = Integer.MAX_VALUE;
            for (int from = 0; from < values.length; from++) {
                long sum = 0;
                for (int to = from; to < values.length; to++) {
                    sum += values[to];
                    if (sum >= target) {
                        shortest = Math.min(shortest, to - from + 1);
                    }
                }
            }
            assertEquals(shortest == Integer.MAX_VALUE ? -1 : shortest,
                    DequeOptimization.shortestSubarrayAtLeast(values, target));
            for (int k = 1; k <= values.length; k++) {
                int[] maxima = SlidingWindowMaximum.maxima(values, k);
                int[] negatives = FirstNegativeInWindow.firstNegatives(values, k);
                for (int from = 0; from + k <= values.length; from++) {
                    int max = Integer.MIN_VALUE;
                    int firstNegative = 0;
                    for (int i = from; i < from + k; i++) {
                        max = Math.max(max, values[i]);
                        if (firstNegative == 0 && values[i] < 0) {
                            firstNegative = values[i];
                        }
                    }
                    assertEquals(max, maxima[from]);
                    assertEquals(firstNegative, negatives[from]);
                }
            }
        }
    }

    @Test
    void circularQueueWrapsWithoutDroppingValues() {
        assertThrows(IllegalArgumentException.class, () -> new CircularQueue(0));
        CircularQueue queue = new CircularQueue(2);
        assertThrows(NoSuchElementException.class, queue::dequeue);
        queue.enqueue(10);
        queue.enqueue(20);
        assertThrows(IllegalStateException.class, () -> queue.enqueue(99));
        assertEquals(10, queue.dequeue());
        queue.enqueue(30);
        assertEquals(2, queue.size());
        assertEquals(20, queue.peek());
        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());
        assertEquals(0, queue.size());
        assertThrows(NoSuchElementException.class, queue::peek);
    }
}

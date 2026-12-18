package learning;

import dsa01.arrays.BinarySearch;
import dsa01.arrays.Kadane;
import dsa01.arrays.PrefixSum;
import dsa01.arrays.SlidingWindow;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class ArraysTest {
    @Test
    void prefixQueriesHandleEmptyRangesAndLargeSums() {
        PrefixSum prefix = new PrefixSum(new int[]{2, 4, -1, 3});
        assertEquals(6, prefix.sum(1, 4));
        assertEquals(0, prefix.sum(2, 2));
        assertEquals(0, new PrefixSum(new int[0]).sum(0, 0));
        assertEquals(4294967294L, new PrefixSum(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}).sum(0, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> prefix.sum(3, 2));
    }

    @Test
    void fixedWindowsHandleNegativeValuesAndInvalidSizes() {
        assertEquals(9, SlidingWindow.maxSum(new int[]{2, 1, 5, 1, 3, 2}, 3));
        assertEquals(-3, SlidingWindow.maxSum(new int[]{-5, -2, -1}, 2));
        assertEquals(4294967294L, SlidingWindow.maxSum(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}, 2));
        assertThrows(IllegalArgumentException.class, () -> SlidingWindow.maxSum(new int[0], 1));
        assertThrows(IllegalArgumentException.class, () -> SlidingWindow.maxSum(new int[]{1}, 0));
    }

    @Test
    void kadaneRequiresANonemptySubarray() {
        assertEquals(6, Kadane.maxSubarraySum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        assertEquals(-2, Kadane.maxSubarraySum(new int[]{-5, -2, -7}));
        assertEquals(0, Kadane.maxSubarraySum(new int[]{0}));
        assertThrows(IllegalArgumentException.class, () -> Kadane.maxSubarraySum(new int[0]));
    }

    @Test
    void binarySearchHandlesMissingAndBoundaryTargets() {
        int[] values = {Integer.MIN_VALUE, 0, 2, Integer.MAX_VALUE};
        assertEquals(0, BinarySearch.indexOf(values, Integer.MIN_VALUE));
        assertEquals(3, BinarySearch.indexOf(values, Integer.MAX_VALUE));
        assertEquals(-1, BinarySearch.indexOf(values, 1));
        assertEquals(-1, BinarySearch.indexOf(new int[0], 1));
        assertTrue(BinarySearch.indexOf(new int[]{2, 2}, 2) >= 0);
    }

    @Test
    void optimizedSumsAgreeWithExhaustiveSmallArrays() {
        Random random = new Random(1);
        for (int trial = 0; trial < 100; trial++) {
            int[] values = random.ints(1 + random.nextInt(12), -10, 11).toArray();
            PrefixSum prefix = new PrefixSum(values);
            long maximum = Long.MIN_VALUE;
            for (int from = 0; from < values.length; from++) {
                long sum = 0;
                for (int to = from + 1; to <= values.length; to++) {
                    sum += values[to - 1];
                    assertEquals(sum, prefix.sum(from, to));
                    maximum = Math.max(maximum, sum);
                }
            }
            assertEquals(maximum, Kadane.maxSubarraySum(values));
            for (int k = 1; k <= values.length; k++) {
                long best = Long.MIN_VALUE;
                for (int from = 0; from + k <= values.length; from++) {
                    best = Math.max(best, prefix.sum(from, from + k));
                }
                assertEquals(best, SlidingWindow.maxSum(values, k));
            }
        }
    }
}

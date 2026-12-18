package learning;

import dsa16.ranges.FenwickTree;
import dsa16.ranges.PrefixSum2D;
import dsa16.ranges.SegmentTree;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class RangesTest {
    @Test
    void rectangularPrefixesUseHalfOpenBoundsAndLongSums() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}};
        PrefixSum2D prefix = new PrefixSum2D(matrix);
        assertEquals(16, prefix.sum(0, 1, 2, 3));
        assertEquals(0, prefix.sum(1, 1, 1, 2));
        matrix[0][0] = 100;
        assertEquals(21, prefix.sum(0, 0, 2, 3));
        assertEquals(0, new PrefixSum2D(new int[0][0]).sum(0, 0, 0, 0));
        assertEquals(0, new PrefixSum2D(new int[][]{{}, {}}).sum(0, 0, 2, 0));
        assertEquals(4294967294L, new PrefixSum2D(new int[][]{{Integer.MAX_VALUE, Integer.MAX_VALUE}})
                .sum(0, 0, 1, 2));
        assertThrows(IllegalArgumentException.class, () -> new PrefixSum2D(new int[][]{{1}, {1, 2}}));
        assertThrows(IndexOutOfBoundsException.class, () -> prefix.sum(0, 0, 3, 1));
    }

    @Test
    void allRectanglesAgreeWithNestedLoops() {
        int[][] matrix = {{3, -1, 2}, {4, 0, -5}, {6, 8, 1}};
        PrefixSum2D prefix = new PrefixSum2D(matrix);
        for (int top = 0; top <= 3; top++) {
            for (int bottom = top; bottom <= 3; bottom++) {
                for (int left = 0; left <= 3; left++) {
                    for (int right = left; right <= 3; right++) {
                        long expected = 0;
                        for (int row = top; row < bottom; row++) {
                            for (int column = left; column < right; column++) {
                                expected += matrix[row][column];
                            }
                        }
                        assertEquals(expected, prefix.sum(top, left, bottom, right));
                    }
                }
            }
        }
    }

    @Test
    void mutableTreesDistinguishAssignmentAndIncrement() {
        SegmentTree segment = new SegmentTree(new int[]{1, 3, 5});
        assertEquals(9, segment.sum(0, 3));
        segment.set(1, 2);
        assertEquals(8, segment.sum(0, 3));
        FenwickTree fenwick = new FenwickTree(new int[]{1, 2, 3, 4});
        fenwick.add(1, 5);
        assertEquals(14, fenwick.sum(1, 4));
        assertEquals(15, fenwick.prefixSum(4));
        assertEquals(0, fenwick.prefixSum(0));
        assertThrows(IndexOutOfBoundsException.class, () -> fenwick.add(-1, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> segment.set(3, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> segment.sum(2, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> fenwick.sum(0, 5));
    }

    @Test
    void emptyTreesAcceptOnlyEmptyQueries() {
        SegmentTree segment = new SegmentTree(new int[0]);
        FenwickTree fenwick = new FenwickTree(new int[0]);
        assertEquals(0, segment.sum(0, 0));
        assertEquals(0, fenwick.sum(0, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> segment.set(0, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> fenwick.add(0, 1));
    }

    @Test
    void randomizedUpdatesAgreeWithDirectSumsAtAllRanges() {
        Random random = new Random(18);
        for (int size = 1; size <= 18; size++) {
            int[] values = random.ints(size, -20, 21).toArray();
            SegmentTree segment = new SegmentTree(values);
            FenwickTree fenwick = new FenwickTree(values);
            for (int round = 0; round < 15; round++) {
                int index = random.nextInt(size);
                int delta = random.nextInt(21) - 10;
                values[index] += delta;
                segment.set(index, values[index]);
                fenwick.add(index, delta);
                for (int from = 0; from <= size; from++) {
                    long expected = 0;
                    for (int to = from; to <= size; to++) {
                        if (to > from) {
                            expected += values[to - 1];
                        }
                        assertEquals(expected, segment.sum(from, to));
                        assertEquals(expected, fenwick.sum(from, to));
                    }
                }
            }
        }
        int[] large = {Integer.MAX_VALUE, Integer.MAX_VALUE};
        assertEquals(4294967294L, new SegmentTree(large).sum(0, 2));
        assertEquals(4294967294L, new FenwickTree(large).sum(0, 2));
    }
}

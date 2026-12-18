package learning;

import dsa13.greedy.IntervalScheduling;
import dsa15.advanced.MeetInTheMiddle;
import dsa15.advanced.SweepLine;
import dsa15.advanced.ThreeSum;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class AdvancedTest {
    @Test
    void threeSumDeduplicatesAndPreservesInput() {
        int[] values = {-1, 0, 1, 2, -1, -4};
        int[] original = values.clone();
        assertEquals(List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)), ThreeSum.zeroSumTriplets(values));
        assertArrayEquals(original, values);
        assertEquals(List.of(List.of(0, 0, 0)), ThreeSum.zeroSumTriplets(new int[]{0, 0, 0, 0}));
        assertEquals(List.of(), ThreeSum.zeroSumTriplets(new int[0]));
        assertEquals(List.of(), ThreeSum.zeroSumTriplets(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE, 0}));
    }

    @Test
    void threeSumAgreesWithExhaustiveTriples() {
        Random random = new Random(15);
        for (int trial = 0; trial < 80; trial++) {
            int[] values = random.ints(10, -5, 6).toArray();
            Set<List<Integer>> expected = new HashSet<>();
            for (int i = 0; i < values.length; i++) {
                for (int j = i + 1; j < values.length; j++) {
                    for (int k = j + 1; k < values.length; k++) {
                        if ((long) values[i] + values[j] + values[k] == 0) {
                            int[] triple = {values[i], values[j], values[k]};
                            Arrays.sort(triple);
                            expected.add(List.of(triple[0], triple[1], triple[2]));
                        }
                    }
                }
            }
            List<List<Integer>> actual = ThreeSum.zeroSumTriplets(values);
            assertEquals(expected.size(), actual.size());
            assertEquals(expected, new HashSet<>(actual));
        }
    }

    @Test
    void meetInMiddleHandlesEmptyNegativeAndLongTargets() {
        assertTrue(MeetInTheMiddle.hasSubsetSum(new int[]{3, 34, 4, 12, 5, 2}, 9));
        assertTrue(MeetInTheMiddle.hasSubsetSum(new int[]{-7, 3, 5}, -2));
        assertTrue(MeetInTheMiddle.hasSubsetSum(new int[0], 0));
        assertFalse(MeetInTheMiddle.hasSubsetSum(new int[0], 1));
        assertFalse(MeetInTheMiddle.hasSubsetSum(new int[]{1, -1}, Long.MIN_VALUE));
        assertTrue(MeetInTheMiddle.hasSubsetSum(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}, 4294967294L));
        assertThrows(IllegalArgumentException.class, () -> MeetInTheMiddle.hasSubsetSum(new int[41], 0));
    }

    @Test
    void meetInMiddleAgreesWithEverySubset() {
        Random random = new Random(16);
        for (int trial = 0; trial < 50; trial++) {
            int[] values = random.ints(10, -10, 11).toArray();
            Set<Long> sums = new HashSet<>();
            for (int mask = 0; mask < (1 << values.length); mask++) {
                long sum = 0;
                for (int i = 0; i < values.length; i++) {
                    if ((mask & (1 << i)) != 0) {
                        sum += values[i];
                    }
                }
                sums.add(sum);
            }
            for (long target = -30; target <= 30; target++) {
                assertEquals(sums.contains(target), MeetInTheMiddle.hasSubsetSum(values, target));
            }
        }
    }

    @Test
    void sweepLineAndHeapSchedulingAgreeWithDirectOverlapCounts() {
        assertEquals(0, SweepLine.maximumOverlap(List.of()));
        assertEquals(1, SweepLine.maximumOverlap(List.of(
                new SweepLine.Interval(1, 2), new SweepLine.Interval(2, 3))));
        assertThrows(IllegalArgumentException.class, () -> new SweepLine.Interval(1, 1));
        Random random = new Random(17);
        for (int trial = 0; trial < 100; trial++) {
            List<SweepLine.Interval> intervals = new ArrayList<>();
            List<IntervalScheduling.Meeting> meetings = new ArrayList<>();
            for (int i = 0; i < 12; i++) {
                int start = random.nextInt(20) - 10;
                int end = start + 1 + random.nextInt(8);
                intervals.add(new SweepLine.Interval(start, end));
                meetings.add(new IntervalScheduling.Meeting(start, end));
            }
            int expected = 0;
            for (SweepLine.Interval candidate : intervals) {
                int active = 0;
                for (SweepLine.Interval interval : intervals) {
                    if (interval.start() <= candidate.start() && candidate.start() < interval.end()) {
                        active++;
                    }
                }
                expected = Math.max(expected, active);
            }
            assertEquals(expected, SweepLine.maximumOverlap(intervals));
            assertEquals(expected, IntervalScheduling.minimumRooms(meetings));
        }
    }
}

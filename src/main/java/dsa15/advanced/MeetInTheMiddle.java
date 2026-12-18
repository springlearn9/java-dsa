package dsa15.advanced;

import java.util.Arrays;

public class MeetInTheMiddle {
    public static boolean hasSubsetSum(int[] values, long target) {
        if (values.length > 40) {
            throw new IllegalArgumentException("At most 40 elements are supported by this exponential example");
        }
        long minimum = 0;
        long maximum = 0;
        for (int value : values) {
            minimum += Math.min(value, 0);
            maximum += Math.max(value, 0);
        }
        if (target < minimum || target > maximum) {
            return false;
        }
        int middle = values.length / 2;
        long[] left = subsetSums(values, 0, middle);
        long[] right = subsetSums(values, middle, values.length);
        Arrays.sort(right);
        for (long sum : left) {
            if (Arrays.binarySearch(right, target - sum) >= 0) {
                return true;
            }
        }
        return false;
    }

    private static long[] subsetSums(int[] values, int from, int to) {
        long[] sums = new long[1 << (to - from)];
        for (int mask = 1; mask < sums.length; mask++) {
            int bit = Integer.numberOfTrailingZeros(mask);
            sums[mask] = sums[mask & (mask - 1)] + values[from + bit];
        }
        return sums;
    }

    public static void main(String[] args) {
        System.out.println(hasSubsetSum(new int[]{3, 34, 4, 12, 5, 2}, 9)); // true
    }
}

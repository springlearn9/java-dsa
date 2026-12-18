package dsa15.advanced;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public static List<List<Integer>> zeroSumTriplets(int[] values) {
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        List<List<Integer>> result = new ArrayList<>();
        for (int first = 0; first < sorted.length - 2; first++) {
            if (first > 0 && sorted[first] == sorted[first - 1]) {
                continue;
            }
            int left = first + 1;
            int right = sorted.length - 1;
            while (left < right) {
                long sum = (long) sorted[first] + sorted[left] + sorted[right];
                if (sum < 0) {
                    left++;
                } else if (sum > 0) {
                    right--;
                } else {
                    result.add(List.of(sorted[first], sorted[left], sorted[right]));
                    int leftValue = sorted[left];
                    int rightValue = sorted[right];
                    while (left < right && sorted[left] == leftValue) {
                        left++;
                    }
                    while (left < right && sorted[right] == rightValue) {
                        right--;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(zeroSumTriplets(new int[]{-1, 0, 1, 2, -1, -4}));
    }
}

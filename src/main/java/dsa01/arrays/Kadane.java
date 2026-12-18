package dsa01.arrays;

public class Kadane {
    public static long maxSubarraySum(int[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("A nonempty array is required");
        }
        long endingHere = values[0];
        long best = endingHere;
        for (int i = 1; i < values.length; i++) {
            endingHere = Math.max(values[i], endingHere + values[i]);
            best = Math.max(best, endingHere);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxSubarraySum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4})); // 6
    }
}

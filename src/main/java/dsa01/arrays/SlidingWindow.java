package dsa01.arrays;

public class SlidingWindow {
    public static long maxSum(int[] values, int windowSize) {
        if (windowSize < 1 || windowSize > values.length) {
            throw new IllegalArgumentException("Window size must be between 1 and array length");
        }
        long sum = 0;
        for (int i = 0; i < windowSize; i++) {
            sum += values[i];
        }
        long best = sum;
        for (int right = windowSize; right < values.length; right++) {
            sum += (long) values[right] - values[right - windowSize];
            best = Math.max(best, sum);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxSum(new int[]{2, 1, 5, 1, 3, 2}, 3)); // 9
    }
}

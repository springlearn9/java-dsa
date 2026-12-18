package dsa12.dp;

public class KnapsackDp {
    public static long maximumValue(int[] weights, int[] values, int capacity) {
        if (weights.length != values.length || capacity < 0 || capacity == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Matching arrays and a valid nonnegative capacity are required");
        }
        for (int weight : weights) {
            if (weight <= 0) {
                throw new IllegalArgumentException("Weights must be positive");
            }
        }
        long[] best = new long[capacity + 1];
        for (int item = 0; item < weights.length; item++) {
            // Descending capacities prevent reusing this item in the same round.
            for (int remaining = capacity; remaining >= weights[item]; remaining--) {
                best[remaining] = Math.max(best[remaining],
                        values[item] + best[remaining - weights[item]]);
            }
        }
        return best[capacity];
    }

    public static void main(String[] args) {
        System.out.println(maximumValue(new int[]{1, 3, 4}, new int[]{15, 20, 30}, 4)); // 35
    }
}

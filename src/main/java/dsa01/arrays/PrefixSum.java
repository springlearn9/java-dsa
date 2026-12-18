package dsa01.arrays;

public class PrefixSum {
    private final long[] prefix;

    public PrefixSum(int[] values) {
        prefix = new long[values.length + 1];
        for (int i = 0; i < values.length; i++) {
            prefix[i + 1] = prefix[i] + values[i];
        }
    }

    public long sum(int from, int to) {
        java.util.Objects.checkFromToIndex(from, to, prefix.length - 1);
        return prefix[to] - prefix[from];
    }

    public static void main(String[] args) {
        System.out.println(new PrefixSum(new int[]{2, 4, -1, 3}).sum(1, 4)); // 6
    }
}

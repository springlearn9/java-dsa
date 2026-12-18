package dsa08.recursion;

import java.util.Arrays;

public class Memoization {
    public static long fibonacci(int n) {
        if (n < 0 || n > 92) {
            throw new IllegalArgumentException("n must be in [0, 92] to fit in long");
        }
        long[] memo = new long[n + 1];
        Arrays.fill(memo, -1);
        return fibonacci(n, memo);
    }

    private static long fibonacci(int n, long[] memo) {
        if (n < 2) {
            return n;
        }
        if (memo[n] == -1) {
            memo[n] = fibonacci(n - 1, memo) + fibonacci(n - 2, memo);
        }
        return memo[n];
    }

    public static void main(String[] args) {
        System.out.println(fibonacci(10)); // 55
    }
}

package dsa12.dp;

import java.util.Arrays;

public class OneDimensionalDp {
    public static int minimumCoins(int[] coins, int amount) {
        if (amount < 0 || amount == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Amount must be in [0, Integer.MAX_VALUE)");
        }
        for (int coin : coins) {
            if (coin <= 0) {
                throw new IllegalArgumentException("Coin denominations must be positive");
            }
        }
        int[] best = new int[amount + 1];
        Arrays.fill(best, amount + 1);
        best[0] = 0;
        for (int sum = 1; sum <= amount; sum++) {
            for (int coin : coins) {
                if (coin <= sum && best[sum - coin] <= amount) {
                    best[sum] = Math.min(best[sum], best[sum - coin] + 1);
                }
            }
        }
        return best[amount] > amount ? -1 : best[amount];
    }

    public static void main(String[] args) {
        System.out.println(minimumCoins(new int[]{1, 3, 4}, 6)); // 2
    }
}

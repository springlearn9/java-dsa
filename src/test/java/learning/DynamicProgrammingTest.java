package learning;

import dsa07.trees.TreeNode;
import dsa12.dp.KnapsackDp;
import dsa12.dp.OneDimensionalDp;
import dsa12.dp.TreeDp;
import dsa12.dp.TwoDimensionalDp;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class DynamicProgrammingTest {
    @Test
    void minimumCoinsIsNotGreedy() {
        assertEquals(2, OneDimensionalDp.minimumCoins(new int[]{1, 3, 4}, 6));
        assertEquals(-1, OneDimensionalDp.minimumCoins(new int[]{2}, 3));
        assertEquals(0, OneDimensionalDp.minimumCoins(new int[0], 0));
        assertEquals(-1, OneDimensionalDp.minimumCoins(new int[0], 1));
        assertThrows(IllegalArgumentException.class, () -> OneDimensionalDp.minimumCoins(new int[]{0}, 3));
        assertThrows(IllegalArgumentException.class, () -> OneDimensionalDp.minimumCoins(new int[]{1}, -1));
        assertThrows(IllegalArgumentException.class,
                () -> OneDimensionalDp.minimumCoins(new int[]{1}, Integer.MAX_VALUE));
    }

    @Test
    void lcsIsNotLimitedToContiguousCharacters() {
        assertEquals(3, TwoDimensionalDp.longestCommonSubsequence("abcde", "ace"));
        assertEquals(0, TwoDimensionalDp.longestCommonSubsequence("", "abc"));
        assertEquals(0, TwoDimensionalDp.longestCommonSubsequence("abc", "xyz"));
        assertEquals(3, TwoDimensionalDp.longestCommonSubsequence("aaaa", "aaa"));
    }

    @Test
    void knapsackCannotReuseItems() {
        assertEquals(35, KnapsackDp.maximumValue(new int[]{1, 3, 4}, new int[]{15, 20, 30}, 4));
        assertEquals(3, KnapsackDp.maximumValue(new int[]{2}, new int[]{3}, 4));
        assertEquals(0, KnapsackDp.maximumValue(new int[]{1}, new int[]{-5}, 3));
        assertEquals(0, KnapsackDp.maximumValue(new int[0], new int[0], 0));
        assertEquals(4294967294L, KnapsackDp.maximumValue(new int[]{1, 1},
                new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}, 2));
        assertThrows(IllegalArgumentException.class,
                () -> KnapsackDp.maximumValue(new int[]{0}, new int[]{1}, 2));
        assertThrows(IllegalArgumentException.class,
                () -> KnapsackDp.maximumValue(new int[]{1}, new int[0], 2));
    }

    @Test
    void knapsackAgreesWithExhaustiveSubsets() {
        Random random = new Random(12);
        for (int trial = 0; trial < 80; trial++) {
            int[] weights = random.ints(8, 1, 7).toArray();
            int[] values = random.ints(8, -3, 16).toArray();
            int capacity = random.nextInt(20);
            long expected = 0;
            for (int mask = 0; mask < (1 << weights.length); mask++) {
                int weight = 0;
                long value = 0;
                for (int i = 0; i < weights.length; i++) {
                    if ((mask & (1 << i)) != 0) {
                        weight += weights[i];
                        value += values[i];
                    }
                }
                if (weight <= capacity) {
                    expected = Math.max(expected, value);
                }
            }
            assertEquals(expected, KnapsackDp.maximumValue(weights, values, capacity));
        }
    }

    @Test
    void treeDpComparesTakingAndSkippingEachRoot() {
        TreeNode root = new TreeNode(3, new TreeNode(2, null, new TreeNode(3)),
                new TreeNode(3, null, new TreeNode(1)));
        assertEquals(7, TreeDp.maximumIndependentSum(root));
        assertEquals(0, TreeDp.maximumIndependentSum(null));
        assertEquals(0, TreeDp.maximumIndependentSum(new TreeNode(-5)));
        assertEquals(8, TreeDp.maximumIndependentSum(new TreeNode(1, new TreeNode(4), new TreeNode(4))));
    }
}

package dsa12.dp;

public class TwoDimensionalDp {
    public static int longestCommonSubsequence(String first, String second) {
        int[][] best = new int[first.length() + 1][second.length() + 1];
        for (int i = 1; i <= first.length(); i++) {
            for (int j = 1; j <= second.length(); j++) {
                best[i][j] = first.charAt(i - 1) == second.charAt(j - 1)
                        ? 1 + best[i - 1][j - 1]
                        : Math.max(best[i - 1][j], best[i][j - 1]);
            }
        }
        return best[first.length()][second.length()];
    }

    public static void main(String[] args) {
        System.out.println(longestCommonSubsequence("abcde", "ace")); // 3
    }
}

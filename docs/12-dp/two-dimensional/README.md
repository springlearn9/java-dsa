# 12. Dynamic Programming - 2D DP

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa12/dp/TwoDimensionalDp.java)

## Problem
Find the length of the longest common subsequence of two strings.
Example: `"abcde"` and `"ace"` -> `3`.
A subsequence preserves order but need not be contiguous.

## Approach
Let `best[i][j]` describe the first i and j characters. Equal final characters
extend `best[i-1][j-1]`; otherwise keep the larger of dropping either final
character. The empty-prefix row and column are zero.

**Complexity:** O(n*m) time and O(n*m) space.
Empty strings return zero. Comparisons are case-sensitive over UTF-16 `char`
units. This returns a length, not the actual subsequence.

**Run:** `java -cp target\classes dsa12.dp.TwoDimensionalDp`

**Try next:** Reconstruct one LCS by walking backward through the table.

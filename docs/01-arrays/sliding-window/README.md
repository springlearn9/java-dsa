# 01. Arrays - Sliding Window

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa01/arrays/SlidingWindow.java)

## Problem
Find the largest sum among all contiguous windows of exactly `k` elements.
Example: `[2, 1, 5, 1, 3, 2]`, `k = 3` -> `9` from `[5, 1, 3]`.

## Approach
Sum the first window. Moving right removes its leftmost value and adds the
new rightmost value, so each move costs O(1). The successive sums here are
`8, 7, 9, 6`. Keep the greatest sum seen.

**Complexity:** O(n) time, O(1) extra space.
Require `1 <= k <= n`; empty input has no valid window. Negative values work:
initialize the best result to the first sum, not zero. Sums use `long`.

**Run:** `java -cp target\classes dsa01.arrays.SlidingWindow`

**Try next:** Compare with recomputing each window in O(k). Test an all-negative array.

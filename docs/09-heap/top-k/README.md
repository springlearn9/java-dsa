# 09. Heap - Top K Elements

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa09/heap/TopKElements.java)

## Problem
Return the k largest array values, including duplicates, in descending order.
Example: `[3,1,5,12,2,11]`, k = 3 -> `[12,11,5]`.

## Approach
Keep a min-heap of at most k values. Insert each new value and remove the
smallest if the heap grows too large. Its contents are the largest k seen so
far. Sort just those retained values for deterministic descending output.

**Complexity:** O(n log(k+1) + k log(k+1)) time, O(k) space.
Require `0 <= k <= n`. k = 0 returns an empty list immediately.
The input is unchanged and negative values work normally.

**Run:** `java -cp target\classes dsa09.heap.TopKElements`

**Try next:** Return the kth largest value without sorting the retained heap.

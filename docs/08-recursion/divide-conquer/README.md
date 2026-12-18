# 08. Recursion - Divide and Conquer

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa08/recursion/DivideAndConquer.java)

## Problem
Return an ascending sorted copy of an integer array using merge sort.
Example: `[4,1,3,2]` -> `[1,2,3,4]`.

## Approach
Divide a half-open range into two halves. Recursively sort each half, then merge
their frontmost remaining elements into a reusable buffer. Copy that merged
range back. A range shorter than two elements is already sorted.

**Complexity:** O(n log n) time, O(n) buffer/copy space and O(log n) call stack.
The original array is preserved. Empty arrays, duplicates, negatives, and
integer extremes are supported. Selecting the left value on a tie preserves stability.

**Run:** `java -cp target\classes dsa08.recursion.DivideAndConquer`

**Try next:** Count inversions during the merge.

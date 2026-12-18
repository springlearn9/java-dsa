# 01. Arrays - Kadane / Subarray

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa01/arrays/Kadane.java)

## Problem
Find the maximum sum of a **nonempty contiguous subarray**.
Example: `[-2,1,-3,4,-1,2,1,-5,4]` -> `6` from `[4,-1,2,1]`.

## Approach
At index `i`, either extend the best subarray ending at `i-1`, or restart at `i`.
Thus `endingHere = max(value, endingHere + value)`.
Track the maximum of all `endingHere` values. At `4`, restarting beats carrying
the preceding negative sum.

**Complexity:** O(n) time, O(1) extra space. The input is unchanged.
Empty input throws. For `[-5,-2,-7]`, the result is `-2`, not zero.
Accumulated sums use `long`.

**Run:** `java -cp target\classes dsa01.arrays.Kadane`

**Try next:** Extend the method to return the best subarray's start and end indices.

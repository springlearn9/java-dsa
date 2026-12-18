# 01. Arrays - Binary Search

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa01/arrays/BinarySearch.java)

## Problem
Find an index of a target in an ascending sorted array, or return `-1`.
Example: `[1,3,5,7]`, target `5` -> index `2`.

## Approach
Maintain inclusive candidate bounds `[left, right]`. Compare the target to
the midpoint and discard the half that cannot contain it. Compute the
midpoint as `left + (right-left)/2` to avoid adding two large indices.

**Complexity:** O(log n) time, O(1) extra space.
Sorted input is a precondition, not rechecked on every call.
Empty input returns `-1`. With duplicates, any matching index may be returned.

**Run:** `java -cp target\classes dsa01.arrays.BinarySearch`

**Try next:** Find the first matching occurrence instead of any occurrence.

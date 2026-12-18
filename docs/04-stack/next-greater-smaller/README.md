# 04. Stack - Next Greater / Smaller

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa04/stack/NextGreaterSmaller.java)

## Problem
For each position, return the index of the first strictly greater (or smaller)
element to its right, using `-1` if absent.
For `[4,5,2,10]`: greater -> `[1,3,3,-1]`; smaller -> `[2,2,-1,-1]`.

## Approach
Scan from right to left with a stack of candidate indices. For next greater,
discard candidates no greater than the current value; reverse that comparison
for next smaller. The remaining top is the nearest valid answer.

**Complexity:** O(n) time and O(n) space for either operation.
Results are **indices**, avoiding ambiguity when an actual value equals `-1`.
Equal elements are not strictly greater or smaller. Empty input is supported.

**Run:** `java -cp target\classes dsa04.stack.NextGreaterSmaller`

**Try next:** Adapt the scan to a circular array.

# 16. Range Structures - Segment Tree

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa16/ranges/SegmentTree.java)

## Problem
Support point assignment and range-sum queries on an integer array.
Example: `[1,3,5]`, sum `[0,3)` -> 9; set index 1 to 2; same sum -> 8.

## Approach
Use an iterative tree in a flat array: leaves start at index n; each internal
node sums its two children. Assignment repairs ancestors up to the root.
For a query, consume an odd left boundary and odd right boundary, then move
both boundaries to their parents until they meet.

**Complexity:** O(n) construction/storage, O(log(n+1)) assignment/query time.
All ranges are half-open. Empty ranges sum to zero. An empty tree accepts only
the empty query and no updates. Bounds throw if invalid.
Values are assigned (not incremented); sums use `long`. Input is snapshotted.

**Run:** `java -cp target\classes dsa16.ranges.SegmentTree`

**Try next:** Replace addition with minimum and identify its neutral value.

# 16. Range Structures - Fenwick Tree / BIT

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa16/ranges/FenwickTree.java)

## Problem
Support point increments and prefix/range sums using a binary indexed tree.
Example: `[1,2,3,4]`, add 5 at index 1; sum `[1,4)` -> `14`.

## Approach
Expose zero-based indices but use one-based internal storage.
Node i covers `i & -i` elements. Updates climb with `i += i & -i`;
prefix queries descend with `i -= i & -i`.
Range sum is `prefixSum(to) - prefixSum(from)`.

**Complexity:** O(n log(n+1)) construction in this simple implementation,
O(log(n+1)) update/query, O(n) storage.
`add` increments a value; it is **not assignment**. `prefixSum(to)` excludes to.
Negative deltas are supported. Empty arrays/ranges sum to zero; invalid bounds
throw. Stored sums use `long` and must remain within its range.

**Run:** `java -cp target\classes dsa16.ranges.FenwickTree`

**Try next:** Implement O(n) construction, then contrast this API with segment-tree assignment.

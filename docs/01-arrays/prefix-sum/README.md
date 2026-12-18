# 01. Arrays - Prefix Sum

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa01/arrays/PrefixSum.java)

## Problem
Preprocess an integer array so repeated sum queries over `[from, to)` are fast.
Example: `[2, 4, -1, 3]`, query `[1, 4)` -> `6`.

## Approach
Let `prefix[i]` be the sum of the first `i` elements, with `prefix[0] = 0`.
The prefix table is `[0, 2, 6, 5, 8]`. Subtracting `prefix[1]` from
`prefix[4]` cancels everything before the requested range: `8 - 2 = 6`.

**Complexity:** O(n) construction, O(1) per query, O(n) stored space.
The constructor snapshots sums; changing the input later does not update them.
Empty arrays and empty ranges return zero; invalid bounds throw.
Sums use `long`.

**Run:** `java -cp target\classes dsa01.arrays.PrefixSum`

**Try next:** Answer three queries by hand. Why is the prefix array one cell longer?

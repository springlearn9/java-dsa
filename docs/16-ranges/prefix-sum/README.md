# 16. Range Structures - Prefix Sum / 2D

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa16/ranges/PrefixSum2D.java)

## Problem
Preprocess a rectangular matrix for fast rectangular sum queries.
Example: `[[1,2,3],[4,5,6]]`, rows `[0,2)`, columns `[1,3)` -> `16`.
This extends the [Arrays prefix sum](../../01-arrays/prefix-sum/README.md).

## Approach
`prefix[r][c]` stores the top-left rectangle excluding row r and column c.
For a query, take the bottom-right prefix, subtract the strips above and to
the left, then add their intersection back (inclusion-exclusion).
An extra zero row and column remove boundary special cases.

**Complexity:** O(rows*columns) build time/space, O(1) query time
(including the extra border, storage is O((rows+1)*(columns+1))).
Matrix rows must have equal length. Empty matrices and empty rectangles sum
to zero. Bounds are checked; sums use `long`. Updates require rebuilding.

**Run:** `java -cp target\classes dsa16.ranges.PrefixSum2D`

**Try next:** Compare four-prefix arithmetic with a nested-loop query.

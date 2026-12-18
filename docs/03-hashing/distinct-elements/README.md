# 03. Hashing - Count Distinct Elements

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa03/hashing/DistinctElements.java)

## Problem
Count different integer values, ignoring repeated occurrences.
Example: `[1,2,1,3,2]` -> `3`.

## Approach
Insert each value into a `HashSet`. Repeated insertions do not change its size.
The set represents the unique values encountered so far; its final size is
the answer. No sorting or modification of the input is needed.

**Complexity:** expected O(n) time, O(u) space for u distinct values.
An empty array has zero distinct values. Zero and negative numbers are supported.

**Run:** `java -cp target\classes dsa03.hashing.DistinctElements`

**Try next:** Count distinct values in every fixed-size window using a frequency map.

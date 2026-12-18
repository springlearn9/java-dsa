# 03. Hashing - Two Sum

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa03/hashing/TwoSum.java)

## Problem
Return two distinct indices whose values add to a target; return an empty array
if none exist. Example: `[2,7,11,15]`, target `9` -> `[0,1]`.

## Approach
Before storing the current value, search for `target - value` in previously
seen values. This prevents using the same index twice and handles `[3,3]`
correctly. Retain the earliest index of each value.

**Complexity:** expected O(n) time, O(n) space.
The first pair encountered by increasing second index is returned.
Complement arithmetic uses `long` to avoid integer wraparound; negatives work.

**Run:** `java -cp target\classes dsa03.hashing.TwoSum`

**Try next:** Return all unique value pairs and explain the duplicate policy.

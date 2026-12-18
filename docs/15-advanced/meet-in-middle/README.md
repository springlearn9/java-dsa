# 15. Advanced Patterns - Meet in the Middle

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa15/advanced/MeetInTheMiddle.java)

## Problem
Decide whether a subset sums to a target; each input element can be used once.
Example: `[3,34,4,12,5,2]`, target 9 -> `true` (4+5).
Unlike capacity-based DP, values may be negative or very large.

## Approach
Split the array in half and enumerate subset sums of both halves, including
zero for the empty subset. Sort the right sums. For every left sum, binary
search for `target-leftSum`. A bitmask recurrence removes its lowest set bit
to reuse an already-computed smaller subset.

**Complexity:** O(n * 2^(ceil(n/2))) time with sorting/search,
O(2^(ceil(n/2))) space. The example rejects n > 40 to bound exponential storage.
At n = 40 there are roughly one million sums per half; this is still costly.
Empty input reaches only target zero. Sums/target use `long`.
Targets outside the total negative/positive sum bounds return false immediately.

**Run:** `java -cp target\classes dsa15.advanced.MeetInTheMiddle`

**Try next:** Return the chosen indices by retaining each subset's mask.

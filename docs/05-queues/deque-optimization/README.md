# 05. Queue / Deque - Deque Optimization

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa05/queues/DequeOptimization.java)

## Problem
Find the shortest **nonempty** subarray with sum at least a target, even when
values can be negative. Example: `[2,-1,2]`, target 3 -> length `3`.
Return `-1` if no such subarray exists.

## Approach
Use prefix sums and keep candidate starting indices with increasing prefix
values. Pop from the front while the current end meets the target, recording
lengths. Pop from the back when a newer prefix is no larger: that newer start
will give at least as much sum with a shorter length at future ends.

**Complexity:** O(n) time and O(n) space. Every index enters and leaves once.
Empty input returns `-1`. Any long target, including nonpositive targets, is
supported; an empty subarray never counts. Negative values defeat the usual
positive-only shrinking-window rule.

**Run:** `java -cp target\classes dsa05.queues.DequeOptimization`

**Try next:** Trace `[84,-37,32,40,95]` with target 167; the answer is 3.

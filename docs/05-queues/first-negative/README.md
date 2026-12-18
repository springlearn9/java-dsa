# 05. Queue / Deque - First Negative in Window

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa05/queues/FirstNegativeInWindow.java)

## Problem
Return the first negative value in every size-k window, or zero when absent.
Example: `[12,-1,-7,8,15,30]`, k = 3 -> `[-1,-1,-7,0]`.

## Approach
Keep negative-value indices in arrival order. Before answering a window,
discard indices to its left. The deque's front is the earliest remaining
negative value. Unlike a monotonic deque, no value comparisons are necessary.

**Complexity:** O(n) time, O(k) auxiliary space, plus the output array.
Require `1 <= k <= n`. Zero is not negative, so it is an unambiguous
no-negative marker. The input is unchanged.

**Run:** `java -cp target\classes dsa05.queues.FirstNegativeInWindow`

**Try next:** Return the first negative index instead of its value.

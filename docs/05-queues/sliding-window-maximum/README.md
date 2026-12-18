# 05. Queue / Deque - Sliding Window Maximum

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa05/queues/SlidingWindowMaximum.java)

## Problem
Return the largest value in every contiguous window of size k.
Example: `[1,3,-1,-3,5,3,6,7]`, k = 3 -> `[3,3,5,5,6,7]`.

## Approach
Maintain a deque of indices whose values decrease from front to back.
Remove expired indices from the front. Remove values no larger than the new
value from the back: the new value is at least as good and expires later.
The front always identifies the current maximum.

**Complexity:** O(n) time, O(k) auxiliary space, plus O(n-k+1) output.
Require `1 <= k <= n`. Equal values, negatives, and k = 1 are supported.
Store indices, not just values, so expiration is unambiguous.

**Run:** `java -cp target\classes dsa05.queues.SlidingWindowMaximum`

**Try next:** Reverse the comparison to compute sliding window minima.

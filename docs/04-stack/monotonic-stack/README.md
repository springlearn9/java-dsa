# 04. Stack - Monotonic Stack

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa04/stack/MonotonicStack.java)

## Problem
For each stock price, count consecutive days ending today whose prices are
no greater than today's. Example: `[100,80,60,70,60,75,85]` ->
`[1,1,1,2,1,4,6]`.

## Approach
Keep indices with strictly decreasing prices on a stack. Pop prices less than
or equal to today's: they cannot block its span. The surviving top is the
nearest previous greater price, so subtract its index; with no blocker use `day+1`.

**Complexity:** O(n) time, O(n) space. Each index is pushed and popped at most once.
Equal prices extend the span. Empty input returns an empty array.

**Run:** `java -cp target\classes dsa04.stack.MonotonicStack`

**Try next:** Trace the stack after every day and explain why storing indices matters.

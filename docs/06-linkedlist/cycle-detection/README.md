# 06. Linked List - Pointer Techniques / Cycle Detection

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa06/linkedlist/CycleDetection.java)

## Problem
Return the entry node of a cycle, or null if the list has no cycle.
Example: `1 -> 2 -> 3 -> (back to 2)` -> the original node 2.

## Approach
Floyd's slow/fast pointers meet if there is a cycle. After the meeting, move
one pointer to the head; advance both one link at a time. Their next meeting
is the entry. The distance from head to entry equals the remaining cycle
distance from the meeting point modulo the cycle length.

**Complexity:** O(n) time, O(1) space over reachable nodes.
Null heads, self-loops, and cycles starting at the head are supported.
Compare node **identity**, not value; repeated values do not imply a cycle.
The structure is not modified.

**Run:** `java -cp target\classes dsa06.linkedlist.CycleDetection`

**Try next:** Measure the cycle length after the first meeting.

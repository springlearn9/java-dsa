# 06. Linked List - Reversal

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa06/linkedlist/ReverseList.java)

## Problem
Reverse an acyclic singly linked list and return its new head.
Example: `1 -> 2 -> 3` becomes `3 -> 2 -> 1`.

## Approach
Maintain previous, current, and following nodes. Save current.next before
redirecting it toward previous. Then advance both moving pointers.
The processed prefix is reversed; the unprocessed suffix remains reachable.

**Complexity:** O(n) time, O(1) space.
This method **rewires the original nodes**. Always keep the returned head;
the old head becomes the tail. Null and one-node lists work unchanged.
Input must have no cycle.

**Run:** `java -cp target\classes dsa06.linkedlist.ReverseList`

**Try next:** Reverse only the nodes between two chosen positions.

# 06. Linked List - Pointer Techniques / Fast-Slow

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa06/linkedlist/FastSlowPointers.java)

## Problem
Return the middle node of an acyclic singly linked list in one traversal.
For even lengths, return the **second** middle.
Example: `1 -> 2 -> 3 -> 4` -> node 3.

## Approach
Move slow by one link and fast by two. When fast reaches the end, slow
has covered half the distance. Check both fast and fast.next before advancing.

**Complexity:** O(n) time, O(1) space.
A null head represents an empty list and returns null. A one-node list returns
that node. The list is unchanged. Input must be acyclic; see
[cycle detection](../cycle-detection/README.md) for potentially cyclic lists.

**Run:** `java -cp target\classes dsa06.linkedlist.FastSlowPointers`

**Try next:** Change the initialization to return the first middle of an even-length list.

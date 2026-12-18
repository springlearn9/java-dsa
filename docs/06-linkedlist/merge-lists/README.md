# 06. Linked List - Merge Lists

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa06/linkedlist/MergeSortedLists.java)

## Problem
Merge two ascending sorted singly linked lists into one sorted list.
Example: `1 -> 3 -> 5` and `2 -> 4` -> `1 -> 2 -> 3 -> 4 -> 5`.

## Approach
Use a dummy head and moving tail. Repeatedly attach the smaller current node,
advancing its input pointer. Once either list ends, attach the remaining suffix.
Choosing the first list on equality makes the merge stable across the two lists.

**Complexity:** O(n+m) time, O(1) auxiliary space.
This **reuses and rewires input nodes**. Inputs must be sorted, acyclic, and
**node-disjoint**; shared tails are not supported. Either input may be null.

**Run:** `java -cp target\classes dsa06.linkedlist.MergeSortedLists`

**Try next:** Write a non-mutating variant that allocates new nodes.

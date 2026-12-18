# 09. Heap - Priority Queue

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa09/heap/PriorityQueueDemo.java)

## Problem
Process named tasks in increasing numeric priority.
Example: `Study:2, Fix build:1` -> `Fix build:1, Study:2`.
Break equal-priority ties alphabetically by task name.

## Approach
Insert tasks into Java's min-priority queue using an explicit comparator.
Repeated removal gives the smallest remaining task. Iterating over a
`PriorityQueue` directly would **not** give sorted order.

**Complexity:** O(n log n) time, O(n) heap/output space.
Task names must be nonnull. Empty input returns an empty list.
The comparator uses integer comparison, not subtraction that might overflow.

**Run:** `java -cp target\classes dsa09.heap.PriorityQueueDemo`

**Try next:** Simulate tasks arriving over time, rather than inserting them all initially.

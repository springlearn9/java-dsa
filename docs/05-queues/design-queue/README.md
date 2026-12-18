# 05. Queue / Deque - Design Queue

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa05/queues/CircularQueue.java)

## Problem
Implement a fixed-capacity FIFO queue with enqueue, dequeue, peek, and size.
Example: capacity 2; enqueue 10,20; dequeue -> 10; enqueue 30;
the remaining dequeue order is 20,30.

## Approach
Store the head index and live size. Write to `(head + size) % capacity`.
Removing advances head modulo capacity. Tracking size distinguishes empty
from full even when physical indices coincide.

**Complexity:** O(1) per operation, O(capacity) storage.
Capacity must be positive. Enqueuing when full throws `IllegalStateException`;
peek/dequeue when empty throws `NoSuchElementException`. No values are silently lost.

**Run:** `java -cp target\classes dsa05.queues.CircularQueue`

**Try next:** Add a tail accessor, then draw the array through several wraparounds.

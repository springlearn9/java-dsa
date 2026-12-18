# 04. Stack - Min Stack

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa04/stack/MinStack.java)

## Problem
Design a stack with `push`, `pop`, `peek`, and constant-time minimum lookup.
Example: push `3,1,2`; `min()` -> `1`; pop twice; `min()` -> `3`.

## Approach
Store an entry `(value, minimumSoFar)` at each level. Pushing records the smaller
of the new value and previous minimum. Popping automatically restores the
previous level's minimum; no search or arithmetic encoding is necessary.

**Complexity:** O(1) amortized push with `ArrayDeque`, O(1) pop/peek/min,
O(n) storage. Repeated minima and integer extremes are safe.
Reading or popping an empty stack throws `NoSuchElementException`.

**Run:** `java -cp target\classes dsa04.stack.MinStack`

**Try next:** Explain why duplicate minima break a naive auxiliary set implementation.

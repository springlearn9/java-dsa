# 12. Dynamic Programming - Knapsack DP

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa12/dp/KnapsackDp.java)

## Problem
Choose each item at most once to maximize value without exceeding capacity.
Example: weights `[1,3,4]`, values `[15,20,30]`, capacity 4 -> `35`.
Not selecting any items is allowed.

## Approach
For each item, update a one-dimensional capacity table **backward**.
`best[c] = max(best[c], value + best[c-weight])`.
Backward iteration ensures the previous state has not already used this item;
forward iteration would accidentally implement unbounded knapsack.

**Complexity:** O(itemCount * capacity) time, O(capacity) space.
Arrays must have equal lengths; weights must be positive. Capacity must be
nonnegative and below `Integer.MAX_VALUE`, with storage fitting memory.
Values can be negative (such items can be skipped). Results use `long`.

**Run:** `java -cp target\classes dsa12.dp.KnapsackDp`

**Try next:** Add a regression test where a single weight-2 item cannot be taken twice.

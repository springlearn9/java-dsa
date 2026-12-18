# 15. Advanced Patterns - Sweep Line

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa15/advanced/SweepLine.java)

## Problem
Find the maximum number of simultaneously overlapping half-open intervals.
Example: `[1,4), [2,5), [4,6)` -> `2`.

## Approach
Create a +1 event at each start and -1 at each end. A `TreeMap` aggregates
events at identical coordinates and sorts them. Sweep from left to right,
maintaining the active count and its maximum.
Combining ties implements half-open boundaries without false overlap at a touch.

**Complexity:** O(n log n) time and O(n) space.
Require start < end. Negative coordinates are valid; empty input returns zero.
This is the event-based counterpart to heap-based meeting-room scheduling.

**Run:** `java -cp target\classes dsa15.advanced.SweepLine`

**Try next:** Accumulate coordinate differences to find total covered length.

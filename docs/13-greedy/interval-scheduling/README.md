# 13. Greedy - Interval Scheduling / Partitioning

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa13/greedy/IntervalScheduling.java)

## Problem
Schedule **all** meetings using the minimum number of rooms.
Example: `[0,30), [5,10), [15,20)` -> `2` rooms.
This complements activity selection, which keeps only a maximum compatible subset.

## Approach
Sort by start time. A min-heap tracks current meeting end times.
Release every room whose meeting has ended, then add the next end.
The maximum live heap size is the number of rooms required.
Simultaneously active meetings require distinct rooms, so this lower bound is attained.

**Complexity:** O(n log n) time and O(n) extra space.
Intervals are half-open: a meeting starting at an earlier one's end can reuse
its room. Require start < end. Empty input requires zero rooms.
This returns a count, not explicit room assignments.

**Run:** `java -cp target\classes dsa13.greedy.IntervalScheduling`

**Try next:** Track room IDs alongside end times to output an actual allocation.

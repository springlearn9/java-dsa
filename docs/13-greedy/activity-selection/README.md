# 13. Greedy - Activity Selection

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa13/greedy/ActivitySelection.java)

## Problem
Select the largest possible number of nonoverlapping activities on one resource.
Example: `[1,3), [2,5), [3,4)` -> choose `[1,3), [3,4)`.

## Approach
Sort by earliest finish time; accept an activity when it starts no earlier than
the last selected finish. Exchange argument: replacing an optimal solution's
first activity with the earliest-finishing one cannot reduce room for later
choices. Apply the same argument to the remaining suffix.

**Complexity:** O(n log n) time, O(n) sorted-copy/output space.
Intervals are half-open, so touching activities are compatible.
Require start < finish. Negative times and empty input work.
This optimizes **count**, not total profit; weighted scheduling needs DP.

**Run:** `java -cp target\classes dsa13.greedy.ActivitySelection`

**Try next:** Construct a counterexample to choosing the earliest start instead.

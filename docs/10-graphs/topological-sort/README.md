# 10. Graphs - Topological Sort

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa10/graphs/TopologicalSort.java)

## Problem
Order a directed graph so each edge's source precedes its destination.
Example: `0:[1,2], 1:[3], 2:[3], 3:[]` -> `[0,1,2,3]`.
An edge `u -> v` means u must happen before v.

## Approach
Kahn's algorithm counts incoming edges. Enqueue zero-indegree vertices,
remove them, and decrement their neighbors' indegrees. Newly ready vertices
enter the queue. If fewer than V vertices are removed, a directed cycle exists.

**Complexity:** O(V+E) time, O(V) auxiliary/output space.
Neighbor indices must be valid. Includes disconnected vertices.
Empty input returns an empty order; cyclic input throws `IllegalArgumentException`.
An order is not generally unique.

**Run:** `java -cp target\classes dsa10.graphs.TopologicalSort`

**Try next:** Test an order by verifying every edge, rather than requiring one fixed permutation.

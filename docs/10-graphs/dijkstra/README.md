# 10. Graphs - Shortest Path / Dijkstra

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa10/graphs/Dijkstra.java)

## Problem
Find shortest distances from one source in a weighted directed graph.
Example: edges `0->1:4, 0->2:1, 2->1:2`, start 0 -> `[0,3,1]`.

## Approach
Initialize source distance to zero and others to infinity. Remove the nearest
pending state and relax outgoing edges. Improvements add a new heap entry.
Skip stale entries whose distance no longer equals the best known distance.
Nonnegative weights ensure an extracted best distance cannot later improve.

**Complexity:** O(V + E log(E+1)) time, O(V+E) space with lazy heap entries.
All vertices and edge destinations must be valid. Negative weights throw,
including on unreachable edges. Zero-weight edges are valid.
Distances use `long`; `Long.MAX_VALUE` explicitly marks unreachable vertices.
For an undirected graph, add both directions.

**Run:** `java -cp target\classes dsa10.graphs.Dijkstra`

**Try next:** Store predecessor vertices; learn Bellman-Ford for negative edges.

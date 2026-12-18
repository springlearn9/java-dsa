# 10. Graphs - BFS

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa10/graphs/BreadthFirstSearch.java)

## Problem
Visit every vertex reachable from start in breadth-first order.
Example: `0:[1,2], 1:[3], 2:[3], 3:[]`, start 0 -> `[0,1,2,3]`.

## Approach
Use a FIFO queue. Mark neighbors visited **when enqueuing**, so shared
neighbors enter only once. The queue visits vertices in increasing unweighted
distance from start; adjacency-list order determines ties.

**Complexity:** O(V+E) time and O(V) auxiliary/output space.
Vertices are `0..V-1`; start and all neighbor indices must be valid.
Works on directed or undirected adjacency lists, cycles, and self-loops.
Unreachable vertices are omitted. An empty graph has no valid start.

**Run:** `java -cp target\classes dsa10.graphs.BreadthFirstSearch`

**Try next:** Store a distance and predecessor to reconstruct an unweighted shortest path.

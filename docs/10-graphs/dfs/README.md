# 10. Graphs - DFS

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa10/graphs/DepthFirstSearch.java)

## Problem
Traverse vertices reachable from start in depth-first order without recursive calls.
Example: `0:[1,2], 1:[3], 2:[3], 3:[]`, start 0 -> `[0,1,3,2]`.

## Approach
Use a LIFO stack. Pop a vertex and skip it if already visited; otherwise record
it and push its neighbors in reverse order. The first listed neighbor is
therefore explored first. Duplicate pending entries are harmless.

**Complexity:** O(V+E) time, O(V+E) worst-case auxiliary space because pending
entries can repeat before being popped, plus O(V) output.
Vertices are `0..V-1` and all indices must be valid. Cycles/self-loops terminate;
unreachable vertices are omitted. An empty graph has no valid start.

**Run:** `java -cp target\classes dsa10.graphs.DepthFirstSearch`

**Try next:** Compare this explicit stack with the recursive graph example.

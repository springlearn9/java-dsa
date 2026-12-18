# 08. Recursion - Tree / Graph Recursion

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa08/recursion/TreeGraphRecursion.java)

## Problem
Count vertices reachable from a start vertex in an adjacency-list graph.
Example: `0:[1], 1:[0,2], 2:[1]`, start 0 -> `3`.
The same recursive idea applies to trees; general graphs also need visited state.

## Approach
An already-visited vertex contributes zero. Otherwise mark it **before**
visiting neighbors, count itself, and add each recursive contribution.
Early marking prevents infinite recursion around a cycle.

**Complexity:** O(V+E) time and O(V) visited/call-stack space in the worst case.
Only the reachable component contributes. Vertices must be numbered
`0..V-1`, all neighbor indices must be valid, and start must exist.
Very deep graphs can exhaust the call stack.

**Run:** `java -cp target\classes dsa08.recursion.TreeGraphRecursion`

**Try next:** Count all connected components in an undirected graph.

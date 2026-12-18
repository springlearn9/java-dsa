# 08. Recursion - Backtracking

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa08/recursion/Backtracking.java)

## Problem
Generate all subsets of an array of distinct integers.
Example: `[1,2]` -> `[[], [2], [1], [1,2]]`.
The ordering follows exclude-before-include recursion.

## Approach
For each element, explore excluding it, then including it. Undo the inclusion
after returning, restoring the current path for sibling branches.
Copy the path at each leaf so stored answers do not share a mutable list.

**Complexity:** O(n * 2^n) time and output space, O(n) auxiliary recursion/path space.
Empty input has one subset: the empty subset. Distinct input is a precondition;
duplicate values would produce repeated subsets. Keep n small.

**Run:** `java -cp target\classes dsa08.recursion.Backtracking`

**Try next:** Generate only subsets whose sum equals a target.

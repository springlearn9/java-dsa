# 12. Dynamic Programming - DP on Trees

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa12/dp/TreeDp.java)

## Problem
Maximize the sum of selected binary-tree node values without selecting a
parent and its child together. Selecting no nodes is allowed.
For `[3,2,3,null,3,null,1]` in level order, select 3+3+1 -> `7`.

## Approach
Return two states from each subtree: take its root, or skip its root.
Taking forces both children to be skipped. Skipping allows the better of
taking/skipping each child. Combine once per node in postorder.
The program reuses the Trees pattern's `TreeNode`.

**Complexity:** O(n) time and O(h) recursion space.
A null tree or all-negative tree returns zero. Input must be a true tree
without cycles/shared children. Sums use `long`; deep trees can overflow the stack.

**Run:** `java -cp target\classes dsa12.dp.TreeDp`

**Try next:** Return the chosen nodes in addition to the optimal sum.

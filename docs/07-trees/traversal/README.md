# 07. Trees - Binary Tree Traversal

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa07/trees/BinaryTreeTraversal.java)

## Problem
Produce preorder, inorder, and postorder traversals of a binary tree.
For root 2 with left 1 and right 3:
preorder `[2,1,3]`, inorder `[1,2,3]`, postorder `[1,3,2]`.

## Approach
Use the same recursive visit with three recording points: before either child
(preorder), between the children (inorder), and after both children (postorder).
A null child is the recursion's base case.

**Complexity:** O(n) time, O(h) recursion space, plus O(n) output, for height h.
Null root returns three empty lists. Input must be a genuine tree, without
cycles or shared child nodes. A skewed tree can exhaust the Java call stack.

**Run:** `java -cp target\classes dsa07.trees.BinaryTreeTraversal`

**Try next:** Implement inorder using an explicit stack instead of recursion.

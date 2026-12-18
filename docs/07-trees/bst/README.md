# 07. Trees - Binary Search Tree

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa07/trees/BinarySearchTree.java)

## Problem
Maintain a set of integers with BST insertion and membership lookup.
Example: insert 5,2,8; `contains(2)` -> true; `contains(7)` -> false.

## Approach
Each node's left subtree contains smaller values and its right subtree contains
larger values. Follow that comparison at each step. Insertion creates a leaf
when it reaches a null link. Equal values are ignored (set semantics).

**Complexity:** O(h) time per operation, O(h) recursion space for insert,
O(1) auxiliary space for iterative lookup; O(n) stored nodes.
This is **not balanced**: sorted insertions give h = n, not O(log n).
Searching an empty tree returns false.

**Run:** `java -cp target\classes dsa07.trees.BinarySearchTree`

**Try next:** Implement minimum lookup, then deletion with zero, one, or two children.

# 07. Trees - Lowest Common Ancestor

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa07/trees/LowestCommonAncestor.java)

## Problem
Return the deepest node that is an ancestor of two supplied nodes in a general
binary tree. For root 3 with children 5 and 1, LCA(5,1) is the original root 3.
Return null if either target is absent.

## Approach
Each recursive result carries an ancestor candidate and two presence flags.
Prefer a child containing both targets; otherwise the current node joins the
two discoveries. Check both presence flags at the public boundary.

**Complexity:** O(n) time, O(h) recursion space.
Targets must be nonnull and are compared by identity, not value.
A node is its own ancestor; the same target supplied twice is supported.
Null root returns null. Input must be a valid binary tree, not necessarily a BST.

**Run:** `java -cp target\classes dsa07.trees.LowestCommonAncestor`

**Try next:** Simplify the search when the input is specifically a BST.

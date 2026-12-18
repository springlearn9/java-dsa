# 07. Trees - Tree Construction

[Roadmap](../../../README.md) | [Java source](../../../src/main/java/dsa07/trees/TreeConstruction.java)

## Problem
Rebuild a binary tree from preorder and inorder traversals with unique values.
Example: preorder `[3,9,20,15,7]`, inorder `[9,3,15,20,7]` ->
root 3, left 9, right 20 with children 15 and 7.

## Approach
The first preorder value is the root. Its inorder index separates left and right
subtrees. Their sizes identify the corresponding preorder segments.
An index map avoids rescanning inorder during each recursive call.

**Complexity:** expected O(n) time, O(n) map/set space and O(h) call stack.
Both traversals must contain the same unique values in compatible order.
Mismatched lengths, duplicates, or inconsistent order throw.
Two empty arrays produce null; inputs are not modified.

**Run:** `java -cp target\classes dsa07.trees.TreeConstruction`

**Try next:** Reconstruct from inorder and postorder instead.

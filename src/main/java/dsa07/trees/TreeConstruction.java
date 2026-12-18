package dsa07.trees;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class TreeConstruction {
    public static TreeNode fromPreorderInorder(int[] preorder, int[] inorder) {
        if (preorder.length != inorder.length) {
            throw new IllegalArgumentException("Traversal lengths must match");
        }
        Map<Integer, Integer> positions = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            if (positions.put(inorder[i], i) != null) {
                throw new IllegalArgumentException("Values must be unique");
            }
        }
        Set<Integer> seen = new HashSet<>();
        for (int value : preorder) {
            if (!positions.containsKey(value) || !seen.add(value)) {
                throw new IllegalArgumentException("Traversals must contain the same unique values");
            }
        }
        return build(preorder, 0, 0, inorder.length, positions);
    }

    private static TreeNode build(int[] preorder, int start, int left, int right,
                                  Map<Integer, Integer> positions) {
        if (left == right) {
            return null;
        }
        int value = preorder[start];
        int split = positions.get(value);
        if (split < left || split >= right) {
            throw new IllegalArgumentException("Inconsistent traversal order");
        }
        TreeNode root = new TreeNode(value);
        root.left = build(preorder, start + 1, left, split, positions);
        root.right = build(preorder, start + 1 + split - left, split + 1, right, positions);
        return root;
    }

    public static void main(String[] args) {
        TreeNode root = fromPreorderInorder(new int[]{3, 9, 20, 15, 7}, new int[]{9, 3, 15, 20, 7});
        System.out.println(BinaryTreeTraversal.traverse(root).inorder());
    }
}

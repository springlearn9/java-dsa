package dsa12.dp;

import dsa07.trees.TreeNode;

public class TreeDp {
    private record Choices(long take, long skip) {}

    public static long maximumIndependentSum(TreeNode root) {
        Choices choices = solve(root);
        return Math.max(choices.take(), choices.skip());
    }

    private static Choices solve(TreeNode node) {
        if (node == null) {
            return new Choices(0, 0);
        }
        Choices left = solve(node.left);
        Choices right = solve(node.right);
        long take = node.value + left.skip() + right.skip();
        long skip = Math.max(left.take(), left.skip()) + Math.max(right.take(), right.skip());
        return new Choices(take, skip);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3,
                new TreeNode(2, null, new TreeNode(3)),
                new TreeNode(3, null, new TreeNode(1)));
        System.out.println(maximumIndependentSum(root)); // 7
    }
}

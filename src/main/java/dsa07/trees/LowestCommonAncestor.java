package dsa07.trees;

public class LowestCommonAncestor {
    private record Search(TreeNode ancestor, boolean foundFirst, boolean foundSecond) {}

    public static TreeNode find(TreeNode root, TreeNode first, TreeNode second) {
        java.util.Objects.requireNonNull(first);
        java.util.Objects.requireNonNull(second);
        Search result = search(root, first, second);
        return result.foundFirst() && result.foundSecond() ? result.ancestor() : null;
    }

    private static Search search(TreeNode node, TreeNode first, TreeNode second) {
        if (node == null) {
            return new Search(null, false, false);
        }
        Search left = search(node.left, first, second);
        Search right = search(node.right, first, second);
        boolean foundFirst = node == first || left.foundFirst() || right.foundFirst();
        boolean foundSecond = node == second || left.foundSecond() || right.foundSecond();
        TreeNode ancestor = node;
        if (left.foundFirst() && left.foundSecond()) {
            ancestor = left.ancestor();
        } else if (right.foundFirst() && right.foundSecond()) {
            ancestor = right.ancestor();
        }
        return new Search(ancestor, foundFirst, foundSecond);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3, new TreeNode(5), new TreeNode(1));
        System.out.println(find(root, root.left, root.right).value); // 3
    }
}

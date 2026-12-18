package dsa07.trees;

import java.util.ArrayList;
import java.util.List;

public class BinaryTreeTraversal {
    public record Traversals(List<Integer> preorder, List<Integer> inorder, List<Integer> postorder) {}

    public static Traversals traverse(TreeNode root) {
        Traversals result = new Traversals(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
        visit(root, result);
        return result;
    }

    private static void visit(TreeNode node, Traversals result) {
        if (node == null) {
            return;
        }
        result.preorder().add(node.value);
        visit(node.left, result);
        result.inorder().add(node.value);
        visit(node.right, result);
        result.postorder().add(node.value);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(2, new TreeNode(1), new TreeNode(3));
        System.out.println(traverse(root));
    }
}

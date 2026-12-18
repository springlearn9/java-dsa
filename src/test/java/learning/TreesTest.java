package learning;

import dsa07.trees.BinarySearchTree;
import dsa07.trees.BinaryTreeTraversal;
import dsa07.trees.LowestCommonAncestor;
import dsa07.trees.TreeConstruction;
import dsa07.trees.TreeNode;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TreesTest {
    @Test
    void traversalsVisitAtTheCorrectPoints() {
        TreeNode root = new TreeNode(2, new TreeNode(1), new TreeNode(3));
        BinaryTreeTraversal.Traversals orders = BinaryTreeTraversal.traverse(root);
        assertEquals(List.of(2, 1, 3), orders.preorder());
        assertEquals(List.of(1, 2, 3), orders.inorder());
        assertEquals(List.of(1, 3, 2), orders.postorder());
        assertEquals(List.of(), BinaryTreeTraversal.traverse(null).preorder());
    }

    @Test
    void bstSupportsDuplicatesAndExtremeValues() {
        BinarySearchTree tree = new BinarySearchTree();
        assertFalse(tree.contains(0));
        for (int value : new int[]{5, 2, 8, 2, Integer.MIN_VALUE, Integer.MAX_VALUE}) {
            tree.insert(value);
            assertTrue(tree.contains(value));
        }
        assertFalse(tree.contains(7));
    }

    @Test
    void lcaUsesIdentityChecksPresenceAndSupportsIdenticalTargets() {
        TreeNode left = new TreeNode(5, new TreeNode(6), new TreeNode(2));
        TreeNode root = new TreeNode(3, left, new TreeNode(1));
        assertSame(root, LowestCommonAncestor.find(root, left, root.right));
        assertSame(left, LowestCommonAncestor.find(root, left.left, left.right));
        assertSame(left, LowestCommonAncestor.find(root, left, left.left));
        assertSame(left, LowestCommonAncestor.find(root, left, left));
        assertNull(LowestCommonAncestor.find(root, left, new TreeNode(5)));
        assertNull(LowestCommonAncestor.find(null, left, left));
    }

    @Test
    void constructionReproducesBothTraversals() {
        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder = {9, 3, 15, 20, 7};
        TreeNode root = TreeConstruction.fromPreorderInorder(preorder, inorder);
        assertEquals(List.of(3, 9, 20, 15, 7), BinaryTreeTraversal.traverse(root).preorder());
        assertEquals(List.of(9, 3, 15, 20, 7), BinaryTreeTraversal.traverse(root).inorder());
        assertNull(TreeConstruction.fromPreorderInorder(new int[0], new int[0]));
        assertEquals(1, TreeConstruction.fromPreorderInorder(new int[]{1}, new int[]{1}).value);
    }

    @Test
    void constructionRejectsIncompatibleOrNonuniqueTraversals() {
        assertThrows(IllegalArgumentException.class,
                () -> TreeConstruction.fromPreorderInorder(new int[]{1}, new int[0]));
        assertThrows(IllegalArgumentException.class,
                () -> TreeConstruction.fromPreorderInorder(new int[]{1, 1}, new int[]{1, 1}));
        assertThrows(IllegalArgumentException.class,
                () -> TreeConstruction.fromPreorderInorder(new int[]{2}, new int[]{1}));
        assertThrows(IllegalArgumentException.class,
                () -> TreeConstruction.fromPreorderInorder(new int[]{1, 1}, new int[]{1, 2}));
        assertThrows(IllegalArgumentException.class,
                () -> TreeConstruction.fromPreorderInorder(new int[]{1, 2, 3}, new int[]{3, 1, 2}));
    }
}

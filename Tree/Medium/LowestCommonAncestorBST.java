package Tree.Medium;

/**
 * Definition for a binary tree node.
 */
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

/**
 * Problem: Lowest Common Ancestor of BST - LeetCode 235
 *
 * Given a binary search tree (BST) of unique values, find the lowest common ancestor (LCA) of two given nodes in the BST.
 *
 * The lowest common ancestor between two nodes p and q is the lowest node in a tree that has both p and q as descendants
 * (where we allow a node to be a descendant of itself).
 *
 * Example 1:
 * Input: root = [6, 2, 8, 0, 4, 7, 9, null, null, 3, 5], p = 2, q = 8
 * Output: 6
 * Explanation: The LCA of nodes 2 and 8 is 6.
 *
 * Example 2:
 * Input: root = [6, 2, 8, 0, 4, 7, 9, null, null, 3, 5], p = 2, q = 4
 * Output: 2
 * Explanation: The LCA of nodes 2 and 4 is 2 (a node can be LCA of itself)
 *
 * @author Interview Prep
 */
public class LowestCommonAncestorBST {

    /**
     * Approach: BST Properties (Optimal)
     * - Use BST property: left < parent < right
     * - If both p and q are less than node, go left
     * - If both p and q are greater than node, go right
     * - Otherwise, node is the LCA
     *
     * Time Complexity: O(log n) average, O(n) worst
     * Space Complexity: O(1)
     */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null)
            return null;

        // Both p and q are on left
        if (p.val < root.val && q.val < root.val) {
            return lowestCommonAncestor(root.left, p, q);
        }

        // Both p and q are on right
        if (p.val > root.val && q.val > root.val) {
            return lowestCommonAncestor(root.right, p, q);
        }

        // p and q are on different sides or one is root
        return root;
    }

    /**
     * Iterative Approach
     */
    public TreeNode lowestCommonAncestorIterative(TreeNode root, TreeNode p, TreeNode q) {
        while (root != null) {
            if (p.val < root.val && q.val < root.val) {
                root = root.left;
            } else if (p.val > root.val && q.val > root.val) {
                root = root.right;
            } else {
                return root;
            }
        }

        return null;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        LowestCommonAncestorBST solution = new LowestCommonAncestorBST();

        // Test Case 1
        TreeNode root1 = new TreeNode(6);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(8);
        root1.left.left = new TreeNode(0);
        root1.left.right = new TreeNode(4);
        root1.left.right.left = new TreeNode(3);
        root1.left.right.right = new TreeNode(5);
        root1.right.left = new TreeNode(7);
        root1.right.right = new TreeNode(9);

        TreeNode p1 = root1.left; // node 2
        TreeNode q1 = root1.right; // node 8

        System.out.println("Test 1: " + solution.lowestCommonAncestor(root1, p1, q1).val); // 6

        // Test Case 2
        TreeNode p2 = root1.left; // node 2
        TreeNode q2 = root1.left.right; // node 4

        System.out.println("Test 2: " + solution.lowestCommonAncestor(root1, p2, q2).val); // 2

        // Test Case 3: Single node
        TreeNode root3 = new TreeNode(1);
        TreeNode p3 = root3;
        TreeNode q3 = root3;

        System.out.println("Test 3: " + solution.lowestCommonAncestor(root3, p3, q3).val); // 1
    }
}


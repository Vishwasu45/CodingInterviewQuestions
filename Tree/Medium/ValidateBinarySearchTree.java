package Tree.Medium;


/**
 * Problem: Validate Binary Search Tree - LeetCode 98
 *
 * Given the root of a binary tree, determine if it is a valid binary search tree (BST).
 *
 * A valid BST is defined as follows:
 * - The left subtree of a node contains only nodes with keys less than the node's key.
 * - The right subtree of a node contains only nodes with keys greater than the node's key.
 * - Both the left and right subtrees must also be binary search trees.
 *
 * Example 1:
 * Input: root = [2, 1, 3]
 *   2
 *  / \
 * 1   3
 * Output: true
 *
 * Example 2:
 * Input: root = [5, 1, 4, null, null, 3, 6]
 *    5
 *   / \
 *  1   4
 *     / \
 *    3   6
 * Output: false
 * Explanation: The root node's value is 5 but its right child's value is 4.
 *
 * @author Interview Prep
 */
public class ValidateBinarySearchTree {

    /**
     * Approach: Recursive with Min/Max bounds
     * - For each node, maintain valid range
     * - Left child must be less than parent
     * - Right child must be greater than parent
     *
     * Time Complexity: O(n)
     * Space Complexity: O(h) for recursion stack
     */
    public boolean isValidBST(TreeNode root) {
        return validate(root, null, null);
    }

    /**
     * Validate with bounds
     * min: minimum allowed value (exclusive)
     * max: maximum allowed value (exclusive)
     */
    private boolean validate(TreeNode node, Integer min, Integer max) {
        if (node == null)
            return true;

        // Check bounds
        if ((min != null && node.val <= min) || (max != null && node.val >= max)) {
            return false;
        }

        // Recursively validate left and right
        return validate(node.left, min, node.val) &&
               validate(node.right, node.val, max);
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        ValidateBinarySearchTree solution = new ValidateBinarySearchTree();

        // Test Case 1: Valid BST
        TreeNode root1 = new TreeNode(2);
        root1.left = new TreeNode(1);
        root1.right = new TreeNode(3);

        System.out.println("Test 1: " + solution.isValidBST(root1)); // true

        // Test Case 2: Invalid BST
        TreeNode root2 = new TreeNode(5);
        root2.left = new TreeNode(1);
        root2.right = new TreeNode(4);
        root2.right.left = new TreeNode(3);
        root2.right.right = new TreeNode(6);

        System.out.println("Test 2: " + solution.isValidBST(root2)); // false

        // Test Case 3: Single node
        TreeNode root3 = new TreeNode(1);
        System.out.println("Test 3: " + solution.isValidBST(root3)); // true
    }
}


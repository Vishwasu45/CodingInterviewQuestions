package Tree.Easy;


/**
 * Problem: Maximum Depth of Binary Tree - LeetCode 104
 *
 * Given the root of a binary tree, return its maximum depth.
 * A binary tree's maximum depth is the number of nodes along the longest path from the root node
 * down to the farthest leaf node.
 *
 * Example 1:
 * Input: root = [3, 9, 20, null, null, 15, 7]
 *     3
 *    / \
 *   9  20
 *     /  \
 *    15   7
 * Output: 3
 *
 * Example 2:
 * Input: root = [1, null, 2]
 *   1
 *    \
 *     2
 * Output: 2
 *
 * Constraints:
 * - The number of nodes in the tree is in the range [0, 10^4]
 * - -100 <= Node.val <= 100
 *
 * @author Interview Prep
 */
public class MaximumDepthBinaryTree {

    /**
     * Approach: Recursive (DFS)
     * - Base case: if root is null, return 0
     * - Maximum depth = 1 + max(left depth, right depth)
     *
     * Time Complexity: O(n)
     * Space Complexity: O(h) where h is height
     */
    public int maxDepth(TreeNode root) {
        if (root == null)
            return 0;

        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        MaximumDepthBinaryTree solution = new MaximumDepthBinaryTree();

        // Test Case 1
        TreeNode root1 = new TreeNode(3);
        root1.left = new TreeNode(9);
        root1.right = new TreeNode(20);
        root1.right.left = new TreeNode(15);
        root1.right.right = new TreeNode(7);

        System.out.println("Test 1: " + solution.maxDepth(root1)); // 3

        // Test Case 2
        TreeNode root2 = new TreeNode(1);
        root2.right = new TreeNode(2);

        System.out.println("Test 2: " + solution.maxDepth(root2)); // 2

        // Test Case 3
        System.out.println("Test 3: " + solution.maxDepth(null)); // 0
    }
}


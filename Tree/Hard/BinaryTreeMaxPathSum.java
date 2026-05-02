package Tree.Hard;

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
 * Problem: Binary Tree Maximum Path Sum - LeetCode 124
 *
 * A path in a binary tree is a sequence of nodes where each pair of adjacent nodes in the sequence has an edge
 * connecting them. A node can only appear in the sequence at most once. Note that the path does not need to pass through the root.
 *
 * The path sum of a path is the sum of the node's values in the path.
 *
 * Given the root of a binary tree, return the maximum path sum of any non-empty path.
 *
 * Example 1:
 * Input: root = [1, 2, 3]
 *   1
 *  / \
 * 2   3
 * Output: 6
 * Explanation: The optimal path is 2 -> 1 -> 3 with a path sum of 2 + 1 + 3 = 6.
 *
 * Example 2:
 * Input: root = [-10, 9, 20, null, null, 15, 7]
 *    -10
 *    /  \
 *   9   20
 *      /  \
 *     15   7
 * Output: 42
 * Explanation: The optimal path is 15 -> 20 -> 7 with a path sum of 15 + 20 + 7 = 42.
 *
 * @author Interview Prep
 */
public class BinaryTreeMaxPathSum {

    private int maxSum = Integer.MIN_VALUE;

    /**
     * Approach: DFS with Recursion
     * - For each node, calculate max path sum that goes through it
     * - Track global maximum
     * - Return max path sum that can extend to parent
     *
     * Time Complexity: O(n)
     * Space Complexity: O(h) for recursion stack
     */
    public int maxPathSum(TreeNode root) {
        dfs(root);
        return maxSum;
    }

    /**
     * Returns the maximum path sum starting from this node going down
     * Can only go left or right, not both ways
     */
    private int dfs(TreeNode node) {
        if (node == null)
            return 0;

        // Max sum going down from left and right
        int leftSum = Math.max(0, dfs(node.left));
        int rightSum = Math.max(0, dfs(node.right));

        // Path through this node (could go through both left and right)
        int currentPath = node.val + leftSum + rightSum;

        // Update global maximum
        maxSum = Math.max(maxSum, currentPath);

        // Return max sum that can be extended to parent
        // Can only use one side
        return node.val + Math.max(leftSum, rightSum);
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        BinaryTreeMaxPathSum solution = new BinaryTreeMaxPathSum();

        // Test Case 1
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);

        System.out.println("Test 1: " + solution.maxPathSum(root1)); // 6

        // Test Case 2
        solution = new BinaryTreeMaxPathSum();
        TreeNode root2 = new TreeNode(-10);
        root2.left = new TreeNode(9);
        root2.right = new TreeNode(20);
        root2.right.left = new TreeNode(15);
        root2.right.right = new TreeNode(7);

        System.out.println("Test 2: " + solution.maxPathSum(root2)); // 42

        // Test Case 3: Single negative node
        solution = new BinaryTreeMaxPathSum();
        TreeNode root3 = new TreeNode(-3);
        System.out.println("Test 3: " + solution.maxPathSum(root3)); // -3
    }
}


package Tree.Medium;

import java.util.*;


/**
 * Problem: Binary Tree Zigzag Level Order Traversal - LeetCode 103
 *
 * Given the root of a binary tree, return the zigzag level order traversal of its nodes' values.
 * (i.e., from left to right, then right to left for the next level and alternate between).
 *
 * Example 1:
 * Input: root = [3, 9, 20, null, null, 15, 7]
 *     3
 *    / \
 *   9  20
 *     /  \
 *    15   7
 * Output: [[3], [20, 9], [15, 7]]
 *
 * Example 2:
 * Input: root = [1]
 * Output: [[1]]
 *
 * @author Interview Prep
 */
public class BinaryTreeZigzagTraversal {

    /**
     * Approach: BFS with Alternating Direction
     * - Use queue for level order traversal
     * - Alternate between left-to-right and right-to-left
     * - Use a boolean flag to track direction
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();

        if (root == null)
            return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        boolean leftToRight = true;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);

                if (node.left != null)
                    queue.offer(node.left);
                if (node.right != null)
                    queue.offer(node.right);
            }

            // Reverse if right to left
            if (!leftToRight) {
                Collections.reverse(currentLevel);
            }

            result.add(currentLevel);
            leftToRight = !leftToRight;
        }

        return result;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        BinaryTreeZigzagTraversal solution = new BinaryTreeZigzagTraversal();

        // Test Case 1
        TreeNode root1 = new TreeNode(3);
        root1.left = new TreeNode(9);
        root1.right = new TreeNode(20);
        root1.right.left = new TreeNode(15);
        root1.right.right = new TreeNode(7);

        System.out.println("Test 1: " + solution.zigzagLevelOrder(root1)); // [[3], [20, 9], [15, 7]]

        // Test Case 2
        TreeNode root2 = new TreeNode(1);
        System.out.println("Test 2: " + solution.zigzagLevelOrder(root2)); // [[1]]

        // Test Case 3
        System.out.println("Test 3: " + solution.zigzagLevelOrder(null)); // []
    }
}


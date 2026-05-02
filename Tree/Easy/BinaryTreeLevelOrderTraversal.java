package Tree.Easy;

import java.util.*;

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
 * Problem: Binary Tree Level Order Traversal - LeetCode 102
 *
 * Given the root of a binary tree, return the level order traversal of its nodes' values.
 * (i.e., from left to right, level by level).
 *
 * Example 1:
 * Input: root = [3, 9, 20, null, null, 15, 7]
 *     3
 *    / \
 *   9  20
 *     /  \
 *    15   7
 * Output: [[3], [9, 20], [15, 7]]
 *
 * Example 2:
 * Input: root = [1]
 * Output: [[1]]
 *
 * Constraints:
 * - The number of nodes in the tree is in the range [0, 2000]
 * - -1000 <= Node.val <= 1000
 *
 * @author Interview Prep
 */
public class BinaryTreeLevelOrderTraversal {

    /**
     * Approach: BFS with Queue
     * - Use queue to process nodes level by level
     * - For each level, process all nodes currently in queue
     * - Add children to queue for next level
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();

        if (root == null)
            return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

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

            result.add(currentLevel);
        }

        return result;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        BinaryTreeLevelOrderTraversal solution = new BinaryTreeLevelOrderTraversal();

        // Test Case 1
        TreeNode root1 = new TreeNode(3);
        root1.left = new TreeNode(9);
        root1.right = new TreeNode(20);
        root1.right.left = new TreeNode(15);
        root1.right.right = new TreeNode(7);

        System.out.println("Test 1: " + solution.levelOrder(root1)); // [[3], [9, 20], [15, 7]]

        // Test Case 2
        TreeNode root2 = new TreeNode(1);
        System.out.println("Test 2: " + solution.levelOrder(root2)); // [[1]]

        // Test Case 3
        System.out.println("Test 3: " + solution.levelOrder(null)); // []
    }
}


package Tree.Easy;

import java.util.*;

/**
 * Problem: Binary Tree Inorder Traversal - LeetCode 94
 *
 * Given the root of a binary tree, return the inorder traversal of its nodes' values.
 * Inorder = Left subtree, Node, Right subtree
 *
 * Example 1:
 * Input: root = [1,null,2,3]
 *     1
 *      \
 *       2
 *      /
 *     3
 * Output: [1, 3, 2]
 *
 * Example 2:
 * Input: root = []
 * Output: []
 *
 * Example 3:
 * Input: root = [1]
 * Output: [1]
 *
 * Constraints:
 * - 0 <= number of nodes <= 100
 * - -100 <= Node.val <= 100
 *
 * @author Tech Lead Interview Prep
 */
public class BinaryTreeInorderTraversal {


    /**
     * Approach 1: Recursive (Most intuitive)
     * - Left subtree, process node, right subtree
     * - Simple and elegant
     *
     * Time Complexity: O(n)
     * Space Complexity: O(h) where h is height (recursion stack)
     */
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }

    private void inorderHelper(TreeNode node, List<Integer> result) {
        if (node == null)
            return;

        // Left subtree
        inorderHelper(node.left, result);
        // Node
        result.add(node.val);
        // Right subtree
        inorderHelper(node.right, result);
    }

    /**
     * Approach 2: Iterative using Stack
     * - Simulates recursion with explicit stack
     * - More control over traversal
     *
     * Time Complexity: O(n)
     * Space Complexity: O(h)
     */
    public List<Integer> inorderTraversalIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;

        while (current != null || !stack.isEmpty()) {
            // Go to leftmost node
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            // Current is null, pop from stack
            current = stack.pop();
            result.add(current.val);

            // Visit right subtree
            current = current.right;
        }

        return result;
    }

    /**
     * Approach 3: Morris Traversal (Advanced)
     * - O(1) space - no recursion or stack
     * - Uses thread pointers
     * - More complex but interview impressive
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public List<Integer> inorderTraversalMorris(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        TreeNode current = root;

        while (current != null) {
            if (current.left == null) {
                // No left child, add node and go right
                result.add(current.val);
                current = current.right;
            } else {
                // Find predecessor (rightmost in left subtree)
                TreeNode predecessor = current.left;
                while (predecessor.right != null && predecessor.right != current) {
                    predecessor = predecessor.right;
                }

                if (predecessor.right == null) {
                    // First time, establish thread
                    predecessor.right = current;
                    current = current.left;
                } else {
                    // Second time, remove thread and process
                    predecessor.right = null;
                    result.add(current.val);
                    current = current.right;
                }
            }
        }

        return result;
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        BinaryTreeInorderTraversal sol = new BinaryTreeInorderTraversal();

        // Test Case 1: Unbalanced tree
        //     1
        //      \
        //       2
        //      /
        //     3
        TreeNode tree1 = new TreeNode(1,
                null,
                new TreeNode(2, new TreeNode(3), null));
        System.out.println("Test 1 - Unbalanced tree: " +
                sol.inorderTraversal(tree1));
        // Expected: [1, 3, 2]

        // Test Case 2: Empty tree
        System.out.println("Test 2 - Empty tree: " +
                sol.inorderTraversal(null));
        // Expected: []

        // Test Case 3: Single node
        System.out.println("Test 3 - Single node: " +
                sol.inorderTraversal(new TreeNode(1)));
        // Expected: [1]

        // Test Case 4: Balanced tree
        //     1
        //    / \
        //   2   3
        TreeNode tree4 = new TreeNode(1,
                new TreeNode(2),
                new TreeNode(3));
        System.out.println("Test 4 - Balanced tree: " +
                sol.inorderTraversal(tree4));
        // Expected: [2, 1, 3]

        // Test Case 5: Complete tree
        //      1
        //     / \
        //    2   3
        //   / \
        //  4   5
        TreeNode tree5 = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(4),
                        new TreeNode(5)),
                new TreeNode(3));
        System.out.println("Test 5 - Complete tree: " +
                sol.inorderTraversal(tree5));
        // Expected: [4, 2, 5, 1, 3]

        // Test Case 6: Iterative approach
        System.out.println("Test 6 - Iterative tree5: " +
                sol.inorderTraversalIterative(tree5));
        // Expected: [4, 2, 5, 1, 3]

        // Test Case 7: Morris traversal
        System.out.println("Test 7 - Morris tree5: " +
                sol.inorderTraversalMorris(tree5));
        // Expected: [4, 2, 5, 1, 3]

        // Test Case 8: Verify all approaches match
        List<Integer> r1 = sol.inorderTraversal(tree5);
        List<Integer> r2 = sol.inorderTraversalIterative(tree5);
        List<Integer> r3 = sol.inorderTraversalMorris(tree5);
        System.out.println("Test 8 - All approaches match: " +
                (r1.equals(r2) && r2.equals(r3) ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 9: Left-skewed tree
        TreeNode tree9 = new TreeNode(3,
                new TreeNode(2, new TreeNode(1), null),
                null);
        System.out.println("Test 9 - Left-skewed: " +
                sol.inorderTraversal(tree9));
        // Expected: [1, 2, 3]

        // Test Case 10: Right-skewed tree
        TreeNode tree10 = new TreeNode(1,
                null,
                new TreeNode(2, null, new TreeNode(3)));
        System.out.println("Test 10 - Right-skewed: " +
                sol.inorderTraversal(tree10));
        // Expected: [1, 2, 3]

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Recursive is simplest, best for initial explanation
 * 2. Iterative shows stack understanding
 * 3. Morris is impressive but not always necessary
 * 4. Know all three traversals: inorder, preorder, postorder
 * 5. Understand use cases for each traversal
 *
 * TRAVERSAL TYPES:
 * - Inorder: Left, Node, Right (gives sorted order for BST)
 * - Preorder: Node, Left, Right (good for copying tree)
 * - Postorder: Left, Right, Node (good for deletion)
 * - Level order: BFS with queue
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Implement other traversals
 * 2. Return result as list vs null check
 * 3. Handle parent pointers
 * 4. Reverse traversal
 * 5. Zigzag traversal
 *
 * RELATED PROBLEMS:
 * - LeetCode 144: Preorder Traversal
 * - LeetCode 145: Postorder Traversal
 * - LeetCode 102: Level Order Traversal
 * - LeetCode 104: Maximum Depth
 * - LeetCode 226: Invert Binary Tree
 */


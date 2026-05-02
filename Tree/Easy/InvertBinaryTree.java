package Tree.Easy;


/**
 * Problem: Invert Binary Tree - LeetCode 226
 *
 * Given the root of a binary tree, invert the tree, and return its root.
 *
 * Example 1:
 * Input: root = [4, 2, 7, 1, 3, 6, 9]
 *     4
 *    / \
 *   2   7
 *  / \ / \
 * 1  3 6  9
 *
 * Output: [4, 7, 2, 9, 6, 3, 1]
 *     4
 *    / \
 *   7   2
 *  / \ / \
 * 9  6 3  1
 *
 * Example 2:
 * Input: root = [2, 1, 3]
 * Output: [2, 3, 1]
 *
 * Constraints:
 * - The number of nodes in the tree is in the range [0, 100]
 * - -100 <= Node.val <= 100
 *
 * @author Interview Prep
 */
public class InvertBinaryTree {

    /**
     * Approach: Recursive (DFS)
     * - Swap left and right children
     * - Recursively invert subtrees
     *
     * Time Complexity: O(n)
     * Space Complexity: O(h) where h is height
     */
    public TreeNode invertTree(TreeNode root) {
        if (root == null)
            return null;

        // Swap children
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        // Recursively invert subtrees
        invertTree(root.left);
        invertTree(root.right);

        return root;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        InvertBinaryTree solution = new InvertBinaryTree();

        // Test Case 1
        TreeNode root1 = new TreeNode(4);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(7);
        root1.left.left = new TreeNode(1);
        root1.left.right = new TreeNode(3);
        root1.right.left = new TreeNode(6);
        root1.right.right = new TreeNode(9);

        TreeNode inverted1 = solution.invertTree(root1);
        System.out.println("Test 1 done");
        printInorder(inverted1); // 9 7 6 4 3 2 1

        // Test Case 2
        TreeNode root2 = new TreeNode(2);
        root2.left = new TreeNode(1);
        root2.right = new TreeNode(3);

        TreeNode inverted2 = solution.invertTree(root2);
        System.out.println("Test 2 done");
        printInorder(inverted2); // 3 2 1

        // Test Case 3
        System.out.println("Test 3: " + solution.invertTree(null)); // null
    }

    private static void printInorder(TreeNode root) {
        if (root == null)
            return;
        printInorder(root.left);
        System.out.print(root.val + " ");
        printInorder(root.right);
    }
}


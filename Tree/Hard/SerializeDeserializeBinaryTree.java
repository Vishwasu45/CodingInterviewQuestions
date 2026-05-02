package Tree.Hard;

import java.util.*;


/**
 * Problem: Serialize and Deserialize Binary Tree - LeetCode 297
 *
 * Serialization is the process of converting a data structure or object into a sequence of bits so that it can
 * be stored in a file or memory buffer, or transmitted across a network connection link to be reconstructed later
 * in the same or another computer environment.
 *
 * Design an algorithm to serialize and deserialize a binary tree.
 *
 * There is no restriction on how your serialization/deserialization algorithm should work.
 * You just need to ensure that a binary tree can be serialized to a string and this string can be deserialized
 * to the original tree structure.
 *
 * Example 1:
 * Input: root = [1, 2, 3, null, null, 4, 5]
 *     1
 *    / \
 *   2   3
 *      / \
 *     4   5
 * Output: root = [1, 2, 3, null, null, 4, 5]
 *
 * @author Interview Prep
 */
public class SerializeDeserializeBinaryTree {

    /**
     * Encodes tree to a single string using pre-order traversal
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        serializeHelper(root, sb);
        return sb.toString();
    }

    /**
     * Pre-order traversal serialization
     */
    private void serializeHelper(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("null,");
            return;
        }

        sb.append(node.val).append(",");
        serializeHelper(node.left, sb);
        serializeHelper(node.right, sb);
    }

    /**
     * Decodes your encoded data to tree
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public TreeNode deserialize(String data) {
        String[] values = data.split(",");
        Queue<String> queue = new LinkedList<>(Arrays.asList(values));
        return deserializeHelper(queue);
    }

    /**
     * Pre-order traversal deserialization
     */
    private TreeNode deserializeHelper(Queue<String> queue) {
        String val = queue.poll();

        if (val.equals("null")) {
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = deserializeHelper(queue);
        node.right = deserializeHelper(queue);

        return node;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        SerializeDeserializeBinaryTree solution = new SerializeDeserializeBinaryTree();

        // Test Case 1
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.right.left = new TreeNode(4);
        root1.right.right = new TreeNode(5);

        String serialized1 = solution.serialize(root1);
        System.out.println("Serialized: " + serialized1);

        TreeNode deserialized1 = solution.deserialize(serialized1);
        System.out.println("Deserialized root value: " + deserialized1.val); // 1

        // Test Case 2
        TreeNode root2 = new TreeNode(1);
        String serialized2 = solution.serialize(root2);
        System.out.println("Single node serialized: " + serialized2);

        TreeNode deserialized2 = solution.deserialize(serialized2);
        System.out.println("Single node deserialized: " + deserialized2.val); // 1

        // Test Case 3
        String serialized3 = solution.serialize(null);
        System.out.println("Null serialized: " + serialized3);

        TreeNode deserialized3 = solution.deserialize(serialized3);
        System.out.println("Null deserialized: " + deserialized3); // null
    }
}


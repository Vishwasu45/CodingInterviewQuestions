package LinkedList.Easy;

import java.util.*;

/**
 * Problem: Reverse Linked List - LeetCode 206
 *
 * Given the head of a singly linked list, reverse the list, and return the reversed list.
 *
 * Example 1:
 * Input: head = [1, 2, 3, 4, 5]
 * Output: [5, 4, 3, 2, 1]
 *
 * Example 2:
 * Input: head = [1, 2]
 * Output: [2, 1]
 *
 * Example 3:
 * Input: head = []
 * Output: []
 *
 * Constraints:
 * - 0 <= number of nodes <= 5000
 * - -5000 <= Node.val <= 5000
 *
 * @author Tech Lead Interview Prep
 */
public class ReverseLinkedList {


    /**
     * Approach 1: Iterative Reversal (Optimal)
     * - Three pointers: prev, current, next
     * - Reverse each link one by one
     * - Move pointers forward
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode current = head;

        while (current != null) {
            // Store next node
            ListNode nextTemp = current.next;
            // Reverse the link
            current.next = prev;
            // Move prev and current forward
            prev = current;
            current = nextTemp;
        }

        return prev;
    }

    /**
     * Approach 2: Recursive Reversal
     * - Reverse the rest of the list first
     * - Then reverse the link of current node
     * - More elegant but uses stack space
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for recursion stack
     */
    public ListNode reverseListRecursive(ListNode head) {
        if (head == null || head.next == null)
            return head;

        ListNode newHead = reverseListRecursive(head.next);
        head.next.next = head;  // Reverse the link
        head.next = null;       // Remove the old link

        return newHead;
    }

    /**
     * Approach 3: Using Stack
     * - Push all nodes to stack
     * - Pop and reconstruct
     * - Alternative approach
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public ListNode reverseListStack(ListNode head) {
        if (head == null || head.next == null)
            return head;

        Stack<ListNode> stack = new Stack<>();
        ListNode current = head;

        // Push all nodes
        while (current != null) {
            stack.push(current);
            current = current.next;
        }

        // Pop and reconstruct
        ListNode newHead = stack.pop();
        current = newHead;

        while (!stack.isEmpty()) {
            current.next = stack.pop();
            current = current.next;
        }
        current.next = null;

        return newHead;
    }

    // ==================== TEST CASES ====================
    // Helper to create linked list from array
    static ListNode createList(int[] arr) {
        if (arr.length == 0) return null;
        ListNode head = new ListNode(arr[0]);
        ListNode current = head;
        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }
        return head;
    }

    // Helper to convert linked list to array for testing
    static int[] listToArray(ListNode head) {
        List<Integer> values = new ArrayList<>();
        while (head != null) {
            values.add(head.val);
            head = head.next;
        }
        int[] arr = new int[values.size()];
        for (int i = 0; i < values.size(); i++) {
            arr[i] = values.get(i);
        }
        return arr;
    }

    public static void main(String[] args) {
        ReverseLinkedList sol = new ReverseLinkedList();

        // Test Case 1: Standard list
        System.out.println("Test 1 - [1,2,3,4,5]: " +
                Arrays.toString(sol.listToArray(sol.reverseList(createList(new int[]{1,2,3,4,5})))));
        // Expected: [5, 4, 3, 2, 1]

        // Test Case 2: Two elements
        System.out.println("Test 2 - [1,2]: " +
                Arrays.toString(sol.listToArray(sol.reverseList(createList(new int[]{1,2})))));
        // Expected: [2, 1]

        // Test Case 3: Single element
        System.out.println("Test 3 - [1]: " +
                Arrays.toString(sol.listToArray(sol.reverseList(createList(new int[]{1})))));
        // Expected: [1]

        // Test Case 4: Empty list
        System.out.println("Test 4 - []: " +
                Arrays.toString(sol.listToArray(sol.reverseList(createList(new int[]{})))));
        // Expected: []

        // Test Case 5: Recursive approach
        System.out.println("Test 5 - Recursive [1,2,3,4,5]: " +
                Arrays.toString(sol.listToArray(sol.reverseListRecursive(createList(new int[]{1,2,3,4,5})))));
        // Expected: [5, 4, 3, 2, 1]

        // Test Case 6: Stack approach
        System.out.println("Test 6 - Stack [1,2,3,4,5]: " +
                Arrays.toString(sol.listToArray(sol.reverseListStack(createList(new int[]{1,2,3,4,5})))));
        // Expected: [5, 4, 3, 2, 1]

        // Test Case 7: Verify all approaches match
        int[] test = {1, 2, 3, 4, 5};
        int[] r1 = sol.listToArray(sol.reverseList(createList(test)));
        int[] r2 = sol.listToArray(sol.reverseListRecursive(createList(test)));
        int[] r3 = sol.listToArray(sol.reverseListStack(createList(test)));
        System.out.println("Test 7 - All approaches match: " +
                (Arrays.equals(r1, r2) && Arrays.equals(r2, r3) ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 8: Negative numbers
        System.out.println("Test 8 - [-1,-2,-3]: " +
                Arrays.toString(sol.listToArray(sol.reverseList(createList(new int[]{-1,-2,-3})))));
        // Expected: [-3, -2, -1]

        // Test Case 9: Mixed numbers
        System.out.println("Test 9 - [1,-1,2,-2,3]: " +
                Arrays.toString(sol.listToArray(sol.reverseList(createList(new int[]{1,-1,2,-2,3})))));
        // Expected: [3, -2, 2, -1, 1]

        // Test Case 10: Large list
        int[] large = new int[100];
        for (int i = 0; i < 100; i++) {
            large[i] = i + 1;
        }
        int[] result = sol.listToArray(sol.reverseList(createList(large)));
        System.out.println("Test 10 - Large list (100 nodes): " +
                (result[0] == 100 && result[99] == 1 ? "PASS" : "FAIL"));
        // Expected: PASS

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Iterative is more space-efficient than recursive
 * 2. Understand the three-pointer approach well
 * 3. Key insight: reverse link by setting current.next = prev
 * 4. Handle null checks properly
 * 5. Practice drawing the pointer movements
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Reverse only part of list (k nodes)
 * 2. Reverse in groups of k
 * 3. Reverse alternate groups
 * 4. Reverse every other node
 * 5. Find cycle and reverse
 *
 * RELATED PROBLEMS:
 * - LeetCode 92: Reverse Linked List II
 * - LeetCode 25: Reverse Nodes in k-Group
 * - LeetCode 141: Linked List Cycle
 * - LeetCode 142: Linked List Cycle II
 *
 * KEY INSIGHTS:
 * - Three-pointer technique is standard
 * - Must break and create new links carefully
 * - Easy to mess up if not careful with pointers
 * - Iterative solution is preferred in interviews
 */


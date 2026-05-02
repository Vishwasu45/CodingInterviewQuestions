package LinkedList.Easy;

import java.util.*;


/**
 * Problem: Middle of Linked List - LeetCode 876
 *
 * Given the head of a singly linked list, find the middle node of the linked list.
 * If there are two middle nodes, return the second middle node.
 *
 * Example 1:
 * Input: head = [1,2,3,4,5]
 * Output: [3,4,5]
 * Explanation: The middle node is 3
 *
 * Example 2:
 * Input: head = [1,2,3,4,5,6]
 * Output: [4,5,6]
 * Explanation: The middle node is 4, return from 4 onwards
 *
 * Constraints:
 * - 1 <= number of nodes <= 100
 * - 1 <= Node.val <= 100
 *
 * @author Tech Lead Interview Prep
 */
public class MiddleOfLinkedList {


    /**
     * Approach 1: Slow-Fast Pointers (Optimal)
     * - Use two pointers: slow (1x speed), fast (2x speed)
     * - When fast reaches end, slow is at middle
     * - Only single pass through list
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // Move fast by 2, slow by 1
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    /**
     * Approach 2: Count and Find
     * - First pass: count total nodes
     * - Second pass: find middle position
     * - More intuitive but two passes
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode middleNodeTwoPass(ListNode head) {
        // Count nodes
        int count = 0;
        ListNode current = head;
        while (current != null) {
            count++;
            current = current.next;
        }

        // Find middle
        int midPos = count / 2;
        current = head;
        for (int i = 0; i < midPos; i++) {
            current = current.next;
        }

        return current;
    }

    /**
     * Approach 3: Using Array/ArrayList
     * - Store all nodes in list
     * - Return middle node
     * - Space-expensive but simple
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public ListNode middleNodeArray(ListNode head) {
        List<ListNode> nodes = new ArrayList<>();
        ListNode current = head;

        while (current != null) {
            nodes.add(current);
            current = current.next;
        }

        return nodes.get(nodes.size() / 2);
    }

    // ==================== TEST CASES ====================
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

    static int getMiddleValue(ListNode head) {
        return head != null ? head.val : -1;
    }

    public static void main(String[] args) {
        MiddleOfLinkedList sol = new MiddleOfLinkedList();

        // Test Case 1: Odd number of nodes
        ListNode list1 = createList(new int[]{1,2,3,4,5});
        System.out.println("Test 1 - [1,2,3,4,5], middle value: " +
                sol.getMiddleValue(sol.middleNode(list1)));
        // Expected: 3

        // Test Case 2: Even number of nodes
        ListNode list2 = createList(new int[]{1,2,3,4,5,6});
        System.out.println("Test 2 - [1,2,3,4,5,6], middle value: " +
                sol.getMiddleValue(sol.middleNode(list2)));
        // Expected: 4 (second middle)

        // Test Case 3: Two nodes
        ListNode list3 = createList(new int[]{1,2});
        System.out.println("Test 3 - [1,2], middle value: " +
                sol.getMiddleValue(sol.middleNode(list3)));
        // Expected: 2

        // Test Case 4: Single node
        ListNode list4 = createList(new int[]{1});
        System.out.println("Test 4 - [1], middle value: " +
                sol.getMiddleValue(sol.middleNode(list4)));
        // Expected: 1

        // Test Case 5: Two-pass approach
        ListNode list5 = createList(new int[]{1,2,3,4,5});
        System.out.println("Test 5 - Two-pass [1,2,3,4,5], middle value: " +
                sol.getMiddleValue(sol.middleNodeTwoPass(list5)));
        // Expected: 3

        // Test Case 6: Array approach
        ListNode list6 = createList(new int[]{1,2,3,4,5});
        System.out.println("Test 6 - Array [1,2,3,4,5], middle value: " +
                sol.getMiddleValue(sol.middleNodeArray(list6)));
        // Expected: 3

        // Test Case 7: Verify all approaches match
        ListNode test = createList(new int[]{1,2,3,4,5});
        int r1 = sol.getMiddleValue(sol.middleNode(createList(new int[]{1,2,3,4,5})));
        int r2 = sol.getMiddleValue(sol.middleNodeTwoPass(createList(new int[]{1,2,3,4,5})));
        int r3 = sol.getMiddleValue(sol.middleNodeArray(createList(new int[]{1,2,3,4,5})));
        System.out.println("Test 7 - All approaches match: " +
                (r1 == r2 && r2 == r3 ? "PASS (" + r1 + ")" : "FAIL"));
        // Expected: PASS

        // Test Case 8: Large list
        int[] large = new int[101];
        for (int i = 0; i < 101; i++) {
            large[i] = i + 1;
        }
        ListNode largeList = createList(large);
        System.out.println("Test 8 - Large list (101 nodes), middle: " +
                (sol.getMiddleValue(sol.middleNode(largeList)) == 51 ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 9: Three nodes
        ListNode list9 = createList(new int[]{1,2,3});
        System.out.println("Test 9 - [1,2,3], middle value: " +
                sol.getMiddleValue(sol.middleNode(list9)));
        // Expected: 2

        // Test Case 10: Four nodes
        ListNode list10 = createList(new int[]{1,2,3,4});
        System.out.println("Test 10 - [1,2,3,4], middle value: " +
                sol.getMiddleValue(sol.middleNode(list10)));
        // Expected: 3 (second middle of even count)

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Slow-fast pointer is the classic approach
 * 2. Two-pointer technique shows pattern recognition
 * 3. O(1) space is important - no extra data structures
 * 4. Handle edge cases: single node, two nodes, odd/even lengths
 * 5. Can extend to find kth from end, rotate, etc.
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Delete the middle node
 * 2. Find the middle and split list
 * 3. Extend to find 1/3 or 3/4 points
 * 4. Find kth node from middle
 * 5. Rotate list around middle
 *
 * RELATED PROBLEMS:
 * - LeetCode 141: Linked List Cycle
 * - LeetCode 142: Linked List Cycle II
 * - LeetCode 202: Happy Number (similar concept)
 * - LeetCode 19: Remove Nth Node From End
 *
 * KEY INSIGHTS:
 * - Slow-fast pointer finds middle in single pass
 * - For even length, returns second middle
 * - Classic two-pointer technique
 * - Can be extended to many linked list problems
 */


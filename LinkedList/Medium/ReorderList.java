package LinkedList.Medium;

import java.util.logging.Logger;

/**
 * Problem: Reorder List - LeetCode 143
 *
 * You are given the head of a singly linked-list. The list can be represented as:
 * L0 → L1 → ... → Ln - 1 → Ln
 *
 * Reorder the list to be on the following form:
 * L0 → Ln → L1 → Ln - 1 → L2 → Ln - 2 → ...
 *
 * You may not modify the values in the list's nodes, only nodes themselves may be changed.
 *
 * Example 1:
 * Input: head = [1, 2, 3, 4]
 * Output: [1, 4, 2, 3]
 *
 * Example 2:
 * Input: head = [1, 2, 3, 4, 5]
 * Output: [1, 5, 2, 4, 3]
 *
 * @author Interview Prep
 */
public class ReorderList {
    private static final Logger LOGGER = Logger.getLogger(ReorderList.class.getName());

    /**
     * Approach: Find Middle, Reverse, Merge
     * - Find middle of list
     * - Reverse second half
     * - Merge two halves alternatively
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public void reorderList(ListNode head) {
        if (head == null || head.next == null)
            return;

        // Find middle
        ListNode slow = head;
        ListNode fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second half
        ListNode secondHalf = reverse(slow.next);
        slow.next = null; // Cut the connection

        // Merge two halves
        merge(head, secondHalf);
    }

    /**
     * Reverse linked list
     */
    private ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode current = head;

        while (current != null) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        return prev;
    }

    /**
     * Merge two lists alternatively
     */
    private void merge(ListNode l1, ListNode l2) {
        while (l1 != null && l2 != null) {
            ListNode l1Next = l1.next;
            ListNode l2Next = l2.next;

            l1.next = l2;
            l2.next = l1Next;

            l1 = l1Next;
            l2 = l2Next;
        }
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        ReorderList solution = new ReorderList();

        // Test Case 1: [1, 2, 3, 4]
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(3);
        head1.next.next.next = new ListNode(4);

        solution.reorderList(head1);
        LOGGER.info("Test 1: " + listToString(head1)); // 1 4 2 3

        // Test Case 2: [1, 2, 3, 4, 5]
        ListNode head2 = new ListNode(1);
        head2.next = new ListNode(2);
        head2.next.next = new ListNode(3);
        head2.next.next.next = new ListNode(4);
        head2.next.next.next.next = new ListNode(5);

        solution.reorderList(head2);
        LOGGER.info("Test 2: " + listToString(head2)); // 1 5 2 4 3
    }

    private static String listToString(ListNode head) {
        StringBuilder sb = new StringBuilder();
        while (head != null) {
            sb.append(head.val).append(" ");
            head = head.next;
        }
        return sb.toString();
    }
}


package LinkedList.Easy;


/**
 * Definition for singly-linked list node.
 */
class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

/**
 * Problem: Linked List Cycle - LeetCode 141
 *
 * Given head, the head of a linked list, determine if the linked list has a cycle in it.
 * There is a cycle in a linked list if there is some node in the list that can be reached again
 * by continuously following the next pointer.
 *
 * Return true if there is a cycle in the linked list. Otherwise, return false.
 *
 * Example 1:
 * Input: head = [3, 2, 0, -4], pos = 1 (cycle at index 1)
 * Output: true
 *
 * Example 2:
 * Input: head = [1, 2], pos = -1 (no cycle)
 * Output: false
 *
 * Constraints:
 * - The number of the nodes in the list is in the range [0, 10^4]
 * - -10^5 <= Node.val <= 10^5
 * - pos is -1 or a valid index in the linked-list
 *
 * @author Interview Prep
 */
public class LinkedListCycle {

    /**
     * Approach: Floyd's Cycle Detection (Two Pointers)
     * - Use slow and fast pointers
     * - Slow moves 1 step, fast moves 2 steps
     * - If they meet, there's a cycle
     * - If fast reaches null, no cycle
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public boolean hasCycle(ListNode head) {
        if (head == null || head.next == null)
            return false;

        ListNode slow = head;
        ListNode fast = head.next;

        while (fast != null && fast.next != null) {
            if (slow == fast) {
                return true;
            }
            slow = slow.next;
            fast = fast.next.next;
        }

        return false;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        LinkedListCycle solution = new LinkedListCycle();

        // Test Case 1: Cycle exists
        ListNode head1 = new ListNode(3);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(0);
        head1.next.next.next = new ListNode(-4);
        head1.next.next.next.next = head1.next; // Create cycle

        System.out.println("Test 1 (has cycle): " + solution.hasCycle(head1)); // true

        // Test Case 2: No cycle
        ListNode head2 = new ListNode(1);
        head2.next = new ListNode(2);

        System.out.println("Test 2 (no cycle): " + solution.hasCycle(head2)); // false

        // Test Case 3: Single node
        ListNode head3 = new ListNode(1);
        System.out.println("Test 3 (single node): " + solution.hasCycle(head3)); // false
    }
}


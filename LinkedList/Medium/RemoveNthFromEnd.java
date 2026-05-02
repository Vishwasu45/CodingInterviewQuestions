package LinkedList.Medium;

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
 * Problem: Remove Nth Node From End of List - LeetCode 19
 *
 * Given the head of a linked list, remove the nth node from the end of the list and return the head.
 *
 * Example 1:
 * Input: head = [1, 2, 3, 4, 5], n = 2
 * Output: [1, 2, 3, 5]
 *
 * Example 2:
 * Input: head = [1], n = 1
 * Output: []
 *
 * Example 3:
 * Input: head = [1, 2], n = 1
 * Output: [1]
 *
 * Constraints:
 * - The number of nodes in the list is sz
 * - 1 <= sz <= 30
 * - 0 <= Node.val <= 100
 * - 1 <= n <= sz
 *
 * @author Interview Prep
 */
public class RemoveNthFromEnd {

    /**
     * Approach: Two Pass with Length (Simple)
     * - First pass: count total length
     * - Second pass: remove node at position (length - n)
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode removeNthFromEndTwoPass(ListNode head, int n) {
        if (head == null)
            return null;

        // Count length
        int length = 0;
        ListNode current = head;
        while (current != null) {
            length++;
            current = current.next;
        }

        // If head needs to be removed
        if (length == n) {
            return head.next;
        }

        // Find node before the one to remove
        current = head;
        for (int i = 0; i < length - n - 1; i++) {
            current = current.next;
        }

        current.next = current.next.next;
        return head;
    }

    /**
     * Approach: Two Pointers (Optimal - Single Pass)
     * - Use two pointers with n gap between them
     * - When fast reaches end, slow is at node before removal
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode fast = dummy;
        ListNode slow = dummy;

        // Create n+1 gap
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }

        // Move both pointers
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;
        return dummy.next;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        RemoveNthFromEnd solution = new RemoveNthFromEnd();

        // Test Case 1: [1, 2, 3, 4, 5], n = 2
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(3);
        head1.next.next.next = new ListNode(4);
        head1.next.next.next.next = new ListNode(5);

        ListNode result1 = solution.removeNthFromEnd(head1, 2);
        System.out.print("Test 1: ");
        printList(result1); // 1 2 3 5

        // Test Case 2: [1], n = 1
        ListNode head2 = new ListNode(1);
        ListNode result2 = solution.removeNthFromEnd(head2, 1);
        System.out.print("Test 2: ");
        printList(result2); // empty

        // Test Case 3: [1, 2], n = 1
        ListNode head3 = new ListNode(1);
        head3.next = new ListNode(2);
        ListNode result3 = solution.removeNthFromEnd(head3, 1);
        System.out.print("Test 3: ");
        printList(result3); // 1
    }

    private static void printList(ListNode head) {
        if (head == null) {
            System.out.println("empty");
            return;
        }
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }
}


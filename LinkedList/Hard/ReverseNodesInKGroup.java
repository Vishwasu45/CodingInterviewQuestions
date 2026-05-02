package LinkedList.Hard;



/**
 * Problem: Reverse Nodes in k-Group - LeetCode 25
 *
 * Given the head of a linked list, reverse the nodes of the list k at a time, and return
 * the modified list.
 *
 * k is a positive integer and is less than or equal to the length of the linked list.
 * If the number of nodes is not a multiple of k then left-out nodes, in the end, should remain as is.
 *
 * You may not alter the values in the list's nodes, only nodes themselves may be changed.
 *
 * Example 1:
 * Input: head = [1, 2, 3, 4, 5], k = 2
 * Output: [2, 1, 4, 3, 5]
 *
 * Example 2:
 * Input: head = [1, 2, 3, 4, 5], k = 3
 * Output: [3, 2, 1, 4, 5]
 *
 * @author Interview Prep
 */
public class ReverseNodesInKGroup {

    /**
     * Approach: Recursion with Stack
     * - Reverse k nodes in group
     * - Recursively reverse remaining groups
     * - Connect groups
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n/k) recursion stack
     */
    public ListNode reverseKGroup(ListNode head, int k) {
        // Check if we have at least k nodes
        ListNode temp = head;
        for (int i = 0; i < k; i++) {
            if (temp == null)
                return head;
            temp = temp.next;
        }

        // Reverse first k nodes
        ListNode prev = null;
        ListNode current = head;

        for (int i = 0; i < k; i++) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        // Recursively reverse remaining groups
        head.next = reverseKGroup(current, k);

        return prev;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        ReverseNodesInKGroup solution = new ReverseNodesInKGroup();

        // Test Case 1: [1, 2, 3, 4, 5], k = 2
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(3);
        head1.next.next.next = new ListNode(4);
        head1.next.next.next.next = new ListNode(5);

        ListNode result1 = solution.reverseKGroup(head1, 2);
        System.out.print("Test 1 (k=2): ");
        printList(result1); // 2 1 4 3 5

        // Test Case 2: [1, 2, 3, 4, 5], k = 3
        ListNode head2 = new ListNode(1);
        head2.next = new ListNode(2);
        head2.next.next = new ListNode(3);
        head2.next.next.next = new ListNode(4);
        head2.next.next.next.next = new ListNode(5);

        ListNode result2 = solution.reverseKGroup(head2, 3);
        System.out.print("Test 2 (k=3): ");
        printList(result2); // 3 2 1 4 5
    }

    private static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }
}


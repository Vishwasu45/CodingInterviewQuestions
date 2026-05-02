package LinkedList.Medium;


/**
 * Problem: Odd Even Linked List - LeetCode 328
 *
 * Given the head of a singly linked list, group all nodes with odd indices together
 * followed by the nodes with even indices, and return the new head.
 *
 * The first node is considered odd, and the second node is even, and so on.
 * Note that the relative order inside both the even and odd groups should remain as it was in the input.
 *
 * Example 1:
 * Input: head = [1, 2, 3, 4, 5]
 * Output: [1, 3, 5, 2, 4]
 *
 * Example 2:
 * Input: head = [2, 1, 3, 5, 6, 4, 7]
 * Output: [2, 3, 6, 7, 1, 5, 4]
 *
 * @author Interview Prep
 */
public class OddEvenLinkedList {

    /**
     * Approach: Separate Odd and Even, Then Merge
     * - Maintain two pointers for odd and even nodes
     * - Collect all odd indexed nodes
     * - Collect all even indexed nodes
     * - Connect odd list to even list
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null)
            return head;

        ListNode oddHead = head;
        ListNode evenHead = head.next;

        ListNode odd = oddHead;
        ListNode even = evenHead;

        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }

        odd.next = evenHead;
        return oddHead;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        OddEvenLinkedList solution = new OddEvenLinkedList();

        // Test Case 1: [1, 2, 3, 4, 5]
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(3);
        head1.next.next.next = new ListNode(4);
        head1.next.next.next.next = new ListNode(5);

        ListNode result1 = solution.oddEvenList(head1);
        System.out.print("Test 1: ");
        printList(result1); // 1 3 5 2 4

        // Test Case 2: [2, 1, 3, 5, 6, 4, 7]
        ListNode head2 = new ListNode(2);
        head2.next = new ListNode(1);
        head2.next.next = new ListNode(3);
        head2.next.next.next = new ListNode(5);
        head2.next.next.next.next = new ListNode(6);
        head2.next.next.next.next.next = new ListNode(4);
        head2.next.next.next.next.next.next = new ListNode(7);

        ListNode result2 = solution.oddEvenList(head2);
        System.out.print("Test 2: ");
        printList(result2); // 2 3 6 7 1 5 4
    }

    private static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }
}


package LinkedList.Easy;


/**
 * Problem: Palindrome Linked List - LeetCode 234
 *
 * Given the head of a singly linked list, return true if it is a palindrome or false otherwise.
 *
 * Example 1:
 * Input: head = [1, 2, 2, 1]
 * Output: true
 *
 * Example 2:
 * Input: head = [1, 2]
 * Output: false
 *
 * Constraints:
 * - The number of nodes in the list is in the range [1, 10^5]
 * - 0 <= Node.val <= 9
 *
 * @author Interview Prep
 */
public class PalindromeLinkedList {

    /**
     * Approach: Slow and Fast Pointers (Optimal)
     * - Find middle using slow/fast pointers
     * - Reverse second half
     * - Compare first half with reversed second half
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null)
            return true;

        // Find middle
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second half
        ListNode secondHalf = reverse(slow);

        // Compare
        ListNode first = head;
        ListNode second = secondHalf;

        while (second != null) {
            if (first.val != second.val)
                return false;
            first = first.next;
            second = second.next;
        }

        return true;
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
     * Test Cases
     */
    public static void main(String[] args) {
        PalindromeLinkedList solution = new PalindromeLinkedList();

        // Test Case 1: [1, 2, 2, 1]
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(2);
        head1.next.next.next = new ListNode(1);

        System.out.println("Test 1: " + solution.isPalindrome(head1)); // true

        // Test Case 2: [1, 2]
        ListNode head2 = new ListNode(1);
        head2.next = new ListNode(2);

        System.out.println("Test 2: " + solution.isPalindrome(head2)); // false

        // Test Case 3: [9, 9, 9, 9]
        ListNode head3 = new ListNode(9);
        head3.next = new ListNode(9);
        head3.next.next = new ListNode(9);
        head3.next.next.next = new ListNode(9);

        System.out.println("Test 3: " + solution.isPalindrome(head3)); // true
    }
}


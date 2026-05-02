package LinkedList.Easy;


/**
 * Problem: Merge Two Sorted Lists - LeetCode 21
 *
 * You are given the heads of two sorted linked lists list1 and list2.
 * Merge the two lists in a one sorted list. The list should be made by splicing
 * together the nodes of the two lists.
 *
 * Return the head of the merged linked list.
 *
 * Example 1:
 * Input: list1 = [1, 2, 4], list2 = [1, 3, 4]
 * Output: [1, 1, 2, 3, 4, 4]
 *
 * Example 2:
 * Input: list1 = [], list2 = [0]
 * Output: [0]
 *
 * Constraints:
 * - The number of nodes in both lists is in the range [0, 50]
 * - -100 <= Node.val <= 100
 * - Both list1 and list2 are sorted in non-decreasing order
 *
 * @author Interview Prep
 */
public class MergeTwoSortedLists {

    /**
     * Approach: Two Pointers (Iterative)
     * - Create dummy node
     * - Compare nodes from both lists
     * - Append smaller node to result
     * - Continue until one list is exhausted
     * - Append remaining nodes
     *
     * Time Complexity: O(n + m)
     * Space Complexity: O(1) excluding output
     */
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }

        // Append remaining nodes
        if (list1 != null) {
            current.next = list1;
        } else {
            current.next = list2;
        }

        return dummy.next;
    }

    /**
     * Approach 2: Recursive
     * - Recursively compare and merge
     * - Base cases: if either list is null, return the other
     *
     * Time Complexity: O(n + m)
     * Space Complexity: O(n + m) for recursion stack
     */
    public ListNode mergeTwoListsRecursive(ListNode list1, ListNode list2) {
        if (list1 == null)
            return list2;
        if (list2 == null)
            return list1;

        if (list1.val <= list2.val) {
            list1.next = mergeTwoListsRecursive(list1.next, list2);
            return list1;
        } else {
            list2.next = mergeTwoListsRecursive(list1, list2.next);
            return list2;
        }
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        MergeTwoSortedLists solution = new MergeTwoSortedLists();

        // Test Case 1: [1, 2, 4] and [1, 3, 4]
        ListNode list1 = new ListNode(1);
        list1.next = new ListNode(2);
        list1.next.next = new ListNode(4);

        ListNode list2 = new ListNode(1);
        list2.next = new ListNode(3);
        list2.next.next = new ListNode(4);

        ListNode result = solution.mergeTwoLists(list1, list2);
        System.out.print("Test 1: ");
        printList(result); // 1 1 2 3 4 4

        // Test Case 2: [] and [0]
        ListNode result2 = solution.mergeTwoLists(null, new ListNode(0));
        System.out.print("Test 2: ");
        printList(result2); // 0
    }

    private static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }
}


package LinkedList.Hard;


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
 * Problem: Merge k Sorted Lists - LeetCode 23
 *
 * You are given an array of k linked-lists lists, each linked-list is sorted in ascending order.
 * Merge all the linked-lists into one sorted linked-list and return it.
 *
 * Example 1:
 * Input: lists = [[1, 4, 5], [1, 3, 4], [2, 6]]
 * Output: [1, 1, 2, 1, 3, 4, 4, 5, 6]
 *
 * Example 2:
 * Input: lists = []
 * Output: []
 *
 * Constraints:
 * - k == lists.length
 * - 0 <= k <= 10^4
 * - 0 <= lists[i].length <= 500
 * - -10^4 <= lists[i][j] <= 10^4
 *
 * @author Interview Prep
 */
public class MergeKSortedLists {

    /**
     * Approach: Divide and Conquer
     * - Merge lists pairwise
     * - Continue until single list remains
     *
     * Time Complexity: O(n log k) where n is total nodes
     * Space Complexity: O(log k) for recursion
     */
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0)
            return null;

        return mergeHelper(lists, 0, lists.length - 1);
    }

    /**
     * Helper function using divide and conquer
     */
    private ListNode mergeHelper(ListNode[] lists, int left, int right) {
        if (left == right)
            return lists[left];

        if (left > right)
            return null;

        int mid = left + (right - left) / 2;
        ListNode leftMerged = mergeHelper(lists, left, mid);
        ListNode rightMerged = mergeHelper(lists, mid + 1, right);

        return mergeTwoLists(leftMerged, rightMerged);
    }

    /**
     * Merge two sorted lists
     */
    private ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                current.next = l1;
                l1 = l1.next;
            } else {
                current.next = l2;
                l2 = l2.next;
            }
            current = current.next;
        }

        if (l1 != null) {
            current.next = l1;
        } else {
            current.next = l2;
        }

        return dummy.next;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        MergeKSortedLists solution = new MergeKSortedLists();

        // Test Case 1: [[1, 4, 5], [1, 3, 4], [2, 6]]
        ListNode list1 = new ListNode(1);
        list1.next = new ListNode(4);
        list1.next.next = new ListNode(5);

        ListNode list2 = new ListNode(1);
        list2.next = new ListNode(3);
        list2.next.next = new ListNode(4);

        ListNode list3 = new ListNode(2);
        list3.next = new ListNode(6);

        ListNode[] lists1 = { list1, list2, list3 };
        ListNode result1 = solution.mergeKLists(lists1);
        System.out.print("Test 1: ");
        printList(result1); // 1 1 2 1 3 4 4 5 6

        // Test Case 2: []
        ListNode[] lists2 = {};
        ListNode result2 = solution.mergeKLists(lists2);
        System.out.print("Test 2: ");
        printList(result2); // empty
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


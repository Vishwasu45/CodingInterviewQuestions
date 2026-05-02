package Arrays.Medium;

import java.util.*;

/**
 * Problem: Kth Largest Element - LeetCode 215
 * 
 * Find kth largest element without sorting.
 * 
 * Time: O(n) average QuickSelect, O(n log k) heap
 * Space: O(1) QuickSelect, O(k) heap
 */
public class KthLargestElement {

    // QuickSelect - O(n) average
    public int findKthLargest(int[] nums, int k) {
        return quickSelect(nums, 0, nums.length - 1, nums.length - k);
    }

    private int quickSelect(int[] nums, int left, int right, int k) {
        int pivot = partition(nums, left, right);

        if (pivot == k)
            return nums[k];
        else if (pivot < k)
            return quickSelect(nums, pivot + 1, right, k);
        else
            return quickSelect(nums, left, pivot - 1, k);
    }

    private int partition(int[] nums, int left, int right) {
        int pivot = nums[right], i = left;
        for (int j = left; j < right; j++) {
            if (nums[j] <= pivot)
                swap(nums, i++, j);
        }
        swap(nums, i, right);
        return i;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    // Min-Heap - O(n log k)
    public int findKthLargestHeap(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int n : nums) {
            heap.offer(n);
            if (heap.size() > k)
                heap.poll();
        }
        return heap.peek();
    }

    public static void main(String[] args) {
        KthLargestElement sol = new KthLargestElement();
        System.out.println("[3,2,1,5,6,4], k=2: " + sol.findKthLargest(new int[] { 3, 2, 1, 5, 6, 4 }, 2)); // 5
        System.out.println(
                "[3,2,3,1,2,4,5,5,6], k=4: " + sol.findKthLargestHeap(new int[] { 3, 2, 3, 1, 2, 4, 5, 5, 6 }, 4)); // 4
    }
}

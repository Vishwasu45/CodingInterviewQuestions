package HashMap.Medium;

import java.util.*;

/**
 * Problem: Top K Frequent Elements - LeetCode 347
 *
 * Given an integer array nums and an integer k, return the k most frequent elements.
 * You may return the answer in any order.
 *
 * Example 1:
 * Input: nums = [1, 1, 1, 2, 2, 3], k = 2
 * Output: [1, 2]
 *
 * Example 2:
 * Input: nums = [1], k = 1
 * Output: [1]
 *
 * Constraints:
 * - 1 <= nums.length <= 10^5
 * - k is in the range [1, the number of unique elements in the array]
 * - -10^4 <= nums[i] <= 10^4
 *
 * @author Interview Prep
 */
public class TopKFrequentElements {

    /**
     * Approach 1: Min Heap (Optimal)
     * - Count frequencies using HashMap
     * - Maintain a min heap of size k
     * - For each element, if frequency > min, remove min and add current
     * - Final heap contains k most frequent
     *
     * Time Complexity: O(n log k)
     * Space Complexity: O(n)
     */
    public int[] topKFrequent(int[] nums, int k) {
        if (nums == null || nums.length == 0)
            return new int[] {};

        // Count frequencies
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Min heap by frequency
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
                (a, b) -> map.get(a) - map.get(b)
        );

        // Keep k most frequent elements
        for (int num : map.keySet()) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // Extract result
        int[] result = new int[k];
        int i = k - 1;
        while (!minHeap.isEmpty()) {
            result[i--] = minHeap.poll();
        }

        return result;
    }

    /**
     * Approach 2: Bucket Sort
     * - Group elements by frequency
     * - Sort buckets by frequency
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int[] topKFrequentBucket(int[] nums, int k) {
        if (nums == null || nums.length == 0)
            return new int[] {};

        // Count frequencies
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Create buckets
        List<Integer>[] buckets = new List[nums.length + 1];
        for (int num : map.keySet()) {
            int freq = map.get(num);
            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(num);
        }

        // Extract k most frequent
        int[] result = new int[k];
        int index = 0;
        for (int i = buckets.length - 1; i >= 0 && index < k; i--) {
            if (buckets[i] != null) {
                for (int num : buckets[i]) {
                    if (index < k) {
                        result[index++] = num;
                    }
                }
            }
        }

        return result;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        TopKFrequentElements solution = new TopKFrequentElements();

        // Test Case 1
        int[] nums1 = { 1, 1, 1, 2, 2, 3 };
        int[] result1 = solution.topKFrequent(nums1, 2);
        System.out.println("Test 1: " + Arrays.toString(result1)); // [1, 2]

        // Test Case 2
        int[] nums2 = { 1 };
        int[] result2 = solution.topKFrequent(nums2, 1);
        System.out.println("Test 2: " + Arrays.toString(result2)); // [1]

        // Test Case 3
        int[] nums3 = { 4, 1, 1, 1, 2, 2, 3 };
        int[] result3 = solution.topKFrequent(nums3, 2);
        System.out.println("Test 3: " + Arrays.toString(result3)); // [1, 2]
    }
}


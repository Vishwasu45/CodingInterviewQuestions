package HashMap.Medium;

import java.util.*;

/**
 * Problem: Subarray Sum Equals K - LeetCode 560
 *
 * Given an array of integers nums and an integer k, return the total number of continuous subarrays
 * whose sum equals to k.
 *
 * Example 1:
 * Input: nums = [1, 1, 1], k = 2
 * Output: 2
 * Explanation: [1, 1] and [1, 1] (different positions)
 *
 * Example 2:
 * Input: nums = [1, 2, 3], k = 3
 * Output: 2
 * Explanation: [3] and [1, 2]
 *
 * Constraints:
 * - 1 <= nums.length <= 2 * 10^4
 * - -1000 <= nums[i] <= 1000
 * - -10^7 <= k <= 10^7
 *
 * @author Interview Prep
 */
public class SubarraySumEqualsK {

    /**
     * Approach: Prefix Sum with HashMap (Optimal)
     * - Key insight: If cumulative sum at index i minus cumulative sum at index j = k
     *   then subarray from j+1 to i has sum = k
     * - Store prefix sum frequencies in HashMap
     * - For each element, check if (currentSum - k) exists
     * - If exists, we found subarrays with sum = k
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int subarraySum(int[] nums, int k) {
        if (nums == null || nums.length == 0)
            return 0;

        // Map to store prefix sum frequencies
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // Initialize with sum 0 appearing once

        int count = 0;
        int prefixSum = 0;

        for (int num : nums) {
            prefixSum += num;

            // Check if (prefixSum - k) exists in map
            if (map.containsKey(prefixSum - k)) {
                count += map.get(prefixSum - k);
            }

            // Add current prefix sum to map
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }

    /**
     * Approach 2: Brute Force (for reference)
     * - Check all subarrays
     * - Count those with sum = k
     *
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     */
    public int subarraySumBrute(int[] nums, int k) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum == k) {
                    count++;
                }
            }
        }

        return count;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        SubarraySumEqualsK solution = new SubarraySumEqualsK();

        // Test Case 1
        int[] nums1 = { 1, 1, 1 };
        int k1 = 2;
        System.out.println("Test 1: " + solution.subarraySum(nums1, k1)); // 2

        // Test Case 2
        int[] nums2 = { 1, 2, 3 };
        int k2 = 3;
        System.out.println("Test 2: " + solution.subarraySum(nums2, k2)); // 2

        // Test Case 3
        int[] nums3 = { 1 };
        int k3 = 1;
        System.out.println("Test 3: " + solution.subarraySum(nums3, k3)); // 1
    }
}


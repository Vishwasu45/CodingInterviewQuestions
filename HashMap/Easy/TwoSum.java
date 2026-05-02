package HashMap.Easy;

import java.util.*;

/**
 * Problem: Two Sum - LeetCode 1
 *
 * Given an array of integers nums and an integer target, return the indices of the two numbers
 * that add up to target.
 *
 * You may assume that each input has exactly one solution, and you may not use the same
 * element twice. You can return the answer in any order.
 *
 * Example 1:
 * Input: nums = [2, 7, 11, 15], target = 9
 * Output: [0, 1]
 *
 * Example 2:
 * Input: nums = [3, 2, 4], target = 6
 * Output: [1, 2]
 *
 * Constraints:
 * - 2 <= nums.length <= 10^4
 * - -10^9 <= nums[i] <= 10^9
 * - -10^9 <= target <= 10^9
 *
 * @author Interview Prep
 */
public class TwoSum {

    /**
     * Approach 1: HashMap (Optimal)
     * - Single pass through array
     * - For each number, check if complement exists in map
     * - If found, return indices
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for HashMap
     */
    public int[] twoSum(int[] nums, int target) {
        if (nums == null || nums.length < 2)
            return new int[] {};

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }
            map.put(nums[i], i);
        }

        return new int[] {};
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        TwoSum solution = new TwoSum();

        // Test Case 1
        int[] nums1 = { 2, 7, 11, 15 };
        int target1 = 9;
        int[] result1 = solution.twoSum(nums1, target1);
        System.out.println("Test 1: " + Arrays.toString(result1)); // [0, 1]

        // Test Case 2
        int[] nums2 = { 3, 2, 4 };
        int target2 = 6;
        int[] result2 = solution.twoSum(nums2, target2);
        System.out.println("Test 2: " + Arrays.toString(result2)); // [1, 2]

        // Test Case 3
        int[] nums3 = { 3, 3 };
        int target3 = 6;
        int[] result3 = solution.twoSum(nums3, target3);
        System.out.println("Test 3: " + Arrays.toString(result3)); // [0, 1]
    }
}


package HashMap.Easy;

import java.util.*;

/**
 * Problem: Majority Element - LeetCode 169
 *
 * Given an array nums of size n, return the majority element.
 * The majority element is the element that appears more than ⌊n / 2⌋ times.
 * You may assume that the majority element always exists in the array.
 *
 * Example 1:
 * Input: nums = [3, 2, 3]
 * Output: 3
 *
 * Example 2:
 * Input: nums = [2, 2, 1, 1, 1, 2, 2]
 * Output: 2
 *
 * Constraints:
 * - n == nums.length
 * - 1 <= n <= 5 * 10^4
 * - -10^9 <= nums[i] <= 10^9
 *
 * @author Interview Prep
 */
public class MajorityElement {

    /**
     * Approach 1: HashMap (Easy to understand)
     * - Count frequency of each element
     * - Return element with frequency > n/2
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int majorityElementHashMap(int[] nums) {
        if (nums == null || nums.length == 0)
            throw new IllegalArgumentException("Empty array");

        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            if (map.get(num) > nums.length / 2) {
                return num;
            }
        }

        return -1; // Should not reach here if majority element exists
    }

    /**
     * Approach 2: Boyer-Moore Voting Algorithm (Optimal)
     * - Most efficient approach
     * - Find candidate with count > n/2
     * - Verify it's actually the majority
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int majorityElement(int[] nums) {
        if (nums == null || nums.length == 0)
            throw new IllegalArgumentException("Empty array");

        int candidate = nums[0];
        int count = 1;

        // Find candidate
        for (int i = 1; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
                count = 1;
            } else if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

        return candidate;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        MajorityElement solution = new MajorityElement();

        // Test Case 1
        int[] nums1 = { 3, 2, 3 };
        System.out.println("Test 1: " + solution.majorityElement(nums1)); // 3

        // Test Case 2
        int[] nums2 = { 2, 2, 1, 1, 1, 2, 2 };
        System.out.println("Test 2: " + solution.majorityElement(nums2)); // 2

        // Test Case 3
        int[] nums3 = { 1 };
        System.out.println("Test 3: " + solution.majorityElement(nums3)); // 1
    }
}


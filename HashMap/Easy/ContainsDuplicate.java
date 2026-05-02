package HashMap.Easy;

import java.util.*;

/**
 * Problem: Contains Duplicate - LeetCode 217
 *
 * Given an integer array nums, return true if any value appears at least twice in the array,
 * and return false if every element is distinct.
 *
 * Example 1:
 * Input: nums = [1, 2, 3, 1]
 * Output: true
 *
 * Example 2:
 * Input: nums = [1, 2, 3, 4]
 * Output: false
 *
 * Example 3:
 * Input: nums = [99, 99]
 * Output: true
 *
 * Constraints:
 * - 1 <= nums.length <= 10^5
 * - -10^9 <= nums[i] <= 10^9
 *
 * @author Interview Prep
 */
public class ContainsDuplicate {

    /**
     * Approach 1: HashSet (Optimal)
     * - Iterate through array
     * - For each element, check if it's in the set
     * - If found, return true
     * - Otherwise, add to set
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for HashSet
     */
    public boolean containsDuplicate(int[] nums) {
        if (nums == null || nums.length == 0)
            return false;

        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (seen.contains(num)) {
                return true;
            }
            seen.add(num);
        }

        return false;
    }

    /**
     * Approach 2: Using Stream API
     * - More functional approach
     * - Less efficient for large arrays (can short-circuit with HashSet)
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public boolean containsDuplicateStream(int[] nums) {
        return nums.length != new HashSet<>(Arrays.stream(nums).boxed().toList()).size();
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        ContainsDuplicate solution = new ContainsDuplicate();

        // Test Case 1
        int[] nums1 = { 1, 2, 3, 1 };
        System.out.println("Test 1: " + solution.containsDuplicate(nums1)); // true

        // Test Case 2
        int[] nums2 = { 1, 2, 3, 4 };
        System.out.println("Test 2: " + solution.containsDuplicate(nums2)); // false

        // Test Case 3
        int[] nums3 = { 99, 99 };
        System.out.println("Test 3: " + solution.containsDuplicate(nums3)); // true
    }
}


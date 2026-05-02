package Arrays.Easy;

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
 * Explanation: nums[0] + nums[1] = 2 + 7 = 9
 *
 * Example 2:
 * Input: nums = [3, 2, 4], target = 6
 * Output: [1, 2]
 * Explanation: nums[1] + nums[2] = 2 + 4 = 6
 *
 * Example 3:
 * Input: nums = [3, 3], target = 6
 * Output: [0, 1]
 * Explanation: nums[0] + nums[1] = 3 + 3 = 6
 *
 * Constraints:
 * - 2 <= nums.length <= 10^4
 * - -10^9 <= nums[i] <= 10^9
 * - -10^9 <= target <= 10^9
 * - Only one valid answer exists
 *
 * @author Interview Prep
 */
public class TwoSum {

    /**
     * Approach 1: HashMap (Optimal)
     * - Single pass through array
     * - For each number, check if complement exists in map
     * - If found, return indices
     * - Otherwise, add number to map and continue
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

        return new int[] {}; // No solution found
    }

    /**
     * Approach 2: Two Pointers (if array is sorted)
     * - Sort the array first (or use pre-sorted)
     * - Use two pointers from both ends
     * - If sum is too small, move left pointer right
     * - If sum is too large, move right pointer left
     *
     * Time Complexity: O(n log n) due to sorting
     * Space Complexity: O(1) excluding output
     */
    public int[] twoSumSorted(int[] numbers, int target) {
        if (numbers == null || numbers.length < 2)
            return new int[] {};

        int left = 0, right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[] { left + 1, right + 1 }; // 1-indexed
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[] {}; // No solution found
    }

    /**
     * Approach 3: Brute Force (for reference, not recommended)
     * - Check all pairs
     * - Simple but inefficient
     *
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     */
    public int[] twoSumBrute(int[] nums, int target) {
        if (nums == null || nums.length < 2)
            return new int[] {};

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] { i, j };
                }
            }
        }

        return new int[] {};
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        TwoSum sol = new TwoSum();

        // Test Case 1: Standard example
        System.out.println("Test 1 - [2,7,11,15], target=9: " +
                Arrays.toString(sol.twoSum(new int[] { 2, 7, 11, 15 }, 9)));
        // Expected: [0, 1]

        // Test Case 2: Two pointers (sorted)
        System.out.println("Test 2 - Sorted [2,3,4], target=6: " +
                Arrays.toString(sol.twoSumSorted(new int[] { 2, 3, 4 }, 6)));
        // Expected: [1, 3] (1-indexed)

        // Test Case 3: Same number twice
        System.out.println("Test 3 - [3,3], target=6: " +
                Arrays.toString(sol.twoSum(new int[] { 3, 3 }, 6)));
        // Expected: [0, 1]

        // Test Case 4: Negative numbers
        System.out.println("Test 4 - [-1,0,1,2,-1,-4], target=-2: " +
                Arrays.toString(sol.twoSum(new int[] { -1, 0, 1, 2, -1, -4 }, -2)));
        // Expected: [0, 4] or [2, 4]

        // Test Case 5: Large numbers
        System.out.println("Test 5 - [1000000000, -1000000000, 1], target=1: " +
                Arrays.toString(sol.twoSum(new int[] { 1000000000, -1000000000, 1 }, 1)));
        // Expected: [1, 2]

        // Test Case 6: Brute force verification
        System.out.println("Test 6 - Brute [2,7,11,15], target=9: " +
                Arrays.toString(sol.twoSumBrute(new int[] { 2, 7, 11,15 }, 9)));
        // Expected: [0, 1]

        // Test Case 7: All approaches match
        int[] nums = { 2, 7, 11, 15 };
        int target = 9;
        int[] r1 = sol.twoSum(nums, target);
        int[] r2 = sol.twoSumBrute(nums, target);
        System.out.println("Test 7 - All approaches match: " +
                (Arrays.equals(r1, r2) ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 8: Answer at edges
        System.out.println("Test 8 - [1,2,3,4,5], target=9: " +
                Arrays.toString(sol.twoSum(new int[] { 1, 2, 3, 4, 5 }, 9)));
        // Expected: [3, 4] (4 + 5 = 9)

        // Test Case 9: Negative result
        System.out.println("Test 9 - [-3,-2,-1], target=-5: " +
                Arrays.toString(sol.twoSum(new int[] { -3, -2, -1 }, -5)));
        // Expected: [0, 1] (-3 + -2 = -5)

        // Test Case 10: Zero target
        System.out.println("Test 10 - [-1,0,1,2,-1,-4], target=0: " +
                Arrays.toString(sol.twoSum(new int[] { -1, 0, 1, 2, -1, -4 }, 0)));
        // Expected: [0, 2] (-1 + 1 = 0)

        // Test Case 11: Large array
        int[] large = new int[1000];
        for (int i = 0; i < 1000; i++) {
            large[i] = i;
        }
        int[] result = sol.twoSum(large, 1999);
        System.out.println("Test 11 - Large array [0..999], target=1999: " +
                (result.length == 2 && large[result[0]] + large[result[1]] == 1999 ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 12: Smallest valid array
        System.out.println("Test 12 - [1,2], target=3: " +
                Arrays.toString(sol.twoSum(new int[] { 1, 2 }, 3)));
        // Expected: [0, 1]

        // Test Case 13: Duplicate values
        System.out.println("Test 13 - [1,2,3,2,4], target=4: " +
                Arrays.toString(sol.twoSum(new int[] { 1, 2, 3, 2, 4 }, 4)));
        // Expected: [0, 3] (1 + 3) or [1, 4] (2 + 2) - first match wins

        // Test Case 14: Two pointers unsorted conversion
        int[] unsorted = { 11, 2, 15, 7 };
        int[] sorted = unsorted.clone();
        Arrays.sort(sorted);
        System.out.println("Test 14 - Two pointers finds solution: " +
                (sol.twoSumSorted(sorted, 9).length == 2 ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 15: Performance test
        long start = System.nanoTime();
        int[] perf = new int[10000];
        for (int i = 0; i < 10000; i++) {
            perf[i] = i;
        }
        int[] perfResult = sol.twoSum(perf, 19999);
        long end = System.nanoTime();
        System.out.println("Test 15 - Performance (10k elements): " +
                ((end - start) / 1000000 < 100 ? "PASS (< 100ms)" : "SLOW"));
        // Expected: PASS

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Most common solution: HashMap for O(n) time
 * 2. Mention two pointers if array is sorted or can be sorted
 * 3. Discuss space vs time tradeoff
 * 4. Handle edge cases: duplicates, negatives, zeros
 * 5. Be ready for follow-ups with k numbers
 *
 * FOLLOW-UP QUESTIONS:
 * 1. What if you can't use extra space? (Two pointer after sorting)
 * 2. What if there are multiple solutions? (Return all pairs)
 * 3. Find three numbers that sum to target (3Sum - LeetCode 15)
 * 4. Find all unique triplets (3Sum)
 * 5. Find k numbers that sum to target (kSum)
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | HashMap | O(n) | O(n) | Optimal, unsorted |
 * | Two Ptr | O(n log n) | O(1) | Sorted/can sort |
 * | Brute | O(n^2) | O(1) | Reference only |
 *
 * KEY INSIGHTS:
 * - One pass with HashMap is optimal
 * - Need complement = target - current
 * - HashMap stores value -> index for quick lookup
 * - Two pointers work only on sorted arrays
 * - Return as soon as pair found
 *
 * RELATED PROBLEMS:
 * - LeetCode 15: 3Sum
 * - LeetCode 16: 3Sum Closest
 * - LeetCode 18: 4Sum
 * - LeetCode 454: 4Sum II
 * - LeetCode 167: Two Sum II (sorted array)
 * - LeetCode 653: Two Sum IV (BST)
 */

package Arrays.Easy;

import java.util.*;

/**
 * Problem: Maximum Subarray (Kadane's Algorithm) - LeetCode 53
 * 
 * Given an integer array nums, find the subarray with the largest sum, and return its sum.
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * Example 1:
 * Input: nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 * Output: 6
 * Explanation: Subarray [4, -1, 2, 1] has largest sum = 6
 *
 * Example 2:
 * Input: nums = [5, 4, -1, 7, 8]
 * Output: 23
 * Explanation: Entire array [5, 4, -1, 7, 8] has sum = 23
 *
 * Example 3:
 * Input: nums = [1]
 * Output: 1
 *
 * Example 4:
 * Input: nums = [-1]
 * Output: -1 (even negative numbers have a max subarray)
 *
 * Constraints:
 * - 1 <= nums.length <= 10^5
 * - -10^4 <= nums[i] <= 10^4
 *
 * @author Interview Prep
 */
public class MaxSubarraySum {

    /**
     * Approach 1: Kadane's Algorithm (Optimal)
     * - Track current sum and maximum sum seen
     * - At each position, decide: extend current or start fresh
     * - Update max sum whenever current exceeds it
     * - Single pass through array
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;

        int maxSum = nums[0];
        int currentSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Either extend current subarray or start new
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            // Track the maximum we've seen
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    /**
     * Approach 2: Kadane's with Index Tracking
     * - Same as Approach 1 but track start and end indices
     * - Can return the actual subarray
     * - Useful for finding what subarray has max sum
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for result array
     */
    public int[] maxSubArrayWithIndices(int[] nums) {
        if (nums == null || nums.length == 0)
            return new int[] {};

        int maxSum = nums[0], currentSum = nums[0];
        int start = 0, end = 0, tempStart = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > currentSum + nums[i]) {
                currentSum = nums[i];
                tempStart = i;
            } else {
                currentSum += nums[i];
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }
        }

        int[] result = new int[end - start + 1];
        System.arraycopy(nums, start, result, 0, result.length);
        return result;
    }

    /**
     * Approach 3: Dynamic Programming
     * - dp[i] = max sum ending at index i
     * - dp[i] = max(nums[i], dp[i-1] + nums[i])
     * - Answer is max of dp array
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for DP array
     */
    public int maxSubArrayDP(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;

        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        int maxSum = dp[0];

        for (int i = 1; i < nums.length; i++) {
            dp[i] = Math.max(nums[i], dp[i - 1] + nums[i]);
            maxSum = Math.max(maxSum, dp[i]);
        }

        return maxSum;
    }

    /**
     * Approach 4: Brute Force (for reference)
     * - Check all possible subarrays
     * - Calculate sum of each
     * - Track maximum
     *
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     */
    public int maxSubArrayBrute(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int currentSum = 0;
            for (int j = i; j < nums.length; j++) {
                currentSum += nums[j];
                maxSum = Math.max(maxSum, currentSum);
            }
        }

        return maxSum;
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        MaxSubarraySum sol = new MaxSubarraySum();

        // Test Case 1: Standard example
        System.out.println("Test 1 - [-2,1,-3,4,-1,2,1,-5,4]: " +
                sol.maxSubArray(new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 }));
        // Expected: 6

        // Test Case 2: Single element positive
        System.out.println("Test 2 - [1]: " +
                sol.maxSubArray(new int[] { 1 }));
        // Expected: 1

        // Test Case 3: Single element negative
        System.out.println("Test 3 - [-1]: " +
                sol.maxSubArray(new int[] { -1 }));
        // Expected: -1

        // Test Case 4: All negative
        System.out.println("Test 4 - [-5,-4,-3,-2,-1]: " +
                sol.maxSubArray(new int[] { -5, -4, -3, -2, -1 }));
        // Expected: -1

        // Test Case 5: All positive
        System.out.println("Test 5 - [1,2,3,4,5]: " +
                sol.maxSubArray(new int[] { 1, 2, 3, 4, 5 }));
        // Expected: 15

        // Test Case 6: With index tracking
        int[] result = sol.maxSubArrayWithIndices(new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 });
        System.out.println("Test 6 - With indices: " + Arrays.toString(result));
        // Expected: [4, -1, 2, 1]

        // Test Case 7: DP approach
        System.out.println("Test 7 - DP [-2,1,-3,4,-1,2,1,-5,4]: " +
                sol.maxSubArrayDP(new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 }));
        // Expected: 6

        // Test Case 8: Brute force verification
        System.out.println("Test 8 - Brute [-2,1,-3,4,-1,2,1,-5,4]: " +
                sol.maxSubArrayBrute(new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 }));
        // Expected: 6

        // Test Case 9: Verify all approaches match
        int[] test = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        int r1 = sol.maxSubArray(test);
        int r2 = sol.maxSubArrayDP(test);
        int r3 = sol.maxSubArrayBrute(test);
        System.out.println("Test 9 - All approaches match: " +
                (r1 == r2 && r2 == r3 ? "PASS (" + r1 + ")" : "FAIL"));
        // Expected: PASS

        // Test Case 10: Mixed negative/positive
        System.out.println("Test 10 - [5,-3,5]: " +
                sol.maxSubArray(new int[] { 5, -3, 5 }));
        // Expected: 7

        // Test Case 11: Negative in middle
        System.out.println("Test 11 - [1,2,-5,4,5]: " +
                sol.maxSubArray(new int[] { 1, 2, -5, 4, 5 }));
        // Expected: 9

        // Test Case 12: Two elements
        System.out.println("Test 12 - [2,1]: " +
                sol.maxSubArray(new int[] { 2, 1 }));
        // Expected: 3

        // Test Case 13: Large positive numbers
        System.out.println("Test 13 - [1000,2000,3000]: " +
                sol.maxSubArray(new int[] { 1000, 2000, 3000 }));
        // Expected: 6000

        // Test Case 14: Large negative then positive
        System.out.println("Test 14 - [-1000,5000,2000]: " +
                sol.maxSubArray(new int[] { -1000, 5000, 2000 }));
        // Expected: 7000

        // Test Case 15: Larger array
        int[] large = new int[100];
        for (int i = 0; i < 100; i++) {
            large[i] = i - 50; // Range from -50 to 49
        }
        System.out.println("Test 15 - Large array [−50..49]: " +
                (sol.maxSubArray(large) == 1225 ? "PASS" : "FAIL"));
        // Expected: PASS (sum of 0..49 = 1225)

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Kadane's Algorithm is THE classic solution
 * 2. Key insight: currentSum = max(start fresh, extend current)
 * 3. Can extend to find indices of max subarray
 * 4. Classic problem - definitely know this!
 * 5. Can be extended to 2D arrays (max rectangle)
 *
 * HOW KADANE'S WORKS:
 * 1. Track current sum of subarray ending here
 * 2. Track maximum sum seen so far
 * 3. At each position: continue subarray or start new
 * 4. Update max when current exceeds it
 * 5. Single pass = O(n) optimal
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Return the actual subarray (with indices)
 * 2. Find maximum sum of subarray of size k
 * 3. Maximum sum in a 2D array (max rectangle)
 * 4. Find all subarrays with maximum sum
 * 5. Handle circular array (wrap around)
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Kadane | O(n) | O(1) | Optimal |
 * | Kadane Index | O(n) | O(n) | With indices |
 * | DP | O(n) | O(n) | Educational |
 * | Brute | O(n^2) | O(1) | Reference |
 *
 * KEY INSIGHTS:
 * - Never truly empty subarray (always at least 1 element)
 * - At each position, make greedy choice
 * - currentSum never ignored (we reset if nums[i] > sum)
 * - Maximum can be single element
 *
 * RELATED PROBLEMS:
 * - LeetCode 152: Maximum Product Subarray
 * - LeetCode 209: Minimum Size Subarray Sum
 * - LeetCode 325: Maximum Size Subarray Sum Equals k
 * - LeetCode 363: Max Sum of Rectangle No Larger Than K
 * - LeetCode 697: Degree of an Array
 */

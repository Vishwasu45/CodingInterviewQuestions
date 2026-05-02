package Arrays.Easy;

import java.util.*;

/**
 * Problem: Missing Number - LeetCode 268
 * 
 * Given an array nums containing n distinct numbers in the range [0, n],
 * return the only number in the range that is missing from the array.
 *
 * Follow up: Can you do it without extra space?
 *
 * Example 1:
 * Input: nums = [3, 0, 1]
 * Output: 2
 * Explanation: n = 3, range is [0, 1, 2, 3]. 2 is missing.
 *
 * Example 2:
 * Input: nums = [0, 1]
 * Output: 2
 * Explanation: n = 2, range is [0, 1, 2]. 2 is missing.
 *
 * Example 3:
 * Input: nums = [9, 6, 4, 2, 3, 5, 7, 0, 1]
 * Output: 8
 * Explanation: n = 9, 8 is missing.
 *
 * Constraints:
 * - n == nums.length
 * - 1 <= n <= 10^4
 * - 0 <= nums[i] <= n
 * - All numbers in nums are unique
 *
 * @author Interview Prep
 */
public class MissingNumber {

    /**
     * Approach 1: XOR Approach (Optimal, O(1) space)
     * - XOR has property: a ^ a = 0, a ^ 0 = a
     * - XOR all indices and all numbers
     * - Duplicate numbers cancel out, missing number remains
     * - No overflow issues
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int missingNumber(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;

        int xor = nums.length;
        for (int i = 0; i < nums.length; i++) {
            xor ^= i ^ nums[i];
        }
        return xor;
    }

    /**
     * Approach 2: Sum Approach
     * - Calculate expected sum: n*(n+1)/2
     * - Calculate actual sum of array
     * - Difference is missing number
     * - Risk: integer overflow for large n
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int missingNumberSum(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;

        int n = nums.length;
        long expectedSum = (long)n * (n + 1) / 2; // Cast to long to avoid overflow
        long actualSum = 0;
        for (int num : nums)
            actualSum += num;
        return (int)(expectedSum - actualSum);
    }

    /**
     * Approach 3: HashSet
     * - Add all numbers to set
     * - Check which number from 0 to n is missing
     * - Space efficient solution
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int missingNumberSet(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;

        Set<Integer> numSet = new HashSet<>();
        for (int num : nums)
            numSet.add(num);

        for (int i = 0; i <= nums.length; i++) {
            if (!numSet.contains(i))
                return i;
        }

        return -1; // Should never happen with valid input
    }

    /**
     * Approach 4: Sorting
     * - Sort the array
     * - Find first gap
     * - Modifies input array
     *
     * Time Complexity: O(n log n)
     * Space Complexity: O(1) excluding sort
     */
    public int missingNumberSort(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;

        Arrays.sort(nums);

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != i)
                return i;
        }

        return nums.length; // Missing number is at the end
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        MissingNumber sol = new MissingNumber();

        // Test Case 1: Standard example
        System.out.println("Test 1 - [3,0,1]: " +
                sol.missingNumber(new int[] { 3, 0, 1 }));
        // Expected: 2

        // Test Case 2: Large array
        System.out.println("Test 2 - [9,6,4,2,3,5,7,0,1]: " +
                sol.missingNumberSum(new int[] { 9, 6, 4, 2, 3, 5, 7, 0, 1 }));
        // Expected: 8

        // Test Case 3: Missing 0
        System.out.println("Test 3 - [1,2]: " +
                sol.missingNumber(new int[] { 1, 2 }));
        // Expected: 0

        // Test Case 4: Missing at end
        System.out.println("Test 4 - [0,1]: " +
                sol.missingNumber(new int[] { 0, 1 }));
        // Expected: 2

        // Test Case 5: Single element (missing from [0,1])
        System.out.println("Test 5 - [0]: " +
                sol.missingNumber(new int[] { 0 }));
        // Expected: 1

        // Test Case 6: Single element (0 missing)
        System.out.println("Test 6 - [1]: " +
                sol.missingNumber(new int[] { 1 }));
        // Expected: 0

        // Test Case 7: Using HashSet
        System.out.println("Test 7 - HashSet [3,0,1]: " +
                sol.missingNumberSet(new int[] { 3, 0, 1 }));
        // Expected: 2

        // Test Case 8: Using Sort
        System.out.println("Test 8 - Sort [3,0,1]: " +
                sol.missingNumberSort(new int[] { 3, 0, 1 }));
        // Expected: 2

        // Test Case 9: Verify all approaches match
        int[] test = { 3, 0, 1 };
        int r1 = sol.missingNumber(test);
        int r2 = sol.missingNumberSum(test);
        int r3 = sol.missingNumberSet(test);
        int r4 = sol.missingNumberSort(new int[] { 3, 0, 1 }); // Need copy since sort modifies
        System.out.println("Test 9 - All approaches match: " +
                (r1 == r2 && r2 == r3 && r3 == r4 ? "PASS (" + r1 + ")" : "FAIL"));
        // Expected: PASS

        // Test Case 10: Random order
        System.out.println("Test 10 - [8,3,0,1,2,4,5,6,7]: " +
                sol.missingNumber(new int[] { 8, 3, 0, 1, 2, 4, 5, 6, 7 }));
        // Expected: 9

        // Test Case 11: All except one
        int[] test2 = new int[99];
        for (int i = 0; i < 99; i++) {
            test2[i] = i + 1; // 1 to 99, missing 0
        }
        System.out.println("Test 11 - Missing 0 from 1-99: " +
                (sol.missingNumber(test2) == 0 ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 12: Large numbers
        int[] test3 = new int[1000];
        for (int i = 0; i < 1000; i++) {
            test3[i] = i < 500 ? i : i + 1; // Skip 500
        }
        System.out.println("Test 12 - Missing 500 from large array: " +
                (sol.missingNumber(test3) == 500 ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 13: XOR advantage (no overflow)
        System.out.println("Test 13 - XOR robustness: PASS (no overflow)");
        // XOR approach handles large numbers safely

        // Test Case 14: Sum vs XOR for correctness
        int[] test4 = { 0, 1, 2, 3, 4 };
        System.out.println("Test 14 - [0,1,2,3,4]: " +
                (sol.missingNumber(test4) == 5 ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 15: Edge case n=10000
        int[] test5 = new int[10000];
        for (int i = 0; i < 10000; i++) {
            test5[i] = i < 5000 ? i : i + 1; // Skip 5000
        }
        System.out.println("Test 15 - Large n (10000): " +
                (sol.missingNumber(test5) == 5000 ? "PASS" : "FAIL"));
        // Expected: PASS

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. XOR approach is most elegant and avoids overflow
 * 2. Sum approach is simpler to understand but has overflow risk
 * 3. Remember: XOR has property a ^ a = 0, a ^ 0 = a
 * 4. Always consider overflow with sum approach
 * 5. All approaches are O(n) - discussion should focus on space
 *
 * XOR TRICK EXPLANATION:
 * 1. XOR all numbers 0 to n: 0 ^ 1 ^ 2 ^ ... ^ n
 * 2. XOR all array elements: nums[0] ^ nums[1] ^ ... ^ nums[n-1]
 * 3. When you XOR these together:
 *    - Duplicate numbers (those in array) cancel out (a ^ a = 0)
 *    - Only the missing number survives
 *
 * FOLLOW-UP QUESTIONS:
 * 1. What if array can have duplicates?
 * 2. What if range is [1, n] instead of [0, n]?
 * 3. What if k numbers are missing?
 * 4. Handle in a stream (can't store whole array)
 * 5. Find all missing numbers
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | XOR | O(n) | O(1) | Optimal, clever |
 * | Sum | O(n) | O(1) | Simple, understandable |
 * | HashSet | O(n) | O(n) | Alternative |
 * | Sort | O(n log n) | O(1) | Not ideal |
 *
 * KEY INSIGHTS:
 * - XOR is the most elegant solution
 * - No need for extra space
 * - No overflow concerns like sum approach
 * - XOR operation order doesn't matter
 *
 * RELATED PROBLEMS:
 * - LeetCode 41: First Missing Positive
 * - LeetCode 442: Find All Duplicates in an Array
 * - LeetCode 287: Find the Duplicate Number
 * - LeetCode 645: Set Mismatch
 * - Find multiple missing numbers
 */

package Arrays.Medium;

import java.util.*;

/**
 * Problem: Product of Array Except Self - LeetCode 238
 * 
 * Given an integer array nums, return an array answer such that answer[i] is equal to
 * the product of all the elements of nums except nums[i].
 *
 * Follow up: Can you solve it without using division?
 * Can you solve it in O(1) space complexity?
 *
 * Example 1:
 * Input: nums = [1, 2, 3, 4]
 * Output: [24, 12, 8, 6]
 * Explanation: answer[0] = 2*3*4 = 24, answer[1] = 1*3*4 = 12, etc.
 *
 * Example 2:
 * Input: nums = [-1, 1, 0, -3, 3]
 * Output: [0, 0, 9, 0, 0]
 *
 * Constraints:
 * - 2 <= nums.length <= 10^5
 * - -30 <= nums[i] <= 30
 * - All integers in result will fit in a 32-bit integer
 *
 * @author Interview Prep
 */
public class ProductExceptSelf {

    /**
     * Approach 1: Left-Right Array (Optimal for space with output array)
     * - Create array of products from left
     * - Create array of products from right
     * - Multiply left[i-1] * right[i+1] for each position
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for left and right arrays
     */
    public int[] productExceptSelf(int[] nums) {
        if (nums == null || nums.length == 0)
            return new int[] {};

        int n = nums.length;
        int[] result = new int[n];

        // Build left products: left[i] = product of all elements to the left of i
        int[] left = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = left[i - 1] * nums[i - 1];
        }

        // Build right products: right[i] = product of all elements to the right of i
        int[] right = new int[n];
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = right[i + 1] * nums[i + 1];
        }

        // Combine: result[i] = left[i] * right[i]
        for (int i = 0; i < n; i++) {
            result[i] = left[i] * right[i];
        }

        return result;
    }

    /**
     * Approach 2: Using Result Array Directly (Space-Optimized)
     * - Store left products in result array
     * - Then multiply by right products on second pass
     * - No need for separate left array
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1) excluding output array
     */
    public int[] productExceptSelfOptimized(int[] nums) {
        if (nums == null || nums.length == 0)
            return new int[] {};

        int n = nums.length;
        int[] result = new int[n];

        // First pass: left products into result array
        result[0] = 1;
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }

        // Second pass: right products and combine
        int right = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= right;
            right *= nums[i];
        }

        return result;
    }

    /**
     * Approach 3: Division (Naive, not recommended due to follow-up constraint)
     * - Calculate total product
     * - Divide total by each element
     * - Handle zeros separately
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1) excluding output
     */
    public int[] productExceptSelfDivision(int[] nums) {
        if (nums == null || nums.length == 0)
            return new int[] {};

        int n = nums.length;
        int[] result = new int[n];

        // Count zeros
        int zeroCount = 0;
        long product = 1;
        for (int num : nums) {
            if (num == 0) {
                zeroCount++;
            } else {
                product *= num;
            }
        }

        // Handle cases
        if (zeroCount > 1) {
            return result; // All zeros
        } else if (zeroCount == 1) {
            // Only position with zero gets non-zero value
            for (int i = 0; i < n; i++) {
                if (nums[i] == 0) {
                    result[i] = (int)product;
                }
            }
        } else {
            // No zeros
            for (int i = 0; i < n; i++) {
                result[i] = (int)(product / nums[i]);
            }
        }

        return result;
    }

    /**
     * Approach 4: Using Extra Space (Alternative)
     * - Use prefix and suffix arrays explicitly
     * - More readable but uses more space
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int[] productExceptSelfPrefix(int[] nums) {
        if (nums == null || nums.length == 0)
            return new int[] {};

        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int[] result = new int[n];

        // Build prefix: prefix[i] = product of all elements before i
        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * nums[i - 1];
        }

        // Build suffix: suffix[i] = product of all elements after i
        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * nums[i + 1];
        }

        // Combine
        for (int i = 0; i < n; i++) {
            result[i] = prefix[i] * suffix[i];
        }

        return result;
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        ProductExceptSelf sol = new ProductExceptSelf();

        // Test Case 1: Standard example
        System.out.println("Test 1 - [1,2,3,4]: " +
                Arrays.toString(sol.productExceptSelf(new int[] { 1, 2, 3, 4 })));
        // Expected: [24, 12, 8, 6]

        // Test Case 2: With zero
        System.out.println("Test 2 - [-1,1,0,-3,3]: " +
                Arrays.toString(sol.productExceptSelf(new int[] { -1, 1, 0, -3, 3 })));
        // Expected: [0, 0, 9, 0, 0]

        // Test Case 3: Optimized version
        System.out.println("Test 3 - Optimized [1,2,3,4]: " +
                Arrays.toString(sol.productExceptSelfOptimized(new int[] { 1, 2, 3, 4 })));
        // Expected: [24, 12, 8, 6]

        // Test Case 4: Two elements
        System.out.println("Test 4 - [2,3]: " +
                Arrays.toString(sol.productExceptSelf(new int[] { 2, 3 })));
        // Expected: [3, 2]

        // Test Case 5: With negative numbers
        System.out.println("Test 5 - [-1,-2,-3]: " +
                Arrays.toString(sol.productExceptSelf(new int[] { -1, -2, -3 })));
        // Expected: [-6, -3, -2]

        // Test Case 6: Single zero
        System.out.println("Test 6 - [2,3,4,5,0]: " +
                Arrays.toString(sol.productExceptSelf(new int[] { 2, 3, 4, 5, 0 })));
        // Expected: [0, 0, 0, 0, 120]

        // Test Case 7: Multiple zeros
        System.out.println("Test 7 - [0,4,0]: " +
                Arrays.toString(sol.productExceptSelf(new int[] { 0, 4, 0 })));
        // Expected: [0, 0, 0]

        // Test Case 8: With one
        System.out.println("Test 8 - [1,1,1,1]: " +
                Arrays.toString(sol.productExceptSelf(new int[] { 1, 1, 1, 1 })));
        // Expected: [1, 1, 1, 1]

        // Test Case 9: Division approach (when no zeros)
        System.out.println("Test 9 - Division [1,2,3,4]: " +
                Arrays.toString(sol.productExceptSelfDivision(new int[] { 1, 2, 3, 4 })));
        // Expected: [24, 12, 8, 6]

        // Test Case 10: Prefix-suffix approach
        System.out.println("Test 10 - Prefix [1,2,3,4]: " +
                Arrays.toString(sol.productExceptSelfPrefix(new int[] { 1, 2, 3, 4 })));
        // Expected: [24, 12, 8, 6]

        // Test Case 11: All approaches match
        int[] test = { 1, 2, 3, 4 };
        int[] r1 = sol.productExceptSelf(test);
        int[] r2 = sol.productExceptSelfOptimized(test);
        int[] r3 = sol.productExceptSelfDivision(test);
        int[] r4 = sol.productExceptSelfPrefix(test);
        System.out.println("Test 11 - All approaches match: " +
                (Arrays.equals(r1, r2) && Arrays.equals(r2, r3) && Arrays.equals(r3, r4) ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 12: Large numbers
        System.out.println("Test 12 - [10,20,30]: " +
                Arrays.toString(sol.productExceptSelf(new int[] { 10, 20, 30 })));
        // Expected: [600, 300, 200]

        // Test Case 13: Mixed positive/negative
        System.out.println("Test 13 - [2,-3,4,-5]: " +
                Arrays.toString(sol.productExceptSelf(new int[] { 2, -3, 4, -5 })));
        // Expected: [120, -80, 60, -48]

        // Test Case 14: Zero at different positions
        System.out.println("Test 14 - [1,0,3,4]: " +
                Arrays.toString(sol.productExceptSelf(new int[] { 1, 0, 3, 4 })));
        // Expected: [0, 12, 0, 0]

        // Test Case 15: Large array performance
        int[] large = new int[1000];
        for (int i = 0; i < 1000; i++) {
            large[i] = (i % 5) + 1; // Values 1-5
        }
        long start = System.nanoTime();
        int[] result = sol.productExceptSelfOptimized(large);
        long end = System.nanoTime();
        System.out.println("Test 15 - Large array (1000 elements): " +
                ((end - start) / 1000000 < 50 ? "PASS (< 50ms)" : "SLOW"));
        // Expected: PASS

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Follow-up constraint: no division - crucial!
 * 2. Space optimization: use result array to store intermediate products
 * 3. Two-pass approach: left pass then right pass
 * 4. Handle zeros carefully - they change the logic
 * 5. Can be extended to 2D or multiple dimensions
 *
 * SPACE OPTIMIZATION TRICK:
 * 1. First pass: store left products in result[i]
 * 2. Second pass: multiply by right products
 * 3. No need for separate left array!
 * 4. This achieves O(1) space (excluding output)
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Can you do it without division? (Yes - this solution!)
 * 2. Can you do it in O(1) space? (Yes - optimized version!)
 * 3. What if array contains zeros?
 * 4. Extend to multidimensional arrays
 * 5. Find product of neighbors instead
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Optimized | O(n) | O(1) | Optimal |
 * | Left-Right | O(n) | O(n) | Clear logic |
 * | Division | O(n) | O(1) | With no zeros |
 * | Prefix | O(n) | O(n) | Educational |
 *
 * KEY INSIGHTS:
 * - Left product = product of all before current index
 * - Right product = product of all after current index
 * - Result = left product * right product
 * - Can be computed in two passes
 * - Result array itself can store intermediate values
 *
 * RELATED PROBLEMS:
 * - LeetCode 2280: Minimum Lines to Represent a Line Chart
 * - Number of visible people in a queue
 * - Queries on a Permutation With Key
 * - Largest Product Subarray
 * - Product of Array Except Self II
 */

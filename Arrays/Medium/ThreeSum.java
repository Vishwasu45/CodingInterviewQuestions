package Arrays.Medium;

import java.util.*;

/**
 * Problem: Three Sum - LeetCode 15
 * 
 * Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]]
 * such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.
 *
 * The solution set must not contain duplicate triplets.
 *
 * Example 1:
 * Input: nums = [-1, 0, 1, 2, -1, -4]
 * Output: [[-1, -1, 2], [-1, 0, 1]]
 *
 * Example 2:
 * Input: nums = [0]
 * Output: []
 *
 * Example 3:
 * Input: nums = [-2, 0, 1, 1, 2]
 * Output: [[-2, 0, 2], [-2, 1, 1]]
 *
 * Constraints:
 * - 3 <= nums.length <= 3000
 * - -10^5 <= nums[i] <= 10^5
 *
 * @author Interview Prep
 */
public class ThreeSum {

    /**
     * Approach 1: Sorting + Two Pointers (Optimal)
     * - Sort array first
     * - For each element, find two numbers that sum to -nums[i]
     * - Use two pointers (left and right)
     * - Skip duplicates to avoid duplicate triplets
     *
     * Time Complexity: O(n^2) - sorting is O(n log n), two pointers is O(n^2)
     * Space Complexity: O(1) excluding output
     */
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length < 3)
            return result;

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            // If current number is positive, no triplet can sum to 0
            if (nums[i] > 0)
                break;

            // Skip duplicate values for i
            if (i > 0 && nums[i] == nums[i - 1])
                continue;

            int left = i + 1, right = nums.length - 1;
            int target = -nums[i];

            while (left < right) {
                int sum = nums[left] + nums[right];

                if (sum == target) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // Skip duplicates for left pointer
                    while (left < right && nums[left] == nums[left + 1])
                        left++;
                    // Skip duplicates for right pointer
                    while (left < right && nums[right] == nums[right - 1])
                        right--;

                    left++;
                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return result;
    }

    /**
     * Approach 2: Using HashSet for inner loop
     * - Sort array
     * - For each pair (i, j), check if -(nums[i] + nums[j]) exists
     * - Use HashSet to track seen numbers
     * - Still O(n^2) but different implementation
     *
     * Time Complexity: O(n^2)
     * Space Complexity: O(n) for HashSet
     */
    public List<List<Integer>> threeSumSet(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length < 3)
            return result;

        Arrays.sort(nums);
        Set<List<Integer>> seen = new HashSet<>();

        for (int i = 0; i < nums.length - 2; i++) {
            if (nums[i] > 0)
                break;

            Set<Integer> twoSum = new HashSet<>();
            for (int j = i + 1; j < nums.length; j++) {
                int complement = -nums[i] - nums[j];
                if (twoSum.contains(complement)) {
                    List<Integer> triplet = Arrays.asList(nums[i], complement, nums[j]);
                    Collections.sort(triplet);
                    seen.add(triplet);
                }
                twoSum.add(nums[j]);
            }
        }

        return new ArrayList<>(seen);
    }

    /**
     * Approach 3: HashMap-based (alternative)
     * - Use HashMap to store values and indices
     * - For each pair, check if complement exists
     * - Handle duplicates carefully
     *
     * Time Complexity: O(n^2)
     * Space Complexity: O(n)
     */
    public List<List<Integer>> threeSumMap(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length < 3)
            return result;

        Arrays.sort(nums);
        Set<List<Integer>> seen = new HashSet<>();

        for (int i = 0; i < nums.length - 2; i++) {
            if (nums[i] > 0)
                break;

            Map<Integer, Integer> map = new HashMap<>();
            for (int j = i + 1; j < nums.length; j++) {
                int complement = -nums[i] - nums[j];
                if (map.containsKey(complement)) {
                    List<Integer> triplet = Arrays.asList(nums[i], complement, nums[j]);
                    Collections.sort(triplet);
                    seen.add(triplet);
                }
                map.put(nums[j], j);
            }
        }

        return new ArrayList<>(seen);
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        ThreeSum sol = new ThreeSum();

        // Test Case 1: Standard example
        System.out.println("Test 1 - [-1,0,1,2,-1,-4]: " +
                sol.threeSum(new int[] { -1, 0, 1, 2, -1, -4 }));
        // Expected: [[-1, -1, 2], [-1, 0, 1]]

        // Test Case 2: Empty result
        System.out.println("Test 2 - [0]: " +
                sol.threeSum(new int[] { 0 }));
        // Expected: []

        // Test Case 3: With duplicates
        System.out.println("Test 3 - [-2,0,1,1,2]: " +
                sol.threeSum(new int[] { -2, 0, 1, 1, 2 }));
        // Expected: [[-2, 0, 2], [-2, 1, 1]]

        // Test Case 4: All zeros
        System.out.println("Test 4 - [0,0,0,0]: " +
                sol.threeSum(new int[] { 0, 0, 0, 0 }));
        // Expected: [[0, 0, 0]]

        // Test Case 5: Negative numbers only
        System.out.println("Test 5 - [-4,-3,-2,0,1,2]: " +
                sol.threeSum(new int[] { -4, -3, -2, 0, 1, 2 }));
        // Expected: [[-4, 2, 2] would be invalid, check valid triplets]

        // Test Case 6: Single triplet
        System.out.println("Test 6 - [-1,0,1]: " +
                sol.threeSum(new int[] { -1, 0, 1 }));
        // Expected: [[-1, 0, 1]]

        // Test Case 7: No solution
        System.out.println("Test 7 - [1,2,3,4]: " +
                sol.threeSum(new int[] { 1, 2, 3, 4 }));
        // Expected: []

        // Test Case 8: Using HashSet approach
        System.out.println("Test 8 - HashSet [-1,0,1,2,-1,-4]: " +
                sol.threeSumSet(new int[] { -1, 0, 1, 2, -1, -4 }));
        // Expected: same as approach 1

        // Test Case 9: Using Map approach
        System.out.println("Test 9 - Map [-1,0,1,2,-1,-4]: " +
                sol.threeSumMap(new int[] { -1, 0, 1, 2, -1, -4 }));
        // Expected: same as approach 1

        // Test Case 10: Verify approaches match
        int[] test = { -1, 0, 1, 2, -1, -4 };
        List<List<Integer>> r1 = sol.threeSum(test);
        List<List<Integer>> r2 = sol.threeSumSet(test);
        List<List<Integer>> r3 = sol.threeSumMap(test);
        System.out.println("Test 10 - Approaches match size: " +
                (r1.size() == r2.size() && r2.size() == r3.size() ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 11: Large negative-positive gap
        System.out.println("Test 11 - [-100,0,100]: " +
                sol.threeSum(new int[] { -100, 0, 100 }));
        // Expected: [[-100, 0, 100]]

        // Test Case 12: With smallest input (n=3)
        System.out.println("Test 12 - [-1,-1,2]: " +
                sol.threeSum(new int[] { -1, -1, 2 }));
        // Expected: [[-1, -1, 2]]

        // Test Case 13: Multiple triplets
        System.out.println("Test 13 - [-4,-1,-1,0,1,2,3,-5]: " +
                sol.threeSum(new int[] { -4, -1, -1, 0, 1, 2, 3, -5 }).size() + " triplets found");
        // Expected: multiple

        // Test Case 14: Mostly negative
        System.out.println("Test 14 - [-5,-4,-3,-2,-1]: " +
                sol.threeSum(new int[] { -5, -4, -3, -2, -1 }));
        // Expected: []

        // Test Case 15: Mixed with duplicates
        System.out.println("Test 15 - [0,0,0,0,0,-1,1]: " +
                sol.threeSum(new int[] { 0, 0, 0, 0, 0, -1, 1 }).size() + " triplets found");
        // Expected: 1 or 2

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Sorting is key - makes two-pointer technique possible
 * 2. Skip duplicates at all three levels to avoid duplicate triplets
 * 3. Early break optimization: if nums[i] > 0, no solution exists
 * 4. This is extension of Two Sum - mention the relationship
 * 5. Be ready for follow-up: 3Sum Closest, 4Sum, etc.
 *
 * DUPLICATE HANDLING:
 * 1. Skip duplicate i: if (i > 0 && nums[i] == nums[i-1]) continue
 * 2. Skip duplicate left: while (left < right && nums[left] == nums[left+1]) left++
 * 3. Skip duplicate right: while (left < right && nums[right] == nums[right-1]) right--
 * 4. This ensures no duplicate triplets in result
 *
 * FOLLOW-UP QUESTIONS:
 * 1. 3Sum Closest - find triplet closest to target
 * 2. 4Sum - find all quadruplets
 * 3. kSum - generalized to k numbers
 * 4. Return indices instead of values
 * 5. Handle with duplicates allowed in result
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Two Ptr | O(n^2) | O(1) | Optimal |
 * | HashSet | O(n^2) | O(n) | Alternative |
 * | HashMap | O(n^2) | O(n) | Alternative |
 *
 * KEY INSIGHTS:
 * - Sorting enables O(n^2) solution instead of O(n^3)
 * - Two pointers reduce inner loop complexity
 * - Duplicate skipping is crucial for correctness
 * - Early break when nums[i] > 0 optimization
 *
 * RELATED PROBLEMS:
 * - LeetCode 16: 3Sum Closest
 * - LeetCode 18: 4Sum
 * - LeetCode 454: 4Sum II
 * - LeetCode 1: Two Sum (building block)
 * - Counting 3-Sum triplets
 */


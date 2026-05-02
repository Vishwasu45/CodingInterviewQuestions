package Arrays.Easy;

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
     * - Add each element to set
     * - If add fails (element exists), return true
     * - If we finish loop, no duplicates found
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for HashSet
     */
    public boolean containsDuplicate(int[] nums) {
        if (nums == null || nums.length < 2)
            return false;

        Set<Integer> seen = new HashSet<>();
        for (int n : nums) {
            if (!seen.add(n))
                return true;
        }
        return false;
    }

    /**
     * Approach 2: Sorting
     * - Sort the array
     * - Check adjacent elements
     * - If same, it's a duplicate
     * - Modifies input array
     *
     * Time Complexity: O(n log n)
     * Space Complexity: O(1) - excluding sort space
     */
    public boolean containsDuplicateSorting(int[] nums) {
        if (nums == null || nums.length < 2)
            return false;

        Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1])
                return true;
        }
        return false;
    }

    /**
     * Approach 3: HashMap with custom duplicate handling
     * - Store element and count
     * - If count > 1, we have duplicate
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public boolean containsDuplicateMap(int[] nums) {
        if (nums == null || nums.length < 2)
            return false;

        Map<Integer, Integer> countMap = new HashMap<>();
        for (int n : nums) {
            if (countMap.containsKey(n))
                return true;
            countMap.put(n, 1);
        }
        return false;
    }

    /**
     * Approach 4: Brute Force (for reference)
     * - Check all pairs
     * - Simple but inefficient
     *
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     */
    public boolean containsDuplicateBrute(int[] nums) {
        if (nums == null || nums.length < 2)
            return false;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j])
                    return true;
            }
        }
        return false;
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        ContainsDuplicate sol = new ContainsDuplicate();

        // Test Case 1: Basic duplicate
        System.out.println("Test 1 - [1,2,3,1]: " +
                sol.containsDuplicate(new int[] { 1, 2, 3, 1 }));
        // Expected: true

        // Test Case 2: No duplicates
        System.out.println("Test 2 - [1,2,3,4]: " +
                sol.containsDuplicate(new int[] { 1, 2, 3, 4 }));
        // Expected: false

        // Test Case 3: All duplicates
        System.out.println("Test 3 - [99,99]: " +
                sol.containsDuplicate(new int[] { 99, 99 }));
        // Expected: true

        // Test Case 4: Duplicate at end
        System.out.println("Test 4 - [1,2,3,4,5,1]: " +
                sol.containsDuplicate(new int[] { 1, 2, 3, 4, 5, 1 }));
        // Expected: true

        // Test Case 5: Negative numbers
        System.out.println("Test 5 - [-1,-2,-3,-1]: " +
                sol.containsDuplicate(new int[] { -1, -2, -3, -1 }));
        // Expected: true

        // Test Case 6: Single element
        System.out.println("Test 6 - [1]: " +
                sol.containsDuplicate(new int[] { 1 }));
        // Expected: false

        // Test Case 7: Two elements same
        System.out.println("Test 7 - [1,1]: " +
                sol.containsDuplicate(new int[] { 1, 1 }));
        // Expected: true

        // Test Case 8: Two elements different
        System.out.println("Test 8 - [1,2]: " +
                sol.containsDuplicate(new int[] { 1, 2 }));
        // Expected: false

        // Test Case 9: Sorting approach
        System.out.println("Test 9 - Sorting [1,2,3,1]: " +
                sol.containsDuplicateSorting(new int[] { 1, 2, 3, 1 }));
        // Expected: true

        // Test Case 10: HashMap approach
        System.out.println("Test 10 - HashMap [1,2,3,1]: " +
                sol.containsDuplicateMap(new int[] { 1, 2, 3, 1 }));
        // Expected: true

        // Test Case 11: Brute force verification
        System.out.println("Test 11 - Brute [1,2,3,1]: " +
                sol.containsDuplicateBrute(new int[] { 1, 2, 3, 1 }));
        // Expected: true

        // Test Case 12: All approaches match (true case)
        int[] test1 = { 1, 2, 3, 1 };
        boolean r1 = sol.containsDuplicate(test1);
        boolean r2 = sol.containsDuplicateSorting(new int[] { 1, 2, 3, 1 });
        boolean r3 = sol.containsDuplicateMap(test1);
        System.out.println("Test 12 - All match (true): " +
                (r1 && r2 && r3 ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 13: All approaches match (false case)
        int[] test2 = { 1, 2, 3, 4 };
        r1 = sol.containsDuplicate(test2);
        r2 = sol.containsDuplicateSorting(new int[] { 1, 2, 3, 4 });
        r3 = sol.containsDuplicateMap(test2);
        System.out.println("Test 13 - All match (false): " +
                (!r1 && !r2 && !r3 ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 14: Large array with duplicate
        int[] large = new int[1000];
        for (int i = 0; i < 1000; i++) {
            large[i] = i;
        }
        large[999] = 0; // Add duplicate
        System.out.println("Test 14 - Large array with duplicate: " +
                (sol.containsDuplicate(large) ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 15: Mixed positive/negative with duplicate
        System.out.println("Test 15 - [-1,0,1,2,-1]: " +
                sol.containsDuplicate(new int[] { -1, 0, 1, 2, -1 }));
        // Expected: true

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. HashSet is most efficient: O(n) time, O(n) space
 * 2. Sorting works but modifies input: O(n log n) time
 * 3. Be clear about space vs time tradeoff
 * 4. Edge case: array with 1-2 elements
 * 5. Mention early exit advantage of HashSet approach
 *
 * FOLLOW-UP QUESTIONS:
 * 1. What if you can't use extra space? (Sort in place)
 * 2. Find which element is duplicate
 * 3. Find all duplicates in range [1, n]
 * 4. Find duplicates when array is read-only
 * 5. Find all duplicate numbers (LeetCode 442)
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | HashSet | O(n) | O(n) | Optimal |
 * | Sorting | O(n log n) | O(1) | Space-constrained |
 * | HashMap | O(n) | O(n) | Alternative optimal |
 * | Brute | O(n^2) | O(1) | Reference only |
 *
 * KEY INSIGHTS:
 * - HashSet.add() returns false if element exists
 * - Early exit on first duplicate found
 * - No need to count duplicates, just detect presence
 * - Two approaches: HashSet vs Sorting
 *
 * RELATED PROBLEMS:
 * - LeetCode 219: Contains Duplicate II
 * - LeetCode 220: Contains Duplicate III
 * - LeetCode 442: Find All Duplicates in an Array
 * - LeetCode 287: Find the Duplicate Number
 * - LeetCode 41: First Missing Positive
 */

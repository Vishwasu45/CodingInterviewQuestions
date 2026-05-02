package HashMap.Easy;

import java.util.*;

/**
 * Problem: Intersection of Two Arrays - LeetCode 349
 *
 * Given two integer arrays nums1 and nums2, return an array of their intersection.
 * Each element in the result must be unique and you may return the result in any order.
 *
 * Example 1:
 * Input: nums1 = [1, 2, 2, 1], nums2 = [2, 2]
 * Output: [2]
 *
 * Example 2:
 * Input: nums1 = [4, 9, 5], nums2 = [9, 4, 9, 8, 4]
 * Output: [4, 9]
 *
 * Constraints:
 * - 1 <= nums1.length, nums2.length <= 1000
 * - 0 <= nums1[i], nums2[i] <= 1000
 *
 * @author Interview Prep
 */
public class IntersectionOfArrays {

    /**
     * Approach 1: HashSet (Optimal)
     * - Convert first array to set
     * - For each element in second array, check if in set
     * - Add to result if found
     *
     * Time Complexity: O(n + m)
     * Space Complexity: O(min(n, m))
     */
    public int[] intersection(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null || nums1.length == 0 || nums2.length == 0)
            return new int[] {};

        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }

        Set<Integer> result = new HashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) {
                result.add(num);
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    /**
     * Approach 2: Two Pointers (if arrays are sorted)
     * - Sort both arrays
     * - Use two pointers to find common elements
     *
     * Time Complexity: O(n log n + m log m)
     * Space Complexity: O(1) excluding output
     */
    public int[] intersectionTwoPointers(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null || nums1.length == 0 || nums2.length == 0)
            return new int[] {};

        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int i = 0, j = 0;
        Set<Integer> result = new HashSet<>();

        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] == nums2[j]) {
                result.add(nums1[i]);
                i++;
                j++;
            } else if (nums1[i] < nums2[j]) {
                i++;
            } else {
                j++;
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        IntersectionOfArrays solution = new IntersectionOfArrays();

        // Test Case 1
        int[] nums1 = { 1, 2, 2, 1 };
        int[] nums2 = { 2, 2 };
        int[] result1 = solution.intersection(nums1, nums2);
        System.out.println("Test 1: " + Arrays.toString(result1)); // [2]

        // Test Case 2
        int[] nums3 = { 4, 9, 5 };
        int[] nums4 = { 9, 4, 9, 8, 4 };
        int[] result2 = solution.intersection(nums3, nums4);
        System.out.println("Test 2: " + Arrays.toString(result2)); // [4, 9]
    }
}


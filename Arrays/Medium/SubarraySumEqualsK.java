package Arrays.Medium;

import java.util.*;

/**
 * Problem: Subarray Sum Equals K - LeetCode 560
 * 
 * Count subarrays with sum equal to k.
 * 
 * Time: O(n), Space: O(n)
 */
public class SubarraySumEqualsK {

    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixSumCount = new HashMap<>();
        prefixSumCount.put(0, 1);

        int count = 0, sum = 0;

        for (int num : nums) {
            sum += num;
            count += prefixSumCount.getOrDefault(sum - k, 0);
            prefixSumCount.put(sum, prefixSumCount.getOrDefault(sum, 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {
        SubarraySumEqualsK sol = new SubarraySumEqualsK();
        System.out.println("[1,1,1], k=2: " + sol.subarraySum(new int[] { 1, 1, 1 }, 2)); // 2
        System.out.println("[1,2,3], k=3: " + sol.subarraySum(new int[] { 1, 2, 3 }, 3)); // 2
    }
}

package Arrays.Easy;

import java.util.*;

/**
 * Problem: Majority Element - LeetCode 169
 * 
 * Find element appearing more than n/2 times.
 * 
 * Time: O(n), Space: O(1)
 */
public class MajorityElement {

    // Boyer-Moore Voting Algorithm
    public int majorityElement(int[] nums) {
        int candidate = nums[0];
        int count = 1;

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

    // HashMap approach for verification
    public int majorityElementMap(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        int n = nums.length;

        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
            if (count.get(num) > n / 2)
                return num;
        }

        return -1;
    }

    public static void main(String[] args) {
        MajorityElement sol = new MajorityElement();
        System.out.println("[3,2,3]: " + sol.majorityElement(new int[] { 3, 2, 3 })); // 3
        System.out.println("[2,2,1,1,1,2,2]: " + sol.majorityElement(new int[] { 2, 2, 1, 1, 1, 2, 2 })); // 2
    }
}

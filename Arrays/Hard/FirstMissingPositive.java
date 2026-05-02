package Arrays.Hard;

import java.util.*;

/**
 * Problem: First Missing Positive - LeetCode 41
 * 
 * Find smallest missing positive integer.
 * 
 * Time: O(n), Space: O(1)
 */
public class FirstMissingPositive {

    // Cyclic sort - place each number at index = number - 1
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                // Swap nums[i] to its correct position
                int correct = nums[i] - 1;
                int temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1)
                return i + 1;
        }

        return n + 1;
    }

    public static void main(String[] args) {
        FirstMissingPositive sol = new FirstMissingPositive();
        System.out.println("[1,2,0]: " + sol.firstMissingPositive(new int[] { 1, 2, 0 })); // 3
        System.out.println("[3,4,-1,1]: " + sol.firstMissingPositive(new int[] { 3, 4, -1, 1 })); // 2
        System.out.println("[7,8,9,11,12]: " + sol.firstMissingPositive(new int[] { 7, 8, 9, 11, 12 })); // 1
    }
}

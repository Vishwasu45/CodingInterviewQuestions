package Arrays.Medium;

import java.util.*;

/**
 * Problem: Longest Consecutive Sequence - LeetCode 128
 * 
 * Find length of longest consecutive elements sequence.
 * 
 * Time: O(n), Space: O(n)
 */
public class LongestConsecutiveSequence {

    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int n : nums)
            numSet.add(n);

        int longest = 0;

        for (int num : numSet) {
            // Only start counting if num is start of sequence
            if (!numSet.contains(num - 1)) {
                int currentNum = num;
                int length = 1;

                while (numSet.contains(currentNum + 1)) {
                    currentNum++;
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        LongestConsecutiveSequence sol = new LongestConsecutiveSequence();
        System.out.println("[100,4,200,1,3,2]: " + sol.longestConsecutive(new int[] { 100, 4, 200, 1, 3, 2 })); // 4
        System.out.println(
                "[0,3,7,2,5,8,4,6,0,1]: " + sol.longestConsecutive(new int[] { 0, 3, 7, 2, 5, 8, 4, 6, 0, 1 })); // 9
    }
}

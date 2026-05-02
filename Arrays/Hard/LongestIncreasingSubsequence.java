package Arrays.Hard;

/**
 * Problem: Longest Increasing Subsequence - LeetCode 300
 * 
 * Find length of longest increasing subsequence.
 * 
 * Time: O(n log n), Space: O(n)
 */
public class LongestIncreasingSubsequence {

    // Binary search approach - O(n log n)
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int len = 0;

        for (int num : nums) {
            int left = 0, right = len;

            while (left < right) {
                int mid = (left + right) / 2;
                if (tails[mid] < num)
                    left = mid + 1;
                else
                    right = mid;
            }

            tails[left] = num;
            if (left == len)
                len++;
        }

        return len;
    }

    // DP approach - O(n²)
    public int lengthOfLISDP(int[] nums) {
        int[] dp = new int[nums.length];
        java.util.Arrays.fill(dp, 1);
        int maxLen = 1;

        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        LongestIncreasingSubsequence sol = new LongestIncreasingSubsequence();
        System.out.println("[10,9,2,5,3,7,101,18]: " + sol.lengthOfLIS(new int[] { 10, 9, 2, 5, 3, 7, 101, 18 })); // 4
        System.out.println("[0,1,0,3,2,3]: " + sol.lengthOfLISDP(new int[] { 0, 1, 0, 3, 2, 3 })); // 4
    }
}

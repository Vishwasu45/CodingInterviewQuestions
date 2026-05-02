package String.Hard;

/**
 * Problem: Distinct Subsequences - LeetCode 115
 * 
 * Count distinct subsequences of s that equal t.
 * 
 * Time: O(n*m), Space: O(m)
 */
public class DistinctSubsequences {

    public int numDistinct(String s, String t) {
        int n = s.length(), m = t.length();
        int[] dp = new int[m + 1];
        dp[0] = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = m; j >= 1; j--) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }

        return dp[m];
    }

    public static void main(String[] args) {
        DistinctSubsequences sol = new DistinctSubsequences();
        System.out.println("'rabbbit', 'rabbit': " + sol.numDistinct("rabbbit", "rabbit")); // 3
        System.out.println("'babgbag', 'bag': " + sol.numDistinct("babgbag", "bag")); // 5
    }
}

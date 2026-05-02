package String.Medium;

/**
 * Problem: Interleaving String - LeetCode 97
 * 
 * Check if s3 is formed by interleaving s1 and s2.
 * 
 * Time: O(n*m), Space: O(m)
 */
public class InterleavingString {

    public boolean isInterleave(String s1, String s2, String s3) {
        int n = s1.length(), m = s2.length();
        if (n + m != s3.length())
            return false;

        boolean[] dp = new boolean[m + 1];

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                if (i == 0 && j == 0) {
                    dp[j] = true;
                } else if (i == 0) {
                    dp[j] = dp[j - 1] && s2.charAt(j - 1) == s3.charAt(j - 1);
                } else if (j == 0) {
                    dp[j] = dp[j] && s1.charAt(i - 1) == s3.charAt(i - 1);
                } else {
                    dp[j] = (dp[j] && s1.charAt(i - 1) == s3.charAt(i + j - 1)) ||
                            (dp[j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1));
                }
            }
        }

        return dp[m];
    }

    public static void main(String[] args) {
        InterleavingString sol = new InterleavingString();
        System.out.println("'aabcc','dbbca','aadbbcbcac': " +
                sol.isInterleave("aabcc", "dbbca", "aadbbcbcac")); // true
        System.out.println("'aabcc','dbbca','aadbbbaccc': " +
                sol.isInterleave("aabcc", "dbbca", "aadbbbaccc")); // false
    }
}

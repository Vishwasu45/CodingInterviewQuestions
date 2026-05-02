package String.Hard;

/**
 * Problem: Regular Expression Matching - LeetCode 10
 * 
 * '.' matches any single character, '*' matches zero or more of preceding
 * element.
 * 
 * Time: O(n*m), Space: O(n*m)
 */
public class RegularExpressionMatching {

    // DP Top-down with memoization
    public boolean isMatch(String s, String p) {
        Boolean[][] memo = new Boolean[s.length() + 1][p.length() + 1];
        return dp(0, 0, s, p, memo);
    }

    private boolean dp(int i, int j, String s, String p, Boolean[][] memo) {
        if (j == p.length())
            return i == s.length();
        if (memo[i][j] != null)
            return memo[i][j];

        boolean firstMatch = i < s.length() && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');

        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
            memo[i][j] = dp(i, j + 2, s, p, memo) || (firstMatch && dp(i + 1, j, s, p, memo));
        } else {
            memo[i][j] = firstMatch && dp(i + 1, j + 1, s, p, memo);
        }

        return memo[i][j];
    }

    // DP Bottom-up
    public boolean isMatchDP(String s, String p) {
        int n = s.length(), m = p.length();
        boolean[][] dp = new boolean[n + 1][m + 1];
        dp[0][0] = true;

        // Handle patterns like a*, a*b*, etc.
        for (int j = 2; j <= m; j++) {
            if (p.charAt(j - 1) == '*')
                dp[0][j] = dp[0][j - 2];
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                char sc = s.charAt(i - 1), pc = p.charAt(j - 1);

                if (pc == '*') {
                    dp[i][j] = dp[i][j - 2]; // Zero occurrence
                    char prev = p.charAt(j - 2);
                    if (prev == '.' || prev == sc) {
                        dp[i][j] = dp[i][j] || dp[i - 1][j]; // One or more occurrences
                    }
                } else if (pc == '.' || pc == sc) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
            }
        }

        return dp[n][m];
    }

    public static void main(String[] args) {
        RegularExpressionMatching sol = new RegularExpressionMatching();
        System.out.println("'aa', 'a': " + sol.isMatch("aa", "a")); // false
        System.out.println("'aa', 'a*': " + sol.isMatch("aa", "a*")); // true
        System.out.println("'ab', '.*': " + sol.isMatchDP("ab", ".*")); // true
    }
}

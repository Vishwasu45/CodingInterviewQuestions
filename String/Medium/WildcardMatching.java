package String.Medium;

/**
 * Problem: Wildcard Matching - LeetCode 44
 * 
 * '?' matches any single character, '*' matches any sequence.
 * 
 * Time: O(n*m), Space: O(m) optimized
 */
public class WildcardMatching {

    // DP approach
    public boolean isMatch(String s, String p) {
        int n = s.length(), m = p.length();
        boolean[][] dp = new boolean[n + 1][m + 1];

        dp[0][0] = true;

        // Handle leading *
        for (int j = 1; j <= m; j++) {
            if (p.charAt(j - 1) == '*')
                dp[0][j] = dp[0][j - 1];
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                char sc = s.charAt(i - 1), pc = p.charAt(j - 1);

                if (pc == '*') {
                    dp[i][j] = dp[i - 1][j] || dp[i][j - 1];
                } else if (pc == '?' || sc == pc) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
            }
        }

        return dp[n][m];
    }

    // Greedy with backtracking - O(n*m) worst, O(n+m) average
    public boolean isMatchGreedy(String s, String p) {
        int sIdx = 0, pIdx = 0, starIdx = -1, match = 0;

        while (sIdx < s.length()) {
            if (pIdx < p.length() && (p.charAt(pIdx) == '?' || p.charAt(pIdx) == s.charAt(sIdx))) {
                sIdx++;
                pIdx++;
            } else if (pIdx < p.length() && p.charAt(pIdx) == '*') {
                starIdx = pIdx++;
                match = sIdx;
            } else if (starIdx != -1) {
                pIdx = starIdx + 1;
                sIdx = ++match;
            } else {
                return false;
            }
        }

        while (pIdx < p.length() && p.charAt(pIdx) == '*')
            pIdx++;

        return pIdx == p.length();
    }

    public static void main(String[] args) {
        WildcardMatching sol = new WildcardMatching();
        System.out.println("'aa', 'a': " + sol.isMatch("aa", "a")); // false
        System.out.println("'aa', '*': " + sol.isMatch("aa", "*")); // true
        System.out.println("'cb', '?a': " + sol.isMatchGreedy("cb", "?a")); // false
    }
}

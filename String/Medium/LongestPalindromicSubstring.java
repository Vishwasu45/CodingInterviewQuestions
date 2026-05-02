package String.Medium;

/**
 * Problem: Longest Palindromic Substring - LeetCode 5
 * 
 * Given a string s, return the longest palindromic substring.
 * 
 * Example: "babad" -> "bab" or "aba"
 * 
 * Time: O(n²), Space: O(1) for expand around center
 */
public class LongestPalindromicSubstring {

    // Expand Around Center - O(n²) time, O(1) space
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 2)
            return s;

        int start = 0, maxLen = 1;

        for (int i = 0; i < s.length(); i++) {
            // Odd length palindrome
            int len1 = expandAroundCenter(s, i, i);
            // Even length palindrome
            int len2 = expandAroundCenter(s, i, i + 1);

            int len = Math.max(len1, len2);
            if (len > maxLen) {
                maxLen = len;
                start = i - (len - 1) / 2;
            }
        }

        return s.substring(start, start + maxLen);
    }

    private int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }

    // DP Approach - O(n²) time, O(n²) space
    public String longestPalindromeDP(String s) {
        int n = s.length();
        if (n < 2)
            return s;

        boolean[][] dp = new boolean[n][n];
        int start = 0, maxLen = 1;

        // All single characters are palindromes
        for (int i = 0; i < n; i++)
            dp[i][i] = true;

        // Check for length 2+
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;

                if (s.charAt(i) == s.charAt(j)) {
                    if (len == 2 || dp[i + 1][j - 1]) {
                        dp[i][j] = true;
                        if (len > maxLen) {
                            start = i;
                            maxLen = len;
                        }
                    }
                }
            }
        }

        return s.substring(start, start + maxLen);
    }

    public static void main(String[] args) {
        LongestPalindromicSubstring sol = new LongestPalindromicSubstring();
        System.out.println("'babad': " + sol.longestPalindrome("babad")); // "bab" or "aba"
        System.out.println("'cbbd': " + sol.longestPalindromeDP("cbbd")); // "bb"
        System.out.println("'a': " + sol.longestPalindrome("a")); // "a"
    }
}

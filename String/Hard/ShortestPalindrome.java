package String.Hard;

/**
 * Problem: Shortest Palindrome - LeetCode 214
 * 
 * Add characters in front of string to make it palindrome.
 * Find shortest such palindrome.
 * 
 * Time: O(n), Space: O(n)
 */
public class ShortestPalindrome {

    // KMP-based approach
    public String shortestPalindrome(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        String combined = s + "#" + rev;

        int[] lps = computeLPS(combined);
        int palLen = lps[combined.length() - 1];

        return rev.substring(0, s.length() - palLen) + s;
    }

    private int[] computeLPS(String s) {
        int[] lps = new int[s.length()];
        int len = 0, i = 1;

        while (i < s.length()) {
            if (s.charAt(i) == s.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        return lps;
    }

    // Two pointer approach for verification
    public String shortestPalindromeTwoPointer(String s) {
        int n = s.length(), i = 0;

        for (int j = n - 1; j >= 0; j--) {
            if (s.charAt(i) == s.charAt(j))
                i++;
        }

        if (i == n)
            return s;

        String suffix = s.substring(i);
        return new StringBuilder(suffix).reverse().toString()
                + shortestPalindromeTwoPointer(s.substring(0, i))
                + suffix;
    }

    public static void main(String[] args) {
        ShortestPalindrome sol = new ShortestPalindrome();
        System.out.println("'aacecaaa': " + sol.shortestPalindrome("aacecaaa")); // "aaacecaaa"
        System.out.println("'abcd': " + sol.shortestPalindromeTwoPointer("abcd")); // "dcbabcd"
    }
}

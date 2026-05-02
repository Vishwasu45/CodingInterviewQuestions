package String.Medium;

/**
 * Problem: Implement strStr() / Find Substring - LeetCode 28
 * Return index of first occurrence of needle in haystack.
 * 
 * Includes KMP algorithm implementation.
 * Time: O(n+m) with KMP, Space: O(m)
 */
public class ImplementStrStr {

    // KMP Algorithm
    public int strStr(String haystack, String needle) {
        if (needle.isEmpty())
            return 0;

        int[] lps = computeLPS(needle);
        int i = 0, j = 0;

        while (i < haystack.length()) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == needle.length())
                    return i - j;
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }

        return -1;
    }

    private int[] computeLPS(String pattern) {
        int[] lps = new int[pattern.length()];
        int len = 0, i = 1;

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        return lps;
    }

    // Naive approach O(n*m)
    public int strStrNaive(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();

        for (int i = 0; i <= n - m; i++) {
            if (haystack.substring(i, i + m).equals(needle)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        ImplementStrStr sol = new ImplementStrStr();
        System.out.println("'sadbutsad', 'sad': " + sol.strStr("sadbutsad", "sad")); // 0
        System.out.println("'leetcode', 'leeto': " + sol.strStr("leetcode", "leeto")); // -1
    }
}

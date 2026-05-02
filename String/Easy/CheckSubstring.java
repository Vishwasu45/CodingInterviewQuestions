package String.Easy;

/**
 * Problem: Check if String Contains Substring
 *
 * Given two strings, find if the pattern (substring) exists in the main string
 * and return its starting index. Return -1 if not found.
 *
 * Example 1:
 * Input: s = "hello", pattern = "ell"
 * Output: 1 (substring found at index 1)
 *
 * Example 2:
 * Input: s = "hello", pattern = "world"
 * Output: -1 (substring not found)
 *
 * Example 3:
 * Input: s = "ABABDABACDABABCABAB", pattern = "ABABCABAB"
 * Output: 10
 *
 * Constraints:
 * - 0 <= s.length <= 10^4
 * - 0 <= pattern.length <= 10^4
 * - s and pattern consist of lowercase/uppercase English letters
 *
 * @author Interview Prep
 */
public class CheckSubstring {

    /**
     * Approach 1: Built-in contains method
     * - Uses optimized internal implementation
     *
     * Time Complexity: O(n*m) in worst case, but optimized in practice
     * Space Complexity: O(1)
     */
    public boolean containsSubstring(String s, String pattern) {
        if (s == null || pattern == null)
            return false;
        return s.contains(pattern);
    }

    /**
     * Approach 2: Naive Approach (Brute Force)
     * - Check pattern at each position in the string
     * - Simple but inefficient for long patterns
     *
     * Time Complexity: O(n*m) where n is length of s, m is length of pattern
     * Space Complexity: O(1)
     */
    public int findSubstringNaive(String s, String pattern) {
        if (s == null || pattern == null)
            return -1;
        if (pattern.isEmpty())
            return 0;

        int n = s.length(), m = pattern.length();

        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && s.charAt(i + j) == pattern.charAt(j))
                j++;
            if (j == m)
                return i;
        }
        return -1;
    }

    /**
     * Approach 3: KMP Algorithm (Knuth-Morris-Pratt)
     * - Uses LPS (Longest Proper Prefix which is also Suffix) array
     * - Eliminates redundant comparisons
     * - Most efficient for long patterns
     *
     * Time Complexity: O(n + m)
     * Space Complexity: O(m) for LPS array
     */
    public int findSubstringKMP(String s, String pattern) {
        if (s == null || pattern == null)
            return -1;
        if (pattern.isEmpty())
            return 0;

        int[] lps = computeLPS(pattern);
        int i = 0, j = 0;

        while (i < s.length()) {
            if (s.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
                if (j == pattern.length())
                    return i - j;
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }
        return -1;
    }

    /**
     * Helper method: Compute LPS (Longest Proper Prefix which is also Suffix)
     * Used by KMP algorithm
     */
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

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        CheckSubstring sol = new CheckSubstring();

        // Test Case 1: Substring found
        System.out.println("Test 1 - 'hello' contains 'ell': " +
                sol.containsSubstring("hello", "ell"));
        // Expected: true

        // Test Case 2: Substring not found
        System.out.println("Test 2 - 'hello' contains 'world': " +
                sol.containsSubstring("hello", "world"));
        // Expected: false

        // Test Case 3: Naive approach - substring at start
        System.out.println("Test 3 - Naive find 'hello' in 'hello world': " +
                sol.findSubstringNaive("hello world", "hello"));
        // Expected: 0

        // Test Case 4: Naive approach - substring in middle
        System.out.println("Test 4 - Naive find 'ell' in 'hello': " +
                sol.findSubstringNaive("hello", "ell"));
        // Expected: 1

        // Test Case 5: Naive approach - substring not found
        System.out.println("Test 5 - Naive find 'xyz' in 'hello': " +
                sol.findSubstringNaive("hello", "xyz"));
        // Expected: -1

        // Test Case 6: KMP - simple case
        System.out.println("Test 6 - KMP find 'ell' in 'hello': " +
                sol.findSubstringKMP("hello", "ell"));
        // Expected: 1

        // Test Case 7: KMP - pattern with repeating characters
        System.out.println("Test 7 - KMP find 'ABABCABAB' in 'ABABDABACDABABCABAB': " +
                sol.findSubstringKMP("ABABDABACDABABCABAB", "ABABCABAB"));
        // Expected: 10

        // Test Case 8: Empty pattern
        System.out.println("Test 8 - Find empty pattern in 'hello': " +
                sol.findSubstringNaive("hello", ""));
        // Expected: 0

        // Test Case 9: Pattern equals string
        System.out.println("Test 9 - Find 'hello' in 'hello': " +
                sol.findSubstringKMP("hello", "hello"));
        // Expected: 0

        // Test Case 10: Single character
        System.out.println("Test 10 - Find 'l' in 'hello': " +
                sol.findSubstringNaive("hello", "l"));
        // Expected: 2

        // Test Case 11: Null handling
        System.out.println("Test 11 - Find null in 'hello': " +
                sol.containsSubstring("hello", null));
        // Expected: false

        // Test Case 12: Repeated pattern (KMP advantage)
        System.out.println("Test 12 - KMP find 'AAB' in 'AAAAAB': " +
                sol.findSubstringKMP("AAAAAB", "AAB"));
        // Expected: 3

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Clarify if pattern can be empty (edge case)
 * 2. Ask about case sensitivity
 * 3. Discuss time-space tradeoffs: Naive vs KMP vs Boyer-Moore
 * 4. KMP is excellent for repeated patterns
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Find ALL occurrences of pattern (not just first)
 * 2. Find pattern in multiple strings
 * 3. Case-insensitive search
 * 4. Pattern matching with wildcards
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Built-in | O(n*m) | O(1) | Simple cases |
 * | Naive | O(n*m) | O(1) | Small inputs |
 * | KMP | O(n+m) | O(m) | Long patterns |
 *
 * RELATED PROBLEMS:
 * - LeetCode 28: Find the Index of the First Occurrence in a String
 * - LeetCode 214: Shortest Palindrome (KMP variant)
 * - LeetCode 1392: Longest Happy Prefix (KMP)
 */


package String.Medium;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Longest Substring Without Repeating Characters - LeetCode 3
 * 
 * Given a string s, find the length of the longest substring without repeating
 * characters.
 * 
 * A substring is a contiguous sequence of characters within a string.
 *
 * Example 1:
 * Input: s = "abcabcbb"
 * Output: 3
 * Explanation: The longest substring without repeating characters is "abc", length 3
 *
 * Example 2:
 * Input: s = "bbbbb"
 * Output: 1
 * Explanation: The longest substring is "b", length 1
 *
 * Example 3:
 * Input: s = "pwwkew"
 * Output: 3
 * Explanation: The longest substring is "wke", length 3
 *
 * Example 4:
 * Input: s = "au"
 * Output: 2
 * Explanation: The substring "au" has all unique characters
 *
 * Example 5:
 * Input: s = "dvdf"
 * Output: 3
 * Explanation: The substring "vdf" has all unique characters
 *
 * Constraints:
 * - 0 <= s.length <= 5 * 10^4
 * - s consists of English letters, digits, symbols and spaces
 *
 * @author Interview Prep
 */
public class LongestSubstringWithoutRepeating {

    /**
     * Approach 1: Sliding Window with HashMap
     * - Use two pointers (left, right) to maintain a window
     * - HashMap stores character -> most recent index
     * - When duplicate found, move left pointer past the previous occurrence
     * - Track maximum length seen so far
     *
     * Time Complexity: O(n) where n is length of string
     * Space Complexity: O(min(n, m)) where m is charset size (max 128 for ASCII)
     */
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty())
            return 0;

        Map<Character, Integer> charIndex = new HashMap<>();
        int maxLen = 0, left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            // If character seen before and is in current window
            if (charIndex.containsKey(c) && charIndex.get(c) >= left) {
                // Move left pointer to past the previous occurrence
                left = charIndex.get(c) + 1;
            }

            // Update the most recent index of this character
            charIndex.put(c, right);

            // Track maximum window size
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    /**
     * Approach 2: Sliding Window with Array (for ASCII characters)
     * - Use int array instead of HashMap for faster lookup
     * - More space-efficient for limited charset (ASCII)
     * - Same time complexity but better constant factor
     *
     * Time Complexity: O(n)
     * Space Complexity: O(128) = O(1) for ASCII
     */
    public int lengthOfLongestSubstringArray(String s) {
        if (s == null || s.isEmpty())
            return 0;

        int[] lastIndex = new int[128]; // ASCII characters
        java.util.Arrays.fill(lastIndex, -1);

        int maxLen = 0, left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            // If character seen before and is in current window
            if (lastIndex[c] >= left) {
                left = lastIndex[c] + 1;
            }

            lastIndex[c] = right;
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    /**
     * Approach 3: Using LinkedHashSet (alternative approach)
     * - Maintains insertion order
     * - Remove characters from left until duplicate is resolved
     * - Less efficient than sliding window with index tracking
     *
     * Time Complexity: O(2n) = O(n)
     * Space Complexity: O(min(n, m))
     */
    public int lengthOfLongestSubstringSet(String s) {
        if (s == null || s.isEmpty())
            return 0;

        java.util.LinkedHashSet<Character> window = new java.util.LinkedHashSet<>();
        int maxLen = 0;

        for (char c : s.toCharArray()) {
            // Remove characters from left until we can add c
            while (window.contains(c)) {
                window.remove(window.iterator().next()); // Remove first
            }

            window.add(c);
            maxLen = Math.max(maxLen, window.size());
        }

        return maxLen;
    }

    /**
     * Helper: Get the longest substring (not just length)
     * Useful for interview follow-ups
     */
    public String getLongestSubstring(String s) {
        if (s == null || s.isEmpty())
            return "";

        Map<Character, Integer> charIndex = new HashMap<>();
        int maxLen = 0, maxStart = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            if (charIndex.containsKey(c) && charIndex.get(c) >= left) {
                left = charIndex.get(c) + 1;
            }

            charIndex.put(c, right);

            if (right - left + 1 > maxLen) {
                maxLen = right - left + 1;
                maxStart = left;
            }
        }

        return s.substring(maxStart, maxStart + maxLen);
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        LongestSubstringWithoutRepeating sol = new LongestSubstringWithoutRepeating();

        // Test Case 1: Has repeating characters
        System.out.println("Test 1 - 'abcabcbb': " +
                sol.lengthOfLongestSubstring("abcabcbb"));
        // Expected: 3

        // Test Case 2: All same characters
        System.out.println("Test 2 - 'bbbbb': " +
                sol.lengthOfLongestSubstring("bbbbb"));
        // Expected: 1

        // Test Case 3: Using array approach
        System.out.println("Test 3 - Array 'pwwkew': " +
                sol.lengthOfLongestSubstringArray("pwwkew"));
        // Expected: 3

        // Test Case 4: Two unique characters
        System.out.println("Test 4 - 'au': " +
                sol.lengthOfLongestSubstring("au"));
        // Expected: 2

        // Test Case 5: Repeating at different positions
        System.out.println("Test 5 - 'dvdf': " +
                sol.lengthOfLongestSubstring("dvdf"));
        // Expected: 3

        // Test Case 6: Empty string
        System.out.println("Test 6 - '': " +
                sol.lengthOfLongestSubstring(""));
        // Expected: 0

        // Test Case 7: Single character
        System.out.println("Test 7 - 'a': " +
                sol.lengthOfLongestSubstring("a"));
        // Expected: 1

        // Test Case 8: All unique
        System.out.println("Test 8 - 'abcdefg': " +
                sol.lengthOfLongestSubstring("abcdefg"));
        // Expected: 7

        // Test Case 9: Using set approach
        System.out.println("Test 9 - Set 'abcabcbb': " +
                sol.lengthOfLongestSubstringSet("abcabcbb"));
        // Expected: 3

        // Test Case 10: With spaces and special chars
        System.out.println("Test 10 - 'au ou': " +
                sol.lengthOfLongestSubstring("au ou"));
        // Expected: 3 (could be "u o" or "ou ")

        // Test Case 11: Get actual substring
        System.out.println("Test 11 - Get substring 'abcabcbb': " +
                sol.getLongestSubstring("abcabcbb"));
        // Expected: "abc"

        // Test Case 12: Repeating from start
        System.out.println("Test 12 - 'aab': " +
                sol.lengthOfLongestSubstring("aab"));
        // Expected: 2

        // Test Case 13: Repeating at different points
        System.out.println("Test 13 - 'abcacbb': " +
                sol.lengthOfLongestSubstring("abcacbb"));
        // Expected: 3

        // Test Case 14: Array vs HashMap consistency
        String test = "abcdefghijklmnopqrstuvwxyz";
        int hashResult = sol.lengthOfLongestSubstring(test);
        int arrayResult = sol.lengthOfLongestSubstringArray(test);
        System.out.println("Test 14 - HashMap vs Array consistency: " +
                (hashResult == arrayResult ? "PASS (" + hashResult + ")" : "FAIL"));
        // Expected: PASS (26)

        // Test Case 15: Complex case
        System.out.println("Test 15 - 'tmmzuxt': " +
                sol.lengthOfLongestSubstring("tmmzuxt"));
        // Expected: 5

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Sliding window is THE technique for this problem
 * 2. Key insight: maintain window where all characters are unique
 * 3. When duplicate found, move left pointer, not reset it
 * 4. Track character's most recent index to avoid linear search
 * 5. Update max length only when window grows
 *
 * SLIDING WINDOW PATTERN:
 * - Two pointers: left (start) and right (end)
 * - Expand window by moving right
 * - Contract window by moving left when duplicate found
 * - Process happens in single pass
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Return the actual substring, not just length
 * 2. Find all substrings of that length
 * 3. Handle Unicode characters (not just ASCII)
 * 4. What if we can remove up to k characters?
 * 5. Find longest substring with at most k distinct characters
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | HashMap | O(n) | O(min(n,m)) | General, flexible |
 * | Array | O(n) | O(1) | ASCII only, faster |
 * | Set | O(n) | O(min(n,m)) | Simpler logic |
 *
 * KEY INSIGHTS:
 * - left pointer never moves backwards (only right)
 * - When duplicate found: left = lastIndex[char] + 1
 * - Window size = right - left + 1
 * - Process each character exactly twice (once as right, once as left)
 *
 * TRICKY CASES:
 * - "au" -> 2 (both characters unique)
 * - "dvdf" -> 3 (not 4, d repeats)
 * - "aab" -> 2 (not 3, duplicate a)
 * - "" -> 0 (empty string)
 * - "a" -> 1 (single character)
 *
 * RELATED PROBLEMS:
 * - LeetCode 159: Longest Substring with At Most Two Distinct Characters
 * - LeetCode 340: Longest Substring with At Most K Distinct Characters
 * - LeetCode 76: Minimum Window Substring
 * - LeetCode 438: Find All Anagrams in a String
 */


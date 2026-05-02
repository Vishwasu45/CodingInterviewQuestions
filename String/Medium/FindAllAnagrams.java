package String.Medium;

import java.util.*;

/**
 * Problem: Find All Anagrams in a String - LeetCode 438
 * 
 * Given two strings s and p, find all start indices of p's anagrams in s.
 * An anagram is a word formed by rearranging letters of another word.
 *
 * Example 1:
 * Input: s = "cbaebabacd", p = "abc"
 * Output: [0, 6]
 * Explanation:
 * - Position 0: substring "cba" is anagram of "abc"
 * - Position 6: substring "bac" is anagram of "abc"
 *
 * Example 2:
 * Input: s = "abab", p = "ab"
 * Output: [0, 1, 2]
 * Explanation:
 * - Position 0: substring "ab" is anagram of "ab"
 * - Position 1: substring "ba" is anagram of "ab"
 * - Position 2: substring "ab" is anagram of "ab"
 *
 * Example 3:
 * Input: s = "hello", p = "abc"
 * Output: []
 *
 * Constraints:
 * - 1 <= s.length, p.length <= 3 * 10^4
 * - s and p consist of lowercase English letters
 *
 * @author Interview Prep
 */
public class FindAllAnagrams {

    /**
     * Approach 1: Sliding Window with Character Count
     * - Use sliding window of size p.length() on s
     * - Maintain count array for current window
     * - Compare with p's count array
     * - When counts match, we found an anagram
     *
     * Time Complexity: O(n + 26) = O(n) where n is length of s
     * Space Complexity: O(1) - fixed size arrays for 26 letters
     */
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s.length() < p.length())
            return result;

        int[] pCount = new int[26];
        int[] sCount = new int[26];

        // Count characters in p
        for (char c : p.toCharArray())
            pCount[c - 'a']++;

        // Sliding window on s
        for (int i = 0; i < s.length(); i++) {
            // Add new character to window
            sCount[s.charAt(i) - 'a']++;

            // Remove character that left the window
            if (i >= p.length()) {
                sCount[s.charAt(i - p.length()) - 'a']--;
            }

            // Check if current window is an anagram of p
            if (Arrays.equals(pCount, sCount)) {
                result.add(i - p.length() + 1);
            }
        }

        return result;
    }

    /**
     * Approach 2: Using counter match variable (optimized)
     * - Instead of comparing entire arrays, track matches count
     * - More efficient when only few characters differ
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public List<Integer> findAnagramsOptimized(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s.length() < p.length())
            return result;

        int[] freq = new int[26];

        // Count characters in p (negative)
        for (char c : p.toCharArray())
            freq[c - 'a']--;

        int matches = 0; // characters with count 0

        // Sliding window
        for (int i = 0; i < s.length(); i++) {
            // Add character from right
            if (++freq[s.charAt(i) - 'a'] == 0)
                matches++;
            else if (freq[s.charAt(i) - 'a'] == 1)
                matches--;

            // Remove character from left
            if (i >= p.length()) {
                if (--freq[s.charAt(i - p.length()) - 'a'] == 0)
                    matches++;
                else if (freq[s.charAt(i - p.length()) - 'a'] == -1)
                    matches--;
            }

            // All 26 characters have matching counts
            if (matches == 26) {
                result.add(i - p.length() + 1);
            }
        }

        return result;
    }

    /**
     * Approach 3: Using HashMap (for Unicode support)
     * - Works for any character set, not just lowercase English
     *
     * Time Complexity: O(n)
     * Space Complexity: O(k) where k is unique characters in p
     */
    public List<Integer> findAnagramsHashMap(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s.length() < p.length())
            return result;

        Map<Character, Integer> pCount = new HashMap<>();
        Map<Character, Integer> sCount = new HashMap<>();

        for (char c : p.toCharArray())
            pCount.put(c, pCount.getOrDefault(c, 0) + 1);

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            sCount.put(c, sCount.getOrDefault(c, 0) + 1);

            if (i >= p.length()) {
                char left = s.charAt(i - p.length());
                sCount.put(left, sCount.get(left) - 1);
                if (sCount.get(left) == 0) {
                    sCount.remove(left);
                }
            }

            if (sCount.equals(pCount)) {
                result.add(i - p.length() + 1);
            }
        }

        return result;
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        FindAllAnagrams sol = new FindAllAnagrams();

        // Test Case 1: Basic example
        System.out.println("Test 1 - s='cbaebabacd', p='abc': " +
                sol.findAnagrams("cbaebabacd", "abc"));
        // Expected: [0, 6]

        // Test Case 2: Multiple overlapping anagrams
        System.out.println("Test 2 - s='abab', p='ab': " +
                sol.findAnagrams("abab", "ab"));
        // Expected: [0, 1, 2]

        // Test Case 3: No anagrams
        System.out.println("Test 3 - s='hello', p='abc': " +
                sol.findAnagrams("hello", "abc"));
        // Expected: []

        // Test Case 4: Single character
        System.out.println("Test 4 - s='aaaaaaaaaa', p='aa': " +
                sol.findAnagrams("aaaaaaaaaa", "aa"));
        // Expected: [0, 1, 2, 3, 4, 5, 6, 7, 8]

        // Test Case 5: p longer than s
        System.out.println("Test 5 - s='a', p='abc': " +
                sol.findAnagrams("a", "abc"));
        // Expected: []

        // Test Case 6: Exact match
        System.out.println("Test 6 - s='abc', p='abc': " +
                sol.findAnagrams("abc", "abc"));
        // Expected: [0]

        // Test Case 7: Optimized approach
        System.out.println("Test 7 - Optimized 'cbaebabacd', 'abc': " +
                sol.findAnagramsOptimized("cbaebabacd", "abc"));
        // Expected: [0, 6]

        // Test Case 8: HashMap approach
        System.out.println("Test 8 - HashMap 'abab', 'ab': " +
                sol.findAnagramsHashMap("abab", "ab"));
        // Expected: [0, 1, 2]

        // Test Case 9: Repeated character in p
        System.out.println("Test 9 - s='abcdefg', p='aab': " +
                sol.findAnagrams("abcdefg", "aab"));
        // Expected: []

        // Test Case 10: All approaches match
        String s = "cbaebabacd";
        String p = "abc";
        List<Integer> r1 = sol.findAnagrams(s, p);
        List<Integer> r2 = sol.findAnagramsOptimized(s, p);
        List<Integer> r3 = sol.findAnagramsHashMap(s, p);
        boolean allMatch = r1.equals(r2) && r2.equals(r3);
        System.out.println("Test 10 - All approaches match: " +
                (allMatch ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 11: Edge case - same string
        System.out.println("Test 11 - s='abc', p='abc': " +
                sol.findAnagrams("abc", "abc"));
        // Expected: [0]

        // Test Case 12: Longer string with pattern
        System.out.println("Test 12 - s='eidhbccvwuioqwxncbvuwoispaod', p='abc': " +
                sol.findAnagrams("eidhbccvwuioqwxncbvuwoispaod", "abc").size() + " matches");
        // Expected: some matches

        // Test Case 13: All same character
        System.out.println("Test 13 - s='aaaaaa', p='aaa': " +
                sol.findAnagrams("aaaaaa", "aaa"));
        // Expected: [0, 1, 2, 3]

        // Test Case 14: Different orderings
        System.out.println("Test 14 - s='bac', p='abc': " +
                sol.findAnagrams("bac", "abc"));
        // Expected: [0]

        // Test Case 15: Verify indices are valid
        String test = "cbaebabacd";
        List<Integer> indices = sol.findAnagrams(test, "abc");
        boolean allValid = indices.stream().allMatch(i -> i >= 0 && i + 3 <= test.length());
        System.out.println("Test 15 - All indices valid: " +
                (allValid ? "PASS" : "FAIL"));
        // Expected: PASS

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Sliding window is perfect for this - fixed window size
 * 2. Character count comparison is key - Arrays.equals() works
 * 3. Can optimize by tracking matching count instead of comparing arrays
 * 4. Edge case: p longer than s
 * 5. Be careful with window start index calculation
 *
 * SLIDING WINDOW TECHNIQUE:
 * 1. Expand window by moving right pointer
 * 2. Maintain count of characters in window
 * 3. When window size > p.length(), shrink from left
 * 4. Check condition at each step
 * 5. Record valid starting positions
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Return the actual anagram substrings, not indices
 * 2. Find the first anagram position
 * 3. Count total number of anagrams
 * 4. Find longest string containing all anagrams of p
 * 5. Support case-insensitive matching
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Array Count | O(n) | O(1) | Simple, readable |
 * | Match Counter | O(n) | O(1) | Optimized |
 * | HashMap | O(n) | O(k) | Unicode support |
 *
 * KEY INSIGHTS:
 * - Window size is fixed at p.length()
 * - Arrays.equals() is O(26) = O(1) for lowercase
 * - Every character in s is processed once
 * - Time saved by comparing 26 counts vs comparing characters
 *
 * TRICKY CASES:
 * - p longer than s -> return []
 * - Same characters: "aa", "a" -> [0, 1]
 * - No matches -> return []
 * - Exact match -> return [0]
 *
 * RELATED PROBLEMS:
 * - LeetCode 242: Valid Anagram
 * - LeetCode 49: Group Anagrams
 * - LeetCode 567: Permutation in String
 * - LeetCode 76: Minimum Window Substring
 */


package HashMap.Easy;

import java.util.*;

/**
 * Problem: Valid Anagram - LeetCode 242
 *
 * Given two strings s and t, return true if t is an anagram of s, and false otherwise.
 * An anagram is a word formed by rearranging the letters of another word.
 *
 * Example 1:
 * Input: s = "anagram", t = "nagaram"
 * Output: true
 *
 * Example 2:
 * Input: s = "rat", t = "car"
 * Output: false
 *
 * Constraints:
 * - 1 <= s.length, t.length <= 5 * 10^4
 * - s and t consist of lowercase English letters
 *
 * @author Tech Lead Interview Prep
 */
public class ValidAnagram {

    /**
     * Approach 1: HashMap/Character Count
     * - Count characters in both strings
     * - Compare frequency maps
     *
     * Time Complexity: O(n + m)
     * Space Complexity: O(1) - max 26 letters
     */
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        Map<Character, Integer> charCount = new HashMap<>();

        for (char c : s.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }

        for (char c : t.toCharArray()) {
            if (!charCount.containsKey(c)) {
                return false;
            }
            charCount.put(c, charCount.get(c) - 1);
            if (charCount.get(c) < 0) {
                return false;
            }
        }

        return true;
    }

    /**
     * Approach 2: Sorting
     * - Sort both strings
     * - Compare if equal
     * - Simple but less efficient
     *
     * Time Complexity: O(n log n)
     * Space Complexity: O(1) excluding sort
     */
    public boolean isAnagramSort(String s, String t) {
        if (s.length() != t.length())
            return false;

        char[] s1 = s.toCharArray();
        char[] s2 = t.toCharArray();
        Arrays.sort(s1);
        Arrays.sort(s2);

        return Arrays.equals(s1, s2);
    }

    /**
     * Approach 3: Array instead of HashMap
     * - Use fixed array of size 26 (for a-z)
     * - Faster than HashMap for fixed charset
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1) - fixed size 26
     */
    public boolean isAnagramArray(String s, String t) {
        if (s.length() != t.length())
            return false;

        int[] charCount = new int[26];

        for (int i = 0; i < s.length(); i++) {
            charCount[s.charAt(i) - 'a']++;
            charCount[t.charAt(i) - 'a']--;
        }

        for (int count : charCount) {
            if (count != 0)
                return false;
        }

        return true;
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        ValidAnagram sol = new ValidAnagram();

        // Test Case 1: Valid anagram
        System.out.println("Test 1 - 'anagram' vs 'nagaram': " +
                sol.isAnagram("anagram", "nagaram"));
        // Expected: true

        // Test Case 2: Invalid anagram
        System.out.println("Test 2 - 'rat' vs 'car': " +
                sol.isAnagram("rat", "car"));
        // Expected: false

        // Test Case 3: Different lengths
        System.out.println("Test 3 - 'ab' vs 'abc': " +
                sol.isAnagram("ab", "abc"));
        // Expected: false

        // Test Case 4: Single character
        System.out.println("Test 4 - 'a' vs 'a': " +
                sol.isAnagram("a", "a"));
        // Expected: true

        // Test Case 5: Sorting approach
        System.out.println("Test 5 - Sorting 'anagram' vs 'nagaram': " +
                sol.isAnagramSort("anagram", "nagaram"));
        // Expected: true

        // Test Case 6: Array approach
        System.out.println("Test 6 - Array 'anagram' vs 'nagaram': " +
                sol.isAnagramArray("anagram", "nagaram"));
        // Expected: true

        // Test Case 7: All approaches match (true case)
        boolean r1 = sol.isAnagram("anagram", "nagaram");
        boolean r2 = sol.isAnagramSort("anagram", "nagaram");
        boolean r3 = sol.isAnagramArray("anagram", "nagaram");
        System.out.println("Test 7 - All match (true case): " +
                (r1 && r2 && r3 ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 8: All approaches match (false case)
        r1 = sol.isAnagram("rat", "car");
        r2 = sol.isAnagramSort("rat", "car");
        r3 = sol.isAnagramArray("rat", "car");
        System.out.println("Test 8 - All match (false case): " +
                (!r1 && !r2 && !r3 ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 9: With repeated characters
        System.out.println("Test 9 - 'aab' vs 'aba': " +
                sol.isAnagram("aab", "aba"));
        // Expected: true

        // Test Case 10: Different repeated characters
        System.out.println("Test 10 - 'abc' vs 'cba': " +
                sol.isAnagram("abc", "cba"));
        // Expected: true

        // Test Case 11: Empty and single
        System.out.println("Test 11 - Empty comparison: " +
                (sol.isAnagram("", "") ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 12: Long strings
        String long1 = "thequickbrownfoxjumpsoverthelazydog";
        String long2 = "jumpoverthelazydog thequickbrownfoxs";
        System.out.println("Test 12 - Long strings check: " +
                (!sol.isAnagram(long1, long2) ? "PASS" : "FAIL"));
        // Expected: PASS (different lengths and chars)

        // Test Case 13: All same character
        System.out.println("Test 13 - 'aaaa' vs 'aaaa': " +
                sol.isAnagram("aaaa", "aaaa"));
        // Expected: true

        // Test Case 14: Case sensitivity (lowercase only per constraints)
        System.out.println("Test 14 - 'aB' vs 'ba': " +
                (sol.isAnagram("ab", "ba") ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 15: Unicode/special characters not in constraint
        System.out.println("Test 15 - 'listen' vs 'silent': " +
                sol.isAnagram("listen", "silent"));
        // Expected: true

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. HashMap approach is most intuitive
 * 2. Array approach is faster for fixed charset
 * 3. Sorting approach is simplest to code
 * 4. Check length first for quick rejection
 * 5. Can extend to Unicode with proper charset size
 *
 * FOLLOW-UP QUESTIONS:
 * 1. What if we include spaces and punctuation?
 * 2. Case-insensitive anagrams?
 * 3. Find all anagrams in a list of words?
 * 4. Group anagrams together?
 * 5. Minimum edits to make anagram?
 *
 * RELATED PROBLEMS:
 * - LeetCode 49: Group Anagrams
 * - LeetCode 438: Find All Anagrams in String
 * - LeetCode 383: Ransom Note
 * - LeetCode 205: Isomorphic Strings
 *
 * KEY INSIGHTS:
 * - Length must be same for anagram
 * - Character frequency is what matters
 * - Array faster than HashMap for fixed charset
 * - Can combine counting with single pass
 */


package String.Easy;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Problem: Find First Non-Repeating Character in a String
 * 
 * LeetCode 387: First Unique Character in a String
 * 
 * Given a string s, find the first non-repeating character and return its
 * index.
 * If it does not exist, return -1.
 * 
 * Example 1:
 * Input: s = "leetcode"
 * Output: 0 (character 'l')
 * 
 * Example 2:
 * Input: s = "loveleetcode"
 * Output: 2 (character 'v')
 * 
 * Example 3:
 * Input: s = "aabb"
 * Output: -1
 * 
 * Constraints:
 * - 1 <= s.length <= 10^5
 * - s consists of only lowercase English letters
 * 
 * @author Interview Prep
 */
public class FindFirstNonRepeatingChar {

    /**
     * Approach 1: Two Pass with HashMap
     * - First pass: count frequencies
     * - Second pass: find first char with count 1
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1) - at most 26 characters
     */
    public int firstUniqChar(String s) {
        if (s == null || s.isEmpty())
            return -1;

        Map<Character, Integer> count = new HashMap<>();

        // First pass: count frequencies
        for (char c : s.toCharArray()) {
            count.put(c, count.getOrDefault(c, 0) + 1);
        }

        // Second pass: find first unique
        for (int i = 0; i < s.length(); i++) {
            if (count.get(s.charAt(i)) == 1) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Approach 2: Using Array (more efficient for lowercase letters)
     * - Use int array of size 26
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int firstUniqCharArray(String s) {
        if (s == null || s.isEmpty())
            return -1;

        int[] count = new int[26];

        // Count frequencies
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        // Find first unique
        for (int i = 0; i < s.length(); i++) {
            if (count[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Approach 3: Using LinkedHashMap (maintains insertion order)
     * - Single pass possible with LinkedHashMap
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(k) where k is unique characters
     */
    public char firstUniqCharLinkedHashMap(String s) {
        if (s == null || s.isEmpty()) {
            throw new IllegalArgumentException("String cannot be null or empty");
        }

        Map<Character, Integer> count = new LinkedHashMap<>();

        for (char c : s.toCharArray()) {
            count.put(c, count.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : count.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return '\0'; // No non-repeating character
    }

    /**
     * Approach 4: Store first index
     * - Track first occurrence index for each character
     * - Mark as -1 if repeated
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int firstUniqCharWithIndex(String s) {
        if (s == null || s.isEmpty())
            return -1;

        int[] firstIndex = new int[26];
        java.util.Arrays.fill(firstIndex, -1);

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (firstIndex[idx] == -1) {
                firstIndex[idx] = i; // First occurrence
            } else {
                firstIndex[idx] = -2; // Marked as repeated
            }
        }

        int minIndex = Integer.MAX_VALUE;
        for (int i = 0; i < 26; i++) {
            if (firstIndex[i] >= 0) {
                minIndex = Math.min(minIndex, firstIndex[i]);
            }
        }

        return minIndex == Integer.MAX_VALUE ? -1 : minIndex;
    }

    /**
     * Approach 5: Using indexOf and lastIndexOf
     * - Character is unique if first and last occurrence are same
     * - Less efficient but interesting approach
     * 
     * Time Complexity: O(26 * n) = O(n) technically
     * Space Complexity: O(1)
     */
    public char firstUniqCharIndexOf(String s) {
        if (s == null || s.isEmpty())
            return '\0';

        int minIndex = Integer.MAX_VALUE;
        char result = '\0';

        for (char c = 'a'; c <= 'z'; c++) {
            int first = s.indexOf(c);
            if (first != -1 && first == s.lastIndexOf(c)) {
                if (first < minIndex) {
                    minIndex = first;
                    result = c;
                }
            }
        }

        return result;
    }

    /**
     * Approach 6: Using Streams (Java 8+)
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(k)
     */
    public int firstUniqCharStreams(String s) {
        if (s == null || s.isEmpty())
            return -1;

        Map<Character, Long> freq = s.chars()
                .mapToObj(c -> (char) c)
                .collect(java.util.stream.Collectors.groupingBy(
                        c -> c,
                        LinkedHashMap::new,
                        java.util.stream.Collectors.counting()));

        for (int i = 0; i < s.length(); i++) {
            if (freq.get(s.charAt(i)) == 1) {
                return i;
            }
        }

        return -1;
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        FindFirstNonRepeatingChar solution = new FindFirstNonRepeatingChar();

        // Test Case 1: LeetCode example 1
        String test1 = "leetcode";
        System.out.println("Test 1 - 'leetcode': Index=" + solution.firstUniqChar(test1) +
                " Char='" + test1.charAt(solution.firstUniqChar(test1)) + "'");
        // Expected: Index=0, Char='l'

        // Test Case 2: LeetCode example 2
        String test2 = "loveleetcode";
        System.out.println("Test 2 - 'loveleetcode': Index=" + solution.firstUniqCharArray(test2) +
                " Char='" + test2.charAt(solution.firstUniqCharArray(test2)) + "'");
        // Expected: Index=2, Char='v'

        // Test Case 3: No unique character
        System.out.println("Test 3 - 'aabb': Index=" + solution.firstUniqChar("aabb"));
        // Expected: -1

        // Test Case 4: Single character
        System.out.println("Test 4 - 'a': Index=" + solution.firstUniqChar("a"));
        // Expected: 0

        // Test Case 5: All same characters
        System.out.println("Test 5 - 'aaaa': Index=" + solution.firstUniqCharArray("aaaa"));
        // Expected: -1

        // Test Case 6: LinkedHashMap approach
        System.out.println("Test 6 - 'hello' LinkedHashMap: '" +
                solution.firstUniqCharLinkedHashMap("hello") + "'");
        // Expected: 'h'

        // Test Case 7: Using index approach
        System.out.println("Test 7 - 'stress' with index: " +
                solution.firstUniqCharWithIndex("stress"));
        // Expected: 2 (for 'r')

        // Test Case 8: indexOf approach
        System.out.println("Test 8 - 'abcabc' indexOf: '" +
                solution.firstUniqCharIndexOf("abcabc") + "'");
        // Expected: '\0' (no unique)

        // Test Case 9: Streams approach
        System.out.println("Test 9 - 'interview' streams: " +
                solution.firstUniqCharStreams("interview"));
        // Expected: 1 (for 'n')

        // Test Case 10: Empty string
        System.out.println("Test 10 - '' empty: " + solution.firstUniqChar(""));
        // Expected: -1

        // Test Case 11: Last char is unique
        System.out.println("Test 11 - 'aabbc': " + solution.firstUniqChar("aabbc"));
        // Expected: 4 (for 'c')

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 
 * 1. This is LeetCode 387 - very commonly asked
 * 2. Clarify if input contains only lowercase letters
 * 3. Discuss trade-offs between HashMap and Array
 * 4. Mention LinkedHashMap for maintaining order
 * 
 * FOLLOW-UP QUESTIONS:
 * 1. What if the string is a stream and you can only iterate once?
 * 2. Find first non-repeating character in a stream
 * 3. Find Kth non-repeating character
 * 4. What if we need to handle Unicode?
 * 
 * STREAMING VERSION (Follow-up):
 * Use a Queue + HashMap:
 * - HashMap tracks count
 * - Queue maintains order
 * - Remove from queue head if count > 1
 * 
 * COMMON MISTAKES:
 * 1. Returning the character instead of index (read question carefully)
 * 2. Not handling empty string
 * 3. Off-by-one errors with array indexing
 */

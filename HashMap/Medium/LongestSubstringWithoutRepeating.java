package HashMap.Medium;

import java.util.*;

/**
 * Problem: Longest Substring Without Repeating Characters - LeetCode 3
 *
 * Given a string s, find the length of the longest substring without repeating characters.
 *
 * Example 1:
 * Input: s = "abcabcbb"
 * Output: 3
 * Explanation: The answer is "abc", with the length of 3.
 *
 * Example 2:
 * Input: s = "bbbbb"
 * Output: 1
 * Explanation: The answer is "b", with the length of 1.
 *
 * Example 3:
 * Input: s = "pwwkew"
 * Output: 3
 * Explanation: The answer is "wke", with the length of 3.
 *
 * Constraints:
 * - 0 <= s.length <= 5 * 10^4
 * - s consists of English letters, digits, symbols and spaces.
 *
 * @author Interview Prep
 */
public class LongestSubstringWithoutRepeating {

    /**
     * Approach: Sliding Window with HashMap (Optimal)
     * - Use HashMap to store character and its index
     * - Maintain left and right pointers
     * - When duplicate found, move left pointer
     * - Track maximum length
     *
     * Time Complexity: O(n)
     * Space Complexity: O(min(m, n)) where m is character set size
     */
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0)
            return 0;

        Map<Character, Integer> map = new HashMap<>();
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            // If character already in window, move left pointer
            if (map.containsKey(c)) {
                left = Math.max(left, map.get(c) + 1);
            }

            // Update character index
            map.put(c, right);

            // Update max length
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    /**
     * Approach 2: Using HashSet
     * - Simpler but slightly less efficient
     *
     * Time Complexity: O(n)
     * Space Complexity: O(min(m, n))
     */
    public int lengthOfLongestSubstringSet(String s) {
        if (s == null || s.length() == 0)
            return 0;

        Set<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(s.charAt(right));
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        LongestSubstringWithoutRepeating solution = new LongestSubstringWithoutRepeating();

        // Test Case 1
        System.out.println("Test 1: " + solution.lengthOfLongestSubstring("abcabcbb")); // 3

        // Test Case 2
        System.out.println("Test 2: " + solution.lengthOfLongestSubstring("bbbbb")); // 1

        // Test Case 3
        System.out.println("Test 3: " + solution.lengthOfLongestSubstring("pwwkew")); // 3

        // Test Case 4
        System.out.println("Test 4: " + solution.lengthOfLongestSubstring("")); // 0

        // Test Case 5
        System.out.println("Test 5: " + solution.lengthOfLongestSubstring("au")); // 2
    }
}


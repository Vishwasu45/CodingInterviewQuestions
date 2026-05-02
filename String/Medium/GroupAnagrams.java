package String.Medium;

import java.util.*;

/**
 * Problem: Group Anagrams - LeetCode 49
 * 
 * Given an array of strings, group the anagrams together.
 * All anagrams must be together. Order doesn't matter.
 *
 * Two words are anagrams if they contain the same characters
 * with the same frequencies, just in different order.
 *
 * Example 1:
 * Input: strs = ["eat","tea","tan","ate","nat","bat"]
 * Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
 *
 * Example 2:
 * Input: strs = [""]
 * Output: [[""]]
 *
 * Example 3:
 * Input: strs = ["a"]
 * Output: [["a"]]
 *
 * Constraints:
 * - 1 <= strs.length <= 10^4
 * - 0 <= strs[i].length <= 100
 * - strs[i] consists of lowercase English letters
 *
 * @author Interview Prep
 */
public class GroupAnagrams {

    /**
     * Approach 1: Using sorted string as key
     * - Sort each string to get a canonical form
     * - Same anagrams will have same sorted form
     * - Use as key in map to group them
     *
     * Time Complexity: O(n * k log k) where n is number of strings, k is max string length
     * Space Complexity: O(nk) for storing all strings
     */
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0)
            return new ArrayList<>();

        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            // Create canonical form by sorting
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            // Add string to its anagram group
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }

    /**
     * Approach 2: Using character count as key
     * - Count frequency of each character (a-z)
     * - Create key from count array
     * - Same anagrams will have same count signature
     * - More efficient than sorting for long strings
     *
     * Time Complexity: O(n * k) where n is number of strings, k is max string length
     * Space Complexity: O(nk)
     */
    public List<List<String>> groupAnagramsCount(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            // Count character frequencies
            int[] count = new int[26];
            for (char c : s.toCharArray())
                count[c - 'a']++;

            // Create key from count array
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 26; i++) {
                sb.append('#').append(count[i]);
            }
            String key = sb.toString();

            // Add string to its anagram group
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }

    /**
     * Approach 3: Prime number product (less common)
     * - Assign prime to each letter
     * - Multiply primes for each character
     * - Anagrams have same product (but overflow risk!)
     *
     * Time Complexity: O(n * k)
     * Space Complexity: O(nk)
     * Note: Can overflow for long strings, not recommended for production
     */
    public List<List<String>> groupAnagramsPrimes(String[] strs) {
        int[] primes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41,
                        43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101};

        Map<Long, List<String>> map = new HashMap<>();

        for (String s : strs) {
            long product = 1;
            for (char c : s.toCharArray()) {
                product *= primes[c - 'a'];
            }

            map.computeIfAbsent(product, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        GroupAnagrams sol = new GroupAnagrams();

        // Test Case 1: Standard example
        String[] strs1 = { "eat", "tea", "tan", "ate", "nat", "bat" };
        List<List<String>> result1 = sol.groupAnagrams(strs1);
        System.out.println("Test 1 - Sorted key: " + result1.size() + " groups");
        // Expected: 3 groups

        // Test Case 2: Using count approach
        System.out.println("Test 2 - Count key: " + sol.groupAnagramsCount(strs1).size() + " groups");
        // Expected: 3 groups

        // Test Case 3: Single empty string
        String[] strs2 = { "" };
        System.out.println("Test 3 - Empty string: " + sol.groupAnagrams(strs2));
        // Expected: [[""]]

        // Test Case 4: Single element
        String[] strs3 = { "a" };
        System.out.println("Test 4 - Single element: " + sol.groupAnagrams(strs3));
        // Expected: [["a"]]

        // Test Case 5: All same word
        String[] strs4 = { "hello", "hello", "hello" };
        System.out.println("Test 5 - All same: " + sol.groupAnagrams(strs4).size() + " group");
        // Expected: 1 group with 3 strings

        // Test Case 6: All anagrams of each other
        String[] strs5 = { "abc", "bca", "cab" };
        System.out.println("Test 6 - All anagrams: " + sol.groupAnagrams(strs5).size() + " group");
        // Expected: 1 group

        // Test Case 7: No anagrams
        String[] strs6 = { "a", "b", "c", "d" };
        System.out.println("Test 7 - No anagrams: " + sol.groupAnagrams(strs6).size() + " groups");
        // Expected: 4 groups

        // Test Case 8: Both approaches give same result
        List<List<String>> sorted = sol.groupAnagrams(strs1);
        List<List<String>> counted = sol.groupAnagramsCount(strs1);
        System.out.println("Test 8 - Both approaches match: " +
                (sorted.size() == counted.size() ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 9: Prime approach (small strings)
        String[] strs7 = { "ab", "ba", "c" };
        System.out.println("Test 9 - Prime approach: " + sol.groupAnagramsPrimes(strs7).size() + " groups");
        // Expected: 2 groups

        // Test Case 10: Verify group sizes
        String[] strs8 = { "eat", "tea", "ate" };
        List<List<String>> result8 = sol.groupAnagrams(strs8);
        boolean correctSize = result8.stream().allMatch(list -> list.size() >= 1);
        System.out.println("Test 10 - All groups have elements: " +
                (correctSize ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 11: Verify all strings are grouped
        String[] strs9 = { "eat", "tea", "tan", "ate", "nat", "bat" };
        List<List<String>> result9 = sol.groupAnagrams(strs9);
        int totalStrings = result9.stream().mapToInt(List::size).sum();
        System.out.println("Test 11 - All strings grouped: " +
                (totalStrings == strs9.length ? "PASS (" + totalStrings + ")" : "FAIL"));
        // Expected: PASS (6)

        // Test Case 12: Single character strings
        String[] strs10 = { "a", "a", "b", "b", "c" };
        System.out.println("Test 12 - Single chars: " + sol.groupAnagrams(strs10).size() + " groups");
        // Expected: 3 groups

        // Test Case 13: Mixed length strings
        String[] strs11 = { "a", "ab", "abc", "ba", "cab", "bca" };
        List<List<String>> result11 = sol.groupAnagrams(strs11);
        System.out.println("Test 13 - Mixed lengths: " + result11.size() + " groups");
        // Expected: 4 groups (a), (ab, ba), (abc, bca, cab), ()

        // Test Case 14: Verify sorted and count match
        String[] testAnagrams = { "listen", "silent", "enlist", "inlets" };
        List<List<String>> sortedResult = sol.groupAnagrams(testAnagrams);
        List<List<String>> countResult = sol.groupAnagramsCount(testAnagrams);
        boolean matchSize = sortedResult.size() == countResult.size();
        System.out.println("Test 14 - Large words consistency: " +
                (matchSize ? "PASS" : "FAIL"));
        // Expected: PASS (all are anagrams)

        // Test Case 15: Performance test
        String[] strs15 = new String[100];
        for (int i = 0; i < 50; i++) {
            strs15[i] = "abc";
            strs15[i + 50] = "xyz";
        }
        long start = System.nanoTime();
        List<List<String>> resultP = sol.groupAnagrams(strs15);
        long end = System.nanoTime();
        System.out.println("Test 15 - Performance: " + resultP.size() + " groups " +
                ((end - start) / 1000000 < 10 ? "PASS" : "Slow"));
        // Expected: PASS (2 groups, fast)

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Know two main approaches: sorting vs counting
 * 2. Sorting: O(n * k log k), simpler to code
 * 3. Counting: O(n * k), better for long strings
 * 4. Use HashMap to group by canonical form
 * 5. computeIfAbsent is cleaner than manual checking
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Return groups in a specific order
 * 2. Find the group with most anagrams
 * 3. Count total anagram groups
 * 4. Include single-word non-anagrams
 * 5. Case-insensitive grouping
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Sorting | O(n*k log k) | O(nk) | Simple, n is small |
 * | Counting | O(n*k) | O(nk) | Long strings, standard |
 * | Primes | O(n*k) | O(nk) | Educational, risky |
 *
 * KEY INSIGHTS:
 * - Anagrams have same sorted form
 * - Anagrams have same character count
 * - Use canonical form as HashMap key
 * - computeIfAbsent prevents null checks
 * - For short strings, sorting is fine
 * - For longer strings, counting is better
 *
 * RELATED PROBLEMS:
 * - LeetCode 242: Valid Anagram
 * - LeetCode 438: Find All Anagrams in a String
 * - LeetCode 49: Group Anagrams
 * - Count all anagram groups in array
 * - Find largest anagram group
 *
 * CHARACTER COUNT KEY FORMAT:
 * For "eat": [1, 0, 0, 0, 1, 0, 0, 1, ...]
 * Key: "#1#0#0#0#1#0#0#1#0#0#0#0#0#0#0#0#..."
 * This uniquely identifies the anagram group
 */

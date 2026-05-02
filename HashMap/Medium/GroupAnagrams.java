package HashMap.Medium;

import java.util.*;

/**
 * Problem: Group Anagrams - LeetCode 49
 *
 * Given an array of strings strs, group the anagrams together.
 * You can return the answer in any order.
 *
 * An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase,
 * typically using all the original letters exactly once.
 *
 * Example 1:
 * Input: strs = ["eat", "tea", "ate", "eat", "eta", "ae", "e"]
 * Output: [["bat"], ["nat"], ["tan"]] (order may vary)
 *
 * Example 2:
 * Input: strs = [""]
 * Output: [[""]]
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
     * Approach 1: Sort and Group (Optimal)
     * - Sort each string to get canonical form
     * - Group strings with same sorted form
     * - Two anagrams will have same sorted form
     *
     * Time Complexity: O(n * k log k) where k is max length
     * Space Complexity: O(n * k)
     */
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0)
            return new ArrayList<>();

        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);

            map.putIfAbsent(sorted, new ArrayList<>());
            map.get(sorted).add(str);
        }

        return new ArrayList<>(map.values());
    }

    /**
     * Approach 2: Character Count (Alternative)
     * - Count character frequencies
     * - Use frequency as key
     *
     * Time Complexity: O(n * k) where k is max length
     * Space Complexity: O(n * k)
     */
    public List<List<String>> groupAnagramsCount(String[] strs) {
        if (strs == null || strs.length == 0)
            return new ArrayList<>();

        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            int[] count = new int[26];
            for (char c : str.toCharArray()) {
                count[c - 'a']++;
            }

            StringBuilder sb = new StringBuilder();
            for (int c : count) {
                sb.append(c).append("#");
            }
            String key = sb.toString();

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(str);
        }

        return new ArrayList<>(map.values());
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        GroupAnagrams solution = new GroupAnagrams();

        // Test Case 1
        String[] strs1 = { "eat", "tea", "ate", "eat", "eta", "ae", "e" };
        System.out.println("Test 1: " + solution.groupAnagrams(strs1));

        // Test Case 2
        String[] strs2 = { "" };
        System.out.println("Test 2: " + solution.groupAnagrams(strs2));

        // Test Case 3
        String[] strs3 = { "a" };
        System.out.println("Test 3: " + solution.groupAnagrams(strs3));
    }
}


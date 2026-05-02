package String.Easy;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Count Occurrences of Each Character in a String
 * 
 * Given a string, count the frequency of each character.
 * 
 * Example 1:
 * Input: "hello"
 * Output: {h=1, e=1, l=2, o=1}
 * 
 * Example 2:
 * Input: "programming"
 * Output: {p=1, r=2, o=1, g=2, a=1, m=2, i=1, n=1}
 * 
 * @author Interview Prep
 */
public class CountCharacterOccurrences {

    /**
     * Approach 1: Using HashMap
     * - Most versatile, works for any character
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(k) where k is unique characters
     */
    public Map<Character, Integer> countUsingHashMap(String s) {
        Map<Character, Integer> frequencyMap = new HashMap<>();

        if (s == null || s.isEmpty()) {
            return frequencyMap;
        }

        for (char c : s.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        return frequencyMap;
    }

    /**
     * Approach 2: Using int array (for lowercase a-z only)
     * - More efficient for limited character set
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1) - fixed array size 26
     */
    public int[] countUsingArray(String s) {
        int[] frequency = new int[26];

        if (s == null)
            return frequency;

        for (char c : s.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                frequency[c - 'a']++;
            }
        }

        return frequency;
    }

    /**
     * Approach 3: Using int array for all ASCII characters
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1) - fixed array size 256
     */
    public int[] countAllASCII(String s) {
        int[] frequency = new int[256];

        if (s == null)
            return frequency;

        for (char c : s.toCharArray()) {
            frequency[c]++;
        }

        return frequency;
    }

    /**
     * Approach 4: Using Java 8 Streams
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(k)
     */
    public Map<Character, Long> countUsingStreams(String s) {
        if (s == null || s.isEmpty()) {
            return new HashMap<>();
        }

        return s.chars()
                .mapToObj(c -> (char) c)
                .collect(java.util.stream.Collectors.groupingBy(
                        c -> c,
                        java.util.stream.Collectors.counting()));
    }

    /**
     * Approach 5: Count specific character only
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int countSpecificChar(String s, char target) {
        if (s == null)
            return 0;

        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == target)
                count++;
        }
        return count;
    }

    /**
     * Approach 6: Using String methods
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int countUsingReplace(String s, char target) {
        if (s == null)
            return 0;
        return s.length() - s.replace(String.valueOf(target), "").length();
    }

    /**
     * Approach 7: Find character with maximum frequency
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(k)
     */
    public char findMaxFrequencyChar(String s) {
        if (s == null || s.isEmpty()) {
            throw new IllegalArgumentException("String cannot be null or empty");
        }

        Map<Character, Integer> frequency = countUsingHashMap(s);

        char maxChar = s.charAt(0);
        int maxCount = 0;

        for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxChar = entry.getKey();
            }
        }

        return maxChar;
    }

    /**
     * Approach 8: Print frequency in sorted order
     * 
     * Time Complexity: O(n + k log k) where k is unique chars
     * Space Complexity: O(k)
     */
    public void printSortedFrequency(String s) {
        if (s == null || s.isEmpty())
            return;

        Map<Character, Integer> frequency = new java.util.TreeMap<>();

        for (char c : s.toCharArray()) {
            frequency.put(c, frequency.getOrDefault(c, 0) + 1);
        }

        System.out.println("Sorted Frequency:");
        for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
            System.out.println("'" + entry.getKey() + "' : " + entry.getValue());
        }
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        CountCharacterOccurrences solution = new CountCharacterOccurrences();

        // Test Case 1: Normal string with HashMap
        System.out.println("Test 1 - 'hello': " + solution.countUsingHashMap("hello"));
        // Expected: {h=1, e=1, l=2, o=1}

        // Test Case 2: Using array for lowercase
        int[] freq = solution.countUsingArray("programming");
        System.out.print("Test 2 - 'programming' array: ");
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                System.out.print((char) ('a' + i) + "=" + freq[i] + " ");
            }
        }
        System.out.println();
        // Expected: a=1 g=2 i=1 m=2 n=1 o=1 p=1 r=2

        // Test Case 3: Using Streams
        System.out.println("Test 3 - Streams 'aabbcc': " + solution.countUsingStreams("aabbcc"));
        // Expected: {a=2, b=2, c=2}

        // Test Case 4: Count specific char
        System.out.println("Test 4 - Count 'l' in 'hello': " + solution.countSpecificChar("hello", 'l'));
        // Expected: 2

        // Test Case 5: Using replace method
        System.out.println("Test 5 - Replace count 's' in 'mississippi': " +
                solution.countUsingReplace("mississippi", 's'));
        // Expected: 4

        // Test Case 6: Find max frequency char
        System.out.println("Test 6 - Max freq char in 'aabbbc': " + solution.findMaxFrequencyChar("aabbbc"));
        // Expected: b

        // Test Case 7: Empty string
        System.out.println("Test 7 - Empty: " + solution.countUsingHashMap(""));
        // Expected: {}

        // Test Case 8: Single character
        System.out.println("Test 8 - 'a': " + solution.countUsingHashMap("a"));
        // Expected: {a=1}

        // Test Case 9: With spaces and special chars
        System.out.println("Test 9 - 'a b!c': " + solution.countUsingHashMap("a b!c"));
        // Expected: {a=1, =1, b=1, !=1, c=1}

        // Test Case 10: Sorted frequency
        System.out.println("\nTest 10 - Sorted frequency for 'banana':");
        solution.printSortedFrequency("banana");
        // Expected: 'a' : 3, 'b' : 1, 'n' : 2

        // Test Case 11: Case sensitivity
        System.out.println("\nTest 11 - Case sensitive 'AaA': " + solution.countUsingHashMap("AaA"));
        // Expected: {A=2, a=1}

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 
 * 1. Ask about case sensitivity
 * 2. Ask about character set (ASCII, Unicode, only letters?)
 * 3. Discuss HashMap vs Array trade-offs
 * 
 * FOLLOW-UP QUESTIONS:
 * 1. Find first unique character in a string (LeetCode 387)
 * 2. Sort string by character frequency
 * 3. Find top K frequent characters
 * 4. Check if two strings have same character frequencies
 * 
 * COMMON MISTAKES:
 * 1. Not considering case sensitivity
 * 2. Not handling spaces and special characters
 * 3. Array index out of bounds for non-ASCII chars
 */

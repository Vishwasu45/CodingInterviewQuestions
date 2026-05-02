package String.Easy;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Problem: Remove Duplicate Characters from a String
 * 
 * Given a string, remove duplicate characters while maintaining the order
 * of first occurrence.
 * 
 * Example 1:
 * Input: "programming"
 * Output: "progamin"
 * 
 * Example 2:
 * Input: "abcabc"
 * Output: "abc"
 * 
 * @author Interview Prep
 */
public class RemoveDuplicateCharacters {

    /**
     * Approach 1: Using LinkedHashSet
     * - Maintains insertion order
     * - Automatically handles duplicates
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(k) where k is unique characters
     */
    public String removeDuplicatesLinkedHashSet(String s) {
        if (s == null || s.length() <= 1)
            return s;

        Set<Character> seen = new LinkedHashSet<>();

        for (char c : s.toCharArray()) {
            seen.add(c);
        }

        StringBuilder result = new StringBuilder();
        for (char c : seen) {
            result.append(c);
        }

        return result.toString();
    }

    /**
     * Approach 2: Using Boolean Array (for lowercase a-z)
     * - More memory efficient for limited character set
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1) - fixed 26 size
     */
    public String removeDuplicatesArray(String s) {
        if (s == null || s.length() <= 1)
            return s;

        boolean[] seen = new boolean[26];
        StringBuilder result = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                if (!seen[c - 'a']) {
                    seen[c - 'a'] = true;
                    result.append(c);
                }
            } else {
                result.append(c); // Keep non-lowercase as-is
            }
        }

        return result.toString();
    }

    /**
     * Approach 3: Using indexOf (No extra space conceptually)
     * - Check if character already appeared before current position
     * 
     * Time Complexity: O(n²)
     * Space Complexity: O(n) for StringBuilder
     */
    public String removeDuplicatesIndexOf(String s) {
        if (s == null || s.length() <= 1)
            return s;

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (s.indexOf(c) == i) {
                result.append(c);
            }
        }

        return result.toString();
    }

    /**
     * Approach 4: Using Java 8 Streams
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(k)
     */
    public String removeDuplicatesStreams(String s) {
        if (s == null)
            return null;

        return s.chars()
                .distinct()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
    }

    /**
     * Approach 5: Using Bit Manipulation (for a-z only)
     * - Use int as 26-bit flag
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1) - just one int variable
     */
    public String removeDuplicatesBitwise(String s) {
        if (s == null || s.length() <= 1)
            return s;

        int checker = 0;
        StringBuilder result = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                int bitPosition = c - 'a';
                if ((checker & (1 << bitPosition)) == 0) {
                    checker |= (1 << bitPosition);
                    result.append(c);
                }
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }

    /**
     * Approach 6: Case-insensitive duplicate removal
     * - Treats 'A' and 'a' as same
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(k)
     */
    public String removeDuplicatesCaseInsensitive(String s) {
        if (s == null || s.length() <= 1)
            return s;

        Set<Character> seen = new LinkedHashSet<>();
        StringBuilder result = new StringBuilder();

        for (char c : s.toCharArray()) {
            char lowerC = Character.toLowerCase(c);
            if (!seen.contains(lowerC)) {
                seen.add(lowerC);
                result.append(c); // Preserve original case
            }
        }

        return result.toString();
    }

    /**
     * Approach 7: Remove only adjacent duplicates
     * - Different problem variant
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String removeAdjacentDuplicates(String s) {
        if (s == null || s.length() <= 1)
            return s;

        StringBuilder result = new StringBuilder();
        result.append(s.charAt(0));

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt(i - 1)) {
                result.append(s.charAt(i));
            }
        }

        return result.toString();
    }

    /**
     * Approach 8: Remove all adjacent duplicates (LeetCode 1047 style)
     * - Like matching parentheses, remove pairs
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String removeAllAdjacentDuplicates(String s) {
        if (s == null || s.length() <= 1)
            return s;

        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (stack.length() > 0 && stack.charAt(stack.length() - 1) == c) {
                stack.deleteCharAt(stack.length() - 1);
            } else {
                stack.append(c);
            }
        }

        return stack.toString();
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        RemoveDuplicateCharacters solution = new RemoveDuplicateCharacters();

        // Test Case 1: LinkedHashSet
        System.out.println("Test 1 - 'programming': " +
                solution.removeDuplicatesLinkedHashSet("programming"));
        // Expected: "progamin"

        // Test Case 2: Array approach
        System.out.println("Test 2 - 'abcabc': " +
                solution.removeDuplicatesArray("abcabc"));
        // Expected: "abc"

        // Test Case 3: indexOf approach
        System.out.println("Test 3 - 'hello': " +
                solution.removeDuplicatesIndexOf("hello"));
        // Expected: "helo"

        // Test Case 4: Streams
        System.out.println("Test 4 - 'aabbcc': " +
                solution.removeDuplicatesStreams("aabbcc"));
        // Expected: "abc"

        // Test Case 5: Bitwise
        System.out.println("Test 5 - 'mississippi': " +
                solution.removeDuplicatesBitwise("mississippi"));
        // Expected: "misp"

        // Test Case 6: Case insensitive
        System.out.println("Test 6 - 'AaBbCc': " +
                solution.removeDuplicatesCaseInsensitive("AaBbCc"));
        // Expected: "AbC" (preserves first occurrence case)

        // Test Case 7: Adjacent duplicates only
        System.out.println("Test 7 - 'aabbccabc': " +
                solution.removeAdjacentDuplicates("aabbccabc"));
        // Expected: "abcabc"

        // Test Case 8: Remove all adjacent (like pairs)
        System.out.println("Test 8 - 'abbaca': " +
                solution.removeAllAdjacentDuplicates("abbaca"));
        // Expected: "ca"

        // Test Case 9: Empty string
        System.out.println("Test 9 - '': " +
                solution.removeDuplicatesLinkedHashSet(""));
        // Expected: ""

        // Test Case 10: Single character
        System.out.println("Test 10 - 'a': " +
                solution.removeDuplicatesArray("a"));
        // Expected: "a"

        // Test Case 11: All same characters
        System.out.println("Test 11 - 'aaaa': " +
                solution.removeDuplicatesLinkedHashSet("aaaa"));
        // Expected: "a"

        // Test Case 12: With spaces
        System.out.println("Test 12 - 'a b a b': " +
                solution.removeDuplicatesLinkedHashSet("a b a b"));
        // Expected: "a b"

        // Test Case 13: Null handling
        System.out.println("Test 13 - null: " +
                solution.removeDuplicatesLinkedHashSet(null));
        // Expected: null

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 
 * 1. Clarify: Remove ALL duplicates or keep first occurrence?
 * 2. Clarify: Case sensitive or insensitive?
 * 3. Ask about character set (affects space complexity)
 * 4. Know the difference between removing all vs adjacent duplicates
 * 
 * FOLLOW-UP QUESTIONS:
 * 1. Remove duplicates such that each char appears at most K times
 * 2. Remove duplicate letters to get lexicographically smallest (LeetCode 316)
 * 3. Remove all adjacent duplicates II (k occurrences) - LeetCode 1209
 * 
 * COMMON MISTAKES:
 * 1. Not maintaining order of first occurrence
 * 2. Confusing "remove duplicates" with "remove adjacent duplicates"
 * 3. Not handling case sensitivity
 */

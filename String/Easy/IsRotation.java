package String.Easy;

/**
 * Problem: Check if One String is a Rotation of Another
 * 
 * Given two strings s1 and s2, check if s2 is a rotation of s1.
 * 
 * Example 1:
 * Input: s1 = "waterbottle", s2 = "erbottlewat"
 * Output: true
 * 
 * Example 2:
 * Input: s1 = "abcde", s2 = "abced"
 * Output: false
 * 
 * Classic interview problem from "Cracking the Coding Interview"
 * 
 * @author Interview Prep
 */
public class IsRotation {

    /**
     * Approach 1: Concatenation Trick (Optimal)
     * - If s2 is a rotation of s1, then s2 will be a substring of s1+s1
     * - Example: "erbottlewat" is in "waterbottlewaterbottle"
     * 
     * Time Complexity: O(n) - depends on contains() implementation
     * Space Complexity: O(n) - for concatenated string
     */
    public boolean isRotation(String s1, String s2) {
        if (s1 == null || s2 == null)
            return false;
        if (s1.length() != s2.length())
            return false;
        if (s1.isEmpty())
            return true;

        String concatenated = s1 + s1;
        return concatenated.contains(s2);
    }

    /**
     * Approach 2: Using indexOf (same as above, more explicit)
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public boolean isRotationIndexOf(String s1, String s2) {
        if (s1 == null || s2 == null)
            return false;
        if (s1.length() != s2.length())
            return false;
        if (s1.isEmpty())
            return true;

        return (s1 + s1).indexOf(s2) != -1;
    }

    /**
     * Approach 3: Manual Rotation Check
     * - Try all rotation points
     * - Less efficient but shows understanding
     * 
     * Time Complexity: O(n²)
     * Space Complexity: O(n)
     */
    public boolean isRotationManual(String s1, String s2) {
        if (s1 == null || s2 == null)
            return false;
        if (s1.length() != s2.length())
            return false;
        if (s1.isEmpty())
            return true;

        int n = s1.length();

        // Try each rotation point
        for (int i = 0; i < n; i++) {
            String rotated = s1.substring(i) + s1.substring(0, i);
            if (rotated.equals(s2)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Approach 4: Find rotation point and verify
     * - Find where s2 starts in s1
     * - Verify the rotation
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public boolean isRotationOptimal(String s1, String s2) {
        if (s1 == null || s2 == null)
            return false;
        if (s1.length() != s2.length())
            return false;
        if (s1.isEmpty())
            return true;

        int n = s1.length();

        // Find the first character of s2 in s1
        for (int start = 0; start < n; start++) {
            if (s1.charAt(start) == s2.charAt(0)) {
                // Check if this is the rotation point
                boolean isValid = true;
                for (int j = 0; j < n && isValid; j++) {
                    if (s1.charAt((start + j) % n) != s2.charAt(j)) {
                        isValid = false;
                    }
                }
                if (isValid)
                    return true;
            }
        }

        return false;
    }

    /**
     * Approach 5: Using KMP for substring search (Interview deep-dive)
     * - More efficient substring search
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public boolean isRotationKMP(String s1, String s2) {
        if (s1 == null || s2 == null)
            return false;
        if (s1.length() != s2.length())
            return false;
        if (s1.isEmpty())
            return true;

        String text = s1 + s1;
        return kmpSearch(text, s2);
    }

    private boolean kmpSearch(String text, String pattern) {
        int[] lps = computeLPS(pattern);
        int i = 0, j = 0;

        while (i < text.length()) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
                if (j == pattern.length()) {
                    return true;
                }
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }

        return false;
    }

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

    /**
     * Approach 6: Get rotation offset
     * - Returns the rotation offset if rotation exists
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int getRotationOffset(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) {
            return -1;
        }
        if (s1.isEmpty())
            return 0;

        String concatenated = s1 + s1;
        int offset = concatenated.indexOf(s2);

        return offset != -1 ? offset : -1;
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        IsRotation solution = new IsRotation();

        // Test Case 1: Valid rotation
        System.out.println("Test 1 - 'waterbottle', 'erbottlewat': " +
                solution.isRotation("waterbottle", "erbottlewat"));
        // Expected: true

        // Test Case 2: Not a rotation
        System.out.println("Test 2 - 'abcde', 'abced': " +
                solution.isRotation("abcde", "abced"));
        // Expected: false

        // Test Case 3: Same string
        System.out.println("Test 3 - 'hello', 'hello': " +
                solution.isRotationIndexOf("hello", "hello"));
        // Expected: true

        // Test Case 4: Different lengths
        System.out.println("Test 4 - 'abc', 'abcd': " +
                solution.isRotation("abc", "abcd"));
        // Expected: false

        // Test Case 5: Empty strings
        System.out.println("Test 5 - '', '': " +
                solution.isRotation("", ""));
        // Expected: true

        // Test Case 6: Single character
        System.out.println("Test 6 - 'a', 'a': " +
                solution.isRotationManual("a", "a"));
        // Expected: true

        // Test Case 7: Rotation by one
        System.out.println("Test 7 - 'abcd', 'dabc': " +
                solution.isRotationOptimal("abcd", "dabc"));
        // Expected: true

        // Test Case 8: Using KMP
        System.out.println("Test 8 - 'rotation', 'tationro': " +
                solution.isRotationKMP("rotation", "tationro"));
        // Expected: true

        // Test Case 9: Get rotation offset
        int offset = solution.getRotationOffset("waterbottle", "erbottlewat");
        System.out.println("Test 9 - Rotation offset: " + offset);
        // Expected: 3

        // Test Case 10: Null handling
        System.out.println("Test 10 - null, 'abc': " +
                solution.isRotation(null, "abc"));
        // Expected: false

        // Test Case 11: Repeated characters
        System.out.println("Test 11 - 'aaab', 'aaba': " +
                solution.isRotation("aaab", "aaba"));
        // Expected: true

        // Test Case 12: All same characters
        System.out.println("Test 12 - 'aaaa', 'aaaa': " +
                solution.isRotation("aaaa", "aaaa"));
        // Expected: true

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 
 * 1. The concatenation trick is the key insight interviewers want to see
 * 2. This is a classic CTCI (Cracking the Coding Interview) problem
 * 3. Explain why s1+s1 contains all rotations
 * 4. Discuss time complexity of contains() method
 * 
 * FOLLOW-UP QUESTIONS:
 * 1. What if you can only use isSubstring once? (This is already one call)
 * 2. Find the minimum number of rotations to match
 * 3. Find lexicographically smallest rotation
 * 4. Rotate string by K positions
 * 
 * WHY CONCATENATION WORKS:
 * If s1 = "waterbottle", then s1+s1 = "waterbottlewaterbottle"
 * All rotations are substrings:
 * - "waterbottle" (rotation by 0)
 * - "aterbottlew" (rotation by 1)
 * - ...
 * - "erbottlewat" (rotation by 3)
 * - ...
 * 
 * COMMON MISTAKES:
 * 1. Forgetting to check lengths first
 * 2. Not handling empty strings
 * 3. Using O(n²) approach when O(n) exists
 */

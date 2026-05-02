package String.Easy;

/**
 * Problem: Swap Cases in a String (uppercase <-> lowercase)
 *
 * Given a string, convert all uppercase letters to lowercase and
 * all lowercase letters to uppercase. Non-alphabetic characters remain unchanged.
 *
 * Example 1:
 * Input: "Hello World"
 * Output: "hELLO wORLD"
 *
 * Example 2:
 * Input: "Java"
 * Output: "jAVA"
 *
 * Example 3:
 * Input: "123ABC"
 * Output: "123abc"
 *
 * Constraints:
 * - 0 <= s.length <= 10^5
 * - s consists of letters, digits, and special characters
 *
 * @author Interview Prep
 */
public class SwapCases {

    /**
     * Approach 1: Using Character methods (isUpperCase, toLowerCase, toUpperCase)
     * - Clear and readable
     * - Handles all Unicode characters
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for new string
     */
    public String swapCase(String s) {
        if (s == null)
            return null;

        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) {
                result.append(Character.toLowerCase(c));
            } else if (Character.isLowerCase(c)) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    /**
     * Approach 2: Using XOR bitwise operation
     * - ASCII difference between uppercase and lowercase is 32
     * - XOR with 32 toggles the case
     * - More efficient but less readable
     * - Only works for ASCII letters (a-z, A-Z)
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String swapCaseXOR(String s) {
        if (s == null)
            return null;

        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            if (Character.isLetter(chars[i])) {
                chars[i] ^= 32; // Toggle case bit
            }
        }
        return new String(chars);
    }

    /**
     * Approach 3: Using ternary operator (functional style)
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String swapCaseFunctional(String s) {
        if (s == null)
            return null;

        StringBuilder result = new StringBuilder();
        s.chars().forEach(c -> {
            if (Character.isUpperCase(c)) {
                result.append(Character.toLowerCase(c));
            } else if (Character.isLowerCase(c)) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append((char) c);
            }
        });
        return result.toString();
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        SwapCases sol = new SwapCases();

        // Test Case 1: Mixed case
        System.out.println("Test 1 - 'Hello World': " + sol.swapCase("Hello World"));
        // Expected: "hELLO wORLD"

        // Test Case 2: XOR approach
        System.out.println("Test 2 - XOR 'Java': " + sol.swapCaseXOR("Java"));
        // Expected: "jAVA"

        // Test Case 3: With numbers
        System.out.println("Test 3 - '123ABC': " + sol.swapCase("123ABC"));
        // Expected: "123abc"

        // Test Case 4: All uppercase
        System.out.println("Test 4 - 'HELLO': " + sol.swapCase("HELLO"));
        // Expected: "hello"

        // Test Case 5: All lowercase
        System.out.println("Test 5 - 'world': " + sol.swapCase("world"));
        // Expected: "WORLD"

        // Test Case 6: Empty string
        System.out.println("Test 6 - '': " + sol.swapCase(""));
        // Expected: ""

        // Test Case 7: Single character
        System.out.println("Test 7 - 'A': " + sol.swapCase("A"));
        // Expected: "a"

        // Test Case 8: With special characters
        System.out.println("Test 8 - 'Hello@123!': " + sol.swapCase("Hello@123!"));
        // Expected: "hELLO@123!"

        // Test Case 9: XOR with mixed
        System.out.println("Test 9 - XOR 'AbCdEf': " + sol.swapCaseXOR("AbCdEf"));
        // Expected: "aBcDeF"

        // Test Case 10: Functional style
        System.out.println("Test 10 - Functional 'CoDiNg': " + sol.swapCaseFunctional("CoDiNg"));
        // Expected: "cOdInG"

        // Test Case 11: Null handling
        System.out.println("Test 11 - null: " + sol.swapCase(null));
        // Expected: null

        // Test Case 12: Single lowercase
        System.out.println("Test 12 - 'z': " + sol.swapCase("z"));
        // Expected: "Z"

        // Test Case 13: Numbers and symbols only
        System.out.println("Test 13 - '123!@#': " + sol.swapCase("123!@#"));
        // Expected: "123!@#"

        // Test Case 14: Spaces
        System.out.println("Test 14 - 'Hello   World': " + sol.swapCase("Hello   World"));
        // Expected: "hELLO   wORLD"

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Clarify handling of non-alphabetic characters
 * 2. Mention the XOR trick (32 bit difference) - shows algorithmic thinking
 * 3. Discuss Unicode vs ASCII considerations
 * 4. Talk about immutability of strings
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Swap only specific characters
 * 2. Count uppercase and lowercase separately
 * 3. Case-insensitive comparison after swap
 * 4. In-place swap for character array
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Character methods | O(n) | O(n) | Readable, Unicode-safe |
 * | XOR | O(n) | O(n) | ASCII only, clever |
 * | Functional | O(n) | O(n) | Functional programming |
 *
 * INTERESTING FACTS:
 * - In ASCII: 'A' = 65, 'a' = 97, difference = 32
 * - 32 in binary = 0100000 (single bit 5)
 * - XOR with 32 toggles bit 5, effectively swapping case
 *
 * RELATED PROBLEMS:
 * - Toggle case of specific pattern
 * - Count upper and lower case letters
 * - Find character with most case swaps
 */


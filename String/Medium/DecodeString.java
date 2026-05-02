package String.Medium;

import java.util.Stack;

/**
 * Problem: Decode String - LeetCode 394
 * 
 * Given a string s encoded with pattern k[encoded_string] where the
 * encoded_string inside brackets is being repeated exactly k times.
 * k is guaranteed to be a positive integer, and can be multiple digits.
 * Strings only contain lowercase letters and can be nested.
 *
 * Example 1:
 * Input: s = "3[a]2[bc]"
 * Output: "aaabcbc"
 * Explanation: "a" repeated 3 times = "aaa", "bc" repeated 2 times = "bcbc"
 *
 * Example 2:
 * Input: s = "3[a2[c]]"
 * Output: "accaccacc"
 * Explanation: First decode inner: a2[c] = "acc", then "acc" repeated 3 times = "accaccacc"
 *
 * Example 3:
 * Input: s = "2[abc]3[cd]ef"
 * Output: "abcabccdcdcdef"
 * Explanation: "abc" x2 + "cd" x3 + "ef" = "abcabccdcdcdef"
 *
 * Example 4:
 * Input: s = "abc3[cd]xyz"
 * Output: "abccdcdcdxyz"
 *
 * Constraints:
 * - 1 <= s.length <= 30
 * - s consists of lowercase letters, digits, and square brackets '[]'
 * - All integers in brackets are in the range [1, 300]
 *
 * @author Interview Prep
 */
public class DecodeString {

    /**
     * Approach 1: Stack-based (Iterative)
     * - Two stacks: one for counts, one for strings
     * - Process character by character:
     *   - digits: build the number k
     *   - '[': save current state, reset for new level
     *   - ']': pop and repeat
     *   - letters: append to current string
     *
     * Time Complexity: O(maxK * n) where maxK is largest k, n is string length
     * Space Complexity: O(n) for stacks and result strings
     */
    public String decodeString(String s) {
        Stack<Integer> countStack = new Stack<>();
        Stack<StringBuilder> stringStack = new Stack<>();
        StringBuilder current = new StringBuilder();
        int k = 0;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                // Build multi-digit number
                k = k * 10 + (c - '0');
            } else if (c == '[') {
                // Save current state and start new level
                countStack.push(k);
                stringStack.push(current);
                current = new StringBuilder();
                k = 0;
            } else if (c == ']') {
                // Pop and combine with repetition
                StringBuilder decoded = stringStack.pop();
                int count = countStack.pop();
                for (int i = 0; i < count; i++) {
                    decoded.append(current);
                }
                current = decoded;
            } else {
                // Regular letter
                current.append(c);
            }
        }

        return current.toString();
    }

    /**
     * Approach 2: Recursive approach
     * - Use index pointer to track position
     * - Recursively decode nested patterns
     * - When we hit ']', we return the decoded string for that level
     *
     * Time Complexity: O(maxK * n)
     * Space Complexity: O(depth of recursion + result string)
     */
    private int index = 0;

    public String decodeStringRecursive(String s) {
        index = 0;
        return decode(s);
    }

    private String decode(String s) {
        StringBuilder result = new StringBuilder();

        while (index < s.length() && s.charAt(index) != ']') {
            if (Character.isDigit(s.charAt(index))) {
                // Build multi-digit number
                int k = 0;
                while (index < s.length() && Character.isDigit(s.charAt(index))) {
                    k = k * 10 + (s.charAt(index++) - '0');
                }
                index++; // skip '['

                // Recursively decode the content inside brackets
                String decoded = decode(s);

                index++; // skip ']'

                // Repeat the decoded string k times
                while (k-- > 0)
                    result.append(decoded);
            } else {
                // Regular letter
                result.append(s.charAt(index++));
            }
        }

        return result.toString();
    }

    /**
     * Approach 3: Stack with single stack (optimized)
     * - Use only one stack instead of two
     * - More space-efficient
     *
     * Time Complexity: O(maxK * n)
     * Space Complexity: O(n)
     */
    public String decodeStringOptimized(String s) {
        Stack<String> stack = new Stack<>();
        StringBuilder current = new StringBuilder();
        int num = 0;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '[') {
                // Push current string and number to stack
                stack.push(current.toString());
                stack.push(String.valueOf(num));
                current = new StringBuilder();
                num = 0;
            } else if (c == ']') {
                // Pop count and previous string
                int count = Integer.parseInt(stack.pop());
                String prev = stack.pop();
                StringBuilder decoded = new StringBuilder(prev);
                for (int i = 0; i < count; i++) {
                    decoded.append(current);
                }
                current = decoded;
            } else {
                current.append(c);
            }
        }

        return current.toString();
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        DecodeString sol = new DecodeString();

        // Test Case 1: Simple repetition
        System.out.println("Test 1 - '3[a]2[bc]': " +
                sol.decodeString("3[a]2[bc]"));
        // Expected: "aaabcbc"

        // Test Case 2: Nested brackets
        System.out.println("Test 2 - '3[a2[c]]': " +
                sol.decodeString("3[a2[c]]"));
        // Expected: "accaccacc"

        // Test Case 3: Mixed with letters outside
        System.out.println("Test 3 - Recursive '2[abc]3[cd]ef': " +
                sol.decodeStringRecursive("2[abc]3[cd]ef"));
        // Expected: "abcabccdcdcdef"

        // Test Case 4: Letters and brackets
        System.out.println("Test 4 - 'abc3[cd]xyz': " +
                sol.decodeString("abc3[cd]xyz"));
        // Expected: "abccdcdcdxyz"

        // Test Case 5: Double digit count
        System.out.println("Test 5 - '10[a]': " +
                sol.decodeString("10[a]"));
        // Expected: "aaaaaaaaaa"

        // Test Case 6: Deep nesting
        System.out.println("Test 6 - '2[2[y]pq4[2[jk]e1[z]]]': " +
                sol.decodeStringRecursive("2[2[y]pq4[2[jk]e1[z]]]"));
        // Expected: nested result

        // Test Case 7: Single character
        System.out.println("Test 7 - 'a': " +
                sol.decodeString("a"));
        // Expected: "a"

        // Test Case 8: Single bracket
        System.out.println("Test 8 - '1[a]': " +
                sol.decodeString("1[a]"));
        // Expected: "a"

        // Test Case 9: Optimized single stack
        System.out.println("Test 9 - Optimized '3[a]2[bc]': " +
                sol.decodeStringOptimized("3[a]2[bc]"));
        // Expected: "aaabcbc"

        // Test Case 10: No brackets
        System.out.println("Test 10 - 'abcde': " +
                sol.decodeString("abcde"));
        // Expected: "abcde"

        // Test Case 11: Multiple levels
        System.out.println("Test 11 - '2[a3[b]]': " +
                sol.decodeStringRecursive("2[a3[b]]"));
        // Expected: "abbabbabb"

        // Test Case 12: Complex nesting
        System.out.println("Test 12 - '3[b2[ca]]': " +
                sol.decodeString("3[b2[ca]]"));
        // Expected: "bcabcabcabcabcaca"

        // Test Case 13: Large multiplier
        System.out.println("Test 13 - '100[a]': " +
                (sol.decodeString("100[a]").length() == 100 ? "Length 100: PASS" : "Length mismatch: FAIL"));
        // Expected: 100 'a's

        // Test Case 14: Sequential brackets
        System.out.println("Test 14 - '2[a]3[b]4[c]': " +
                sol.decodeStringOptimized("2[a]3[b]4[c]"));
        // Expected: "aabbbbcccc"

        // Test Case 15: Mixed recursive
        System.out.println("Test 15 - '2[ab3[cd]ef]': " +
                sol.decodeStringRecursive("2[ab3[cd]ef]"));
        // Expected: "abcdcdcdefabcdcdcdef"

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Stack is THE data structure for this problem
 * 2. Key insight: handle '[' by saving state, handle ']' by combining
 * 3. Multi-digit numbers: must keep building until non-digit found
 * 4. Be careful with recursion depth for deeply nested strings
 * 5. Test with edge cases: "a", "1[a]", nested brackets
 *
 * FOLLOW-UP QUESTIONS:
 * 1. What if we can have negative numbers?
 * 2. What if pattern has parentheses instead of brackets?
 * 3. What if we need to encode (reverse operation)?
 * 4. What if brackets can be escaped like "1[\\[]"?
 * 5. Find the longest decoded string
 *
 * COMPLEXITY ANALYSIS:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Stack (2) | O(maxK*n) | O(n) | Clear, intuitive |
 * | Recursive | O(maxK*n) | O(depth) | Elegant solution |
 * | Stack (1) | O(maxK*n) | O(n) | Space-optimized |
 *
 * KEY INSIGHTS:
 * - maxK is the largest k value, not the deepest nesting
 * - For "3[a2[c]]", time is O(3*2) not deeper
 * - Each character is processed and added to result once
 * - Time depends on final string length more than input length
 *
 * TRICKY CASES:
 * - "10[a]" - multi-digit number
 * - "2[2[y]pq4[2[jk]e1[z]]]" - deep nesting
 * - "abc3[cd]xyz" - text outside brackets
 * - "100[a]" - very large repetition
 *
 * RELATED PROBLEMS:
 * - LeetCode 71: Simplify Path (similar stack usage)
 * - LeetCode 591: Tag Validator (stack-based parsing)
 * - Encode String with Shortest Length (reverse operation)
 * - Decode Ways (similar pattern matching)
 */


package Stack.Easy;

import java.util.*;

/**
 * Problem: Valid Parentheses - LeetCode 20
 *
 * Given a string s containing just the characters '(', ')', '{', '}', '[' and ']',
 * determine if the input string is valid.
 *
 * An input string is valid if:
 * 1. Open brackets are closed by same type
 * 2. Open brackets are closed in correct order
 * 3. Every close bracket has corresponding open bracket
 *
 * Example 1:
 * Input: s = "()"
 * Output: true
 *
 * Example 2:
 * Input: s = "()[]{}"
 * Output: true
 *
 * Example 3:
 * Input: s = "(]"
 * Output: false
 *
 * Example 4:
 * Input: s = "([)]"
 * Output: false
 *
 * Constraints:
 * - 1 <= s.length <= 10^4
 * - s consists of parentheses only '()[]{}'
 *
 * @author Tech Lead Interview Prep
 */
public class ValidParentheses {

    /**
     * Approach 1: Using Stack (Optimal)
     * - Push opening brackets to stack
     * - For closing bracket, check if matches top of stack
     * - If all matched and stack empty, valid
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for stack
     */
    public boolean isValid(String s) {
        if (s == null || s.isEmpty())
            return true;

        Stack<Character> stack = new Stack<>();
        Map<Character, Character> brackets = new HashMap<>();
        brackets.put(')', '(');
        brackets.put('}', '{');
        brackets.put(']', '[');

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                // Opening bracket
                stack.push(c);
            } else {
                // Closing bracket
                if (stack.isEmpty() || stack.pop() != brackets.get(c)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    /**
     * Approach 2: Using String replacement
     * - Keep removing valid bracket pairs
     * - If can reduce to empty, it's valid
     * - Inefficient but demonstrates alternative
     *
     * Time Complexity: O(n^2)
     * Space Complexity: O(n)
     */
    public boolean isValidReplacement(String s) {
        if (s == null || s.isEmpty())
            return true;

        while (s.contains("()") || s.contains("{}") || s.contains("[]")) {
            s = s.replace("()", "")
                    .replace("{}", "")
                    .replace("[]", "");
        }

        return s.isEmpty();
    }

    /**
     * Approach 3: Count-based (for simple case)
     * - Only works if all brackets are same type
     * - Not general solution but shows logic
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public boolean isValidSimple(String s) {
        if (s == null || s.isEmpty())
            return true;

        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') count++;
            else if (c == ')') count--;
            else if (count < 0) return false;
        }
        return count == 0;
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        ValidParentheses sol = new ValidParentheses();

        // Test Case 1: Simple valid
        System.out.println("Test 1 - '()': " + sol.isValid("()"));
        // Expected: true

        // Test Case 2: Multiple types
        System.out.println("Test 2 - '()[]{}':" + sol.isValid("()[]{}"));
        // Expected: true

        // Test Case 3: Mismatched
        System.out.println("Test 3 - '(]': " + sol.isValid("(]"));
        // Expected: false

        // Test Case 4: Wrong order
        System.out.println("Test 4 - '([)]': " + sol.isValid("([)]"));
        // Expected: false

        // Test Case 5: Extra closing
        System.out.println("Test 5 - '}': " + sol.isValid("}"));
        // Expected: false

        // Test Case 6: Nested
        System.out.println("Test 6 - '{[()]}': " + sol.isValid("{[()]}"));
        // Expected: true

        // Test Case 7: Complex valid
        System.out.println("Test 7 - '([{}])':" + sol.isValid("([{}])"));
        // Expected: true

        // Test Case 8: Replacement approach
        System.out.println("Test 8 - Replacement '()[]{}': " +
                sol.isValidReplacement("()[]{}"));
        // Expected: true

        // Test Case 9: Empty string
        System.out.println("Test 9 - '': " + sol.isValid(""));
        // Expected: true

        // Test Case 10: All same type
        System.out.println("Test 10 - '((())): " + sol.isValid("((()))"));
        // Expected: true

        // Test Case 11: Simple approach for parentheses
        System.out.println("Test 11 - Simple '(()())': " + sol.isValidSimple("(()())"));
        // Expected: true

        // Test Case 12: Missing closing
        System.out.println("Test 12 - '({[': " + sol.isValid("({["));
        // Expected: false

        // Test Case 13: Long valid
        System.out.println("Test 13 - Long valid: " +
                (sol.isValid("({[]})({[]})({[]})") ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 14: Long invalid
        System.out.println("Test 14 - Long invalid: " +
                (sol.isValid("({[]})({[]})({[]}") == false ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 15: Single bracket
        System.out.println("Test 15 - '(': " + sol.isValid("("));
        // Expected: false

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Stack is the classic approach for bracket problems
 * 2. Use HashMap to map closing to opening brackets
 * 3. Handle edge cases: empty, single bracket, mismatched
 * 4. Understand why stack works: LIFO matches bracket matching
 * 5. Time O(n), Space O(n) is good for this problem
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Return minimum brackets to add for validity
 * 2. Find indices of valid bracket substrings
 * 3. Longest valid substring
 * 4. Remove minimum parentheses for valid string
 * 5. Generate all valid parentheses combinations
 *
 * RELATED PROBLEMS:
 * - LeetCode 22: Generate Parentheses
 * - LeetCode 32: Longest Valid Parentheses
 * - LeetCode 1541: Minimum Insertions to Balance
 * - LeetCode 921: Minimum Add to Make Valid
 *
 * KEY INSIGHTS:
 * - Stack ensures proper nesting order
 * - LIFO property matches bracket matching requirement
 * - HashMap enables handling multiple bracket types
 * - Early termination on mismatch
 */


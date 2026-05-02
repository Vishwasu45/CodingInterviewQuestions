package String.Easy;

import java.util.Stack;

/**
 * Problem: Valid Parentheses - LeetCode 20
 *
 * Check if a string containing only bracket characters ( ) [ ] { }
 * is valid. Each opening bracket must have a corresponding closing bracket
 * in the correct order.
 *
 * Example 1:
 * Input: "()"
 * Output: true
 *
 * Example 2:
 * Input: "()[]{}"
 * Output: true
 *
 * Example 3:
 * Input: "(]"
 * Output: false
 *
 * Example 4:
 * Input: "([)]"
 * Output: false (wrong order)
 *
 * Example 5:
 * Input: "{[]}"
 * Output: true
 *
 * Constraints:
 * - 1 <= s.length <= 10^4
 * - s consists of parentheses only '()[]{}'
 *
 * @author Interview Prep
 */
public class ValidParentheses {

    /**
     * Approach 1: Using Stack (Pop and Compare)
     * - Push opening brackets onto stack
     * - For closing brackets, pop and check if matching
     * - Stack should be empty at the end
     *
     * Time Complexity: O(n) - single pass
     * Space Complexity: O(n) - in worst case all opening brackets
     */
    public boolean isValid(String s) {
        if (s == null || s.isEmpty())
            return true;

        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty())
                    return false;

                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                        (c == ']' && top != '[') ||
                        (c == '}' && top != '{')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    /**
     * Approach 2: Using Stack (Push Expected Closing)
     * - Push the expected closing bracket instead of opening
     * - For closing brackets, just compare with stack top
     * - More elegant approach
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public boolean isValidAlt(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(')
                stack.push(')');
            else if (c == '[')
                stack.push(']');
            else if (c == '{')
                stack.push('}');
            else if (stack.isEmpty() || stack.pop() != c)
                return false;
        }

        return stack.isEmpty();
    }

    /**
     * Approach 3: Using Map for bracket matching
     * - More scalable for different bracket types
     * - Better for interviews showing design patterns
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public boolean isValidMap(String s) {
        java.util.Map<Character, Character> pairs = new java.util.HashMap<>();
        pairs.put('(', ')');
        pairs.put('[', ']');
        pairs.put('{', '}');

        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (pairs.containsKey(c)) {
                stack.push(c);
            } else {
                if (stack.isEmpty() || pairs.get(stack.pop()) != c) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        ValidParentheses sol = new ValidParentheses();

        // Test Case 1: Simple valid parentheses
        System.out.println("Test 1 - '()': " + sol.isValid("()"));
        // Expected: true

        // Test Case 2: Multiple valid bracket pairs
        System.out.println("Test 2 - '()[]{}': " + sol.isValid("()[]{}"));
        // Expected: true

        // Test Case 3: Mismatched brackets
        System.out.println("Test 3 - '(]': " + sol.isValid("(]"));
        // Expected: false

        // Test Case 4: Wrong order
        System.out.println("Test 4 - '([)]': " + sol.isValid("([)]"));
        // Expected: false

        // Test Case 5: Curly braces
        System.out.println("Test 5 - Alt '{[]}': " + sol.isValidAlt("{[]}"));
        // Expected: true

        // Test Case 6: Nested brackets
        System.out.println("Test 6 - '[[]]': " + sol.isValid("[[]]"));
        // Expected: true

        // Test Case 7: Empty string
        System.out.println("Test 7 - '': " + sol.isValid(""));
        // Expected: true

        // Test Case 8: Only opening bracket
        System.out.println("Test 8 - '(': " + sol.isValid("("));
        // Expected: false

        // Test Case 9: Only closing bracket
        System.out.println("Test 9 - ')': " + sol.isValid(")"));
        // Expected: false

        // Test Case 10: Complex nesting
        System.out.println("Test 10 - Map '{[()]}': " + sol.isValidMap("{[()]}"));
        // Expected: true

        // Test Case 11: Extra closing bracket
        System.out.println("Test 11 - '()]]': " + sol.isValid("()]]"));
        // Expected: false

        // Test Case 12: Unbalanced - more opening
        System.out.println("Test 12 - '((': " + sol.isValid("(("));
        // Expected: false

        // Test Case 13: Interleaved brackets
        System.out.println("Test 13 - '({[]})': " + sol.isValidAlt("({[]})"));
        // Expected: true

        // Test Case 14: All three types
        System.out.println("Test 14 - '({}[])': " + sol.isValid("({}[])"));
        // Expected: true

        // Test Case 15: Wrong closing order
        System.out.println("Test 15 - '[(])': " + sol.isValid("[(])"));
        // Expected: false

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Stack is THE classic data structure for this problem
 * 2. Mention both approaches (push opening vs push expected closing)
 * 3. Discuss edge cases: empty string, single bracket, etc.
 * 4. Time and space complexity are both O(n)
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Valid parentheses with different bracket types
 * 2. Minimum insertions to make string valid
 * 3. Remove invalid parentheses
 * 4. Generate all valid parentheses combinations
 * 5. Length of longest valid parentheses substring
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Stack Pop | O(n) | O(n) | Standard |
 * | Stack Push Expected | O(n) | O(n) | Elegant |
 * | Map-based | O(n) | O(n) | Scalable |
 *
 * RELATED PROBLEMS:
 * - LeetCode 22: Generate Parentheses
 * - LeetCode 32: Longest Valid Parentheses
 * - LeetCode 1541: Minimum Insertions
 * - LeetCode 1249: Minimum Remove to Make Valid Parentheses
 *
 * KEY INSIGHTS:
 * - Stack is ideal for matching pairs
 * - Must handle mismatches BEFORE closing bracket
 * - Final check: stack must be empty (all pairs closed)
 */


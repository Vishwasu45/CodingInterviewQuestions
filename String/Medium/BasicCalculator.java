package String.Medium;

import java.util.Stack;

/**
 * Problem: Basic Calculator II - LeetCode 227
 * 
 * Given a string s which contains an expression with operations +, -, *, /
 * and positive integers. Calculate and return the result.
 *
 * Rules:
 * - Integer division should truncate toward zero
 * - No parentheses or negative integers allowed
 * - Valid operators: +, -, *, /
 * - Spaces should be ignored
 *
 * Example 1:
 * Input: "3+2*2"
 * Output: 7 (3 + (2*2) = 7)
 *
 * Example 2:
 * Input: " 3/2 "
 * Output: 1 (3/2 truncates to 1)
 *
 * Example 3:
 * Input: " 3+5 / 2 "
 * Output: 5 (3 + (5/2) = 3 + 2 = 5)
 *
 * Example 4:
 * Input: "2-3/2"
 * Output: 1 (2 - (3/2) = 2 - 1 = 1)
 *
 * Constraints:
 * - 1 <= s.length <= 3 * 10^5
 * - s consists of digits, '+', '-', '*', '/', and ' '
 * - The result is guaranteed to fit in a 32-bit integer
 *
 * @author Interview Prep
 */
public class BasicCalculator {

    /**
     * Approach 1: Using Stack (Most intuitive)
     * - Use stack to store intermediate results
     * - For +/-, push the number (positive or negative)
     * - For *,/, pop and multiply/divide with the number
     * - At end, sum all elements in stack
     *
     * Key insight: * and / have higher precedence, so handle them immediately
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for the stack
     */
    public int calculate(String s) {
        Stack<Integer> stack = new Stack<>();
        int num = 0;
        char sign = '+';

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // Collect digits to form complete number
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }

            // Process when we hit an operator or reach end of string
            if ((!Character.isDigit(c) && c != ' ') || i == s.length() - 1) {
                if (sign == '+')
                    stack.push(num);
                else if (sign == '-')
                    stack.push(-num);
                else if (sign == '*')
                    stack.push(stack.pop() * num);
                else if (sign == '/')
                    stack.push(stack.pop() / num);

                sign = c;
                num = 0;
            }
        }

        // Sum all values in stack
        int result = 0;
        for (int n : stack)
            result += n;
        return result;
    }

    /**
     * Approach 2: Without Stack (O(1) Space)
     * - Instead of storing all in stack, keep track of:
     *   - result: sum of all addition/subtraction terms
     *   - prev: last multiplicative/division result
     * - This way we don't need to store intermediate values
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1) - constant space
     */
    public int calculateNoStack(String s) {
        int result = 0, prev = 0, num = 0;
        char sign = '+';

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }

            if ((!Character.isDigit(c) && c != ' ') || i == s.length() - 1) {
                if (sign == '+') {
                    result += prev;
                    prev = num;
                } else if (sign == '-') {
                    result += prev;
                    prev = -num;
                } else if (sign == '*') {
                    prev = prev * num;
                } else if (sign == '/') {
                    prev = prev / num;
                }

                sign = c;
                num = 0;
            }
        }

        return result + prev;
    }

    /**
     * Approach 3: Using String Builder for debugging
     * - Converts expression with spaces to clean expression
     * - More readable but slightly less efficient
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int calculateClean(String s) {
        // Remove all spaces first
        s = s.replaceAll(" ", "");

        Stack<Integer> stack = new Stack<>();
        int num = 0;
        char sign = '+';

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }

            if (!Character.isDigit(c) || i == s.length() - 1) {
                if (sign == '+') stack.push(num);
                else if (sign == '-') stack.push(-num);
                else if (sign == '*') stack.push(stack.pop() * num);
                else if (sign == '/') stack.push(stack.pop() / num);

                if (i < s.length() - 1) {
                    sign = c;
                    num = 0;
                }
            }
        }

        return stack.stream().mapToInt(Integer::intValue).sum();
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        BasicCalculator sol = new BasicCalculator();

        // Test Case 1: Simple addition with multiplication
        System.out.println("Test 1 - '3+2*2': " + sol.calculate("3+2*2"));
        // Expected: 7 (3 + 4 = 7)

        // Test Case 2: Division with truncation
        System.out.println("Test 2 - ' 3/2 ': " + sol.calculate(" 3/2 "));
        // Expected: 1

        // Test Case 3: Complex with spaces
        System.out.println("Test 3 - ' 3+5 / 2 ': " + sol.calculateNoStack(" 3+5 / 2 "));
        // Expected: 5 (3 + 2 = 5)

        // Test Case 4: Subtraction and division
        System.out.println("Test 4 - '2-3/2': " + sol.calculate("2-3/2"));
        // Expected: 1 (2 - 1 = 1)

        // Test Case 5: Only addition
        System.out.println("Test 5 - '1+1': " + sol.calculate("1+1"));
        // Expected: 2

        // Test Case 6: Only multiplication
        System.out.println("Test 6 - '2*3*4': " + sol.calculate("2*3*4"));
        // Expected: 24

        // Test Case 7: No Stack version
        System.out.println("Test 7 - No Stack '6/2': " + sol.calculateNoStack("6/2"));
        // Expected: 3

        // Test Case 8: Multi-digit numbers
        System.out.println("Test 8 - '100+50-30': " + sol.calculate("100+50-30"));
        // Expected: 120

        // Test Case 9: With extra spaces
        System.out.println("Test 9 - ' 10  /  2 ': " + sol.calculate(" 10  /  2 "));
        // Expected: 5

        // Test Case 10: Complex expression
        System.out.println("Test 10 - '3+6/2*5-1': " + sol.calculate("3+6/2*5-1"));
        // Expected: 17 (3 + (6/2)*5 - 1 = 3 + 15 - 1 = 17)

        // Test Case 11: Single number
        System.out.println("Test 11 - '42': " + sol.calculate("42"));
        // Expected: 42

        // Test Case 12: Zero result
        System.out.println("Test 12 - '5-5': " + sol.calculate("5-5"));
        // Expected: 0

        // Test Case 13: Clean version
        System.out.println("Test 13 - Clean '2 * 3 + 4': " + sol.calculateClean("2 * 3 + 4"));
        // Expected: 10

        // Test Case 14: Negative intermediate result
        System.out.println("Test 14 - '1-2*3': " + sol.calculate("1-2*3"));
        // Expected: -5 (1 - 6 = -5)

        // Test Case 15: Large numbers
        System.out.println("Test 15 - '1000*1000': " + sol.calculate("1000*1000"));
        // Expected: 1000000

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Key insight: * and / have higher precedence than + and -
 * 2. Use stack for + and -, handle * and / immediately by popping
 * 3. Must process numbers character by character (multi-digit)
 * 4. Don't forget to process the LAST number at end of string
 * 5. Space complexity can be optimized from O(n) to O(1)
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Add support for parentheses (Basic Calculator I - LeetCode 224)
 * 2. Add support for negative integers
 * 3. Handle floating point numbers
 * 4. Add more operators: %, ^, etc.
 * 5. Validate the expression before calculating
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Stack | O(n) | O(n) | Intuitive, clear |
 * | No Stack | O(n) | O(1) | Space-efficient |
 * | Clean | O(n) | O(n) | Readable |
 *
 * KEY INSIGHTS:
 * - Handle * and / immediately (higher precedence)
 * - Store + and - results for later summation
 * - Multi-digit numbers: multiply accumulated num by 10
 * - Process last number when loop ends
 *
 * TRICKY CASES:
 * - Integer division truncates toward zero in Java
 * - 3/2 = 1 (not 1.5)
 * - Leading/trailing spaces must be ignored
 * - Multi-digit numbers: "3+25*2" has num=25, not 2
 *
 * RELATED PROBLEMS:
 * - LeetCode 224: Basic Calculator (with parentheses)
 * - LeetCode 772: Basic Calculator III
 * - LeetCode 241: Different Ways to Add Parentheses
 * - LeetCode 282: Expression Add Operators
 */


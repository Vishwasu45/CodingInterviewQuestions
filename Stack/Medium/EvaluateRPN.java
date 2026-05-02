package Stack.Medium;

import java.util.*;

/**
 * Problem: Evaluate Reverse Polish Notation - LeetCode 150
 *
 * Evaluate the value of an arithmetic expression in Reverse Polish Notation.
 *
 * Valid operators are +, -, *, and /. Each operand may be an integer or another expression.
 * Note that division between two integers should truncate toward zero.
 * It is guaranteed that the given RPN expression is always valid. That means:
 * - The expression would contain only valid operators and operands.
 * - Always a valid operator with two operands if an operator is present.
 *
 * Example 1:
 * Input: tokens = ["2", "1", "+", "3", "*"]
 * Output: 9
 * Explanation: ((2 + 1) * 3) = 9
 *
 * Example 2:
 * Input: tokens = ["4", "13", "5", "/", "+"]
 * Output: 6
 * Explanation: (4 + (13 / 5)) = 6
 *
 * @author Interview Prep
 */
public class EvaluateRPN {

    /**
     * Approach: Stack
     * - Scan tokens from left to right
     * - If operand, push to stack
     * - If operator, pop two operands, apply operation, push result
     * - Final stack contains single result
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int evalRPN(String[] tokens) {
        if (tokens == null || tokens.length == 0)
            return 0;

        Stack<Integer> stack = new Stack<>();

        for (String token : tokens) {
            if (isOperator(token)) {
                int b = stack.pop();
                int a = stack.pop();
                stack.push(apply(a, b, token));
            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        return stack.peek();
    }

    /**
     * Check if token is an operator
     */
    private boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") ||
               token.equals("*") || token.equals("/");
    }

    /**
     * Apply operation
     */
    private int apply(int a, int b, String operator) {
        switch (operator) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                return a / b; // Truncates toward zero
            default:
                throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        EvaluateRPN solution = new EvaluateRPN();

        // Test Case 1: ["2", "1", "+", "3", "*"]
        String[] tokens1 = { "2", "1", "+", "3", "*" };
        System.out.println("Test 1: " + solution.evalRPN(tokens1)); // 9

        // Test Case 2: ["4", "13", "5", "/", "+"]
        String[] tokens2 = { "4", "13", "5", "/", "+" };
        System.out.println("Test 2: " + solution.evalRPN(tokens2)); // 6

        // Test Case 3: ["10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"]
        String[] tokens3 = { "10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+" };
        System.out.println("Test 3: " + solution.evalRPN(tokens3)); // 22
    }
}


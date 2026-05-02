package String.Medium;

import java.util.*;

/**
 * Problem: Generate Parentheses - LeetCode 22
 * 
 * Given n pairs of parentheses, write a function to generate all combinations
 * of well-formed parentheses.
 *
 * A valid combination:
 * - Has equal number of opening and closing parentheses
 * - At no point should closing brackets exceed opening brackets
 *
 * Example 1:
 * Input: n = 1
 * Output: ["()"]
 *
 * Example 2:
 * Input: n = 3
 * Output: ["((()))", "(()())", "(())()", "()(())", "()()()"]
 *
 * Example 3:
 * Input: n = 2
 * Output: ["(())", "()()"]
 *
 * Constraints:
 * - 1 <= n <= 8
 * - Result count follows Catalan number: C_n = (2n)! / ((n+1)! * n!)
 *
 * @author Interview Prep
 */
public class GenerateParentheses {

    /**
     * Approach 1: Backtracking (Optimal)
     * - Only add valid parentheses at each step
     * - Add '(' if open < n
     * - Add ')' if close < open
     * - This prevents generating invalid combinations
     *
     * Time Complexity: O(Catalan(n)) = O(4^n / √n)
     * Space Complexity: O(n) for recursion depth
     */
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, new StringBuilder(), 0, 0, n);
        return result;
    }

    private void backtrack(List<String> result, StringBuilder current,
            int open, int close, int max) {
        // Base case: valid combination found
        if (current.length() == max * 2) {
            result.add(current.toString());
            return;
        }

        // Add opening parenthesis if we haven't reached the limit
        if (open < max) {
            current.append('(');
            backtrack(result, current, open + 1, close, max);
            current.deleteCharAt(current.length() - 1); // backtrack
        }

        // Add closing parenthesis if there's a matching opening one
        if (close < open) {
            current.append(')');
            backtrack(result, current, open, close + 1, max);
            current.deleteCharAt(current.length() - 1); // backtrack
        }
    }

    /**
     * Approach 2: Using separate method for building combinations
     * - More modular approach
     * - Same time complexity
     *
     * Time Complexity: O(Catalan(n))
     * Space Complexity: O(n)
     */
    public List<String> generateParenthesisModular(int n) {
        List<String> result = new ArrayList<>();
        generateHelper(result, "", 0, 0, n);
        return result;
    }

    private void generateHelper(List<String> result, String current,
            int open, int close, int max) {
        if (open == max && close == max) {
            result.add(current);
            return;
        }

        if (open < max) {
            generateHelper(result, current + "(", open + 1, close, max);
        }

        if (close < open) {
            generateHelper(result, current + ")", open, close + 1, max);
        }
    }

    /**
     * Approach 3: DP - Build on previous results
     * - For n pairs, combine results from smaller subproblems
     * - For each i < n, combine (i) with (n-1-i)
     *
     * Time Complexity: O(Catalan(n))
     * Space Complexity: O(n) for storing results
     */
    public List<String> generateParenthesisDP(int n) {
        List<List<String>> dp = new ArrayList<>();

        // Base case
        List<String> base = new ArrayList<>();
        base.add("");
        dp.add(base);

        for (int i = 1; i <= n; i++) {
            List<String> current = new ArrayList<>();

            for (int j = 0; j < i; j++) {
                List<String> left = dp.get(j);
                List<String> right = dp.get(i - 1 - j);

                for (String l : left) {
                    for (String r : right) {
                        current.add("(" + l + ")" + r);
                    }
                }
            }

            dp.add(current);
        }

        return dp.get(n);
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        GenerateParentheses sol = new GenerateParentheses();

        // Test Case 1: n=1
        System.out.println("Test 1 - n=1: " + sol.generateParenthesis(1));
        // Expected: ["()"]

        // Test Case 2: n=3
        System.out.println("Test 2 - n=3: " + sol.generateParenthesis(3));
        // Expected: 5 combinations

        // Test Case 3: n=2
        System.out.println("Test 3 - n=2: " + sol.generateParenthesis(2));
        // Expected: ["(())", "()()"]

        // Test Case 4: Using modular approach
        System.out.println("Test 4 - Modular n=2: " +
                sol.generateParenthesisModular(2));
        // Expected: ["(())", "()()"]

        // Test Case 5: Using DP approach
        System.out.println("Test 5 - DP n=2: " +
                sol.generateParenthesisDP(2));
        // Expected: ["(())", "()()"]

        // Test Case 6: n=3 with all approaches
        List<String> backtrack = sol.generateParenthesis(3);
        List<String> modular = sol.generateParenthesisModular(3);
        List<String> dp = sol.generateParenthesisDP(3);
        System.out.println("Test 6 - n=3 count match: " +
                (backtrack.size() == modular.size() && modular.size() == dp.size()
                ? "PASS (" + backtrack.size() + " combinations)" : "FAIL"));
        // Expected: PASS (5 combinations)

        // Test Case 7: Verify n=3 has 5 results (Catalan number C_3 = 5)
        System.out.println("Test 7 - n=3 Catalan: " +
                (sol.generateParenthesis(3).size() == 5 ? "PASS (5)" : "FAIL"));
        // Expected: PASS

        // Test Case 8: n=4 should have 14 (C_4)
        System.out.println("Test 8 - n=4 Catalan: " +
                (sol.generateParenthesis(4).size() == 14 ? "PASS (14)" : "FAIL"));
        // Expected: PASS

        // Test Case 9: Verify all are valid in n=2
        List<String> n2Result = sol.generateParenthesis(2);
        boolean allValid = n2Result.stream().allMatch(s -> isValidParentheses(s));
        System.out.println("Test 9 - n=2 all valid: " +
                (allValid ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 10: No duplicates
        List<String> n3Result = sol.generateParenthesis(3);
        boolean noDuplicates = n3Result.size() == new HashSet<>(n3Result).size();
        System.out.println("Test 10 - n=3 no duplicates: " +
                (noDuplicates ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 11: All have correct length (2*n)
        boolean correctLength = n3Result.stream().allMatch(s -> s.length() == 6);
        System.out.println("Test 11 - n=3 correct length: " +
                (correctLength ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 12: Check specific result for n=2
        System.out.println("Test 12 - n=2 contains '(())': " +
                (sol.generateParenthesis(2).contains("(())") ? "PASS" : "FAIL"));
        // Expected: PASS

        System.out.println("\n✅ All test cases completed!");
    }

    // Helper method to verify valid parentheses
    private static boolean isValidParentheses(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') count++;
            else if (c == ')') count--;
            if (count < 0) return false;
        }
        return count == 0;
    }
}

/*
 * INTERVIEW TIPS:
 * 1. This is a classic backtracking problem
 * 2. Key constraint: close < open (never more closing than opening)
 * 3. Know Catalan numbers: C_n = (2n)! / ((n+1)! * n!)
 * 4. Backtracking prunes invalid branches early
 * 5. Always backtrack: remove character before returning
 *
 * CATALAN NUMBERS:
 * n=1: 1 combination
 * n=2: 2 combinations
 * n=3: 5 combinations
 * n=4: 14 combinations
 * n=5: 42 combinations
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Count valid parentheses (don't generate)
 * 2. Find the longest valid substring
 * 3. Generate combinations with multiple bracket types
 * 4. Add constraints like minimum/maximum nesting
 * 5. Generate all valid expressions from numbers
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Backtracking | O(C_n) | O(n) | Optimal |
 * | Modular | O(C_n) | O(n) | Clean code |
 * | DP | O(C_n) | O(n) | Bottom-up thinking |
 *
 * KEY INSIGHTS:
 * - Only 2 choices at each step: add '(' or ')'
 * - Pruning condition: close < open prevents invalid branches
 * - Generation order: depth-first, leftmost first
 * - Result count always equals Catalan number C_n
 *
 * RELATED PROBLEMS:
 * - LeetCode 20: Valid Parentheses
 * - LeetCode 32: Longest Valid Parentheses
 * - LeetCode 241: Different Ways to Add Parentheses
 * - LeetCode 301: Remove Invalid Parentheses
 * - LeetCode 856: Score of Parentheses
 */

package String.Medium;

import java.util.*;

/**
 * Problem: Letter Combinations of a Phone Number - LeetCode 17
 * 
 * Given a string containing digits from 2-9 inclusive, return all possible
 * letter combinations that the number could represent.
 *
 * Phone keypad mapping:
 * 2: abc   3: def  4: ghi  5: jkl  6: mno
 * 7: pqrs  8: tuv  9: wxyz  1: "", 0: ""
 *
 * Example 1:
 * Input: digits = "23"
 * Output: ["ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"]
 *
 * Example 2:
 * Input: digits = ""
 * Output: []
 *
 * Example 3:
 * Input: digits = "2"
 * Output: ["a", "b", "c"]
 *
 * Example 4:
 * Input: digits = "234"
 * Output: 9 combinations (3 * 3 * 4 = 36 actually, not 9)
 * ["adg", "adh", "adi", "aeg", ...]
 *
 * Constraints:
 * - 0 <= digits.length <= 4
 * - digits[i] is a digit in the range ['2', '9']
 * - Number of combinations: product of available letters per digit
 *
 * @author Interview Prep
 */
public class LetterCombinations {

    // Phone keypad mapping
    private static final String[] MAPPING = {
            "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    /**
     * Approach 1: Backtracking (Recursive)
     * - Build combinations digit by digit
     * - For each digit, try all corresponding letters
     * - Backtrack after recursive call
     *
     * Time Complexity: O(4^n) where n is length of digits, 4 is max letters
     * Space Complexity: O(4^n) for storing results
     */
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.isEmpty())
            return result;

        backtrack(result, new StringBuilder(), digits, 0);
        return result;
    }

    private void backtrack(List<String> result, StringBuilder current,
            String digits, int index) {
        // Base case: processed all digits
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }

        // Get letters for current digit
        String letters = MAPPING[digits.charAt(index) - '0'];

        // Try each letter
        for (char c : letters.toCharArray()) {
            current.append(c);
            backtrack(result, current, digits, index + 1);
            current.deleteCharAt(current.length() - 1); // backtrack
        }
    }

    /**
     * Approach 2: Iterative BFS (Using Queue)
     * - Build combinations level by level
     * - Use queue to maintain current combinations
     * - Add next digit's letters to each combination
     *
     * Time Complexity: O(4^n)
     * Space Complexity: O(4^n) for queue and results
     */
    public List<String> letterCombinationsBFS(String digits) {
        LinkedList<String> result = new LinkedList<>();
        if (digits == null || digits.isEmpty())
            return result;

        result.add("");

        // For each digit
        for (char digit : digits.toCharArray()) {
            String letters = MAPPING[digit - '0'];
            int size = result.size();

            // For each existing combination
            for (int i = 0; i < size; i++) {
                String prev = result.poll();
                // Add each letter from current digit
                for (char c : letters.toCharArray()) {
                    result.add(prev + c);
                }
            }
        }

        return result;
    }

    /**
     * Approach 3: Using Map for more scalable mapping
     * - Allows easy extension to different mappings
     *
     * Time Complexity: O(4^n)
     * Space Complexity: O(4^n)
     */
    public List<String> letterCombinationsWithMap(String digits) {
        Map<Character, String> phoneMap = new HashMap<>();
        phoneMap.put('2', "abc");
        phoneMap.put('3', "def");
        phoneMap.put('4', "ghi");
        phoneMap.put('5', "jkl");
        phoneMap.put('6', "mno");
        phoneMap.put('7', "pqrs");
        phoneMap.put('8', "tuv");
        phoneMap.put('9', "wxyz");

        List<String> result = new ArrayList<>();
        if (digits == null || digits.isEmpty())
            return result;

        backtrackWithMap(result, new StringBuilder(), digits, 0, phoneMap);
        return result;
    }

    private void backtrackWithMap(List<String> result, StringBuilder current,
            String digits, int index, Map<Character, String> phoneMap) {
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }

        String letters = phoneMap.get(digits.charAt(index));
        for (char c : letters.toCharArray()) {
            current.append(c);
            backtrackWithMap(result, current, digits, index + 1, phoneMap);
            current.deleteCharAt(current.length() - 1);
        }
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        LetterCombinations sol = new LetterCombinations();

        // Test Case 1: Two digits
        System.out.println("Test 1 - '23': " + sol.letterCombinations("23"));
        // Expected: ["ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"]

        // Test Case 2: Single digit
        System.out.println("Test 2 - '2' BFS: " + sol.letterCombinationsBFS("2"));
        // Expected: ["a", "b", "c"]

        // Test Case 3: Empty string
        System.out.println("Test 3 - '' (empty): " + sol.letterCombinations(""));
        // Expected: []

        // Test Case 4: Three digits
        System.out.println("Test 4 - '234' count: " +
                (sol.letterCombinations("234").size() == 36 ? "36 combinations (PASS)" : "FAIL"));
        // Expected: PASS (3 * 3 * 4 = 36)

        // Test Case 5: Only digit 9
        System.out.println("Test 5 - '9': " + sol.letterCombinations("9"));
        // Expected: ["w", "x", "y", "z"]

        // Test Case 6: BFS approach with same input
        List<String> backtrackResult = sol.letterCombinations("23");
        List<String> bfsResult = sol.letterCombinationsBFS("23");
        System.out.println("Test 6 - Same result BFS vs Backtrack: " +
                (backtrackResult.size() == bfsResult.size() &&
                 new HashSet<>(backtrackResult).equals(new HashSet<>(bfsResult))
                ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 7: With Map approach
        System.out.println("Test 7 - Map approach '23': " +
                sol.letterCombinationsWithMap("23"));
        // Expected: same as backtrack

        // Test Case 8: Single digit 2
        System.out.println("Test 8 - '2': " + sol.letterCombinations("2"));
        // Expected: ["a", "b", "c"]

        // Test Case 9: Digits 3, 4
        System.out.println("Test 9 - '34' count: " +
                (sol.letterCombinations("34").size() == 12 ? "12 combinations (PASS)" : "FAIL"));
        // Expected: PASS (3 * 4 = 12)

        // Test Case 10: Four digits (max constraint)
        List<String> fourDigits = sol.letterCombinations("2345");
        System.out.println("Test 10 - '2345' count: " +
                (fourDigits.size() == 108 ? "108 combinations (PASS)" : "FAIL"));
        // Expected: PASS (3 * 3 * 4 * 3 = 108)

        // Test Case 11: Verify all combinations are valid
        List<String> result = sol.letterCombinations("23");
        boolean allValid = result.stream().allMatch(s -> s.length() == 2);
        System.out.println("Test 11 - All valid length '23': " +
                (allValid ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 12: No duplicates
        boolean noDuplicates = result.size() == new HashSet<>(result).size();
        System.out.println("Test 12 - No duplicates '23': " +
                (noDuplicates ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 13: Specific value check
        System.out.println("Test 13 - Contains 'ad' in '23': " +
                (sol.letterCombinations("23").contains("ad") ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 14: BFS with empty
        System.out.println("Test 14 - BFS with empty: " +
                (sol.letterCombinationsBFS("").isEmpty() ? "PASS" : "FAIL"));
        // Expected: PASS

        // Test Case 15: Map approach verification
        List<String> mapResult = sol.letterCombinationsWithMap("234");
        System.out.println("Test 15 - Map approach '234': " +
                (mapResult.size() == 36 ? "36 combinations (PASS)" : "FAIL"));
        // Expected: PASS

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Know phone keypad mapping by heart
 * 2. Handle empty input edge case
 * 3. Backtracking vs BFS - both have same complexity
 * 4. Time complexity: O(4^n) because 9 has 4 letters (max)
 * 5. Result count = product of letter counts for each digit
 *
 * KEYPAD MAPPING:
 * 2: abc (3 letters)
 * 3: def (3 letters)
 * 4: ghi (3 letters)
 * 5: jkl (3 letters)
 * 6: mno (3 letters)
 * 7: pqrs (4 letters) - MAX
 * 8: tuv (3 letters)
 * 9: wxyz (4 letters) - MAX
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Return only combinations starting with specific letter
 * 2. Find longest/shortest combination
 * 3. Return as space-separated string
 * 4. Implement for custom phone keypad
 * 5. Find combinations in lexicographic order
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Backtrack | O(4^n) | O(4^n) | Standard, intuitive |
 * | BFS | O(4^n) | O(4^n) | Iterative, bottom-up |
 * | Map-based | O(4^n) | O(4^n) | Scalable, flexible |
 *
 * RESULT COUNTS:
 * n=1: max 4 combinations (9: wxyz)
 * n=2: max 16 combinations (99: 4*4)
 * n=3: max 64 combinations (999: 4*4*4)
 * n=4: max 256 combinations (9999: 4*4*4*4)
 *
 * KEY INSIGHTS:
 * - BFS level by level vs DFS depth-first
 * - Both build all combinations, just different order
 * - Backtracking naturally produces depth-first order
 * - BFS produces combinations level by level
 *
 * RELATED PROBLEMS:
 * - LeetCode 39: Combination Sum
 * - LeetCode 40: Combination Sum II
 * - LeetCode 77: Combinations
 * - LeetCode 17: Letter Combinations
 * - Similar pattern problems
 */


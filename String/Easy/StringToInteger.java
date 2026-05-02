package String.Easy;

/**
 * Problem: String to Integer (atoi) - LeetCode 8
 * 
 * Convert a string to a 32-bit signed integer (atoi).
 *
 * Rules:
 * 1. Read in and ignore any leading whitespace
 * 2. Check for sign character (+ or -), default is positive
 * 3. Read digits until a non-digit character is found
 * 4. If no digits, return 0
 * 5. Clamp result to [-2^31, 2^31 - 1]
 *
 * Example 1:
 * Input: "42"
 * Output: 42
 *
 * Example 2:
 * Input: "   -42"
 * Output: -42
 *
 * Example 3:
 * Input: "4193 with words"
 * Output: 4193
 *
 * Example 4:
 * Input: "words and 987"
 * Output: 0 (no digits at beginning)
 *
 * Example 5:
 * Input: "-91283472332"
 * Output: -2147483648 (Integer.MIN_VALUE due to overflow)
 *
 * Constraints:
 * - 0 <= s.length <= 200
 * - s consists of English letters, digits, ' ', '+', '-'
 *
 * @author Interview Prep
 */
public class StringToInteger {

    /**
     * Approach 1: Character by character with overflow check
     * - Process string step by step
     * - Check for overflow before multiplying
     * - Return clamped result
     *
     * Time Complexity: O(n) where n is length of string
     * Space Complexity: O(1)
     */
    public int myAtoi(String s) {
        if (s == null || s.isEmpty())
            return 0;

        int idx = 0, n = s.length(), sign = 1, result = 0;

        // Step 1: Skip leading whitespace
        while (idx < n && s.charAt(idx) == ' ')
            idx++;

        // Step 2: Check for sign
        if (idx < n && (s.charAt(idx) == '+' || s.charAt(idx) == '-')) {
            sign = s.charAt(idx++) == '-' ? -1 : 1;
        }

        // Step 3: Process digits with overflow check
        while (idx < n && Character.isDigit(s.charAt(idx))) {
            int digit = s.charAt(idx) - '0';

            // Overflow check: result > MAX_VALUE/10 or
            // result == MAX_VALUE/10 and digit > 7
            if (result > Integer.MAX_VALUE / 10 ||
                    (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            idx++;
        }

        return sign * result;
    }

    /**
     * Approach 2: Using Long to handle overflow
     * - Convert to long first
     * - Easier to understand overflow logic
     * - Simpler implementation
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int myAtoiLong(String s) {
        if (s == null || s.isEmpty())
            return 0;

        int idx = 0, n = s.length(), sign = 1;
        long result = 0;

        // Skip leading whitespace
        while (idx < n && s.charAt(idx) == ' ')
            idx++;

        // Check sign
        if (idx < n && (s.charAt(idx) == '+' || s.charAt(idx) == '-')) {
            sign = s.charAt(idx++) == '-' ? -1 : 1;
        }

        // Process digits
        while (idx < n && Character.isDigit(s.charAt(idx))) {
            result = result * 10 + (s.charAt(idx) - '0');

            // Early exit on overflow
            if (result > Integer.MAX_VALUE)
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;

            idx++;
        }

        return sign * (int)result;
    }

    /**
     * Approach 3: Using StringBuilder to collect digits first
     * - Collect all valid digits first
     * - Then convert to integer
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for StringBuilder
     */
    public int myAtoiStringBuilder(String s) {
        if (s == null || s.isEmpty())
            return 0;

        int idx = 0, n = s.length();

        // Skip leading whitespace
        while (idx < n && s.charAt(idx) == ' ')
            idx++;

        // Collect sign and digits
        StringBuilder digits = new StringBuilder();
        if (idx < n && (s.charAt(idx) == '+' || s.charAt(idx) == '-')) {
            digits.append(s.charAt(idx++));
        }

        while (idx < n && Character.isDigit(s.charAt(idx))) {
            digits.append(s.charAt(idx++));
        }

        if (digits.length() == 0 || digits.toString().equals("+") || digits.toString().equals("-"))
            return 0;

        try {
            return Integer.parseInt(digits.toString());
        } catch (NumberFormatException e) {
            return digits.charAt(0) == '-' ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        }
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        StringToInteger sol = new StringToInteger();

        // Test Case 1: Simple positive number
        System.out.println("Test 1 - '42': " + sol.myAtoi("42"));
        // Expected: 42

        // Test Case 2: Negative number with leading spaces
        System.out.println("Test 2 - '   -42': " + sol.myAtoi("   -42"));
        // Expected: -42

        // Test Case 3: Number followed by non-digit
        System.out.println("Test 3 - '4193 with words': " + sol.myAtoi("4193 with words"));
        // Expected: 4193

        // Test Case 4: No digits at beginning
        System.out.println("Test 4 - 'words and 987': " + sol.myAtoi("words and 987"));
        // Expected: 0

        // Test Case 5: Overflow case
        System.out.println("Test 5 - '91283472332': " + sol.myAtoi("91283472332"));
        // Expected: 2147483647 (MAX_VALUE)

        // Test Case 6: Negative overflow
        System.out.println("Test 6 - '-91283472332': " + sol.myAtoi("-91283472332"));
        // Expected: -2147483648 (MIN_VALUE)

        // Test Case 7: Only spaces
        System.out.println("Test 7 - '   ': " + sol.myAtoi("   "));
        // Expected: 0

        // Test Case 8: Positive sign
        System.out.println("Test 8 - '+123': " + sol.myAtoi("+123"));
        // Expected: 123

        // Test Case 9: Empty string
        System.out.println("Test 9 - '': " + sol.myAtoi(""));
        // Expected: 0

        // Test Case 10: Zero
        System.out.println("Test 10 - '0': " + sol.myAtoi("0"));
        // Expected: 0

        // Test Case 11: Leading zeros
        System.out.println("Test 11 - '00123': " + sol.myAtoi("00123"));
        // Expected: 123

        // Test Case 12: Only sign, no digits
        System.out.println("Test 12 - '+-123': " + sol.myAtoi("+-123"));
        // Expected: 0

        // Test Case 13: Using Long approach
        System.out.println("Test 13 - Long '2147483647': " + sol.myAtoiLong("2147483647"));
        // Expected: 2147483647

        // Test Case 14: Using StringBuilder
        System.out.println("Test 14 - StringBuilder '  +3243': " + sol.myAtoiStringBuilder("  +3243"));
        // Expected: 3243

        // Test Case 15: Single zero with spaces
        System.out.println("Test 15 - '  0  ': " + sol.myAtoi("  0  "));
        // Expected: 0

        // Test Case 16: Multiple signs
        System.out.println("Test 16 - '--3': " + sol.myAtoi("--3"));
        // Expected: 0

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Overflow check is CRITICAL - understand it well
 * 2. Rule: if result > MAX/10 OR (result == MAX/10 AND digit > 7)
 * 3. Must handle both positive and negative overflow
 * 4. Know Integer.MAX_VALUE = 2^31 - 1 = 2147483647
 * 5. Know Integer.MIN_VALUE = -2^31 = -2147483648
 *
 * FOLLOW-UP QUESTIONS:
 * 1. What if the string contains floating point numbers?
 * 2. What if we need hexadecimal conversion?
 * 3. What if we need binary/octal conversion?
 * 4. Convert integer back to string (reverse)
 * 5. Handle different bases (binary, hex, octal)
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Direct | O(n) | O(1) | Optimal, tricky |
 * | Using Long | O(n) | O(1) | Easier overflow check |
 * | StringBuilder | O(n) | O(n) | More readable |
 *
 * KEY INSIGHTS:
 * - Integer.MAX_VALUE = 2147483647 (7 at end)
 * - Integer.MIN_VALUE = -2147483648 (8 at end)
 * - Must check overflow BEFORE multiplying by 10
 * - Sign can be applied at the very end
 *
 * TRICKY EDGE CASES:
 * - "2147483647" -> 2147483647 (exactly MAX_VALUE)
 * - "2147483648" -> 2147483647 (overflow by 1)
 * - "-2147483648" -> -2147483648 (exactly MIN_VALUE)
 * - "+-123" -> 0 (invalid sign sequence)
 * - "00000000000000000000000000000001" -> 1
 *
 * RELATED PROBLEMS:
 * - LeetCode 7: Reverse Integer
 * - LeetCode 65: Valid Number
 * - LeetCode 273: Integer to English Words
 */


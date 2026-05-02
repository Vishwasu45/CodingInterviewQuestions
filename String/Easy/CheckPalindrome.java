package String.Easy;

/**
 * Problem: Check if a String is Palindrome
 * 
 * A palindrome is a string that reads the same forward and backward.
 * 
 * Example 1:
 * Input: "racecar"
 * Output: true
 * 
 * Example 2:
 * Input: "hello"
 * Output: false
 * 
 * Example 3 (with non-alphanumeric):
 * Input: "A man, a plan, a canal: Panama"
 * Output: true (considering only alphanumeric, case-insensitive)
 * 
 * @author Interview Prep
 */
public class CheckPalindrome {

    /**
     * Approach 1: Two Pointer (Simple - exact match)
     * - Compare characters from both ends moving towards center
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public boolean isPalindromeSimple(String s) {
        if (s == null)
            return false;
        if (s.length() <= 1)
            return true;

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Approach 2: Two Pointer (Alphanumeric only, case-insensitive)
     * - Skip non-alphanumeric characters
     * - Compare case-insensitively
     * - This is the LeetCode 125 version
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public boolean isPalindromeAlphanumeric(String s) {
        if (s == null)
            return false;
        if (s.length() <= 1)
            return true;

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Skip non-alphanumeric from left
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            // Skip non-alphanumeric from right
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // Compare characters (case-insensitive)
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Approach 3: Using StringBuilder reverse
     * - Simple but uses O(n) extra space
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public boolean isPalindromeUsingReverse(String s) {
        if (s == null)
            return false;
        if (s.length() <= 1)
            return true;

        String reversed = new StringBuilder(s).reverse().toString();
        return s.equals(reversed);
    }

    /**
     * Approach 4: Recursive approach
     * - Demonstrates recursive thinking
     * - Not optimal for large strings
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n) - recursion stack
     */
    public boolean isPalindromeRecursive(String s) {
        if (s == null)
            return false;
        return isPalindromeHelper(s, 0, s.length() - 1);
    }

    private boolean isPalindromeHelper(String s, int left, int right) {
        if (left >= right)
            return true;
        if (s.charAt(left) != s.charAt(right))
            return false;
        return isPalindromeHelper(s, left + 1, right - 1);
    }

    /**
     * Approach 5: Valid Palindrome II (Can delete at most one character)
     * - LeetCode 680 variant
     * - If mismatch found, try skipping either left or right character
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public boolean validPalindromeWithOneDeletion(String s) {
        if (s == null)
            return false;

        int left = 0, right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                // Try skipping either left or right character
                return isPalindromeRange(s, left + 1, right) ||
                        isPalindromeRange(s, left, right - 1);
            }
            left++;
            right--;
        }
        return true;
    }

    private boolean isPalindromeRange(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        CheckPalindrome solution = new CheckPalindrome();

        // Test Case 1: Simple palindrome
        System.out.println("Test 1 - 'racecar': " + solution.isPalindromeSimple("racecar"));
        // Expected: true

        // Test Case 2: Not a palindrome
        System.out.println("Test 2 - 'hello': " + solution.isPalindromeSimple("hello"));
        // Expected: false

        // Test Case 3: Single character
        System.out.println("Test 3 - 'a': " + solution.isPalindromeSimple("a"));
        // Expected: true

        // Test Case 4: Empty string
        System.out.println("Test 4 - '': " + solution.isPalindromeSimple(""));
        // Expected: true

        // Test Case 5: With spaces and punctuation (alphanumeric version)
        String test5 = "A man, a plan, a canal: Panama";
        System.out.println("Test 5 - Alphanumeric: " + solution.isPalindromeAlphanumeric(test5));
        // Expected: true

        // Test Case 6: Using reverse
        System.out.println("Test 6 - Reverse: " + solution.isPalindromeUsingReverse("level"));
        // Expected: true

        // Test Case 7: Recursive
        System.out.println("Test 7 - Recursive: " + solution.isPalindromeRecursive("madam"));
        // Expected: true

        // Test Case 8: Even length palindrome
        System.out.println("Test 8 - 'abba': " + solution.isPalindromeSimple("abba"));
        // Expected: true

        // Test Case 9: Valid palindrome with one deletion
        System.out.println("Test 9 - 'abca' (delete one): " + solution.validPalindromeWithOneDeletion("abca"));
        // Expected: true (remove 'c' or 'b')

        // Test Case 10: Null handling
        System.out.println("Test 10 - null: " + solution.isPalindromeSimple(null));
        // Expected: false

        // Test Case 11: Numeric palindrome
        System.out.println("Test 11 - '12321': " + solution.isPalindromeSimple("12321"));
        // Expected: true

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 
 * 1. ALWAYS clarify: Case-sensitive? Alphanumeric only?
 * 2. Discuss space-time tradeoffs between approaches
 * 3. Know the follow-up variants (delete k characters, etc.)
 * 
 * FOLLOW-UP QUESTIONS:
 * 1. What if you can delete at most k characters? (DP approach)
 * 2. Find longest palindromic substring
 * 3. Count palindromic substrings
 * 4. Palindrome partitioning
 * 
 * COMMON MISTAKES:
 * 1. Not handling case sensitivity
 * 2. Forgetting to skip non-alphanumeric characters
 * 3. Off-by-one errors in loop bounds
 * 4. Not handling null/empty strings
 */

package String.Easy;

/**
 * Problem: Count Words in a String
 *
 * Given a string, count the number of words in it.
 * A word is defined as a sequence of characters separated by spaces.
 *
 * Example 1:
 * Input: "Hello World"
 * Output: 2
 *
 * Example 2:
 * Input: "  Hello   World  "
 * Output: 2 (leading/trailing spaces are trimmed)
 *
 * Example 3:
 * Input: ""
 * Output: 0
 *
 * Example 4:
 * Input: "OneWord"
 * Output: 1
 *
 * Constraints:
 * - 0 <= s.length <= 10^5
 * - Words are separated by one or more spaces
 * - Leading and trailing spaces should be ignored
 *
 * @author Interview Prep
 */
public class CountWords {

    /**
     * Approach 1: Using split with regex
     * - Simple and concise
     * - Uses built-in regex split
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for the array of words
     */
    public int countWords(String s) {
        if (s == null || s.trim().isEmpty())
            return 0;
        return s.trim().split("\\s+").length;
    }

    /**
     * Approach 2: Manual counting (more efficient in space)
     * - Iterate through the string
     * - Count transitions from non-space to space
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int countWordsManual(String s) {
        if (s == null || s.isEmpty())
            return 0;

        int count = 0;
        boolean inWord = false;

        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                if (!inWord) {
                    count++;
                    inWord = true;
                }
            } else {
                inWord = false;
            }
        }
        return count;
    }

    /**
     * Approach 3: Using trim and split with single space
     * - Simpler but less efficient with multiple consecutive spaces
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int countWordsTrim(String s) {
        if (s == null)
            return 0;
        String trimmed = s.trim();
        if (trimmed.isEmpty())
            return 0;
        return trimmed.split("\\s+").length;
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        CountWords sol = new CountWords();

        // Test Case 1: Simple two words
        System.out.println("Test 1 - 'Hello World': " + sol.countWords("Hello World"));
        // Expected: 2

        // Test Case 2: Multiple spaces
        System.out.println("Test 2 - '  Hello   World  ': " + sol.countWords("  Hello   World  "));
        // Expected: 2

        // Test Case 3: Empty string
        System.out.println("Test 3 - '': " + sol.countWords(""));
        // Expected: 0

        // Test Case 4: Single word
        System.out.println("Test 4 - 'OneWord': " + sol.countWords("OneWord"));
        // Expected: 1

        // Test Case 5: Only spaces
        System.out.println("Test 5 - '   ': " + sol.countWords("   "));
        // Expected: 0

        // Test Case 6: Words with numbers
        System.out.println("Test 6 - 'Hello 123 World': " + sol.countWordsManual("Hello 123 World"));
        // Expected: 3

        // Test Case 7: Multiple consecutive spaces
        System.out.println("Test 7 - 'one     two     three': " + sol.countWords("one     two     three"));
        // Expected: 3

        // Test Case 8: Null input
        System.out.println("Test 8 - null: " + sol.countWords(null));
        // Expected: 0

        // Test Case 9: Manual method - simple case
        System.out.println("Test 9 - Manual 'The Quick Brown Fox': " + sol.countWordsManual("The Quick Brown Fox"));
        // Expected: 4

        // Test Case 10: Trim method
        System.out.println("Test 10 - Trim '  Java Programming  ': " + sol.countWordsTrim("  Java Programming  "));
        // Expected: 2

        // Test Case 11: Single character
        System.out.println("Test 11 - 'a': " + sol.countWords("a"));
        // Expected: 1

        // Test Case 12: Mixed case
        System.out.println("Test 12 - 'HeLLo WoRLD': " + sol.countWords("HeLLo WoRLD"));
        // Expected: 2

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Clarify what counts as a "word" - letters only or digits too?
 * 2. Ask about punctuation handling
 * 3. Discuss space complexity vs time complexity tradeoff
 * 4. Manual iteration is more space-efficient
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Count words with specific length
 * 2. Find the longest word
 * 3. Count unique words
 * 4. Handle punctuation and special characters
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | split() | O(n) | O(n) | Simple, readable |
 * | Manual | O(n) | O(1) | Space-efficient |
 *
 * RELATED PROBLEMS:
 * - Reverse words in string
 * - Count word frequency
 * - Find longest word
 */


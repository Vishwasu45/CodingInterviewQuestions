package String.Easy;

/**
 * Problem: Reverse Words in a String - LeetCode 151
 *
 * Given a string s, reverse the order of the words. A word is a sequence of
 * non-space characters. Multiple spaces should be treated as single space.
 *
 * Example 1:
 * Input: "the sky is blue"
 * Output: "blue is sky the"
 *
 * Example 2:
 * Input: "  hello world  "
 * Output: "world hello"
 *
 * Example 3:
 * Input: "a good   example"
 * Output: "example good a"
 *
 * Constraints:
 * - 1 <= s.length <= 10^4
 * - s contains English letters, digits, and spaces
 * - At least one word in s
 *
 * @author Interview Prep
 */
public class ReverseWords {

    /**
     * Approach 1: Using built-in split and StringBuilder
     * - Simple and concise
     * - Easy to understand
     *
     * Time Complexity: O(n) where n is length of string
     * Space Complexity: O(n) for the array of words
     */
    public String reverseWords(String s) {
        if (s == null || s.trim().isEmpty())
            return s.trim();

        String[] words = s.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);
            if (i > 0)
                result.append(" ");
        }
        return result.toString();
    }

    /**
     * Approach 2: Two-pass reverse (Reverse entire, then each word)
     * - More interview-friendly (shows algorithmic thinking)
     * - Works in-place on character array
     * - More complex but demonstrates string manipulation
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n) for character array (string is immutable in Java)
     */
    public String reverseWordsInPlace(String s) {
        if (s == null || s.trim().isEmpty())
            return s.trim();

        char[] chars = s.toCharArray();
        int n = chars.length;

        // Reverse entire string
        reverse(chars, 0, n - 1);

        // Reverse each word
        int start = 0;
        for (int end = 0; end <= n; end++) {
            if (end == n || chars[end] == ' ') {
                reverse(chars, start, end - 1);
                start = end + 1;
            }
        }

        // Clean up spaces
        return cleanSpaces(chars);
    }

    /**
     * Approach 3: Using Collections.reverse()
     * - Functional approach
     * - Very concise
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String reverseWordsStream(String s) {
        if (s == null || s.trim().isEmpty())
            return s.trim();

        String[] words = s.trim().split("\\s+");
        java.util.Collections.reverse(java.util.Arrays.asList(words));
        return String.join(" ", words);
    }

    /**
     * Helper method: Reverse characters in array from left to right
     */
    private void reverse(char[] chars, int left, int right) {
        while (left < right) {
            char temp = chars[left];
            chars[left++] = chars[right];
            chars[right--] = temp;
        }
    }

    /**
     * Helper method: Clean up multiple spaces
     */
    private String cleanSpaces(char[] chars) {
        int i = 0, j = 0, n = chars.length;

        while (j < n) {
            while (j < n && chars[j] == ' ')
                j++;
            while (j < n && chars[j] != ' ')
                chars[i++] = chars[j++];
            while (j < n && chars[j] == ' ')
                j++;
            if (j < n)
                chars[i++] = ' ';
        }

        return new String(chars, 0, i);
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        ReverseWords sol = new ReverseWords();

        // Test Case 1: Simple reversal
        System.out.println("Test 1 - 'the sky is blue': " +
                sol.reverseWords("the sky is blue"));
        // Expected: "blue is sky the"

        // Test Case 2: Leading and trailing spaces
        System.out.println("Test 2 - In-place '  hello world  ': " +
                sol.reverseWordsInPlace("  hello world  "));
        // Expected: "world hello"

        // Test Case 3: Multiple spaces between words
        System.out.println("Test 3 - 'a good   example': " +
                sol.reverseWords("a good   example"));
        // Expected: "example good a"

        // Test Case 4: Single word
        System.out.println("Test 4 - 'hello': " + sol.reverseWords("hello"));
        // Expected: "hello"

        // Test Case 5: Two words
        System.out.println("Test 5 - 'hello world': " + sol.reverseWords("hello world"));
        // Expected: "world hello"

        // Test Case 6: Stream approach
        System.out.println("Test 6 - Stream '1 2 3 4 5': " +
                sol.reverseWordsStream("1 2 3 4 5"));
        // Expected: "5 4 3 2 1"

        // Test Case 7: Tabs and spaces
        System.out.println("Test 7 - 'hello  \t  world': " +
                sol.reverseWords("hello  \t  world"));
        // Expected: "world hello"

        // Test Case 8: In-place with complex spacing
        System.out.println("Test 8 - In-place '   JavaScript is   awesome  ': " +
                sol.reverseWordsInPlace("   JavaScript is   awesome  "));
        // Expected: "awesome is JavaScript"

        // Test Case 9: Single space only
        System.out.println("Test 9 - ' a ': " + sol.reverseWords(" a "));
        // Expected: "a"

        // Test Case 10: Multiple single characters
        System.out.println("Test 10 - 'a b c d e': " +
                sol.reverseWords("a b c d e"));
        // Expected: "e d c b a"

        // Test Case 11: Words with special lengths
        System.out.println("Test 11 - 'Programming is Fun': " +
                sol.reverseWordsInPlace("Programming is Fun"));
        // Expected: "Fun is Programming"

        // Test Case 12: Case sensitivity
        System.out.println("Test 12 - 'Hello WORLD Java': " +
                sol.reverseWords("Hello WORLD Java"));
        // Expected: "Java WORLD Hello"

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Split approach is simplest but shows less algorithmic thinking
 * 2. Two-pass reverse shows strong string manipulation skills
 * 3. Discuss space complexity: split creates array of words
 * 4. Mention edge cases: empty string, single word, multiple spaces
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Reverse words but keep punctuation attached
 * 2. Reverse only certain words
 * 3. In-place reversal for character array (more restricted)
 * 4. Reverse partial words or substrings
 * 5. What if you need O(1) space? (Very hard!)
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Split | O(n) | O(n) | Simple, readable |
 * | Two-pass reverse | O(n) | O(n) | Interview impressive |
 * | Collections | O(n) | O(n) | Functional style |
 *
 * KEY INSIGHTS:
 * - Two-pass reverse is elegant: reverse all, then reverse words
 * - Multiple spaces become single space after cleaning
 * - String is immutable in Java, so always creates new object
 *
 * RELATED PROBLEMS:
 * - LeetCode 186: Reverse Words in a String II (in-place, with array)
 * - Rotate string
 * - Reverse vowels in string
 * - Rotate array equivalent
 */


package String.Easy;

/**
 * Problem: Remove Whitespaces from a String
 * 
 * Given a string, remove all whitespace characters from it.
 * Variations include: remove all spaces, remove leading/trailing, remove
 * duplicates.
 * 
 * Example 1:
 * Input: " Hello World "
 * Output (all): "HelloWorld"
 * Output (trim): "Hello World"
 * Output (normalize): "Hello World"
 * 
 * @author Interview Prep
 */
public class RemoveWhitespaces {

    /**
     * Approach 1: Remove ALL whitespaces using replaceAll
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String removeAllWhitespaces(String s) {
        if (s == null)
            return null;
        return s.replaceAll("\\s+", "");
    }

    /**
     * Approach 2: Remove all whitespaces using StringBuilder
     * - More efficient than regex for simple cases
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String removeAllUsingStringBuilder(String s) {
        if (s == null)
            return null;

        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (!Character.isWhitespace(c)) {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * Approach 3: Trim leading and trailing whitespaces only
     * - Uses built-in trim() method
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String trimWhitespaces(String s) {
        if (s == null)
            return null;
        return s.trim();
    }

    /**
     * Approach 4: Java 11 - strip() for Unicode whitespace
     * - Better than trim() for Unicode characters
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String stripWhitespaces(String s) {
        if (s == null)
            return null;
        return s.strip(); // Java 11+
    }

    /**
     * Approach 5: Normalize whitespaces (multiple spaces to single)
     * - Remove leading/trailing and reduce multiple spaces to one
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String normalizeWhitespaces(String s) {
        if (s == null)
            return null;
        return s.trim().replaceAll("\\s+", " ");
    }

    /**
     * Approach 6: Remove only spaces (not tabs, newlines)
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String removeSpacesOnly(String s) {
        if (s == null)
            return null;
        return s.replace(" ", "");
    }

    /**
     * Approach 7: Remove whitespaces using char array (in-place concept)
     * - Two pointer approach
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n) - due to char array copy
     */
    public String removeUsingTwoPointers(String s) {
        if (s == null)
            return null;

        char[] chars = s.toCharArray();
        int writeIdx = 0;

        for (int readIdx = 0; readIdx < chars.length; readIdx++) {
            if (!Character.isWhitespace(chars[readIdx])) {
                chars[writeIdx++] = chars[readIdx];
            }
        }

        return new String(chars, 0, writeIdx);
    }

    /**
     * Approach 8: Using Streams (Java 8+)
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String removeUsingStreams(String s) {
        if (s == null)
            return null;

        return s.chars()
                .filter(c -> !Character.isWhitespace(c))
                .collect(StringBuilder::new,
                        StringBuilder::appendCodePoint,
                        StringBuilder::append)
                .toString();
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        RemoveWhitespaces solution = new RemoveWhitespaces();

        String test = "  Hello   World  ";

        // Test Case 1: Remove all whitespaces
        System.out.println("Test 1 - Remove all (regex): '" + solution.removeAllWhitespaces(test) + "'");
        // Expected: "HelloWorld"

        // Test Case 2: Remove all using StringBuilder
        System.out.println("Test 2 - Remove all (StringBuilder): '" + solution.removeAllUsingStringBuilder(test) + "'");
        // Expected: "HelloWorld"

        // Test Case 3: Trim only
        System.out.println("Test 3 - Trim: '" + solution.trimWhitespaces(test) + "'");
        // Expected: "Hello World"

        // Test Case 4: Strip
        System.out.println("Test 4 - Strip: '" + solution.stripWhitespaces(test) + "'");
        // Expected: "Hello World"

        // Test Case 5: Normalize
        System.out.println("Test 5 - Normalize: '" + solution.normalizeWhitespaces(test) + "'");
        // Expected: "Hello World"

        // Test Case 6: Remove spaces only
        System.out.println("Test 6 - Spaces only: '" + solution.removeSpacesOnly("Hello\tWorld\n") + "'");
        // Expected: "Hello\tWorld\n"

        // Test Case 7: Two pointers
        System.out.println("Test 7 - Two pointers: '" + solution.removeUsingTwoPointers(test) + "'");
        // Expected: "HelloWorld"

        // Test Case 8: Streams
        System.out.println("Test 8 - Streams: '" + solution.removeUsingStreams(test) + "'");
        // Expected: "HelloWorld"

        // Test Case 9: Empty string
        System.out.println("Test 9 - Empty: '" + solution.removeAllWhitespaces("") + "'");
        // Expected: ""

        // Test Case 10: Only whitespaces
        System.out.println("Test 10 - Only spaces: '" + solution.removeAllWhitespaces("   ") + "'");
        // Expected: ""

        // Test Case 11: No whitespaces
        System.out.println("Test 11 - No spaces: '" + solution.removeAllWhitespaces("Hello") + "'");
        // Expected: "Hello"

        // Test Case 12: Null handling
        System.out.println("Test 12 - Null: " + solution.removeAllWhitespaces(null));
        // Expected: null

        // Test Case 13: With tabs and newlines
        System.out.println("Test 13 - Tabs/newlines: '" + solution.removeAllWhitespaces("Hello\t\nWorld") + "'");
        // Expected: "HelloWorld"

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 
 * 1. Clarify what "whitespace" means: spaces only? tabs? newlines?
 * 2. Ask about the expected behavior: remove all, trim, or normalize?
 * 3. Discuss trim() vs strip() (Java 11+) difference
 * 
 * FOLLOW-UP QUESTIONS:
 * 1. Remove leading/trailing spaces only
 * 2. Compress multiple spaces to single space
 * 3. Remove all whitespace between words but keep one space
 * 4. Handle Unicode whitespace characters
 * 
 * COMMON MISTAKES:
 * 1. Confusing trim() with removing all spaces
 * 2. Not handling null input
 * 3. Forgetting about other whitespace characters (tab, newline)
 * 
 * JAVA VERSIONS:
 * - trim(): Available since Java 1.0, treats char <= ' ' as whitespace
 * - strip(), stripLeading(), stripTrailing(): Java 11+, handles Unicode
 * - isBlank(): Java 11+, true if empty or only whitespace
 */

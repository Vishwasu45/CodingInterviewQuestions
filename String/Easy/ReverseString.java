package String.Easy;

/**
 * Problem: Reverse a String
 * 
 * Given a string, reverse it in-place or return a reversed version.
 * 
 * Example 1:
 * Input: "hello"
 * Output: "olleh"
 * 
 * Example 2:
 * Input: "A man a plan a canal Panama"
 * Output: "amanaP lanac a nalp a nam A"
 * 
 * Constraints:
 * - 1 <= s.length <= 10^5
 * - s consists of printable ASCII characters
 * 
 * @author Interview Prep
 */
public class ReverseString {

    /**
     * Approach 1: Two Pointer Technique (In-place for char array)
     * - Use two pointers at start and end
     * - Swap characters and move pointers towards center
     * 
     * Time Complexity: O(n) - single pass through half the array
     * Space Complexity: O(1) - in-place swap
     */
    public void reverseInPlace(char[] s) {
        if (s == null || s.length <= 1) return;
        
        int left = 0;
        int right = s.length - 1;
        
        while (left < right) {
            // Swap characters
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            
            left++;
            right--;
        }
    }

    /**
     * Approach 2: Using StringBuilder
     * - Built-in reverse method
     * - Simple and readable for production code
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n) - creates new StringBuilder
     */
    public String reverseUsingStringBuilder(String s) {
        if (s == null || s.length() <= 1) return s;
        return new StringBuilder(s).reverse().toString();
    }

    /**
     * Approach 3: Using Recursion
     * - Demonstrates recursive thinking
     * - Not recommended for production (stack overflow risk for large strings)
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n) - recursion stack
     */
    public String reverseRecursive(String s) {
        if (s == null || s.length() <= 1) return s;
        return reverseRecursive(s.substring(1)) + s.charAt(0);
    }

    /**
     * Approach 4: Using Character Array with new String
     * - Convert to char array, reverse, create new String
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public String reverseUsingCharArray(String s) {
        if (s == null || s.length() <= 1) return s;
        
        char[] chars = s.toCharArray();
        int left = 0, right = chars.length - 1;
        
        while (left < right) {
            char temp = chars[left];
            chars[left++] = chars[right];
            chars[right--] = temp;
        }
        
        return new String(chars);
    }

    /**
     * Approach 5: Using XOR Swap (Interview trick - no temp variable)
     * - Swaps without temporary variable
     * - Good for demonstrating bit manipulation knowledge
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public void reverseUsingXOR(char[] s) {
        if (s == null || s.length <= 1) return;
        
        int left = 0, right = s.length - 1;
        
        while (left < right) {
            s[left] ^= s[right];
            s[right] ^= s[left];
            s[left] ^= s[right];
            left++;
            right--;
        }
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        ReverseString solution = new ReverseString();
        
        // Test Case 1: Normal string
        String test1 = "hello";
        System.out.println("Test 1 - StringBuilder: " + solution.reverseUsingStringBuilder(test1));
        // Expected: olleh
        
        // Test Case 2: Palindrome
        String test2 = "madam";
        System.out.println("Test 2 - CharArray: " + solution.reverseUsingCharArray(test2));
        // Expected: madam
        
        // Test Case 3: Single character
        String test3 = "a";
        System.out.println("Test 3 - Recursive: " + solution.reverseRecursive(test3));
        // Expected: a
        
        // Test Case 4: Empty string
        String test4 = "";
        System.out.println("Test 4 - Empty: " + solution.reverseUsingStringBuilder(test4));
        // Expected: ""
        
        // Test Case 5: String with spaces
        String test5 = "hello world";
        System.out.println("Test 5 - Spaces: " + solution.reverseUsingCharArray(test5));
        // Expected: dlrow olleh
        
        // Test Case 6: In-place reversal
        char[] test6 = {'h', 'e', 'l', 'l', 'o'};
        solution.reverseInPlace(test6);
        System.out.println("Test 6 - In-place: " + new String(test6));
        // Expected: olleh
        
        // Test Case 7: XOR swap
        char[] test7 = {'a', 'b', 'c', 'd'};
        solution.reverseUsingXOR(test7);
        System.out.println("Test 7 - XOR: " + new String(test7));
        // Expected: dcba
        
        // Test Case 8: Null handling
        System.out.println("Test 8 - Null: " + solution.reverseUsingStringBuilder(null));
        // Expected: null
        
        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 
 * 1. Always clarify: In-place modification or return new string?
 * 2. Ask about character encoding (ASCII vs Unicode)
 * 3. Discuss trade-offs between approaches
 * 4. For LeetCode 344, use two-pointer in-place approach
 * 
 * FOLLOW-UP QUESTIONS:
 * 1. Reverse only alphabetic characters, keep others in place
 * 2. Reverse words in a string (not characters)
 * 3. Reverse string without using extra space
 * 4. Reverse a string word by word
 * 
 * COMMON MISTAKES:
 * 1. Not handling null/empty strings
 * 2. Off-by-one errors with indices
 * 3. Modifying strings directly (strings are immutable in Java)
 */

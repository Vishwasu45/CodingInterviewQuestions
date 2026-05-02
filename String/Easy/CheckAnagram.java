package String.Easy;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Check if Two Strings are Anagrams
 * 
 * Two strings are anagrams if they contain the same characters with the same
 * frequencies.
 * 
 * Example 1:
 * Input: s = "anagram", t = "nagaram"
 * Output: true
 * 
 * Example 2:
 * Input: s = "rat", t = "car"
 * Output: false
 * 
 * Constraints:
 * - 1 <= s.length, t.length <= 5 * 10^4
 * - s and t consist of lowercase English letters
 * 
 * @author Interview Prep
 */
public class CheckAnagram {

    /**
     * Approach 1: Sorting
     * - Sort both strings and compare
     * - Simple and intuitive
     * 
     * Time Complexity: O(n log n) - dominated by sorting
     * Space Complexity: O(n) - char arrays
     */
    public boolean isAnagramSorting(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }

        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();

        Arrays.sort(sArr);
        Arrays.sort(tArr);

        return Arrays.equals(sArr, tArr);
    }

    /**
     * Approach 2: Character Count Array (for lowercase a-z only)
     * - Use array of size 26 for counting
     * - Most efficient for lowercase letters
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1) - fixed size array of 26
     */
    public boolean isAnagramCountArray(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }

        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int c : count) {
            if (c != 0)
                return false;
        }

        return true;
    }

    /**
     * Approach 3: HashMap (for any characters including Unicode)
     * - Uses HashMap for character counting
     * - Works for all character types
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(k) where k is unique characters
     */
    public boolean isAnagramHashMap(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> countMap = new HashMap<>();

        // Count characters in first string
        for (char c : s.toCharArray()) {
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
        }

        // Decrement counts for second string
        for (char c : t.toCharArray()) {
            int count = countMap.getOrDefault(c, 0);
            if (count == 0) {
                return false;
            }
            countMap.put(c, count - 1);
        }

        return true;
    }

    /**
     * Approach 4: Prime Number Product (Mathematical approach)
     * - Assign prime number to each character
     * - Anagrams will have same product
     * - Risk of overflow for long strings
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     * 
     * Note: This approach can overflow for long strings. Use with caution.
     */
    public boolean isAnagramPrimeProduct(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }

        int[] primes = { 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41,
                43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101 };

        long product1 = 1, product2 = 1;

        for (char c : s.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                product1 *= primes[c - 'a'];
            }
        }

        for (char c : t.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                product2 *= primes[c - 'a'];
            }
        }

        return product1 == product2;
    }

    /**
     * Approach 5: Using XOR (Works only for same character count)
     * - XOR all characters; if anagram, XOR will be 0
     * - Limitation: "aa" and "bb" would give same result
     * 
     * This approach is FLAWED but commonly asked to explain why it fails
     */
    public boolean isAnagramXOR(String s, String t) {
        // NOTE: This approach is INCORRECT for general case
        // "aa" and "bb" would both give XOR = 0
        // Included to explain why it doesn't work
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }

        int xor = 0;
        for (char c : s.toCharArray())
            xor ^= c;
        for (char c : t.toCharArray())
            xor ^= c;

        return xor == 0;
        // This is WRONG - just for demonstration!
    }

    /**
     * Approach 6: Case-insensitive anagram check
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public boolean isAnagramCaseInsensitive(String s, String t) {
        if (s == null || t == null)
            return false;
        return isAnagramCountArray(s.toLowerCase(), t.toLowerCase());
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        CheckAnagram solution = new CheckAnagram();

        // Test Case 1: Valid anagram
        System.out.println("Test 1 - 'anagram', 'nagaram': " +
                solution.isAnagramSorting("anagram", "nagaram"));
        // Expected: true

        // Test Case 2: Not an anagram
        System.out.println("Test 2 - 'rat', 'car': " +
                solution.isAnagramCountArray("rat", "car"));
        // Expected: false

        // Test Case 3: Different lengths
        System.out.println("Test 3 - 'ab', 'abc': " +
                solution.isAnagramHashMap("ab", "abc"));
        // Expected: false

        // Test Case 4: Empty strings
        System.out.println("Test 4 - '', '': " +
                solution.isAnagramSorting("", ""));
        // Expected: true

        // Test Case 5: Single character
        System.out.println("Test 5 - 'a', 'a': " +
                solution.isAnagramCountArray("a", "a"));
        // Expected: true

        // Test Case 6: Same string
        System.out.println("Test 6 - 'hello', 'hello': " +
                solution.isAnagramHashMap("hello", "hello"));
        // Expected: true

        // Test Case 7: Repeated characters
        System.out.println("Test 7 - 'aab', 'baa': " +
                solution.isAnagramCountArray("aab", "baa"));
        // Expected: true

        // Test Case 8: Case insensitive
        System.out.println("Test 8 - 'Listen', 'Silent': " +
                solution.isAnagramCaseInsensitive("Listen", "Silent"));
        // Expected: true

        // Test Case 9: Null handling
        System.out.println("Test 9 - null, 'abc': " +
                solution.isAnagramHashMap(null, "abc"));
        // Expected: false

        // Test Case 10: XOR approach (demonstrating flaw)
        System.out.println("Test 10 - XOR 'aa', 'bb' (flawed): " +
                solution.isAnagramXOR("aa", "bb"));
        // Expected: true (incorrectly!) - demonstrating the flaw

        // Test Case 11: Prime product (short strings)
        System.out.println("Test 11 - Prime 'listen', 'silent': " +
                solution.isAnagramPrimeProduct("listen", "silent"));
        // Expected: true

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 
 * 1. ALWAYS ask about case sensitivity
 * 2. Ask if Unicode characters need to be supported
 * 3. Discuss trade-offs: sorting vs counting
 * 4. Know why XOR approach doesn't work universally
 * 
 * FOLLOW-UP QUESTIONS:
 * 1. Group all anagrams from a list of strings (LeetCode 49)
 * 2. Find minimum number of steps to make two strings anagram
 * 3. Find all anagram substrings in a string
 * 4. What if strings can have spaces/punctuation?
 * 
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |-----------------|------------|--------|-----------------------------|
 * | Sorting | O(n log n) | O(n) | Simple, small strings |
 * | Count Array | O(n) | O(1) | Lowercase letters only |
 * | HashMap | O(n) | O(k) | Any characters/Unicode |
 * | Prime Product | O(n) | O(1) | Educational (overflow risk) |
 * 
 * COMMON MISTAKES:
 * 1. Not checking lengths first
 * 2. Forgetting case sensitivity
 * 3. Using XOR (doesn't work for all cases)
 * 4. Not handling null inputs
 */

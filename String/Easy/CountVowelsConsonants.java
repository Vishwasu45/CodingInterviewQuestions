package String.Easy;

/**
 * Problem: Count Vowels and Consonants in a String
 * 
 * Given a string, count the number of vowels (a, e, i, o, u) and consonants.
 * 
 * Example 1:
 * Input: "Hello World"
 * Output: Vowels: 3, Consonants: 7
 * 
 * Example 2:
 * Input: "Programming"
 * Output: Vowels: 3, Consonants: 8
 * 
 * @author Interview Prep
 */
public class CountVowelsConsonants {

    /**
     * Approach 1: Using Set for vowel lookup
     * - O(1) vowel check using HashSet
     * - Clean and readable
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1) - fixed size set
     */
    public int[] countVowelsConsonants(String s) {
        if (s == null || s.isEmpty()) {
            return new int[] { 0, 0 };
        }

        String vowels = "aeiouAEIOU";
        int vowelCount = 0;
        int consonantCount = 0;

        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                if (vowels.indexOf(c) != -1) {
                    vowelCount++;
                } else {
                    consonantCount++;
                }
            }
        }

        return new int[] { vowelCount, consonantCount };
    }

    /**
     * Approach 2: Using switch statement
     * - Explicit case handling
     * - Good for understanding
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int[] countUsingSwitch(String s) {
        if (s == null || s.isEmpty()) {
            return new int[] { 0, 0 };
        }

        int vowels = 0, consonants = 0;

        for (char c : s.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                switch (c) {
                    case 'a':
                    case 'e':
                    case 'i':
                    case 'o':
                    case 'u':
                        vowels++;
                        break;
                    default:
                        consonants++;
                }
            }
        }

        return new int[] { vowels, consonants };
    }

    /**
     * Approach 3: Using Java 8 Streams
     * - Functional programming style
     * - Modern Java approach
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int[] countUsingStreams(String s) {
        if (s == null || s.isEmpty()) {
            return new int[] { 0, 0 };
        }

        String vowelSet = "aeiouAEIOU";

        long vowels = s.chars()
                .filter(Character::isLetter)
                .filter(c -> vowelSet.indexOf(c) != -1)
                .count();

        long consonants = s.chars()
                .filter(Character::isLetter)
                .filter(c -> vowelSet.indexOf(c) == -1)
                .count();

        return new int[] { (int) vowels, (int) consonants };
    }

    /**
     * Approach 4: Count only specific type
     * - Useful when only one count is needed
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int countVowelsOnly(String s) {
        if (s == null)
            return 0;

        int count = 0;
        String vowels = "aeiouAEIOU";

        for (int i = 0; i < s.length(); i++) {
            if (vowels.indexOf(s.charAt(i)) != -1) {
                count++;
            }
        }
        return count;
    }

    /**
     * Approach 5: Using regex
     * - Concise but less efficient
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n) - regex creates intermediate strings
     */
    public int countVowelsRegex(String s) {
        if (s == null)
            return 0;
        return s.replaceAll("[^aeiouAEIOU]", "").length();
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        CountVowelsConsonants solution = new CountVowelsConsonants();

        // Test Case 1: Normal string
        int[] result1 = solution.countVowelsConsonants("Hello World");
        System.out.println("Test 1 - 'Hello World': Vowels=" + result1[0] + ", Consonants=" + result1[1]);
        // Expected: Vowels=3, Consonants=7

        // Test Case 2: All vowels
        int[] result2 = solution.countVowelsConsonants("aeiou");
        System.out.println("Test 2 - 'aeiou': Vowels=" + result2[0] + ", Consonants=" + result2[1]);
        // Expected: Vowels=5, Consonants=0

        // Test Case 3: All consonants
        int[] result3 = solution.countVowelsConsonants("bcdfg");
        System.out.println("Test 3 - 'bcdfg': Vowels=" + result3[0] + ", Consonants=" + result3[1]);
        // Expected: Vowels=0, Consonants=5

        // Test Case 4: Empty string
        int[] result4 = solution.countVowelsConsonants("");
        System.out.println("Test 4 - '': Vowels=" + result4[0] + ", Consonants=" + result4[1]);
        // Expected: Vowels=0, Consonants=0

        // Test Case 5: With numbers and special characters
        int[] result5 = solution.countVowelsConsonants("Hello123!@#");
        System.out.println("Test 5 - 'Hello123!@#': Vowels=" + result5[0] + ", Consonants=" + result5[1]);
        // Expected: Vowels=2, Consonants=3

        // Test Case 6: Using switch
        int[] result6 = solution.countUsingSwitch("Programming");
        System.out.println("Test 6 - Switch 'Programming': Vowels=" + result6[0] + ", Consonants=" + result6[1]);
        // Expected: Vowels=3, Consonants=8

        // Test Case 7: Using streams
        int[] result7 = solution.countUsingStreams("Java Developer");
        System.out.println("Test 7 - Streams 'Java Developer': Vowels=" + result7[0] + ", Consonants=" + result7[1]);
        // Expected: Vowels=5, Consonants=8

        // Test Case 8: Only vowels count
        System.out.println("Test 8 - Vowels only 'Interview': " + solution.countVowelsOnly("Interview"));
        // Expected: 4

        // Test Case 9: Regex approach
        System.out.println("Test 9 - Regex 'AEIOU': " + solution.countVowelsRegex("AEIOU"));
        // Expected: 5

        // Test Case 10: Null handling
        int[] result10 = solution.countVowelsConsonants(null);
        System.out.println("Test 10 - null: Vowels=" + result10[0] + ", Consonants=" + result10[1]);
        // Expected: Vowels=0, Consonants=0

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 
 * 1. Clarify: Should 'y' be counted as vowel in some cases?
 * 2. Ask about case sensitivity
 * 3. Ask about handling special characters and numbers
 * 
 * FOLLOW-UP QUESTIONS:
 * 1. What if we need to count occurrence of each vowel separately?
 * 2. Find the most frequent vowel/consonant
 * 3. Remove all vowels from the string
 * 4. Replace vowels with a specific character
 * 
 * COMMON MISTAKES:
 * 1. Forgetting uppercase vowels
 * 2. Counting spaces/numbers as consonants
 * 3. Not handling null/empty strings
 */

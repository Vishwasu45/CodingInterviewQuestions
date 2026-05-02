package String.Hard;

/**
 * Problem: Edit Distance (Levenshtein Distance) - LeetCode 72
 * 
 * Given two strings word1 and word2, return the minimum number of operations
 * required to convert word1 to word2.
 *
 * Allowed operations:
 * 1. Insert a character
 * 2. Delete a character
 * 3. Replace a character
 *
 * Example 1:
 * Input: word1 = "horse", word2 = "ros"
 * Output: 3
 * Explanation: "horse" -> "hors" -> "ros" (insert 'o', delete 'e', replace 'h')
 * Or: "horse" -> "rorse" (replace 'h' with 'r') -> "rose" (delete 'r') -> "ros" (delete 'e')
 * Actually: delete 'h', delete 'e', replace 'r' with 'r' = 2 ops? Let me recalculate
 * horse -> rorse (replace h->r) -> rose (delete r at beginning) -> ros (delete e)
 * Actually shortest: horse->rorse->rose->ros or horse->orse->ros (delete h, then no 'r')
 * Let me verify: h-o-r-s-e vs r-o-s
 * Replace h->r, delete e = 2? But we have "hors" vs "ros", "rorse" vs "ros"
 * One way: horse -> rorse (replace h with r) -> rose (delete last r) -> ros (delete e)
 * Simpler: delete h, delete e, keep orse, need ros, so delete r = not right
 * Correct: replace h with r (1), delete e (1), delete r (1) = 3
 *
 * Example 2:
 * Input: word1 = "intention", word2 = "execution"
 * Output: 5
 *
 * Constraints:
 * - 0 <= word1.length, word2.length <= 500
 * - word1 and word2 consist of lowercase English letters
 *
 * @author Interview Prep
 */
public class EditDistance {

    /**
     * Approach 1: Dynamic Programming (Standard)
     * - Create 2D DP table where dp[i][j] = min operations to convert word1[0..i-1] to word2[0..j-1]
     * - If characters match: dp[i][j] = dp[i-1][j-1]
     * - If they don't match, take min of:
     *   - dp[i-1][j-1] + 1 (replace)
     *   - dp[i-1][j] + 1 (delete from word1)
     *   - dp[i][j-1] + 1 (insert into word1)
     *
     * Time Complexity: O(n * m) where n and m are lengths of words
     * Space Complexity: O(n * m)
     */
    public int minDistance(String word1, String word2) {
        int n = word1.length(), m = word2.length();
        int[][] dp = new int[n + 1][m + 1];

        // Base cases
        for (int i = 0; i <= n; i++)
            dp[i][0] = i; // Delete all i characters
        for (int j = 0; j <= m; j++)
            dp[0][j] = j; // Insert all j characters

        // Fill DP table
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    // Characters match, no operation needed
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // Take minimum of three operations
                    dp[i][j] = 1 + Math.min(
                        dp[i - 1][j - 1], // Replace
                        Math.min(
                            dp[i - 1][j],  // Delete
                            dp[i][j - 1]   // Insert
                        )
                    );
                }
            }
        }

        return dp[n][m];
    }

    /**
     * Approach 2: Space-Optimized DP
     * - Instead of 2D array, use only 2 rows (previous and current)
     * - Update row by row
     *
     * Time Complexity: O(n * m)
     * Space Complexity: O(m) where m is length of word2
     */
    public int minDistanceOptimized(String word1, String word2) {
        int n = word1.length(), m = word2.length();
        int[] prev = new int[m + 1];
        int[] curr = new int[m + 1];

        // Initialize base case
        for (int j = 0; j <= m; j++)
            prev[j] = j;

        // Fill DP row by row
        for (int i = 1; i <= n; i++) {
            curr[0] = i; // Base case for first column

            for (int j = 1; j <= m; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    curr[j] = prev[j - 1];
                } else {
                    curr[j] = 1 + Math.min(
                        prev[j - 1], // Replace
                        Math.min(
                            prev[j],   // Delete
                            curr[j - 1] // Insert
                        )
                    );
                }
            }

            // Swap rows
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return prev[m];
    }

    /**
     * Approach 3: Recursive with Memoization
     * - More intuitive but needs memoization to avoid recomputation
     *
     * Time Complexity: O(n * m)
     * Space Complexity: O(n * m) for memo + recursion stack
     */
    public int minDistanceMemo(String word1, String word2) {
        int[][] memo = new int[word1.length() + 1][word2.length() + 1];
        for (int i = 0; i <= word1.length(); i++) {
            for (int j = 0; j <= word2.length(); j++) {
                memo[i][j] = -1;
            }
        }
        return helper(word1, word2, word1.length(), word2.length(), memo);
    }

    private int helper(String word1, String word2, int i, int j, int[][] memo) {
        if (i == 0) return j;
        if (j == 0) return i;

        if (memo[i][j] != -1)
            return memo[i][j];

        if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
            memo[i][j] = helper(word1, word2, i - 1, j - 1, memo);
        } else {
            memo[i][j] = 1 + Math.min(
                helper(word1, word2, i - 1, j - 1, memo), // Replace
                Math.min(
                    helper(word1, word2, i - 1, j, memo),  // Delete
                    helper(word1, word2, i, j - 1, memo)   // Insert
                )
            );
        }

        return memo[i][j];
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        EditDistance sol = new EditDistance();

        // Test Case 1: Basic example - horse to ros
        System.out.println("Test 1 - 'horse' -> 'ros': " +
                sol.minDistance("horse", "ros"));
        // Expected: 3

        // Test Case 2: Longer words
        System.out.println("Test 2 - 'intention' -> 'execution': " +
                sol.minDistanceOptimized("intention", "execution"));
        // Expected: 5

        // Test Case 3: Empty strings
        System.out.println("Test 3 - '' -> '': " +
                sol.minDistance("", ""));
        // Expected: 0

        // Test Case 4: One empty string
        System.out.println("Test 4 - 'abc' -> '': " +
                sol.minDistance("abc", ""));
        // Expected: 3

        // Test Case 5: Other empty string
        System.out.println("Test 5 - '' -> 'xyz': " +
                sol.minDistance("", "xyz"));
        // Expected: 3

        // Test Case 6: Identical strings
        System.out.println("Test 6 - 'same' -> 'same': " +
                sol.minDistance("same", "same"));
        // Expected: 0

        // Test Case 7: Single character
        System.out.println("Test 7 - 'a' -> 'b': " +
                sol.minDistance("a", "b"));
        // Expected: 1

        // Test Case 8: Using optimized approach
        System.out.println("Test 8 - Optimized 'horse' -> 'ros': " +
                sol.minDistanceOptimized("horse", "ros"));
        // Expected: 3

        // Test Case 9: Using memoization
        System.out.println("Test 9 - Memo 'intention' -> 'execution': " +
                sol.minDistanceMemo("intention", "execution"));
        // Expected: 5

        // Test Case 10: All three approaches match
        String w1 = "horse";
        String w2 = "ros";
        int r1 = sol.minDistance(w1, w2);
        int r2 = sol.minDistanceOptimized(w1, w2);
        int r3 = sol.minDistanceMemo(w1, w2);
        System.out.println("Test 10 - All approaches match: " +
                (r1 == r2 && r2 == r3 ? "PASS (" + r1 + ")" : "FAIL"));
        // Expected: PASS

        // Test Case 11: Single vs multiple
        System.out.println("Test 11 - 'a' -> 'abc': " +
                sol.minDistance("a", "abc"));
        // Expected: 2

        // Test Case 12: Reverse words
        System.out.println("Test 12 - 'abc' -> 'cba': " +
                sol.minDistance("abc", "cba"));
        // Expected: 2 (replace b, replace c or just 2 replaces)

        // Test Case 13: Subset
        System.out.println("Test 13 - 'abc' -> 'ab': " +
                sol.minDistance("abc", "ab"));
        // Expected: 1

        // Test Case 14: Longer example
        System.out.println("Test 14 - 'kitten' -> 'sitting': " +
                sol.minDistance("kitten", "sitting"));
        // Expected: 3

        // Test Case 15: Similar words
        System.out.println("Test 15 - 'cat' -> 'cut': " +
                sol.minDistance("cat", "cut"));
        // Expected: 1

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. This is THE classic DP problem - expect it in interviews!
 * 2. Understand the three operations: insert, delete, replace
 * 3. DP state: dp[i][j] = min ops to convert word1[0..i-1] to word2[0..j-1]
 * 4. Base cases: dp[i][0] = i (delete i chars), dp[0][j] = j (insert j chars)
 * 5. Space optimization is important - mention both O(nm) and O(m)
 *
 * RECURRENCE RELATION:
 * if word1[i-1] == word2[j-1]:
 *   dp[i][j] = dp[i-1][j-1]
 * else:
 *   dp[i][j] = 1 + min(
 *     dp[i-1][j-1] (replace),
 *     dp[i-1][j] (delete),
 *     dp[i][j-1] (insert)
 *   )
 *
 * FOLLOW-UP QUESTIONS:
 * 1. Return the actual operations, not just the count
 * 2. What if we can only insert or delete (not replace)?
 * 3. Handle case-insensitive comparison
 * 4. Find minimum cost where operations have different costs
 * 5. Longest common subsequence (related problem)
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | DP 2D | O(nm) | O(nm) | Clear, no worry |
 * | DP 1D | O(nm) | O(m) | Space-efficient |
 * | Memo | O(nm) | O(nm) | Recursive mindset |
 *
 * KEY INSIGHTS:
 * - If characters match, no operation needed
 * - Three choices: replace, delete, insert
 * - Always take the minimum cost option
 * - DP builds solution bottom-up from smaller subproblems
 *
 * TRICKY CASES:
 * - Empty strings -> return max(len1, len2)
 * - Identical strings -> return 0
 * - Single character -> return Hamming distance
 * - Complete replacement needed -> min(len1, len2)
 *
 * RELATED PROBLEMS:
 * - LeetCode 1143: Longest Common Subsequence
 * - LeetCode 718: Maximum Length of Repeated Subarray
 * - LeetCode 583: Delete Operation for Two Strings
 * - LeetCode 712: Minimum ASCII Delete Sum for Two Strings
 *
 * REAL-WORLD APPLICATIONS:
 * - Spell check and correction
 * - DNA sequence alignment
 * - Version control (diff/patch)
 * - Search engines and typo tolerance
 * - Plagiarism detection
 */


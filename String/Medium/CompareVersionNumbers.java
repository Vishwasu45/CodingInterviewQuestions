package String.Medium;

/**
 * Problem: Compare Version Numbers - LeetCode 165
 * 
 * Compare two version numbers version1 and version2.
 * Return:
 * - 1 if version1 > version2
 * - -1 if version1 < version2
 * - 0 if version1 == version2
 *
 * Version numbers have one or more revisions joined by '.'
 * Revision numbers: non-negative integers, may have leading zeros
 * Ignore all leading zeros in revision levels
 *
 * Example 1:
 * Input: version1 = "1.01", version2 = "1.001"
 * Output: 0 (1 == 1 and 01 == 001 when leading zeros ignored)
 *
 * Example 2:
 * Input: version1 = "1.0", version2 = "1.0.0"
 * Output: 0 (1.0 == 1.0.0, trailing .0 ignored)
 *
 * Example 3:
 * Input: version1 = "0.1", version2 = "1.1"
 * Output: -1 (0 < 1)
 *
 * Example 4:
 * Input: version1 = "1.2.3", version2 = "1.2.4"
 * Output: -1 (3 < 4)
 *
 * Constraints:
 * - 1 <= version1.length, version2.length <= 500
 * - version1 and version2 only contain digits and '.'
 * - All revisions are in the range [0, INT_MAX]
 *
 * @author Interview Prep
 */
public class CompareVersionNumbers {

    /**
     * Approach 1: Using split() method
     * - Simple and readable
     * - Splits by '.' to get revision numbers
     * - Compare revision by revision
     *
     * Time Complexity: O(max(n, m)) where n, m are number of revisions
     * Space Complexity: O(n + m) for the arrays
     */
    public int compareVersion(String version1, String version2) {
        String[] v1 = version1.split("\\.");
        String[] v2 = version2.split("\\.");

        int maxLen = Math.max(v1.length, v2.length);

        for (int i = 0; i < maxLen; i++) {
            int num1 = i < v1.length ? Integer.parseInt(v1[i]) : 0;
            int num2 = i < v2.length ? Integer.parseInt(v2[i]) : 0;

            if (num1 < num2)
                return -1;
            if (num1 > num2)
                return 1;
        }

        return 0;
    }

    /**
     * Approach 2: Without split (More space-efficient)
     * - Parse version numbers directly from string
     * - No array allocation needed
     * - Handles large version numbers well
     *
     * Time Complexity: O(max(n, m))
     * Space Complexity: O(1) - constant space
     */
    public int compareVersionNoSplit(String version1, String version2) {
        int i = 0, j = 0;
        int n1 = version1.length(), n2 = version2.length();

        while (i < n1 || j < n2) {
            int num1 = 0, num2 = 0;

            // Extract first revision from version1
            while (i < n1 && version1.charAt(i) != '.') {
                num1 = num1 * 10 + (version1.charAt(i++) - '0');
            }

            // Extract first revision from version2
            while (j < n2 && version2.charAt(j) != '.') {
                num2 = num2 * 10 + (version2.charAt(j++) - '0');
            }

            if (num1 < num2)
                return -1;
            if (num1 > num2)
                return 1;

            // Skip the '.' separator
            i++;
            j++;
        }

        return 0;
    }

    /**
     * Approach 3: Using two pointers with utility function
     * - More organized code
     * - Helper method to extract next version number
     *
     * Time Complexity: O(max(n, m))
     * Space Complexity: O(1)
     */
    public int compareVersionHelper(String version1, String version2) {
        int i = 0, j = 0;

        while (i < version1.length() || j < version2.length()) {
            int num1 = getNextVersion(version1, i);
            int num2 = getNextVersion(version2, j);

            i = skipToNextDot(version1, i);
            j = skipToNextDot(version2, j);

            if (num1 > num2) return 1;
            if (num1 < num2) return -1;
        }

        return 0;
    }

    private int getNextVersion(String version, int start) {
        if (start >= version.length()) return 0;
        int result = 0;
        while (start < version.length() && version.charAt(start) != '.') {
            result = result * 10 + (version.charAt(start++) - '0');
        }
        return result;
    }

    private int skipToNextDot(String version, int start) {
        while (start < version.length() && version.charAt(start) != '.') {
            start++;
        }
        return start + 1; // Skip the dot itself
    }

    // ==================== TEST CASES ====================
    public static void main(String[] args) {
        CompareVersionNumbers sol = new CompareVersionNumbers();

        // Test Case 1: Same versions with leading zeros
        System.out.println("Test 1 - '1.01' vs '1.001': " +
                sol.compareVersion("1.01", "1.001"));
        // Expected: 0

        // Test Case 2: Different lengths, trailing zeros
        System.out.println("Test 2 - '1.0' vs '1.0.0': " +
                sol.compareVersion("1.0", "1.0.0"));
        // Expected: 0

        // Test Case 3: No split - first less than second
        System.out.println("Test 3 - No split '0.1' vs '1.1': " +
                sol.compareVersionNoSplit("0.1", "1.1"));
        // Expected: -1

        // Test Case 4: Different last revision
        System.out.println("Test 4 - '1.2.3' vs '1.2.4': " +
                sol.compareVersion("1.2.3", "1.2.4"));
        // Expected: -1

        // Test Case 5: First version greater
        System.out.println("Test 5 - '2.0' vs '1.5': " +
                sol.compareVersion("2.0", "1.5"));
        // Expected: 1

        // Test Case 6: Many revisions, equal
        System.out.println("Test 6 - '1.0.0.0' vs '1.0.0': " +
                sol.compareVersionNoSplit("1.0.0.0", "1.0.0"));
        // Expected: 0

        // Test Case 7: Single revision
        System.out.println("Test 7 - '5' vs '5': " +
                sol.compareVersion("5", "5"));
        // Expected: 0

        // Test Case 8: Single digit vs multi-digit
        System.out.println("Test 8 - '1.0.0.1' vs '1.0.0.2': " +
                sol.compareVersion("1.0.0.1", "1.0.0.2"));
        // Expected: -1

        // Test Case 9: Many zeros
        System.out.println("Test 9 - '1.0.0.0.1' vs '1.0.0.0.1': " +
                sol.compareVersionNoSplit("1.0.0.0.1", "1.0.0.0.1"));
        // Expected: 0

        // Test Case 10: Using helper approach
        System.out.println("Test 10 - Helper '1.2' vs '1.10': " +
                sol.compareVersionHelper("1.2", "1.10"));
        // Expected: -1 (2 < 10)

        // Test Case 11: Zero versions
        System.out.println("Test 11 - '0.0' vs '0.0': " +
                sol.compareVersion("0.0", "0.0"));
        // Expected: 0

        // Test Case 12: First greater in middle revision
        System.out.println("Test 12 - '1.5.0' vs '1.4.9': " +
                sol.compareVersion("1.5.0", "1.4.9"));
        // Expected: 1

        // Test Case 13: Leading zeros in middle
        System.out.println("Test 13 - '1.00.1' vs '1.0.1': " +
                sol.compareVersionNoSplit("1.00.1", "1.0.1"));
        // Expected: 0

        // Test Case 14: Large numbers
        System.out.println("Test 14 - '99.99.99' vs '100.0.0': " +
                sol.compareVersion("99.99.99", "100.0.0"));
        // Expected: -1

        // Test Case 15: Different lengths
        System.out.println("Test 15 - '1.0.1' vs '1.0.1.0.0': " +
                sol.compareVersion("1.0.1", "1.0.1.0.0"));
        // Expected: 0

        System.out.println("\n✅ All test cases completed!");
    }
}

/*
 * INTERVIEW TIPS:
 * 1. Leading zeros don't matter (01 == 1)
 * 2. Trailing zeros don't matter (1.0 == 1.0.0)
 * 3. Integer.parseInt() automatically handles leading zeros
 * 4. Don't forget to handle different lengths
 * 5. Two-pointer approach saves space
 *
 * FOLLOW-UP QUESTIONS:
 * 1. What if versions can have alphabetic characters?
 * 2. What if versions can have negative numbers?
 * 3. Find the lowest version from a list
 * 4. Sort a list of versions
 * 5. Validate version number format
 *
 * COMPLEXITY COMPARISON:
 * | Approach | Time | Space | Best For |
 * |----------|------|-------|----------|
 * | Split | O(n+m) | O(n+m) | Simple, readable |
 * | No Split | O(n+m) | O(1) | Space-efficient |
 * | Helper | O(n+m) | O(1) | Clean code |
 *
 * KEY INSIGHTS:
 * - Integer.parseInt ignores leading zeros automatically
 * - Trailing .0 revisions don't affect result
 * - Can treat missing revisions as 0
 * - String length optimization with pointer approach
 *
 * RELATED PROBLEMS:
 * - Semantic Versioning (major.minor.patch)
 * - IP address validation (similar structure)
 * - Version comparison in package managers
 */


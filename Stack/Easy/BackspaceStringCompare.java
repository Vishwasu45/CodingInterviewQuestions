package Stack.Easy;

import java.util.*;

/**
 * Problem: Backspace String Compare - LeetCode 844
 *
 * Given two strings s and t, return true if they are equal when both are typed into empty text editors.
 * '#' means a backspace character.
 *
 * Note that after backspacing an empty text, the text will continue empty.
 *
 * Example 1:
 * Input: s = "ab#c", t = "ad#c"
 * Output: true
 * Explanation: Both s and t become "ac"
 *
 * Example 2:
 * Input: s = "ab##", t = "c#d#"
 * Output: true
 * Explanation: Both s and t become ""
 *
 * Example 3:
 * Input: s = "a#c", t = "b"
 * Output: false
 * Explanation: s becomes "c" while t becomes "b"
 *
 * @author Interview Prep
 */
public class BackspaceStringCompare {

    /**
     * Approach: Stack
     * - For each character, push to stack if not '#'
     * - If '#', pop from stack if not empty
     * - Compare final strings
     *
     * Time Complexity: O(n + m)
     * Space Complexity: O(n + m) for stacks
     */
    public boolean backspaceCompare(String s, String t) {
        return getProcessed(s).equals(getProcessed(t));
    }

    /**
     * Process string with backspace
     */
    private String getProcessed(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '#') {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                stack.push(c);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (char c : stack) {
            sb.append(c);
        }

        return sb.toString();
    }

    /**
     * Approach 2: Two Pointers (Optimal for space)
     * - Use two pointers from end
     * - Skip backspaces and compare characters
     *
     * Time Complexity: O(n + m)
     * Space Complexity: O(1)
     */
    public boolean backspaceCompareTwoPointer(String s, String t) {
        int i = s.length() - 1;
        int j = t.length() - 1;

        while (i >= 0 || j >= 0) {
            i = getNextValidIndex(s, i);
            j = getNextValidIndex(t, j);

            if (i >= 0 && j >= 0 && s.charAt(i) != t.charAt(j)) {
                return false;
            }

            if ((i >= 0) != (j >= 0)) {
                return false;
            }

            i--;
            j--;
        }

        return true;
    }

    /**
     * Get next valid character index (accounting for backspaces)
     */
    private int getNextValidIndex(String s, int index) {
        int backspaceCount = 0;

        while (index >= 0) {
            if (s.charAt(index) == '#') {
                backspaceCount++;
            } else if (backspaceCount > 0) {
                backspaceCount--;
            } else {
                break;
            }
            index--;
        }

        return index;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        BackspaceStringCompare solution = new BackspaceStringCompare();

        // Test Case 1
        System.out.println("Test 1: " + solution.backspaceCompare("ab#c", "ad#c")); // true

        // Test Case 2
        System.out.println("Test 2: " + solution.backspaceCompare("ab##", "c#d#")); // true

        // Test Case 3
        System.out.println("Test 3: " + solution.backspaceCompare("a#c", "b")); // false

        // Test Case 4
        System.out.println("Test 4: " + solution.backspaceCompare("abc###", "a")); // true
    }
}


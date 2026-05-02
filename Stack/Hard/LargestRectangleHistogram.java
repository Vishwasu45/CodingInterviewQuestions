package Stack.Hard;

import java.util.*;

/**
 * Problem: Largest Rectangle in Histogram - LeetCode 84
 *
 * Given an array of integers heights representing the histogram's bar height where the width of each
 * bar is 1, return the area of the largest rectangle in the histogram.
 *
 * Example 1:
 * Input: heights = [2, 1, 5, 6, 2, 3]
 * Output: 10
 * Explanation: The largest rectangle has area 10
 *
 * Example 2:
 * Input: heights = [2, 4]
 * Output: 4
 *
 * @author Interview Prep
 */
public class LargestRectangleHistogram {

    /**
     * Approach: Monotonic Stack (Optimal)
     * - Use stack to store bar indices
     * - For each bar, if shorter than stack top, calculate area with stack top bar
     * - Width extends from current position to last index in stack
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int largestRectangleArea(int[] heights) {
        if (heights == null || heights.length == 0)
            return 0;

        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;

        for (int i = 0; i < heights.length; i++) {
            // Pop bars taller than current and calculate area
            while (!stack.isEmpty() && heights[i] < heights[stack.peek()]) {
                int h = heights[stack.pop()];
                int w = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, h * w);
            }

            stack.push(i);
        }

        // Pop remaining bars
        while (!stack.isEmpty()) {
            int h = heights[stack.pop()];
            int w = stack.isEmpty() ? heights.length : heights.length - stack.peek() - 1;
            maxArea = Math.max(maxArea, h * w);
        }

        return maxArea;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        LargestRectangleHistogram solution = new LargestRectangleHistogram();

        // Test Case 1
        int[] heights1 = { 2, 1, 5, 6, 2, 3 };
        System.out.println("Test 1: " + solution.largestRectangleArea(heights1)); // 10

        // Test Case 2
        int[] heights2 = { 2, 4 };
        System.out.println("Test 2: " + solution.largestRectangleArea(heights2)); // 4

        // Test Case 3
        int[] heights3 = { 2, 1, 2 };
        System.out.println("Test 3: " + solution.largestRectangleArea(heights3)); // 2
    }
}


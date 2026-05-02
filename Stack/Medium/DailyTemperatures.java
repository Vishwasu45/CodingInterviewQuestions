package Stack.Medium;

import java.util.*;

/**
 * Problem: Daily Temperatures - LeetCode 739
 *
 * Given an array of integers temperatures represents the daily temperatures, return an array answer
 * such that answer[i] is the number of days you have to wait after the ith day to get a warmer temperature.
 * If there is no future day for which this is possible, keep answer[i] == 0.
 *
 * Example 1:
 * Input: temperatures = [73, 74, 75, 71, 69, 72, 76, 73]
 * Output: [1, 1, 4, 2, 1, 1, 0, 0]
 *
 * Example 2:
 * Input: temperatures = [30, 40, 50, 60]
 * Output: [1, 1, 1, 0]
 *
 * Example 3:
 * Input: temperatures = [30, 60, 90]
 * Output: [1, 1, 0]
 *
 * @author Interview Prep
 */
public class DailyTemperatures {

    /**
     * Approach: Monotonic Stack (Optimal)
     * - Use stack to store indices
     * - For each day, pop indices from stack if current temp is warmer
     * - Calculate days difference
     * - Continue for all days
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int[] dailyTemperatures(int[] temperatures) {
        if (temperatures == null || temperatures.length == 0)
            return new int[] {};

        int n = temperatures.length;
        int[] answer = new int[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            // Pop from stack while current temp is warmer
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prevIndex = stack.pop();
                answer[prevIndex] = i - prevIndex;
            }

            stack.push(i);
        }

        return answer;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        DailyTemperatures solution = new DailyTemperatures();

        // Test Case 1
        int[] temps1 = { 73, 74, 75, 71, 69, 72, 76, 73 };
        int[] result1 = solution.dailyTemperatures(temps1);
        System.out.println("Test 1: " + Arrays.toString(result1)); // [1, 1, 4, 2, 1, 1, 0, 0]

        // Test Case 2
        int[] temps2 = { 30, 40, 50, 60 };
        int[] result2 = solution.dailyTemperatures(temps2);
        System.out.println("Test 2: " + Arrays.toString(result2)); // [1, 1, 1, 0]

        // Test Case 3
        int[] temps3 = { 30, 60, 90 };
        int[] result3 = solution.dailyTemperatures(temps3);
        System.out.println("Test 3: " + Arrays.toString(result3)); // [1, 1, 0]
    }
}


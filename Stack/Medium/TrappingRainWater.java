package Stack.Medium;

import java.util.*;

/**
 * Problem: Trapping Rain Water II - LeetCode 407 (Hard, but placed in Medium for learning)
 * Problem: Basic Trapping Rain Water - LeetCode 42
 *
 * Given an elevation map represented as an array, where the array index is the terrain unit
 * and array value is the elevation, compute how much water it is able to trap after raining.
 *
 * Example 1:
 * Input: height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]
 * Output: 6
 * Explanation: Water can trap 6 units between indices 2 and 11
 *
 * Example 2:
 * Input: height = [4, 2, 0, 3, 2, 5]
 * Output: 9
 *
 * @author Interview Prep
 */
public class TrappingRainWater {

    /**
     * Approach 1: Monotonic Stack
     * - Use stack to store indices
     * - Process each bar from left to right
     * - When we find a bar taller than stack top, water can be trapped
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int trapStack(int[] height) {
        if (height == null || height.length == 0)
            return 0;

        Stack<Integer> stack = new Stack<>();
        int water = 0;

        for (int i = 0; i < height.length; i++) {
            // Pop and calculate water
            while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                int bottom = stack.pop();

                if (stack.isEmpty())
                    break;

                int h = Math.min(height[i], height[stack.peek()]) - height[bottom];
                int w = i - stack.peek() - 1;

                water += h * w;
            }

            stack.push(i);
        }

        return water;
    }

    /**
     * Approach 2: Two Pointers (Optimal)
     * - Maintain left and right pointers
     * - Track maximum height seen so far
     * - Water trapped = min of max_left and max_right - current height
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int trap(int[] height) {
        if (height == null || height.length < 3)
            return 0;

        int left = 0, right = height.length - 1;
        int maxLeft = 0, maxRight = 0;
        int water = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= maxLeft) {
                    maxLeft = height[left];
                } else {
                    water += maxLeft - height[left];
                }
                left++;
            } else {
                if (height[right] >= maxRight) {
                    maxRight = height[right];
                } else {
                    water += maxRight - height[right];
                }
                right--;
            }
        }

        return water;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        TrappingRainWater solution = new TrappingRainWater();

        // Test Case 1
        int[] height1 = { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 };
        System.out.println("Test 1: " + solution.trap(height1)); // 6

        // Test Case 2
        int[] height2 = { 4, 2, 0, 3, 2, 5 };
        System.out.println("Test 2: " + solution.trap(height2)); // 9

        // Test Case 3
        int[] height3 = { 2, 0, 2 };
        System.out.println("Test 3: " + solution.trap(height3)); // 2
    }
}


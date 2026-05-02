package Arrays.Hard;

/**
 * Problem: Largest Rectangle in Histogram - LeetCode 84
 * 
 * Find largest rectangle area in histogram.
 * 
 * Time: O(n), Space: O(n)
 */
public class LargestRectangleHistogram {

    public int largestRectangleArea(int[] heights) {
        java.util.Stack<Integer> stack = new java.util.Stack<>();
        int maxArea = 0;
        int n = heights.length;

        for (int i = 0; i <= n; i++) {
            int h = (i == n) ? 0 : heights[i];

            while (!stack.isEmpty() && h < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }

            stack.push(i);
        }

        return maxArea;
    }

    public static void main(String[] args) {
        LargestRectangleHistogram sol = new LargestRectangleHistogram();
        System.out.println("[2,1,5,6,2,3]: " + sol.largestRectangleArea(new int[] { 2, 1, 5, 6, 2, 3 })); // 10
        System.out.println("[2,4]: " + sol.largestRectangleArea(new int[] { 2, 4 })); // 4
    }
}

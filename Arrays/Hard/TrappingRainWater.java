package Arrays.Hard;

/**
 * Problem: Trapping Rain Water - LeetCode 42
 * 
 * Calculate how much water can be trapped.
 * 
 * Time: O(n), Space: O(1)
 */
public class TrappingRainWater {

    // Two pointers - O(1) space
    public int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int water = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax)
                    leftMax = height[left];
                else
                    water += leftMax - height[left];
                left++;
            } else {
                if (height[right] >= rightMax)
                    rightMax = height[right];
                else
                    water += rightMax - height[right];
                right--;
            }
        }

        return water;
    }

    // DP approach - O(n) space
    public int trapDP(int[] height) {
        if (height.length == 0)
            return 0;

        int n = height.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        leftMax[0] = height[0];
        for (int i = 1; i < n; i++)
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);

        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--)
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);

        int water = 0;
        for (int i = 0; i < n; i++) {
            water += Math.min(leftMax[i], rightMax[i]) - height[i];
        }

        return water;
    }

    public static void main(String[] args) {
        TrappingRainWater sol = new TrappingRainWater();
        System.out.println("[0,1,0,2,1,0,1,3,2,1,2,1]: " + sol.trap(new int[] { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 })); // 6
        System.out.println("[4,2,0,3,2,5]: " + sol.trapDP(new int[] { 4, 2, 0, 3, 2, 5 })); // 9
    }
}

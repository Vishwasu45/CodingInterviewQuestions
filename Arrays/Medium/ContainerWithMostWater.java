package Arrays.Medium;

/**
 * Problem: Container With Most Water - LeetCode 11
 * 
 * Find two lines that form container holding most water.
 * 
 * Time: O(n), Space: O(1)
 */
public class ContainerWithMostWater {

    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int maxWater = 0;

        while (left < right) {
            int h = Math.min(height[left], height[right]);
            int width = right - left;
            maxWater = Math.max(maxWater, h * width);

            if (height[left] < height[right])
                left++;
            else
                right--;
        }

        return maxWater;
    }

    public static void main(String[] args) {
        ContainerWithMostWater sol = new ContainerWithMostWater();
        System.out.println("[1,8,6,2,5,4,8,3,7]: " + sol.maxArea(new int[] { 1, 8, 6, 2, 5, 4, 8, 3, 7 })); // 49
    }
}

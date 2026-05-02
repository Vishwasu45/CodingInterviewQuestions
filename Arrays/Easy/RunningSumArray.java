package Arrays.Easy;

/**
 * Problem: Running Sum of 1d Array - LeetCode 1480
 * 
 * Return running sum (prefix sum) of array.
 * 
 * Time: O(n), Space: O(1) in-place
 */
public class RunningSumArray {

    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }
        return nums;
    }

    // Without modifying input
    public int[] runningSumNew(int[] nums) {
        int[] result = new int[nums.length];
        result[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            result[i] = result[i - 1] + nums[i];
        }

        return result;
    }

    public static void main(String[] args) {
        RunningSumArray sol = new RunningSumArray();
        System.out.println(java.util.Arrays.toString(sol.runningSumNew(new int[] { 1, 2, 3, 4 }))); // [1,3,6,10]
        System.out.println(java.util.Arrays.toString(sol.runningSumNew(new int[] { 1, 1, 1, 1, 1 }))); // [1,2,3,4,5]
    }
}

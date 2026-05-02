package Arrays.Easy;

/**
 * Problem: Rotate Array - LeetCode 189
 * 
 * Rotate array to right by k steps.
 * 
 * Time: O(n), Space: O(1)
 */
public class RotateArray {

    // Reverse approach
    public void rotate(int[] nums, int k) {
        k %= nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left++] = nums[right];
            nums[right--] = temp;
        }
    }

    // Cyclic replacement - O(n) time, O(1) space
    public void rotateCyclic(int[] nums, int k) {
        k %= nums.length;
        int count = 0;

        for (int start = 0; count < nums.length; start++) {
            int current = start;
            int prev = nums[start];

            do {
                int next = (current + k) % nums.length;
                int temp = nums[next];
                nums[next] = prev;
                prev = temp;
                current = next;
                count++;
            } while (start != current);
        }
    }

    public static void main(String[] args) {
        RotateArray sol = new RotateArray();
        int[] nums = { 1, 2, 3, 4, 5, 6, 7 };
        sol.rotate(nums, 3);
        System.out.println(java.util.Arrays.toString(nums)); // [5,6,7,1,2,3,4]
    }
}

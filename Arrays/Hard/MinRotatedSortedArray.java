package Arrays.Hard;

/**
 * Problem: Minimum in Rotated Sorted Array - LeetCode 153, 154
 * 
 * Find minimum element in rotated sorted array.
 * 
 * Time: O(log n), Space: O(1)
 */
public class MinRotatedSortedArray {

    // No duplicates - LeetCode 153
    public int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return nums[left];
    }

    // With duplicates - LeetCode 154
    public int findMinDuplicates(int[] nums) {
        int left = 0, right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else if (nums[mid] < nums[right]) {
                right = mid;
            } else {
                right--; // Handle duplicates
            }
        }

        return nums[left];
    }

    public static void main(String[] args) {
        MinRotatedSortedArray sol = new MinRotatedSortedArray();
        System.out.println("[3,4,5,1,2]: " + sol.findMin(new int[] { 3, 4, 5, 1, 2 })); // 1
        System.out.println("[2,2,2,0,1]: " + sol.findMinDuplicates(new int[] { 2, 2, 2, 0, 1 })); // 0
    }
}

package Arrays.Easy;

/**
 * Problem: Merge Sorted Arrays - LeetCode 88
 * 
 * Merge nums2 into nums1 (nums1 has extra space).
 * 
 * Time: O(n+m), Space: O(1)
 */
public class MergeSortedArrays {

    // Merge from end (optimal)
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1, j = n - 1, k = m + n - 1;

        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
    }

    public static void main(String[] args) {
        MergeSortedArrays sol = new MergeSortedArrays();
        int[] nums1 = { 1, 2, 3, 0, 0, 0 };
        int[] nums2 = { 2, 5, 6 };
        sol.merge(nums1, 3, nums2, 3);
        System.out.println(java.util.Arrays.toString(nums1)); // [1,2,2,3,5,6]
    }
}

package Arrays.Hard;

import java.util.*;

/**
 * Problem: Median of Two Sorted Arrays - LeetCode 4
 * 
 * Find median in O(log(m+n)) time.
 * 
 * Time: O(log(min(m,n))), Space: O(1)
 */
public class MedianTwoSortedArrays {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length, n = nums2.length;
        int left = 0, right = m;

        while (left <= right) {
            int partitionM = (left + right) / 2;
            int partitionN = (m + n + 1) / 2 - partitionM;

            int maxLeftM = (partitionM == 0) ? Integer.MIN_VALUE : nums1[partitionM - 1];
            int minRightM = (partitionM == m) ? Integer.MAX_VALUE : nums1[partitionM];

            int maxLeftN = (partitionN == 0) ? Integer.MIN_VALUE : nums2[partitionN - 1];
            int minRightN = (partitionN == n) ? Integer.MAX_VALUE : nums2[partitionN];

            if (maxLeftM <= minRightN && maxLeftN <= minRightM) {
                if ((m + n) % 2 == 0) {
                    return (Math.max(maxLeftM, maxLeftN) + Math.min(minRightM, minRightN)) / 2.0;
                } else {
                    return Math.max(maxLeftM, maxLeftN);
                }
            } else if (maxLeftM > minRightN) {
                right = partitionM - 1;
            } else {
                left = partitionM + 1;
            }
        }

        throw new IllegalArgumentException("Input arrays are not sorted");
    }

    public static void main(String[] args) {
        MedianTwoSortedArrays sol = new MedianTwoSortedArrays();
        System.out.println("[1,3], [2]: " + sol.findMedianSortedArrays(new int[] { 1, 3 }, new int[] { 2 })); // 2.0
        System.out.println("[1,2], [3,4]: " + sol.findMedianSortedArrays(new int[] { 1, 2 }, new int[] { 3, 4 })); // 2.5
    }
}

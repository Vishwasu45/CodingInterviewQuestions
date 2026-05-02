package Arrays.Easy;

import java.util.*;

/**
 * Problem: Intersection of Two Arrays - LeetCode 349 & 350
 * 
 * Find common elements. LeetCode 350 includes duplicates.
 * 
 * Time: O(n+m), Space: O(min(n,m))
 */
public class IntersectionOfArrays {

    // LeetCode 349 - Unique intersection
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> result = new HashSet<>();

        for (int n : nums1)
            set1.add(n);
        for (int n : nums2)
            if (set1.contains(n))
                result.add(n);

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    // LeetCode 350 - With duplicates
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();

        for (int n : nums1)
            map.put(n, map.getOrDefault(n, 0) + 1);

        for (int n : nums2) {
            if (map.getOrDefault(n, 0) > 0) {
                result.add(n);
                map.put(n, map.get(n) - 1);
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        IntersectionOfArrays sol = new IntersectionOfArrays();
        System.out.println(Arrays.toString(sol.intersection(new int[] { 1, 2, 2, 1 }, new int[] { 2, 2 }))); // [2]
        System.out.println(Arrays.toString(sol.intersect(new int[] { 1, 2, 2, 1 }, new int[] { 2, 2 }))); // [2,2]
    }
}

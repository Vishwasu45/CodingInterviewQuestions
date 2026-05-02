package Arrays.Hard;

import java.util.*;

/**
 * Problem: Insert Interval - LeetCode 57
 * 
 * Insert new interval and merge if necessary.
 * 
 * Time: O(n), Space: O(n)
 */
public class InsertInterval {

    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0, n = intervals.length;

        // Add intervals before newInterval
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i++]);
        }

        // Merge overlapping intervals
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        result.add(newInterval);

        // Add remaining intervals
        while (i < n) {
            result.add(intervals[i++]);
        }

        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {
        InsertInterval sol = new InsertInterval();
        int[][] result = sol.insert(new int[][] { { 1, 3 }, { 6, 9 } }, new int[] { 2, 5 });
        for (int[] interval : result)
            System.out.print(Arrays.toString(interval) + " "); // [[1,5],[6,9]]
    }
}

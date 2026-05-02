package String.Medium;

import java.util.*;

/**
 * Problem: Partition Labels - LeetCode 763
 * 
 * Partition string so each letter appears in at most one part.
 * Return sizes of these parts.
 * 
 * Time: O(n), Space: O(1)
 */
public class PartitionLabels {

    public List<Integer> partitionLabels(String s) {
        List<Integer> result = new ArrayList<>();
        int[] lastIndex = new int[26];

        // Record last occurrence of each character
        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }

        int start = 0, end = 0;

        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, lastIndex[s.charAt(i) - 'a']);

            if (i == end) {
                result.add(end - start + 1);
                start = i + 1;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        PartitionLabels sol = new PartitionLabels();
        System.out.println("'ababcbacadefegdehijhklij': " +
                sol.partitionLabels("ababcbacadefegdehijhklij")); // [9, 7, 8]
        System.out.println("'eccbbbbdec': " + sol.partitionLabels("eccbbbbdec")); // [10]
    }
}

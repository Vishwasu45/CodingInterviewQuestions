package Arrays.Medium;

import java.util.*;

/**
 * Problem: Top K Frequent Elements - LeetCode 347
 * 
 * Return k most frequent elements.
 * 
 * Time: O(n), Space: O(n)
 */
public class TopKFrequentElements {

    // Bucket Sort - O(n)
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int n : nums)
            count.put(n, count.getOrDefault(n, 0) + 1);

        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new List[nums.length + 1];
        for (int key : count.keySet()) {
            int freq = count.get(key);
            if (buckets[freq] == null)
                buckets[freq] = new ArrayList<>();
            buckets[freq].add(key);
        }

        int[] result = new int[k];
        int idx = 0;
        for (int i = buckets.length - 1; i >= 0 && idx < k; i--) {
            if (buckets[i] != null) {
                for (int n : buckets[i]) {
                    result[idx++] = n;
                    if (idx == k)
                        break;
                }
            }
        }

        return result;
    }

    // Heap - O(n log k)
    public int[] topKFrequentHeap(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int n : nums)
            count.put(n, count.getOrDefault(n, 0) + 1);

        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> count.get(a) - count.get(b));

        for (int n : count.keySet()) {
            heap.offer(n);
            if (heap.size() > k)
                heap.poll();
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++)
            result[i] = heap.poll();
        return result;
    }

    public static void main(String[] args) {
        TopKFrequentElements sol = new TopKFrequentElements();
        System.out.println(Arrays.toString(sol.topKFrequent(new int[] { 1, 1, 1, 2, 2, 3 }, 2))); // [1,2]
    }
}

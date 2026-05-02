package HashMap.Hard;

import java.util.*;

/**
 * Problem: Word Ladder - LeetCode 127
 *
 * A transformation sequence from word beginWord to word endWord using a dictionary wordList is a sequence
 * of words beginWord -> s1 -> s2 -> ... -> sk such that:
 * - Each adjacent pair differs by a single letter.
 * - Every si for 1 <= i <= k is in wordList. Note that beginWord does not need to be in wordList.
 * - sk == endWord
 *
 * Given two words, beginWord and endWord, and a dictionary wordList, return the number of words in the
 * shortest transformation sequence from beginWord to endWord, or 0 if no such sequence exists.
 *
 * Example 1:
 * Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
 * Output: 5
 * Explanation: One shortest transformation sequence is "hit" -> "hot" -> "dot" -> "dog" -> "cog"
 *
 * @author Interview Prep
 */
public class WordLadder {

    /**
     * Approach: BFS (Optimal)
     * - Use BFS to find shortest path
     * - For each word, generate all possible one-letter transformations
     * - Check if transformation is in word list
     * - Continue until we reach endWord or exhaust all possibilities
     *
     * Time Complexity: O(N * L * 26) where N is words count, L is word length
     * Space Complexity: O(N)
     */
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (wordList == null || wordList.isEmpty() || !wordList.contains(endWord)) {
            return 0;
        }

        Set<String> words = new HashSet<>(wordList);
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer(beginWord);
        visited.add(beginWord);

        int level = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                String current = queue.poll();

                if (current.equals(endWord)) {
                    return level;
                }

                // Generate all neighbors
                for (String neighbor : getNeighbors(current, words)) {
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        queue.offer(neighbor);
                    }
                }
            }

            level++;
        }

        return 0;
    }

    /**
     * Get all neighbors (one letter difference)
     */
    private List<String> getNeighbors(String word, Set<String> words) {
        List<String> neighbors = new ArrayList<>();
        char[] chars = word.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            char original = chars[i];

            for (char c = 'a'; c <= 'z'; c++) {
                if (c == original)
                    continue;

                chars[i] = c;
                String newWord = new String(chars);

                if (words.contains(newWord)) {
                    neighbors.add(newWord);
                }
            }

            chars[i] = original;
        }

        return neighbors;
    }

    /**
     * Test Cases
     */
    public static void main(String[] args) {
        WordLadder solution = new WordLadder();

        // Test Case 1
        List<String> wordList1 = Arrays.asList("hot", "dot", "dog", "lot", "log", "cog");
        System.out.println("Test 1: " + solution.ladderLength("hit", "cog", wordList1)); // 5

        // Test Case 2
        List<String> wordList2 = Arrays.asList("hot", "dot", "dog", "lot", "log");
        System.out.println("Test 2: " + solution.ladderLength("hit", "cog", wordList2)); // 0
    }
}


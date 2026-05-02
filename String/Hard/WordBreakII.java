package String.Hard;

import java.util.*;

/**
 * Problem: Word Break II - LeetCode 140
 * 
 * Return all possible sentence combinations.
 * 
 * Time: O(2^n), Space: O(2^n)
 */
public class WordBreakII {

    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        Map<Integer, List<String>> memo = new HashMap<>();
        return backtrack(s, 0, wordSet, memo);
    }

    private List<String> backtrack(String s, int start, Set<String> wordSet,
            Map<Integer, List<String>> memo) {
        if (memo.containsKey(start))
            return memo.get(start);

        List<String> result = new ArrayList<>();

        if (start == s.length()) {
            result.add("");
            return result;
        }

        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);

            if (wordSet.contains(word)) {
                List<String> sublist = backtrack(s, end, wordSet, memo);

                for (String sub : sublist) {
                    result.add(word + (sub.isEmpty() ? "" : " " + sub));
                }
            }
        }

        memo.put(start, result);
        return result;
    }

    public static void main(String[] args) {
        WordBreakII sol = new WordBreakII();
        List<String> dict = Arrays.asList("cat", "cats", "and", "sand", "dog");
        System.out.println("'catsanddog': " + sol.wordBreak("catsanddog", dict));
        // ["cats and dog","cat sand dog"]
    }
}

# HashMap Problems

This section covers HashMap/HashTable problems commonly asked in coding interviews.

## Overview

HashMaps are crucial for solving problems involving:
- Frequency counting
- Caching and lookup optimization
- Finding pairs/duplicates
- Grouping elements

## Problem Classification

### Easy Problems (4 problems)
| # | Problem | Difficulty | Key Concepts | Time | Space |
|---|---------|-----------|--------------|------|-------|
| 1 | Two Sum | Easy | HashMap, Two Pointers | O(n) | O(n) |
| 2 | Contains Duplicate | Easy | HashSet | O(n) | O(n) |
| 3 | Majority Element | Easy | HashMap, Boyer-Moore | O(n) | O(n) / O(1) |
| 4 | Intersection of Arrays | Easy | HashSet, Two Pointers | O(n+m) | O(min(n,m)) |

**Key Learnings**:
- Basic HashMap usage for fast lookups
- HashSet for uniqueness checks
- Two pointer technique for sorted arrays

### Medium Problems (4 problems)
| # | Problem | Difficulty | Key Concepts | Time | Space |
|---|---------|-----------|--------------|------|-------|
| 1 | Group Anagrams | Medium | HashMap, Sorting | O(n*k log k) | O(n*k) |
| 2 | Top K Frequent Elements | Medium | Min Heap, Bucket Sort | O(n log k) | O(n) |
| 3 | Subarray Sum Equals K | Medium | Prefix Sum, HashMap | O(n) | O(n) |
| 4 | Longest Substring Without Repeating | Medium | Sliding Window, HashMap | O(n) | O(min(m,n)) |

**Key Learnings**:
- Prefix sum technique for range queries
- Sliding window with HashMap
- Heap for top-k problems
- Bucket sort for frequency-based problems

### Hard Problems (2 problems)
| # | Problem | Difficulty | Key Concepts | Time | Space |
|---|---------|-----------|--------------|------|-------|
| 1 | LRU Cache | Hard | HashMap, Doubly Linked List | O(1) | O(capacity) |
| 2 | Word Ladder | Hard | BFS, HashMap, Graph | O(N*L*26) | O(N) |

**Key Learnings**:
- LRU Cache design with HashMap + DLL
- BFS for shortest path
- Graph transformation problems

## Interview Tips

1. **HashMap vs HashSet**: Use HashMap when you need value mapping, HashSet for existence checks
2. **Collision Handling**: Understand load factor and resizing
3. **Time Complexity**: HashMap operations are O(1) average, O(n) worst case
4. **Frequency Counting**: Classic use case for HashMap
5. **Two-pass vs Single-pass**: Optimize to single pass when possible

## Common Patterns

### Pattern 1: Frequency Counter
```java
Map<Integer, Integer> map = new HashMap<>();
for (int num : nums) {
    map.put(num, map.getOrDefault(num, 0) + 1);
}
```

### Pattern 2: Two Sum Variant
```java
Map<Integer, Integer> map = new HashMap<>();
for (int num : nums) {
    if (map.containsKey(target - num)) {
        // Found pair
    }
    map.put(num, i);
}
```

### Pattern 3: Prefix Sum
```java
Map<Integer, Integer> prefixCount = new HashMap<>();
prefixCount.put(0, 1);
int prefixSum = 0;
for (int num : nums) {
    prefixSum += num;
    if (prefixCount.containsKey(prefixSum - k)) {
        // Found subarray
    }
    prefixCount.put(prefixSum, prefixCount.getOrDefault(prefixSum, 0) + 1);
}
```

### Pattern 4: Sliding Window
```java
Map<Character, Integer> window = new HashMap<>();
int left = 0;
for (int right = 0; right < s.length(); right++) {
    window.put(s.charAt(right), window.getOrDefault(s.charAt(right), 0) + 1);
    
    while (/* condition */) {
        // Shrink window
        left++;
    }
}
```

## Must-Know Concepts

- [ ] HashMap vs TreeMap vs ConcurrentHashMap
- [ ] Load factor and resizing
- [ ] Collision resolution: separate chaining, open addressing
- [ ] Distributed hashing for system design
- [ ] LRU/LFU Cache implementation
- [ ] Prefix sum technique
- [ ] Sliding window with HashMap

## Related Problems

- 3Sum (Two Sum variant)
- K-Sum
- Design HashMap
- Design HashSet
- First Unique Character in String
- Copy List with Random Pointer

## Resources

- **Time Complexities**: Average O(1), Worst O(n)
- **Space Complexity**: O(n) for storage
- **When to use**: Frequency, caching, quick lookup
- **Trade-offs**: Space for time, O(n) worst case

---

Last Updated: February 2026


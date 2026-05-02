# Quick Reference Card - Interview Prep

## Time Complexity Cheat Sheet

```
Excellent      O(1)              Constant time
Good           O(log n)          Binary search
Good           O(n)              Linear scan
Acceptable     O(n log n)        Sorting
Slow           O(n²)             Nested loops
Very Slow      O(n³)             Triple nested loops
Too Slow       O(2^n)            Exponential
Way Too Slow   O(n!)             Factorial
```

## Data Structure Operations

```
Array/List
├── Access: O(1)
├── Search: O(n) / O(log n) if sorted
├── Insert: O(n)
└── Delete: O(n)

HashMap/HashSet
├── Access: O(1) average, O(n) worst
├── Search: O(1) average, O(n) worst
├── Insert: O(1) average
└── Delete: O(1) average

LinkedList
├── Access: O(n)
├── Search: O(n)
├── Insert: O(1) if position known
└── Delete: O(1) if position known

Binary Search Tree
├── Access: O(log n) average, O(n) worst
├── Search: O(log n) average, O(n) worst
├── Insert: O(log n) average, O(n) worst
└── Delete: O(log n) average, O(n) worst

Min/Max Heap
├── Access Min/Max: O(1)
├── Insert: O(log n)
├── Delete Min/Max: O(log n)
└── Search: O(n)
```

## Common Sorting Algorithms

```
Quick Sort       O(n log n) avg    O(1) space      Divide & conquer
Merge Sort       O(n log n)        O(n) space      Stable sort
Heap Sort        O(n log n)        O(1) space      In-place
Bubble Sort      O(n²)             O(1) space      Simple
Insertion Sort   O(n²)             O(1) space      Small arrays
```

## Two Pointers Pattern

```
Use when:
- Find pair with target sum
- Remove duplicates
- Palindrome check
- Container with most water

Template:
int left = 0, right = n - 1;
while (left < right) {
    if (condition) {
        result
    } else if (arr[left] < arr[right]) {
        left++;
    } else {
        right--;
    }
}
```

## Sliding Window Pattern

```
Use when:
- Subarray/substring problems
- Longest/shortest substring
- Window sum/average

Template:
int left = 0;
for (int right = 0; right < n; right++) {
    window operations
    
    while (shrink condition) {
        left++;
    }
    
    result = max/min(result, window)
}
```

## Binary Search Pattern

```
Template:
int left = 0, right = n - 1;
while (left <= right) {
    int mid = left + (right - left) / 2;
    
    if (arr[mid] == target) {
        return mid;
    } else if (arr[mid] < target) {
        left = mid + 1;
    } else {
        right = mid - 1;
    }
}
return -1; // not found
```

## Recursion Pattern

```
Base Case:
if (base condition) {
    return base value;
}

Recursive Case:
return recursive_function(smaller_problem) + current_logic
```

## DFS/BFS Pattern

```
DFS (Recursion):
void dfs(TreeNode node) {
    if (node == null) return;
    process(node);
    dfs(node.left);
    dfs(node.right);
}

BFS (Queue):
Queue<TreeNode> q = new LinkedList<>();
q.offer(root);
while (!q.isEmpty()) {
    TreeNode node = q.poll();
    process(node);
    if (node.left != null) q.offer(node.left);
    if (node.right != null) q.offer(node.right);
}
```

## Tree Traversals

```
Pre-order:  Root → Left → Right   (Use for copying)
In-order:   Left → Root → Right   (Use for BST sorting)
Post-order: Left → Right → Root   (Use for deletion)
Level-order: Level by level       (Use for BFS)
```

## Common Patterns to Recognize

```
Problem asks for        Use
─────────────────────────────────────────
Most frequent elements  Min Heap / Bucket Sort
Pair with target sum    HashMap
Sorted subarray         Two Pointers
Shortest subarray       Sliding Window
Duplicate/Missing       XOR / HashSet
Majority element        Boyer-Moore
Path in tree           DFS/Recursion
Level order            BFS/Queue
Longest substring      HashMap + Sliding Window
Median of array        Heap / Two pointer
```

## Complexity Approximations

```
For n = 10:
    O(1): 1 operation
    O(log n): 3 operations
    O(n): 10 operations
    O(n log n): 33 operations
    O(n²): 100 operations
    
For n = 1,000:
    O(1): 1
    O(log n): 10
    O(n): 1,000
    O(n log n): 10,000
    O(n²): 1,000,000
    
For n = 1,000,000:
    O(1): 1
    O(log n): 20
    O(n): 1,000,000
    O(n log n): 20,000,000
    O(n²): Too large!
```

## Design Pattern Quick Reference

```
Creational Patterns (Object Creation)
├── Singleton: One instance only
├── Factory: Create objects without specifying classes
├── Builder: Create complex objects step by step
├── Abstract Factory: Create families of related objects
└── Prototype: Create objects by cloning

Structural Patterns (Object Composition)
├── Adapter: Make incompatible interfaces work
├── Decorator: Add behavior to objects dynamically
├── Facade: Simplify complex subsystem
├── Proxy: Provide placeholder/substitute
└── Bridge: Decouple abstraction from implementation

Behavioral Patterns (Object Collaboration)
├── Strategy: Define interchangeable algorithms
├── Observer: Notify multiple objects of state change
├── Command: Encapsulate request as object
├── State: Alter behavior based on state
└── Template Method: Define algorithm skeleton

Architectural Patterns
├── MVC: Model-View-Controller
├── MVP: Model-View-Presenter
├── MVVM: Model-View-ViewModel
├── Microservices: Service-oriented architecture
└── DI: Dependency Injection
```

## Microservices Key Concepts

```
API Gateway: Single entry point
├── Authentication
├── Rate limiting
└── Load balancing

Service Discovery
├── Eureka: Netflix service discovery
├── Consul: HashiCorp service discovery
└── Kubernetes DNS

Circuit Breaker
├── CLOSED: Normal operation
├── OPEN: Failing state
└── HALF_OPEN: Testing state

Saga Pattern
├── Orchestration: Centralized coordination
└── Choreography: Event-driven coordination

Distributed Tracing
├── Span: Single request unit
├── Trace: Complete request journey
└── Zipkin/Jaeger: Tracing tools
```

## Interview Day Checklist

```
Before:
☐ Good sleep (8 hours)
☐ Healthy breakfast
☐ Shower and fresh clothes
☐ Review quick reference
☐ Arrive 15 min early

During:
☐ Take 5 deep breaths
☐ Listen carefully
☐ Ask clarifying questions
☐ Think out loud
☐ Write pseudocode first
☐ Code cleanly
☐ Test edge cases
☐ Discuss complexity

After:
☐ Ask questions about role
☐ Thank interviewer
☐ Ask timeline
☐ Follow up with thank you email
```

## Weak Areas Identification

```
If you struggle with:

Strings → Study: Sliding window, 2 pointers, DP
Trees → Study: Recursion, DFS, Traversals
Graphs → Study: DFS, BFS, Union-find
DP → Study: Memoization, Bottom-up, Patterns
Greedy → Study: Problem analysis, Proof sketches
Math → Study: Number theory, Combinatorics
Bit Manipulation → Study: Binary operations, Tricks
```

## Interview Success Formula

```
Success = 
    (30% Problem Solving) +
    (30% Communication) +
    (20% Code Quality) +
    (15% Optimization) +
    (5% Luck)

Maximize these:
- Solve diverse problems ✓
- Explain your thinking ✓
- Write clean code ✓
- Discuss trade-offs ✓
```

## Resources Quick Links

```
Practice Platforms:
- LeetCode: www.leetcode.com
- InterviewBit: www.interviewbit.com

Learning Resources:
- NeetCode YouTube: @NeetCode
- Abdul Bari YouTube: @Abdul Bari
- System Design Primer: GitHub repo

Study Materials:
- Cracking the Coding Interview (Book)
- System Design Interview (Book)
- This Repository: All patterns + problems
```

## Last Minute Tips

1. **Read questions carefully** - Most mistakes come from misunderstanding
2. **Don't rush coding** - Discuss approach first (2 min)
3. **Test as you code** - Catch bugs early
4. **Handle edge cases** - Empty, null, single element
5. **Optimize last** - Get it working first
6. **Communicate constantly** - Think out loud
7. **Stay calm** - Pressure is normal
8. **Ask for hints** - Shows problem-solving, not weakness

---

**Print this card and review 30 minutes before your interview!**

Good luck! 🚀


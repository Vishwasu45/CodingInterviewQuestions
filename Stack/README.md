# Stack Problems

This section covers Stack problems commonly asked in coding interviews.

## Overview

Stacks are crucial for:
- Expression evaluation and parsing
- Backtracking and undo/redo functionality
- Matching parentheses and brackets
- Depth-first traversal
- Monotonic stack pattern

## Problem Classification

### Easy Problems (2 problems)
| # | Problem | Difficulty | Key Concepts | Time | Space |
|---|---------|-----------|--------------|------|-------|
| 1 | Valid Parentheses | Easy | Stack, Matching | O(n) | O(n) |
| 2 | Min Stack | Easy | Dual Stack | O(1) | O(n) |
| 3 | Backspace String Compare | Easy | Stack/Two Pointers | O(n+m) | O(n+m) or O(1) |

**Key Learnings**:
- Basic stack operations (push, pop, peek)
- Dual stack pattern for min value
- Character matching logic

### Medium Problems (3 problems)
| # | Problem | Difficulty | Key Concepts | Time | Space |
|---|---------|-----------|--------------|------|-------|
| 1 | Evaluate Reverse Polish Notation | Medium | Stack, Operations | O(n) | O(n) |
| 2 | Daily Temperatures | Medium | Monotonic Stack | O(n) | O(n) |
| 3 | Trapping Rain Water | Medium | Two Pointers/Stack | O(n) | O(n) or O(1) |

**Key Learnings**:
- Monotonic stack pattern
- Expression evaluation
- Efficient water trapping calculation

### Hard Problems (1 problem)
| # | Problem | Difficulty | Key Concepts | Time | Space |
|---|---------|-----------|--------------|------|-------|
| 1 | Largest Rectangle in Histogram | Hard | Monotonic Stack | O(n) | O(n) |

**Key Learnings**:
- Advanced monotonic stack application
- Area calculation optimization

## Interview Tips

1. **Monotonic Stack**: One of the most powerful patterns - master it
2. **Dual Stack**: For problems requiring min/max values
3. **LIFO Property**: Use stack when you need reverse order processing
4. **Expression Parsing**: Essential for calculator problems
5. **Space Optimization**: Try to optimize space for backtracking problems

## Common Patterns

### Pattern 1: Basic Stack Operations
```java
Stack<Integer> stack = new Stack<>();
stack.push(val);
int top = stack.peek();
int popped = stack.pop();
boolean isEmpty = stack.isEmpty();
```

### Pattern 2: Valid Parentheses
```java
Stack<Character> stack = new Stack<>();
for (char c : s.toCharArray()) {
    if (isOpening(c)) {
        stack.push(c);
    } else {
        if (stack.isEmpty() || !matches(stack.pop(), c)) {
            return false;
        }
    }
}
return stack.isEmpty();
```

### Pattern 3: Monotonic Stack
```java
Stack<Integer> stack = new Stack<>();
for (int i = 0; i < n; i++) {
    while (!stack.isEmpty() && arr[i] > arr[stack.peek()]) {
        int index = stack.pop();
        // Process index
    }
    stack.push(i);
}
```

### Pattern 4: Dual Stack for Min
```java
Stack<Integer> mainStack = new Stack<>();
Stack<Integer> minStack = new Stack<>();

public void push(int val) {
    mainStack.push(val);
    if (minStack.isEmpty() || val <= minStack.peek()) {
        minStack.push(val);
    }
}

public int getMin() {
    return minStack.peek();
}
```

## Must-Know Concepts

- [ ] Basic stack operations (LIFO)
- [ ] Valid parentheses matching
- [ ] Expression evaluation
- [ ] Infix to postfix conversion
- [ ] Monotonic stack pattern
- [ ] Stack-based DFS
- [ ] Backtracking with stack
- [ ] Min/Max stack
- [ ] Nearest element problems

## Monotonic Stack Problems

The monotonic stack pattern is used for:
- Finding next greater/smaller element
- Daily temperatures
- Trapping rain water
- Largest rectangle in histogram
- Stock span

**When to use**: When you need to find nearest element with a certain property

## Edge Cases to Handle

- Empty stack operations
- Single element
- All elements increasing/decreasing
- Duplicate values
- Negative numbers
- Very large numbers

## Related Problems

- Next Greater Element
- Next Smaller Element
- Stock Span Problem
- Simplify Path
- Basic Calculator
- Decode String
- Asteroid Collision
- Remove K Digits

## Complexity Analysis

| Operation | Time | Space |
|-----------|------|-------|
| Push | O(1) | - |
| Pop | O(1) | - |
| Peek | O(1) | - |
| IsEmpty | O(1) | - |
| Parse Expression | O(n) | O(n) |
| Monotonic Stack | O(n) | O(n) |

## Practice Strategy

1. **Start with valid parentheses** - Fundamental problem
2. **Learn monotonic stack pattern** - Most powerful technique
3. **Implement min/max stack** - Common interview question
4. **Expression evaluation** - Calculator problems
5. **Combine with DFS** - Tree/graph problems

## Comparison: Stack vs Other Structures

| Problem | Stack | Queue | Priority Queue | HashMap |
|---------|-------|-------|----------------|---------|
| Parentheses | ✓ | | | |
| BFS | | ✓ | | |
| Dijkstra | | | ✓ | |
| LRU Cache | | | | ✓ |
| DFS | ✓ | | | |

---

Last Updated: February 2026


# Tree Problems

This section covers Binary Tree problems commonly asked in coding interviews.

## Overview

Trees are fundamental for understanding:
- Recursive algorithms and backtracking
- Tree traversals (inorder, preorder, postorder, level order)
- Binary Search Trees and balanced trees
- Path problems and tree dynamics
- Graph algorithms (trees are special graphs)

## Problem Classification

### Easy Problems (4 problems)
| # | Problem | Difficulty | Key Concepts | Time | Space |
|---|---------|-----------|--------------|------|-------|
| 1 | Binary Tree Inorder Traversal | Easy | Recursion/Stack | O(n) | O(h) |
| 2 | Binary Tree Level Order | Easy | BFS/Queue | O(n) | O(w) |
| 3 | Invert Binary Tree | Easy | Recursion | O(n) | O(h) |
| 4 | Maximum Depth | Easy | Recursion, DFS | O(n) | O(h) |

**Key Learnings**:
- Tree traversal methods (recursive and iterative)
- BFS with queue
- Simple recursion on trees
- Understanding tree height and depth

### Medium Problems (3 problems)
| # | Problem | Difficulty | Key Concepts | Time | Space |
|---|---------|-----------|--------------|------|-------|
| 1 | Binary Tree Zigzag Traversal | Medium | BFS, Level Order | O(n) | O(w) |
| 2 | Validate Binary Search Tree | Medium | BST Properties, DFS | O(n) | O(h) |
| 3 | Lowest Common Ancestor (BST) | Medium | BST, Recursion | O(log n) | O(h) |

**Key Learnings**:
- Modified level order traversal
- BST property validation
- LCA concept and implementation
- Min/Max bound tracking

### Hard Problems (2 problems)
| # | Problem | Difficulty | Key Concepts | Time | Space |
|---|---------|-----------|--------------|------|-------|
| 1 | Binary Tree Max Path Sum | Hard | DFS, Recursion | O(n) | O(h) |
| 2 | Serialize & Deserialize | Hard | Tree Encoding, DFS | O(n) | O(n) |

**Key Learnings**:
- Complex path problems
- Tracking global state
- Tree serialization techniques
- Encoding/decoding algorithms

## Interview Tips

1. **Use Recursion**: Trees are naturally recursive - embrace it
2. **Understand Properties**: Know difference between BST and Binary Tree
3. **Traversal Methods**: Master all four main traversals
4. **DFS vs BFS**: DFS for depth problems, BFS for level-based problems
5. **Null Handling**: Always check for null nodes early

## Tree Traversal Methods

### Pre-order (Root, Left, Right)
```java
void preorder(TreeNode root) {
    if (root == null) return;
    System.out.println(root.val);
    preorder(root.left);
    preorder(root.right);
}
```

### In-order (Left, Root, Right) - Gives sorted output for BST
```java
void inorder(TreeNode root) {
    if (root == null) return;
    inorder(root.left);
    System.out.println(root.val);
    inorder(root.right);
}
```

### Post-order (Left, Right, Root)
```java
void postorder(TreeNode root) {
    if (root == null) return;
    postorder(root.left);
    postorder(root.right);
    System.out.println(root.val);
}
```

### Level-order (BFS)
```java
void levelorder(TreeNode root) {
    if (root == null) return;
    Queue<TreeNode> q = new LinkedList<>();
    q.offer(root);
    while (!q.isEmpty()) {
        TreeNode node = q.poll();
        System.out.println(node.val);
        if (node.left != null) q.offer(node.left);
        if (node.right != null) q.offer(node.right);
    }
}
```

## Common Patterns

### Pattern 1: DFS with Return Value
```java
int dfs(TreeNode node) {
    if (node == null) return 0;
    
    int left = dfs(node.left);
    int right = dfs(node.right);
    
    // Combine results
    return Math.max(left, right) + 1;
}
```

### Pattern 2: DFS with Global State
```java
private int result = Integer.MIN_VALUE;

int dfs(TreeNode node) {
    if (node == null) return 0;
    
    int left = dfs(node.left);
    int right = dfs(node.right);
    
    int currentPath = node.val + Math.max(left, right);
    result = Math.max(result, currentPath);
    
    return currentPath;
}
```

### Pattern 3: BST Validation with Bounds
```java
boolean isValidBST(TreeNode root, Integer min, Integer max) {
    if (root == null) return true;
    
    if ((min != null && root.val <= min) || 
        (max != null && root.val >= max)) {
        return false;
    }
    
    return isValidBST(root.left, min, root.val) &&
           isValidBST(root.right, root.val, max);
}
```

### Pattern 4: Path Finding
```java
void findPaths(TreeNode node, List<Integer> path, List<List<Integer>> result) {
    if (node == null) return;
    
    path.add(node.val);
    
    if (node.left == null && node.right == null) {
        result.add(new ArrayList<>(path));
    } else {
        findPaths(node.left, path, result);
        findPaths(node.right, path, result);
    }
    
    path.remove(path.size() - 1);
}
```

## Must-Know Concepts

- [ ] Tree terminology: root, leaf, height, depth, balance
- [ ] All four traversals (recursive and iterative)
- [ ] Binary Search Tree properties
- [ ] Tree DP (dynamic programming on trees)
- [ ] LCA (Lowest Common Ancestor)
- [ ] Path problems and tracking
- [ ] Tree serialization
- [ ] Balanced trees (AVL, Red-Black)
- [ ] Segment trees and interval trees
- [ ] Recursive decomposition

## BST vs Binary Tree

| Aspect | Binary Tree | Binary Search Tree |
|--------|-------------|-------------------|
| Property | No ordering | Left < Root < Right |
| Search | O(n) | O(log n) average |
| Insert | O(1) | O(log n) average |
| In-order Traversal | Any | Sorted |
| Use Case | General structure | Sorted data access |

## Complexity Analysis

| Operation | Time | Space |
|-----------|------|-------|
| Traversal | O(n) | O(h) |
| Search (BST) | O(log n) avg, O(n) worst | O(h) |
| Insert (BST) | O(log n) avg, O(n) worst | O(h) |
| Delete (BST) | O(log n) avg, O(n) worst | O(h) |
| Level Order | O(n) | O(w) |

## Related Problems

- Construct Binary Tree from Traversals
- Word Search II (Trie)
- Lowest Common Ancestor (General Tree)
- Convert Sorted Array/List to BST
- Vertical Order Traversal
- Right View of Tree
- Binary Tree Cameras
- Distribute Coins in Binary Tree

## Tree Construction Problems

- Construct from Preorder & Inorder
- Construct from Inorder & Postorder
- Construct from Level Order
- Construct BST from Preorder

## Path & Sum Problems

- Binary Tree Path Sum
- Path Sum III (Prefix Sum)
- Root to Leaf Paths
- Maximum Path Sum
- Minimum Path Sum

## Practice Strategy

1. **Start with basic traversals** - Master all four methods
2. **Learn recursion patterns** - Most problems use DFS
3. **Understand BST properties** - Used in many problems
4. **Practice path problems** - Common in interviews
5. **Try tree DP** - Advanced technique for optimization

## Template for Tree Problems

```java
class Solution {
    public Type solve(TreeNode root) {
        // Base case
        if (root == null) return null;
        
        // Left subtree
        Type left = solve(root.left);
        
        // Right subtree
        Type right = solve(root.right);
        
        // Current node logic
        Type result = combine(left, root, right);
        
        return result;
    }
}
```

---

Last Updated: February 2026


# 700. Search in a Binary Search Tree

**Difficulty:** Easy  
**Problem Link:** [700. Search in a Binary Search Tree](https://leetcode.com/problems/search-in-a-binary-search-tree/)

---

## Problem Description

You are given the `root` of a binary search tree (BST) and an integer `val`.

Find the node in the BST that the node's value equals `val` and return the subtree rooted with that node. If such a node does not exist, return `null`.

---

## Examples

### Example 1

**Input:**
```text
root = [4,2,7,1,3], val = 2
```

**Output:**
```text
[2,1,3]
```

**Explanation:**
- Node with value `2` is found in the left subtree of `4`, so the subtree `[2,1,3]` is returned.

### Example 2

**Input:**
```text
root = [4,2,7,1,3], val = 5
```

**Output:**
```text
[]
```

**Explanation:**
- Value `5` does not exist in the BST, so `null` (`[]`) is returned.

---

## Constraints

- The number of nodes in the tree is in the range `[1, 5000]`.
- `1 <= Node.val <= 10^7`
- `root` is a binary search tree.
- `1 <= val <= 10^7`

---

## Approach: Recursive BST Search

A Binary Search Tree maintains the property that for every node:
- All values in its **left subtree** are strictly **less than** `node.val`.
- All values in its **right subtree** are strictly **greater than** `node.val`.

Using this property:
1. **Base Case:** If `root == null` or `root.val == val`, return `root`.
2. If `val < root.val`, recursively search the left subtree: `searchBST(root.left, val)`.
3. Otherwise (`val > root.val`), recursively search the right subtree: `searchBST(root.right, val)`.

---

## Java Solution

```java
class Solution {
    public TreeNode searchBST(TreeNode root, int val) {
        if (root == null || root.val == val) {
            return root;
        }
        if (val < root.val) {
            return searchBST(root.left, val);
        } else {
            return searchBST(root.right, val);
        }
    }
}
```

---

## Dry Run

**Input:** `root = [4,2,7,1,3]`, `val = 2`

```text
      4
     / \
    2   7
   / \
  1   3
```

| Step | Current `root.val` | Comparison with `val = 2` | Action |
|---|---|---|---|
| 1 | `4` | `2 < 4` | Move left -> `searchBST(node(2), 2)` |
| 2 | `2` | `2 == 2` | Match found -> Return node `2` (subtree `[2,1,3]`) |

**Final Output:** `[2,1,3]`

---

## Complexity Analysis

- **Time Complexity:** `O(h)` — Where `h` is the height of the BST (`O(log n)` for a balanced tree, `O(n)` in the worst case for a skewed tree).
- **Space Complexity:** `O(h)` — Due to the recursion call stack (`O(log n)` balanced, `O(n)` worst-case skewed).

---

## Key Concepts Learned

- Binary Search Tree (BST) ordering property (`left < root < right`).
- Using recursion to discard half of the search space at each step.
- Base case handling for `null` nodes and target matches.

---

## Final Result

**Accepted** on LeetCode.

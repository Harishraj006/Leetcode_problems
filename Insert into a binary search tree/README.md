# 701. Insert into a Binary Search Tree

**Difficulty:** Medium  
**Problem Link:** [701. Insert into a Binary Search Tree](https://leetcode.com/problems/insert-into-a-binary-search-tree/)

---

## Problem Description

You are given the `root` node of a binary search tree (BST) and a value `val` to insert into the tree. Return the root node of the BST after the insertion. It is guaranteed that the new value does not exist in the original BST.

Notice that there may exist multiple valid ways for the insertion, as long as the tree remains a BST after insertion. You can return any of them.

---

## Examples

### Example 1

**Input:**
```text
root = [4,2,7,1,3], val = 5
```

**Output:**
```text
[4,2,7,1,3,5]
```

### Example 2

**Input:**
```text
root = [40,20,60,10,30,50,70], val = 25
```

**Output:**
```text
[40,20,60,10,30,50,70,null,null,25]
```

### Example 3

**Input:**
```text
root = [4,2,7,1,3,null,null,null,null,null,null], val = 5
```

**Output:**
```text
[4,2,7,1,3,5]
```

---

## Constraints

- The number of nodes in the tree will be in the range `[0, 10^4]`.
- `-10^8 <= Node.val <= 10^8`
- All the values `Node.val` are unique.
- `-10^8 <= val <= 10^8`
- It's guaranteed that `val` does not exist in the original BST.

---

## Approach: Recursive BST Insertion

To maintain the Binary Search Tree property (`left < root < right`), we traverse down the tree until we reach an empty (`null`) spot where the new node belongs:

1. **Base Case:** If `root == null`, create and return `new TreeNode(val)`. (Since `val` is guaranteed not to exist in the BST, `root == null` is the insertion point.)
2. If `val < root.val`, recursively insert into the left subtree and assign the result back to `root.left`:
   `root.left = insertIntoBST(root.left, val)`.
3. Otherwise (`val > root.val`), recursively insert into the right subtree and assign the result back to `root.right`:
   `root.right = insertIntoBST(root.right, val)`.
4. Return `root` to preserve the parent links up to the root of the BST.

---

## Java Solution

```java
class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null || root.val == val) {
            return new TreeNode(val);
        }
        if (val < root.val) {
            root.left = insertIntoBST(root.left, val);
        } else {
            root.right = insertIntoBST(root.right, val);
        }
        return root;
    }
}
```

---

## Dry Run

**Input:** `root = [4,2,7,1,3]`, `val = 5`

```text
Initial BST:              After Inserting 5:
      4                         4
     / \                       / \
    2   7                     2   7
   / \                       / \ /
  1   3                     1  3 5
```

| Step | Current `root.val` | Comparison with `val = 5` | Action |
|---|---|---|---|
| 1 | `4` | `5 > 4` | Recurse right -> `insertIntoBST(node(7), 5)` |
| 2 | `7` | `5 < 7` | Recurse left -> `insertIntoBST(null, 5)` |
| 3 | `null` | Base case reached | Return `new TreeNode(5)` and attach to `node(7).left` |
| 4 | Unwind | - | Return updated `root` (`4`) |

**Final Output:** `[4,2,7,1,3,5]`

---

## Complexity Analysis

- **Time Complexity:** `O(h)` — Where `h` is the height of the BST (`O(log n)` for a balanced tree, `O(n)` in the worst case for a skewed tree).
- **Space Complexity:** `O(h)` — Due to the recursion call stack (`O(log n)` balanced, `O(n)` worst-case skewed).

---

## Key Concepts Learned

- Binary Search Tree (BST) insertion at a leaf (`null` position) while preserving the BST invariant.
- Re-linking parent pointers (`root.left = ...` / `root.right = ...`) during recursive unwinding.
- Handling an empty tree (`root == null`) seamlessly with the same base case.

---

## Final Result

**Accepted** on LeetCode.

# 136. Single Number

**Difficulty:** Easy  
**Problem Link:** [136. Single Number](https://leetcode.com/problems/single-number/)

---

## Problem Description

Given a **non-empty** array of integers `nums`, every element appears *twice* except for one. Find that single one.

You must implement a solution with a **linear runtime complexity** and use only **constant extra space**.

---

## Examples

### Example 1

**Input:**
```text
nums = [2,2,1]
```

**Output:**
```text
1
```

### Example 2

**Input:**
```text
nums = [4,1,2,1,2]
```

**Output:**
```text
4
```

### Example 3

**Input:**
```text
nums = [1]
```

**Output:**
```text
1
```

---

## Constraints

- `1 <= nums.length <= 3 * 10^4`
- `-3 * 10^4 <= nums[i] <= 3 * 10^4`
- Each element in the array appears twice except for one element which appears only once.

---

## Approach: Bitwise XOR (`^`)

Bitwise XOR has two fundamental properties that solve this problem in `O(n)` time and `O(1)` space:

1. **Self-cancellation:** `a ^ a = 0` (any number XORed with itself becomes `0`).
2. **Identity:** `a ^ 0 = a` (any number XORed with `0` remains unchanged).
3. **Commutative & Associative:** Order does not matter (`a ^ b ^ a = (a ^ a) ^ b = 0 ^ b = b`).

By initializing `res = 0` and XORing every element `i` in `nums` into `res`, all duplicate pairs cancel out to `0`, leaving only the unique number.

---

## Java Solution

```java
class Solution {
    public int singleNumber(int[] nums) {
        int res = 0;
        for (int i : nums) {
            res ^= i;
        }
        return res;
    }
}
```

---

## Dry Run

**Input:** `nums = [4, 1, 2, 1, 2]`

| Step | Element (`i`) | Operation (`res ^ i`) | Binary Operation | `res` After |
|---|---|---|---|---|
| Start | - | - | - | `0` (`000`) |
| 1 | `4` | `0 ^ 4` | `000 ^ 100` | `4` (`100`) |
| 2 | `1` | `4 ^ 1` | `100 ^ 001` | `5` (`101`) |
| 3 | `2` | `5 ^ 2` | `101 ^ 010` | `7` (`111`) |
| 4 | `1` | `7 ^ 1` | `111 ^ 001` | `6` (`110`) |
| 5 | `2` | `6 ^ 2` | `110 ^ 010` | `4` (`100`) |

**Final Output:** `4`

---

## Complexity Analysis

- **Time Complexity:** `O(n)` — We iterate through the array `nums` once.
- **Space Complexity:** `O(1)` — Only a single integer variable `res` is used.

---

## Key Concepts Learned

- Bitwise XOR properties (`a ^ a = 0` and `a ^ 0 = a`).
- Eliminating hash map/set overhead to achieve `O(1)` auxiliary space.
- Enhanced `for-each` loop traversal in Java.

---

## Final Result

**Accepted** on LeetCode.

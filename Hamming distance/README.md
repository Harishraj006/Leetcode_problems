# 461. Hamming Distance

**Difficulty:** Easy  
**Problem Link:** [461. Hamming Distance](https://leetcode.com/problems/hamming-distance/)

---

## Problem Description

The [Hamming distance](https://en.wikipedia.org/wiki/Hamming_distance) between two integers is the number of positions at which the corresponding bits are different.

Given two integers `x` and `y`, return the Hamming distance between them.

> **Note:** This question is the same as [2220. Minimum Bit Flips to Convert Number](https://leetcode.com/problems/minimum-bit-flips-to-convert-number/description/).

---

## Examples

### Example 1

**Input:**
```text
x = 1, y = 4
```

**Output:**
```text
2
```

**Explanation:**
```text
1   (0 0 0 1)
4   (0 1 0 0)
       ↑   ↑
```
- The arrows above point to the 2 positions where the corresponding bits are different.

### Example 2

**Input:**
```text
x = 3, y = 1
```

**Output:**
```text
1
```

**Explanation:**
```text
3   (0 0 1 1)
1   (0 0 0 1)
         ↑
```
- Only 1 bit position differs between `3` and `1`.

---

## Constraints

- `0 <= x, y <= 2^31 - 1`

---

## Approach: Bitwise XOR + Brian Kernighan's Algorithm

1. **Find Differing Bits using XOR (`^`):**  
   Compute `diff = x ^ y`. In binary, `^` produces a `1` at every bit position where `x` and `y` have different bits, and `0` where they match.
2. **Count Set Bits using Brian Kernighan's Trick:**  
   Initialize `count = 0`. While `diff != 0`:
   - Execute `diff &= (diff - 1)` to clear the rightmost set bit (`1`) in `diff`.
   - Increment `count`.
3. Return `count`.

---

## Java Solution

```java
class Solution {
    public int hammingDistance(int x, int y) {
        int diff = x ^ y;
        int count = 0;
        while (diff != 0) {
            diff &= diff - 1;
            count++;
        }
        return count;
    }
}
```

---

## Dry Run

**Input:** `x = 1` (`0001`), `y = 4` (`0100`)

1. `diff = 1 ^ 4 = 5` (`0101`)

| Iteration | `diff` (Decimal / Binary) | `diff - 1` (Decimal / Binary) | `diff & (diff - 1)` (Binary) | `count` |
|---|---|---|---|---|
| Start | `5` (`0101`) | - | - | `0` |
| 1 | `5` (`0101`) | `4` (`0100`) | `4` (`0100`) | `1` |
| 2 | `4` (`0100`) | `3` (`0011`) | `0` (`0000`) | `2` |

Loop terminates since `diff == 0`.

**Final Output:** `2`

---

## Complexity Analysis

- **Time Complexity:** `O(k)` where `k` is the number of differing bits between `x` and `y` (at most `31` iterations for 32-bit non-negative integers, so `O(1)` overall).
- **Space Complexity:** `O(1)` — Uses only a constant amount of extra space.

---

## Key Concepts Learned

- Using bitwise XOR (`x ^ y`) to isolate differing bit positions.
- Counting set bits efficiently with Brian Kernighan's algorithm (`diff &= diff - 1`).
- Connection between Hamming distance and bit-flip conversion problems.

---

## Final Result

**Accepted** on LeetCode.

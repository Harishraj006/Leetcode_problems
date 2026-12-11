# 191. Number of 1 Bits

**Difficulty:** Easy  
**Problem Link:** [191. Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/)

---

## Problem Description

Given a positive integer `n`, write a function that returns the number of **set bits** (`1`s) in its binary representation (also known as the [Hamming weight](http://en.wikipedia.org/wiki/Hamming_weight)).

---

## Examples

### Example 1

**Input:**
```text
n = 11
```

**Output:**
```text
3
```

**Explanation:**
- The input binary string `1011` has a total of three set bits.

### Example 2

**Input:**
```text
n = 128
```

**Output:**
```text
1
```

**Explanation:**
- The input binary string `10000000` has a total of one set bit.

### Example 3

**Input:**
```text
n = 2147483645
```

**Output:**
```text
30
```

**Explanation:**
- The input binary string `1111111111111111111111111111101` has a total of thirty set bits.

---

## Constraints

- `1 <= n <= 2^31 - 1`

> **Follow up:** If this function is called many times, how would you optimize it?  
> Precompute the number of set bits for all 256 possible 8-bit bytes (`0` to `255`) in a lookup table, then split the 32-bit integer into 4 bytes and sum their lookup counts in `O(1)` operations (or use Java's built-in `Integer.bitCount(n)`).

---

## Approach: Brian Kernighan's Algorithm (`n &= n - 1`)

Instead of checking all 32 bits one by one, we can repeatedly clear the **rightmost (lowest) set bit** of `n`:

1. Initialize `count = 0`.
2. While `n != 0`:
   - Perform `n &= (n - 1)`.
   - Subtracting `1` from `n` flips the rightmost `1` bit to `0` and all trailing `0` bits after it to `1`.
   - Bitwise AND with `n` clears that rightmost `1` bit while leaving all higher bits untouched.
   - Increment `count`.
3. Return `count`.

Because each iteration removes exactly one set bit, the loop executes only as many times as there are `1`s in `n`.

---

## Java Solution

```java
class Solution {
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= n - 1;
            count++;
        }
        return count;
    }
}
```

---

## Dry Run

**Input:** `n = 11` (Binary: `1011`)

| Iteration | `n` (Decimal / Binary) | `n - 1` (Decimal / Binary) | `n & (n - 1)` (Binary) | `count` |
|---|---|---|---|---|
| Start | `11` (`1011`) | - | - | `0` |
| 1 | `11` (`1011`) | `10` (`1010`) | `10` (`1010`) | `1` |
| 2 | `10` (`1010`) | `9` (`1001`) | `8` (`1000`) | `2` |
| 3 | `8` (`1000`) | `7` (`0111`) | `0` (`0000`) | `3` |

Loop terminates since `n == 0`.

**Final Output:** `3`

---

## Complexity Analysis

- **Time Complexity:** `O(k)` where `k` is the number of set bits in `n` (at most `31` iterations for a positive 32-bit signed integer, so `O(1)` overall).
- **Space Complexity:** `O(1)` — Uses only a constant amount of extra space.

---

## Key Concepts Learned

- Bit manipulation with Brian Kernighan's trick (`n & (n - 1)` clears the lowest set bit).
- Counting set bits (Hamming weight) without scanning zero bits.
- Lookup-table optimization for repeated queries.

---

## Final Result

**Accepted** on LeetCode.

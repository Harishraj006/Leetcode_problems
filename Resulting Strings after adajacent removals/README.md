# 3561. Resulting String After Adjacent Removals

**Difficulty:** Medium  
**Problem Link:** [3561. Resulting String After Adjacent Removals](https://leetcode.com/problems/resulting-string-after-adjacent-removals/)

---

## Problem Description

You are given a string `s` consisting of lowercase English letters.

You must repeatedly perform the following operation while the string `s` has at least two consecutive characters:

1. Remove the **leftmost** pair of adjacent characters in the string that are consecutive in the alphabet, in either order (e.g., `'a'` and `'b'`, or `'b'` and `'a'`).
2. Shift the remaining characters to the left to fill the gap.

Return the resulting string after no more operations can be performed.

> **Note:** Consider the alphabet as circular, thus `'a'` and `'z'` are consecutive.

---

## Examples

### Example 1

**Input:**
```text
s = "abc"
```

**Output:**
```text
"c"
```

**Explanation:**
- Remove `"ab"` from the string, leaving `"c"` as the remaining string.
- No further operations are possible. Thus, the resulting string is `"c"`.

### Example 2

**Input:**
```text
s = "adcb"
```

**Output:**
```text
""
```

**Explanation:**
- Remove `"dc"` from the string, leaving `"ab"` as the remaining string.
- Remove `"ab"` from the string, leaving `""` as the remaining string.
- No further operations are possible. Thus, the resulting string is `""`.

### Example 3

**Input:**
```text
s = "zadb"
```

**Output:**
```text
"db"
```

**Explanation:**
- Remove `"za"` from the string, leaving `"db"` as the remaining string.
- No further operations are possible. Thus, the resulting string is `"db"`.

---

## Constraints

- `1 <= s.length <= 10^5`
- `s` consists only of lowercase English letters.

---

## Approach: Stack Simulation Using `StringBuilder`

1. Use a `StringBuilder` (`sb`) as a stack to store the characters that have not been removed yet.
2. Iterate through each character `ch` in the string `s` from left to right.
3. If `sb` is not empty, compare `ch` with the top character (`last = sb.charAt(sb.length() - 1)`):
   - Compute `diff = Math.abs(last - ch)`.
   - Two lowercase characters are consecutive in the circular alphabet if and only if:
     - `diff == 1` (adjacent letters like `'a'` & `'b'`, `'d'` & `'c'`), or
     - `diff == 25` (wrap-around pair `'a'` & `'z'`).
4. If they are consecutive, delete the last character from `sb` (`sb.deleteCharAt(sb.length() - 1)`) and skip appending `ch`.
5. Otherwise, append `ch` to `sb`.
6. After processing all characters, return `sb.toString()`.

> **Why `StringBuilder` instead of `Stack<Character>`?**  
> Using `StringBuilder` directly avoids boxing `char` into `Character` objects and lets us build the final string in `O(n)` without a separate reconstruction pass.

---

## Java Solution

```java
class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (sb.length() > 0) {
                char last = sb.charAt(sb.length() - 1);
                int diff = Math.abs(last - ch);
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}
```

---

## Dry Run

**Input:** `s = "adcb"`

| Step (`i`) | Current `ch` | `sb` Before | `last` | `Math.abs(last - ch)` | Action | `sb` After |
|---|---|---|---|---|---|---|
| 0 | `'a'` | `""` | - | - | Append `'a'` | `"a"` |
| 1 | `'d'` | `"a"` | `'a'` | `\|97 - 100\| = 3` | Not consecutive -> Append `'d'` | `"ad"` |
| 2 | `'c'` | `"ad"` | `'d'` | `\|100 - 99\| = 1` | Consecutive -> Pop `'d'` | `"a"` |
| 3 | `'b'` | `"a"` | `'a'` | `\|97 - 98\| = 1` | Consecutive -> Pop `'a'` | `""` |

**Final Output:** `""`

---

## Complexity Analysis

- **Time Complexity:** `O(n)` — Each character in `s` is appended to and removed from `sb` at most once.
- **Space Complexity:** `O(n)` — In the worst case (no removals), `sb` stores all `n` characters.

---

## Key Concepts Learned

- Stack-based adjacent pair elimination (similar to *Valid Parentheses* and *Asteroid Collision*).
- Using `StringBuilder` as a lightweight character stack in Java (`charAt`, `deleteCharAt`, `append`).
- Handling circular alphabet adjacency using ASCII difference (`diff == 1 || diff == 25`).

---

## Final Result

**Accepted** on LeetCode.

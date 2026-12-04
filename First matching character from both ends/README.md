# 3884. First Matching Character From Both Ends



## Problem Description

You are given a string `s` of length `n` consisting of lowercase English letters.

Find the **smallest index `i`** such that the character at index `i` is equal to the character at index `n - i - 1`.

If no matching characters are found, return `-1`.

## Examples

### Example 1

**Input:**
```text
s = "abcacbd"
```

**Output:**
```text
1
```

**Explanation:**

- Index 0: `a != d`
- Index 1: `b == b`

The first matching index is `1`.

### Example 2

**Input:**
```text
s = "abc"
```

**Output:**
```text
1
```

**Explanation:**

- Index 0: `a != c`
- Index 1: `b == b`

The first matching index is `1`.

### Example 3

**Input:**
```text
s = "abcdab"
```

**Output:**
```text
-1
```

**Explanation:**

No characters match at the compared positions.

## Approach: Two-Side Character Comparison

1. Find the length of the string using `s.length()`.
2. Iterate through the string using a `for` loop.
3. Compare the character at index `i` with the character at index `n - i - 1`.
4. If both characters are equal, immediately return `i`.
5. If no matching characters are found, return `-1`.

## Java Solution

```java
class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}
```

## Dry Run

**Input:** `s = "abcacbd"`

String indexes:

| Index | 0 | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|---|
| Character | a | b | c | a | c | b | d |

Comparison:

| i | n-i-1 | First Character | Second Character | Result |
|---|---|---|---|---|
| 0 | 6 | a | d | Not equal |
| 1 | 5 | b | b | Equal |

At index `1`, both characters match.

Therefore, return `1`.

## Complexity Analysis

- **Time Complexity:** `O(n)` – In the worst case, we check every character in the string.
- **Space Complexity:** `O(1)` – We use only a constant amount of extra space.

## Key Concepts Learned

- Java String methods
- `length()` method
- `charAt()` method
- For loop
- String indexing
- Early return

## Important Java Syntax

| Operation | Syntax |
|---|---|
| Get string length | `s.length()` |
| Access a character | `s.charAt(i)` |
| Access an array element | `arr[i]` |

**Learning:** In Java, `charAt()` is a String method, so we must use parentheses instead of square brackets.

## Final Result

<ins>Accepted</ins> on LeetCode.

This problem helped me practice string manipulation, index calculation, and character comparison in Java.
# Is Subsequence — Important Points

## Problem
Given strings `s` and `t`, return `true` if `s` can be formed by deleting zero or more characters from `t` without changing the order of the remaining characters.

## Key idea: Two Pointers
- `i` points to the next character to match in `s`.
- `j` scans through `t`.
- If the current characters match, move `i` forward.
- Move `j` forward whether or not there is a match.
- Once `i == s.length()`, every character in `s` has been matched in order.

## Java solution

```java
class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0;

        for (int j = 0; j < t.length() && i < s.length(); j++) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
        }

        return i == s.length();
    }
}
```

## Important points to remember
1. **Order matters:** Matching characters must appear in the same relative order.
2. **Skipping is allowed:** Characters in `t` that do not match the current character in `s` are ignored.
3. **Move pointers correctly:** Increment `i` only on a match; increment `j` every iteration.
4. **Empty string:** `s = ""` is a subsequence of any `t`; the method returns `true`.
5. **Stop early:** The loop ends when `t` is exhausted or all characters in `s` are matched.

## Complexity
- **Time:** `O(n)`, where `n = t.length()`; `t` is scanned at most once.
- **Extra space:** `O(1)`; only two pointers are used.

## Example
- `s = "abc"`, `t = "ahbgdc"` → `true`
- `s = "axc"`, `t = "ahbgdc"` → `false`

## Interview takeaway
When checking whether one string appears inside another in the same relative order, think of the **Two Pointers** pattern.

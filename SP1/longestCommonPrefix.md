# LeetCode 14 — Longest Common Prefix

**Pattern:** Strings · Vertical Scanning  
**Difficulty:** Easy

## Problem

Given an array of strings, return the longest common prefix shared by every string. If there is no common prefix, return `""`.

### Examples

| Input | Output |
|---|---|
| `["flower", "flow", "flight"]` | `"fl"` |
| `["dog", "racecar", "car"]` | `""` |
| `["apple", "app", "application"]` | `"app"` |

## Java solution (with `main`)

```java
public class Main {

    public static String longestCommonPrefix(String[] strs) {
        // Handle null or empty input
        if (strs == null || strs.length == 0) {
            return "";
        }

        // Use the first string as the reference
        String first = strs[0];

        // Check each character position
        for (int i = 0; i < first.length(); i++) {
            char current = first.charAt(i);

            // Compare this position in every other string
            for (int j = 1; j < strs.length; j++) {
                // Stop if this string ended or the character differs
                if (i >= strs[j].length()
                        || strs[j].charAt(i) != current) {
                    return first.substring(0, i);
                }
            }
        }

        // Every character in the reference matched
        return first;
    }

    public static void main(String[] args) {
        String[] strs1 = {"flower", "flow", "flight"};
        String[] strs2 = {"dog", "racecar", "car"};
        String[] strs3 = {"apple", "app", "application"};

        System.out.println(longestCommonPrefix(strs1)); // fl
        System.out.println(longestCommonPrefix(strs2)); // ""
        System.out.println(longestCommonPrefix(strs3)); // app
    }
}
```

## Intuition: vertical scanning

Use the first string as a reference. Compare characters at the same index across all strings.

For `["flower", "flow", "flight"]`:

| Index | flower | flow | flight | Outcome |
|---:|:---:|:---:|:---:|---|
| 0 | f | f | f | Match |
| 1 | l | l | l | Match |
| 2 | o | o | i | Mismatch — stop |

The matching characters before the mismatch form `"fl"`.

### Why check the length first?

```java
i >= strs[j].length()
```

A string may be shorter than the reference. Calling `charAt(i)` after its last index throws `StringIndexOutOfBoundsException`. The length check prevents that.

Java's `||` operator short-circuits: if the length condition is true, Java does not evaluate the `charAt(i)` expression on the right.

### Why `substring(0, i)`?

The end index of Java's `substring` is exclusive. So `substring(0, 2)` returns characters at indices `0` and `1`, which is `"fl"`.

## Complexity

Let:

- `N` = number of strings.
- `M` = length of the shortest string.

**Time: `O(N × M)`**

In the worst case, all strings share the entire shortest string. For each of its `M` positions, we compare against up to `N - 1` other strings. This gives at most about `M × (N - 1)` character comparisons, which is `O(N × M)`.

**Auxiliary space: `O(1)`**

The algorithm uses only a fixed number of extra variables (`first`, `current`, `i`, and `j`) and no additional data structure.

**Output space:** The returned prefix can take up to `O(M)` space. This is separate from auxiliary working space.

## Edge cases to remember

- `strs == null` → return `""` (handled by the defensive guard).
- Empty array → return `""`.
- One string → that string is the prefix.
- A string is empty → return `""`.
- No shared first character → return `""`.
- One string is a prefix of all others → return that shortest string.

## Interview explanation

“I use vertical scanning. I take the first string as a reference and compare each character position with the same position in every other string. If a string ends or a character differs, I return the reference string from index zero up to—but not including—the mismatch. In the worst case, the time complexity is `O(N × M)` and the auxiliary space complexity is `O(1)`.”

## Recall checklist

- [ ] Can I explain vertical scanning without looking?
- [ ] Why must I check the other string's length before `charAt(i)`?
- [ ] Why does `substring(0, i)` exclude the mismatch?
- [ ] Can I derive `O(N × M)`?
- [ ] Can I distinguish auxiliary space from returned-output space?

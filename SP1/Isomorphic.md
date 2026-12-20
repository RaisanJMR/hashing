
# LeetCode 205 – Isomorphic Strings (Java)

**Difficulty:** Easy  
**Topic:** HashMap, Arrays, String  
**Pattern:** Bidirectional Mapping

## 1. Problem Statement

Given two strings `s` and `t`, determine whether they are isomorphic.

Two strings are isomorphic if:
- Every character in `s` maps to exactly one character in `t`.
- The mapping must remain consistent across all occurrences.
- Two different characters cannot map to the same character.
- A character can map to itself.

Both strings must have the same length.

## 2. Approach 1 – Two HashMaps

### Idea

Maintain two HashMaps to ensure a one-to-one mapping.

1. `sToT`: Maps characters from `s` to characters in `t`.
2. `tToS`: Maps characters from `t` to characters in `s`.

**Why two HashMaps?**

A single HashMap prevents one character from mapping to multiple characters.

However, it cannot prevent multiple characters from mapping to the same character.

The reverse HashMap solves this problem.

### Java Code (Runnable in VS Code)

Save as `Main.java`.

```java
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static boolean isIsomorphic(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Character> sToT = new HashMap<>();
        Map<Character, Character> tToS = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {

            char a = s.charAt(i);
            char b = t.charAt(i);

            // Check s -> t mapping
            if (sToT.containsKey(a) && sToT.get(a) != b) {
                return false;
            }

            // Check t -> s mapping
            if (tToS.containsKey(b) && tToS.get(b) != a) {
                return false;
            }

            // Store both mappings
            sToT.put(a, b);
            tToS.put(b, a);
        }

        return true;
    }

    public static void main(String[] args) {

        String s = "paper";
        String t = "title";

        boolean result = isIsomorphic(s, t);

        System.out.println("String s: " + s);
        System.out.println("String t: " + t);
        System.out.println("Isomorphic: " + result);
    }
}
```

### Output

```text
String s: paper
String t: title
Isomorphic: true
```

### Complexity Analysis

Let `n` be the length of the strings.

| Operation | Complexity |
|---|---|
| Length comparison | O(1) |
| Loop traversal | O(n) |
| HashMap lookup | O(1) average |
| HashMap insertion | O(1) average |

**Time Complexity:** O(n) average.

**Space Complexity:** O(n), because the HashMaps can store up to n distinct character mappings.

---

## 3. Approach 2 – Optimized Two Arrays

### Idea

Instead of HashMaps, use two integer arrays of size `65536`.

Java `char` values range from `0` to `65535`.

We use the arrays to store the last-seen index of each character.

- `sToT[a]` stores the last-seen position of character `a` in `s`.
- `tToS[b]` stores the last-seen position of character `b` in `t`.

### Important Logic

```java
if (sToT[a] != tToS[b]) {
    return false;
}

sToT[a] = i + 1;
tToS[b] = i + 1;
```

**Why `i + 1` instead of `i`?**

Zero represents a character that has never appeared.

Using `i + 1` prevents confusion between an unseen character and a character first encountered at index zero.

### Java Code (Runnable in VS Code)

Save as `Main.java`.

```java
public class Main {

    public static boolean isIsomorphic(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        int[] sToT = new int[65536];
        int[] tToS = new int[65536];

        for (int i = 0; i < s.length(); i++) {

            char a = s.charAt(i);
            char b = t.charAt(i);

            // Compare last-seen positions
            if (sToT[a] != tToS[b]) {
                return false;
            }

            // Update last-seen positions
            sToT[a] = i + 1;
            tToS[b] = i + 1;
        }

        return true;
    }

    public static void main(String[] args) {

        String s = "paper";
        String t = "title";

        boolean result = isIsomorphic(s, t);

        System.out.println("String s: " + s);
        System.out.println("String t: " + t);
        System.out.println("Isomorphic: " + result);
    }
}
```

### Complexity Analysis

| Operation | Complexity |
|---|---|
| Length comparison | O(1) |
| Loop traversal | O(n) |
| Array lookup | O(1) |
| Array update | O(1) |

**Time Complexity:** O(n).

**Auxiliary Space Complexity:** O(1), because the two arrays have fixed sizes independent of input length.

Note: The arrays use 65536 integers each, so the fixed memory allocation is significant.

This approach works with Java UTF-16 `char` values. It is suitable for the usual LeetCode 205 character constraints.

---

## 4. Dry Run

**Input:**

```text
s = "paper"
t = "title"
```

| Index | s | t | Mapping | Result |
|---|---|---|---|---|
| 0 | p | t | p → t | Valid |
| 1 | a | i | a → i | Valid |
| 2 | p | t | p → t | Valid |
| 3 | e | l | e → l | Valid |
| 4 | r | e | r → e | Valid |

**Output:**

```text
true
```

Every character has a consistent one-to-one mapping.

### Example 2

```text
s = "f11"
t = "b23"
```

- `f → b` is valid.
- `1 → 2` is valid.
- The next `1` would need to map to `3`.
- But `1` is already mapped to `2`.

**Output:** `false`

---

## 5. Approach Comparison

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Two HashMaps | O(n) average | O(n) |
| Two Arrays | O(n) | O(1) |

### Which approach should you remember?

**First priority: Two HashMaps**

- Easy to understand.
- Easy to implement.
- Clearly demonstrates bidirectional mapping.
- Useful for interview explanations.

**Second priority: Two Arrays**

- Avoids HashMap overhead.
- Provides constant auxiliary space for Java's fixed-size `char` domain.
- Useful as an optimization.

---

## 6. DSA Pattern to Remember

**Bidirectional Mapping**

Whenever a problem requires a one-to-one relationship between two sets of values, consider maintaining mappings in both directions.

Examples:
- Isomorphic Strings
- Word Pattern
- One-to-one character mapping problems


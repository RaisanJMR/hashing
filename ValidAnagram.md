
# LeetCode 242 — Valid Anagram

## Problem Overview

**Problem:** Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, otherwise return `false`.

**Approach:** Sorting

**Language:** Java

**Difficulty:** Easy

---

# 1. Original Java Solution

```java
import java.util.Arrays;

public class ValidAnagram {

    public static boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        char[] txt1 = s.toCharArray();
        char[] txt2 = t.toCharArray();

        Arrays.sort(txt1);
        Arrays.sort(txt2);

        return Arrays.equals(txt1, txt2);
    }
}
```

---

# 2. Time Complexity Analysis

### Final Time Complexity: O(n log n)

Let's analyse each operation individually.

| Operation | Time Complexity | Explanation |
|---|---|---|
| `s.length()` | O(1) | String length is readily available. |
| `t.length()` | O(1) | String length is readily available. |
| `s.toCharArray()` | O(n) | Copies all characters into a new array. |
| `t.toCharArray()` | O(n) | Copies all characters into another array. |
| `Arrays.sort(txt1)` | O(n log n) | Sorts the first character array. |
| `Arrays.sort(txt2)` | O(n log n) | Sorts the second character array. |
| `Arrays.equals()` | O(n) | Compares corresponding elements in the worst case. |

### Combining all operations

```text
O(1) + O(n) + O(n)
     + O(n log n) + O(n log n)
     + O(n)
```

Simplifying:

```text
O(2n log n + 3n + 1)
```

We ignore constant factors and lower-order terms.

Therefore:

**Time Complexity = O(n log n)**

### Why O(n log n)?

Sorting is the most expensive operation in this program.

Sorting `n` characters takes O(n log n) time.

The other operations take O(n) or O(1), so sorting dominates the total execution time.

---

# 3. Space Complexity Analysis

### Final Space Complexity: O(n)

Consider these statements:

```java
char[] txt1 = s.toCharArray();
char[] txt2 = t.toCharArray();
```

Both statements create new character arrays.

### Memory allocation

Suppose:

```java
s = "anagram";
t = "nagaram";
```

**Array 1 — txt1**

```text
[a, n, a, g, r, a, m]
```

**Array 2 — txt2**

```text
[n, a, g, a, r, a, m]
```

Each array stores `n` characters.

| Array | Space Complexity |
|---|---|
| `txt1` | O(n) |
| `txt2` | O(n) |
| Total | O(2n) |

Simplifying:

```text
O(2n) = O(n)
```

Therefore:

**Space Complexity = O(n)**

### Why O(n)?

Because `toCharArray()` creates two additional arrays whose sizes grow with the input length.

`Arrays.sort(char[])` sorts these primitive arrays in place.

The two copied arrays are the main source of additional memory in this solution.

---

# 4. Final Complexity Summary

| Complexity | Result |
|---|---|
| Time Complexity | O(n log n) |
| Space Complexity | O(n) |

**Conclusion:**

The sorting approach is simple and easy to understand, but it requires additional time for sorting and additional memory for creating character arrays.

---

# 5. Can We Optimize This Solution?

Yes!

We can use a **Frequency Counter** approach.

### Why use Frequency Counter?

The problem specifies that strings contain only lowercase English letters.

There are exactly 26 lowercase English letters:

```text
a, b, c, d, e, f, g, h, i, j, k, l, m,
n, o, p, q, r, s, t, u, v, w, x, y, z
```

Instead of sorting both strings, we can count the frequency of each character using an integer array of size 26.

### Optimized Java Solution

```java
public class ValidAnagram {

    public static boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {

            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;

        }

        for (int num : count) {
            if (num != 0) {
                return false;
            }
        }

        return true;
    }
}
```

### Optimized Complexity Analysis

**Time Complexity: O(n)**

- We traverse both strings once.
- Each character frequency is updated in constant time.
- We check 26 array positions.

Since 26 is a fixed number:

```text
O(n + 26) = O(n)
```

**Space Complexity: O(1)**

We create an array containing exactly 26 integers.

Its size never changes based on the input length.

Therefore:

```text
O(26) = O(1)
```

---

# 6. Sorting vs Frequency Counter

| Comparison | Sorting | Frequency Counter |
|---|---|---|
| Time Complexity | O(n log n) | O(n) |
| Space Complexity | O(n) | O(1) |
| Approach | Sort and compare | Count characters |
| Performance | Slower for large inputs | More efficient |
| Implementation | Simple | Slightly more logic |

### Which approach should you use?

The Frequency Counter approach is preferable for this problem because the input is restricted to lowercase English letters.

It provides:

- Linear time complexity.
- Constant auxiliary space.
- No sorting required.

---

# 7. Important DSA Takeaways

1. Always identify the most expensive operation in your code.
2. Sorting generally takes O(n log n) time.
3. Creating a new array from a string takes O(n) space.
4. Frequency counters are useful when working with character counts.
5. A fixed-size array has O(1) space complexity.
6. Optimizing time complexity does not always require a complex algorithm.

---

# 8. Key Concepts Learned

| Concept | Complexity |
|---|---|
| String length | O(1) |
| `toCharArray()` | O(n) |
| `Arrays.sort()` | O(n log n) |
| `Arrays.equals()` | O(n) worst case |
| Character frequency array | O(1) space |
| Frequency counting | O(n) time |

---

**Final Recommendation:**

Understand both approaches, but remember the Frequency Counter pattern.

It is a common DSA technique that can be applied to many problems involving character frequencies and anagram detection.

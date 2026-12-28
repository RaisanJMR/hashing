# Ransom Note — Java (LeetCode)

## Problem

Given two strings, `ransomNote` and `magazine`, return `true` if `ransomNote` can be constructed using letters from `magazine`; otherwise return `false`.

Each character in `magazine` can be used **at most once**.

## Key idea: Frequency counting

Use an integer array of length 26 to count how many times each lowercase English letter appears in `magazine`.

- `count[0]` stores the number of `a` characters.
- `count[1]` stores the number of `b` characters.
- ...
- `count[25]` stores the number of `z` characters.

The expression `ch - 'a'` converts a lowercase letter into an array index:

| Character | Index |
|---|---:|
| `'a'` | 0 |
| `'b'` | 1 |
| `'c'` | 2 |
| `'z'` | 25 |

## Java solution (constant auxiliary space)

```java
public class RansomNote {

    public static boolean canConstruct(String ransomNote, String magazine) {
        int[] count = new int[26];

        // Count the available letters in magazine.
        for (int i = 0; i < magazine.length(); i++) {
            char ch = magazine.charAt(i);
            count[ch - 'a']++;
        }

        // Use one available occurrence for each required letter.
        for (int i = 0; i < ransomNote.length(); i++) {
            char ch = ransomNote.charAt(i);

            // No copy of this character is available.
            if (count[ch - 'a'] == 0) {
                return false;
            }

            count[ch - 'a']--;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(canConstruct("a", "b"));
        System.out.println(canConstruct("aa", "ab"));
        System.out.println(canConstruct("aa", "aab"));
    }
}
```

## Output

```text
false
false
true
```

## How the important condition works

```java
if (count[ch - 'a'] == 0) {
    return false;
}
```

This checks whether at least one copy of the required character is still available.

- If the count is `0`, the character is unavailable, so return `false`.
- If the count is greater than `0`, the character is available. The next line uses one copy:

```java
count[ch - 'a']--;
```

The decrement is essential: it prevents the same magazine character from being used more than once.

## Dry run

Input:

```text
ransomNote = "aa"
magazine   = "aab"
```

After counting `magazine`:

| Letter | Available count |
|---|---:|
| a | 2 |
| b | 1 |

Process `ransomNote`:

| Step | Required character | Count before use | Action | Count after use |
|---:|---|---:|---|---:|
| 1 | a | 2 | Use one `a` | 1 |
| 2 | a | 1 | Use one `a` | 0 |

Every required character was available, so the method returns `true`.

Counterexample:

```text
ransomNote = "aaa"
magazine   = "aab"
```

The first two `a` characters consume the two available copies. On the third `a`, the count is `0`, so the method returns `false`.

## Time and space complexity

Let:

- `n` = `magazine.length()`
- `m` = `ransomNote.length()`

### Time complexity: O(n + m)

1. The first loop visits all `n` characters in `magazine`: **O(n)**.
2. The second loop visits up to all `m` characters in `ransomNote`: **O(m)**.
3. Each array access, comparison, increment, and decrement takes **O(1)** time.

Total:

```text
O(n) + O(m) = O(n + m)
```

The second loop can stop early when a required letter is unavailable, but the worst-case time complexity remains **O(n + m)**.

### Auxiliary space complexity: O(1)

The frequency array always has exactly 26 integer elements, regardless of the input lengths:

```java
int[] count = new int[26];
```

Therefore, the algorithm's auxiliary space is **O(26) = O(1)**.

**Java implementation detail:** This version uses `charAt()` and does not create temporary character arrays. If you use `toCharArray()`, Java creates an additional array proportional to the string length. Avoiding it makes the O(1) auxiliary-space analysis straightforward.

## Important interview points

- This is a **frequency-counting** approach.
- Each letter is represented by an array index using `ch - 'a'`.
- Count letters from `magazine` first, because those are the available resources.
- For every letter in `ransomNote`, check availability before decrementing.
- The `== 0` check prevents using a letter more times than it appears.
- The fixed 26-element array gives **O(1) auxiliary space**.
- The two passes give **O(n + m) time**.
- This implementation assumes all input characters are lowercase English letters (`a` to `z`). Other character sets need a different counting structure or validation.

## Complexity summary

| Measure | Complexity | Explanation |
|---|---|---|
| Time | **O(n + m)** | One pass over each string |
| Auxiliary space | **O(1)** | Fixed array of 26 integers |

## Anki quick-review prompts

1. What technique solves the Ransom Note problem? — Frequency counting.
2. Why is the count array length 26? — It stores frequencies for lowercase English letters `a` through `z`.
3. What does `ch - 'a'` do? — Maps a lowercase letter to an index from 0 to 25.
4. Why check `count[ch - 'a'] == 0`? — The required character is unavailable; return `false`.
5. Why decrement the count? — Each magazine character can be used only once.
6. What is the time complexity? — O(n + m), where n is magazine length and m is ransomNote length.
7. What is the auxiliary space complexity? — O(1), because the frequency array has a fixed size of 26.
8. What input assumption does this array solution make? — All characters are lowercase English letters.

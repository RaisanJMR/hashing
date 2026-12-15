
# LeetCode 387 — First Unique Character in a String

## Approach: Two-pass frequency counting

### Core idea

1. First pass: Count the frequency of every character.
2. Second pass: Find the first character whose frequency is exactly 1.
3. Return its index.
4. If no unique character exists, return -1.

## Java Solution

```java
class Solution {
    public int firstUniqChar(String s) {
        int[] freq = new int[26];

        // First pass: Count character frequencies
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Second pass: Find the first unique character
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }

        return -1;
    }
}
```

## Understand the Important Line

```java
freq[s.charAt(i) - 'a']++;
```

Breakdown:

- `s.charAt(i)` gets the current character.
- `- 'a'` converts that character into an array index.
- `freq[...]` accesses the corresponding frequency.
- `++` increases that frequency by 1.

### Character-to-index mapping

| Character | Calculation | Index |
|---|---|---:|
| a | 'a' - 'a' | 0 |
| b | 'b' - 'a' | 1 |
| c | 'c' - 'a' | 2 |
| d | 'd' - 'a' | 3 |
| e | 'e' - 'a' | 4 |
| z | 'z' - 'a' | 25 |

## Dry Run

Input:

```java
String s = "aabbc";
```

After the first pass:

| Character | Frequency |
|---|---:|
| a | 2 |
| b | 2 |
| c | 1 |

Second pass:

- Index 0: a → frequency 2
- Index 1: a → frequency 2
- Index 2: b → frequency 2
- Index 3: b → frequency 2
- Index 4: c → frequency 1

Output:

```text
4
```

## Complexity Analysis

- Time Complexity: O(n) — two traversals of the string.
- Space Complexity: O(1) — fixed-size array of 26 elements.

## Important Things to Remember

- First loop = Count frequencies.
- Second loop = Find first unique character.
- `charAt(i)` = Get current character.
- `- 'a'` = Convert character into array index.
- `++` = Increase frequency.
- `== 1` = Character appears exactly once.
- `return -1` = No unique character found.

## Practice Examples

| Input | Output |
|---|---:|
| "leetcode" | 0 |
| "loveleetcode" | 2 |
| "aabb" | -1 |
| "aabbc" | 4 |

**Method to remember:** Two-pass frequency counting.

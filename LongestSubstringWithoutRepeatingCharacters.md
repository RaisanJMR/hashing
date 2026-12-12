
# LeetCode 3 – Longest Substring Without Repeating Characters (Java)

**Difficulty:** Medium  
**Topics:** String, HashMap, Sliding Window, Two Pointers  
**Pattern:** Variable-size Sliding Window

## 1. Problem Understanding

Given a string `s`, find the length of the longest contiguous substring that contains no repeating characters.

### Important distinction

- **Substring:** A continuous sequence of characters.
- **Subsequence:** Characters can be selected without being continuous.

### Examples

| Input | Longest Substring | Output |
|---|---|---|
| `"abcabcbb"` | `"abc"` | 3 |
| `"bbbbb"` | `"b"` | 1 |
| `"pwwkew"` | `"wke"` | 3 |
| `""` | `""` | 0 |
| `"abba"` | `"ab"` or `"ba"` | 2 |

## 2. Optimized Approach – Sliding Window + HashMap

### Idea

Maintain a sliding window containing only unique characters.

Use:

- `left`: Starting index of the current window.
- `right`: Ending index of the current window.
- `HashMap`: Stores each character's most recent index.
- `maxLength`: Stores the maximum valid window length.

### Algorithm

1. Create a HashMap to store character indexes.
2. Initialize `left = 0` and `maxLength = 0`.
3. Traverse the string using `right`.
4. Check whether the current character already exists in the HashMap.
5. If it exists, move `left` to one position after its previous occurrence, provided that occurrence is inside the current window.
6. Update the character's latest index.
7. Calculate the current window length.
8. Update `maxLength`.
9. Return `maxLength`.

## 3. Java Solution – HashMap

Save as `LongestUniqueSubstring.java`.

```java
import java.util.HashMap;
import java.util.Map;

public class LongestUniqueSubstring {

    public static int lengthOfLongestSubstring(String s) {

        Map<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char current = s.charAt(right);

            // Check whether the character was seen before
            if (map.containsKey(current)) {
                left = Math.max(left, map.get(current) + 1);
            }

            // Update the latest occurrence
            map.put(current, right);

            // Calculate current window length
            int currentLength = right - left + 1;

            maxLength = Math.max(maxLength, currentLength);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        String s = "abcabcbb";

        int result = lengthOfLongestSubstring(s);

        System.out.println("Input: " + s);
        System.out.println("Longest substring length: " + result);
    }
}
```

### Output

```text
Input: abcabcbb
Longest substring length: 3
```

## 4. Dry Run – "abcabcbb"

Initial values:

```text
left = 0
maxLength = 0
map = {}
```

| Right | Character | Left | Current Window | Length | Max |
|---:|:---:|---:|---|---:|---:|
| 0 | a | 0 | a | 1 | 1 |
| 1 | b | 0 | ab | 2 | 2 |
| 2 | c | 0 | abc | 3 | 3 |
| 3 | a | 1 | bca | 3 | 3 |
| 4 | b | 2 | cab | 3 | 3 |
| 5 | c | 3 | abc | 3 | 3 |
| 6 | b | 5 | cb | 2 | 3 |
| 7 | b | 7 | b | 1 | 3 |

Final output:

```text
3
```

The longest substring without repeating characters has length 3.

## 5. Important Concept – Why Math.max()?

Consider:

```text
s = "abba"
```

When processing the final `a`, its previous occurrence is outside the current window.

Without `Math.max()`, the left pointer could move backwards and reintroduce duplicate characters.

Correct code:

```java
left = Math.max(left, map.get(current) + 1);
```

This guarantees that `left` never moves backwards.

**Remember:** Only move the left pointer forward when a duplicate is found inside the current window.

## 6. Complexity Analysis – HashMap Approach

Let:
- `n` = length of the input string.
- `k` = size of the character set.

| Operation | Complexity |
|---|---|
| String traversal | O(n) |
| HashMap lookup | O(1) average |
| HashMap insertion | O(1) average |
| Window calculation | O(1) |

**Time Complexity:** O(n) average.

Each character is processed once, with average constant-time HashMap operations.

**Auxiliary Space Complexity:** O(min(n, k)).

The HashMap stores at most the distinct characters encountered. In the worst case, this is O(n) when the character set is not treated as fixed.

## 7. Alternative Optimized Approach – Integer Array

### Idea

Java `char` values range from 0 to 65535.

Instead of a HashMap, use an integer array of size 65536 to store the most recent position of each character.

### Java Code

```java
public class LongestUniqueSubstring {

    public static int lengthOfLongestSubstring(String s) {

        int[] lastSeen = new int[65536];

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char current = s.charAt(right);

            // Move left beyond the previous occurrence
            left = Math.max(left, lastSeen[current]);

            // Store the latest index + 1
            lastSeen[current] = right + 1;

            // Calculate maximum window length
            maxLength = Math.max(
                maxLength,
                right - left + 1
            );
        }

        return maxLength;
    }

    public static void main(String[] args) {

        String s = "abcabcbb";

        System.out.println(
            "Longest substring length: " +
            lengthOfLongestSubstring(s)
        );
    }
}
```

### Why use right + 1?

Initially, every array element contains zero.

Zero represents a character that has never appeared.

By storing `right + 1`, we can distinguish an unseen character from a character previously encountered at index zero.

### Complexity

- **Time:** O(n)
- **Auxiliary Space:** O(1)

The array always has a fixed size of 65536 integers.

Note: Java `char` represents UTF-16 code units. This implementation treats surrogate pairs as two separate units, which is appropriate for the usual ASCII-oriented LeetCode constraints.

## 8. HashMap vs Integer Array

| Feature | HashMap | Integer Array |
|---|---|---|
| Time | O(n) average | O(n) |
| Auxiliary Space | O(min(n, k)) | O(1) |
| Lookup | O(1) average | O(1) |
| Memory | Depends on distinct characters | Fixed 65536 integers |
| Readability | Easy to understand | Slightly less intuitive |

### Which approach should you remember?

**First priority: HashMap**

- Easy to understand.
- Easy to implement.
- Clearly demonstrates sliding window logic.
- Useful for interview explanations.

**Second priority: Integer Array**

- Avoids HashMap overhead.
- Uses fixed auxiliary memory.
- Useful when the character domain is known.

Both approaches achieve linear time complexity.

## 9. Important DSA Patterns

This problem teaches three important concepts:

### 1. Sliding Window

Maintain a valid contiguous range and expand or adjust it as needed.

### 2. HashMap

Track the most recent occurrence of each character.

### 3. Two Pointers

Use `left` and `right` to manage the current window efficiently.

### Recognizing Sliding Window Problems

Look for problem statements involving:

- Longest substring satisfying a condition.
- Shortest substring satisfying a condition.
- Maximum or minimum length of a valid continuous range.
- Substrings with unique characters.
- Contiguous subarrays satisfying a condition.

## 10. Interview Revision

**Main pattern:** Sliding Window + HashMap.

**Most important formula:**

```java
left = Math.max(left, map.get(current) + 1);
```

**Window length:**

```java
right - left + 1
```

**Update maximum:**

```java
maxLength = Math.max(maxLength, currentLength);
```

**Time Complexity:** O(n) average.

**Space Complexity:** O(min(n, k)).

### Final Takeaway

The central idea is to maintain a window containing unique characters.

When a duplicate appears, move the left boundary directly past its previous occurrence, without ever moving backwards.

This allows the entire string to be processed in one pass.

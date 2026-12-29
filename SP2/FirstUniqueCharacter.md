
# First Unique Character in a String

**LeetCode:** 387  
**Topic:** String, HashMap, Frequency Counting  
**Language:** Java  
**Approach:** Two-pass HashMap

## Problem

Given a string `s`, find the first non-repeating character and return its index.

If no non-repeating character exists, return `-1`.

## Examples

| Input | Output |
|---|---:|
| "leetcode" | 0 |
| "loveleetcode" | 2 |
| "aabb" | -1 |
| "swiss" | 1 |

## Approach: HashMap (Frequency Counting)

1. Create a HashMap to store character frequencies.
2. Traverse the string and count each character.
3. Traverse the string again from left to right.
4. Return the index of the first character with frequency 1.
5. If no unique character exists, return -1.

## Java Solution

```java
import java.util.HashMap;

class FirstUniqueCharacter {

    public int firstUniqChar(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Step 1: Count character frequencies
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Find the first non-repeating character
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (map.get(ch) == 1) {
                return i;
            }
        }

        // Step 3: No unique character found
        return -1;
    }

    public static void main(String[] args) {

        FirstUniqueCharacter obj = new FirstUniqueCharacter();

        String s = "loveleetcode";

        int result = obj.firstUniqChar(s);

        System.out.println("Input: " + s);
        System.out.println("First non-repeating character index: " + result);
    }
}
```

## Important Code Explanation

### 1. HashMap declaration

```java
HashMap<Character, Integer> map = new HashMap<>();
```

- Key: Character
- Value: Frequency of character

### 2. Frequency counting

```java
map.put(ch, map.getOrDefault(ch, 0) + 1);
```

- If character exists, get its current frequency.
- Otherwise, return 0.
- Increment frequency by 1.
- Update the HashMap.

### 3. Find unique character

```java
if (map.get(ch) == 1) {
    return i;
}
```

Checks whether the current character appears exactly once.

Returns its index immediately.

### 4. No unique character

```java
return -1;
```

Executed when every character repeats.

## Dry Run

Input: `"loveleetcode"`

Frequency map:

| Character | Frequency |
|---|---:|
| l | 2 |
| o | 2 |
| v | 1 |
| e | 4 |
| t | 1 |
| c | 1 |
| d | 1 |

Second traversal:

| Index | Character | Frequency | Action |
|---|---|---:|---|
| 0 | l | 2 | Continue |
| 1 | o | 2 | Continue |
| 2 | v | 1 | Return 2 |

Output: `2`

## Complexity Analysis

**Time Complexity:** O(n)

- First loop: O(n)
- Second loop: O(n)
- Total: O(n)

**Space Complexity:** O(1)

For a fixed character set, the HashMap stores at most a constant number of distinct characters.

## Key Takeaways

- HashMap is useful for frequency counting.
- `getOrDefault()` retrieves a value or provides a default.
- Two traversals help identify the first unique character.
- Traversing from left to right preserves the original order.
- Return immediately when frequency equals 1.

## Pattern to Remember

Frequency Counting + Second Traversal

Useful for:
- First unique character
- Duplicate detection
- Character frequency problems
- Finding repeated elements

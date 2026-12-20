# Reverse Words in a String — Java (LeetCode 151)

## Problem

Given a string `s`, reverse the order of its words.

A word is a sequence of non-space characters. Words are separated by one or more spaces.

Return the words in reverse order, separated by exactly one space. The result must not contain leading or trailing spaces.

## Java solution

```java
public class Main {
    public static String reverseWords(String s) {
        // Remove leading and trailing whitespace
        s = s.trim();

        // Split on one or more whitespace characters
        String[] words = s.split("\\s+");

        // Append words in reverse order
        StringBuilder result = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);

            if (i > 0) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String s1 = "the sky is blue";
        String s2 = "  hello world  ";
        String s3 = "a good   example";

        System.out.println(reverseWords(s1));
        System.out.println(reverseWords(s2));
        System.out.println(reverseWords(s3));
    }
}
```

## Output

```text
blue is sky the
world hello
example good a
```

## Walkthrough

Example input:

```java
String s = "a good   example";
```

### 1. Trim leading and trailing spaces

```java
s = s.trim();
```

Result:

```text
"a good   example"
```

### 2. Split on one or more whitespace characters

```java
String[] words = s.split("\\s+");
```

Result:

```text
["a", "good", "example"]
```

- `\\s` matches a whitespace character.
- `+` means one or more occurrences.

### 3. Traverse the words backwards

The loop starts at the last array index and moves towards index `0`:

```text
example
good
a
```

### 4. Build the result

`StringBuilder` joins the words with exactly one space:

```text
"example good a"
```

## Time and space complexity

Let `n` be the length of the input string.

| Operation | Complexity |
|---|---:|
| `trim()` | O(n) |
| `split("\\s+")` | O(n) |
| Reverse traversal | O(n) |
| Build the result | O(n) |

- **Time complexity: O(n)** — the string is processed a constant number of times.
- **Auxiliary space complexity: O(n)** — the words array and the output `StringBuilder` can together require linear space.

## Interview explanation

1. Trim leading and trailing whitespace.
2. Split the string using `\\s+` so multiple spaces are treated as one separator.
3. Iterate over the resulting words array from the last element to the first.
4. Append each word to a `StringBuilder`, inserting one space between words.
5. Return the resulting string.

**Note:** This is a straightforward solution that uses O(n) extra space. If an interviewer asks for an in-place solution, a character-array approach with word-level and whole-array reversals is a different option.

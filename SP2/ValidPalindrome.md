# 680 Valid Palindrome II

## 1. Problem Statement

Given a string `s`, return `true` if the string can become a palindrome after deleting **at most one character**.

Otherwise, return `false`.

### Examples

| Input | Output | Explanation |
|---|---|---|
| `"aba"` | `true` | Already a palindrome |
| `"abca"` | `true` | Remove `'c'` → `"aba"` |
| `"abc"` | `false` | One deletion is insufficient |

---

## 2. Pattern / Technique

- **Pattern:** Two Pointers
- **Technique:** Greedy + Two Pointers
- **Difficulty:** Easy–Medium
- **Related concept:** Palindrome checking with one allowed deletion.

## 3. Intuition

A palindrome reads the same forward and backward.

We use two pointers:

- `left` starts at index `0`.
- `right` starts at the last index.

Compare characters from both ends.

### What happens?

**Case 1: Characters match**

Move both pointers inward.

```java
left++;
right--;
```

**Case 2: Characters don't match**

We are allowed to delete at most one character.

There are only two possibilities:

1. Delete the character at `left`.
2. Delete the character at `right`.

Check whether either remaining substring is a palindrome.

```java
return isPalindrome(s, left + 1, right)
    || isPalindrome(s, left, right - 1);
```

If either condition is true, the string can become a palindrome.

---

## 4. Algorithm

1. Initialize `left = 0`.
2. Initialize `right = s.length() - 1`.
3. Continue while `left < right`.
4. If both characters match:
   - Increment `left`.
   - Decrement `right`.
5. If characters don't match:
   - Check palindrome after skipping the left character.
   - Check palindrome after skipping the right character.
   - Return `true` if either check succeeds.
6. If the loop completes without a mismatch, return `true`.

---

## 5. Java Solution

```java
public class ValidPalindrome {

    public boolean validPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {

                return isPalindrome(s, left + 1, right)
                    || isPalindrome(s, left, right - 1);
            }

            left++;
            right--;
        }

        return true;
    }

    private boolean isPalindrome(String s, int left, int right) {

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        ValidPalindrome solution = new ValidPalindrome();

        String s1 = "aba";
        String s2 = "abca";
        String s3 = "abc";

        System.out.println(solution.validPalindrome(s1));
        System.out.println(solution.validPalindrome(s2));
        System.out.println(solution.validPalindrome(s3));
    }
}
```

### Output

```text
true
true
false
```

---

## 6. Dry Run

### Example 1: `s = "abca"`

Initial string:

```text
a  b  c  a
L        R
```

**Iteration 1**

Compare:

```text
s.charAt(0) = 'a'
s.charAt(3) = 'a'
```

Characters match.

Move pointers:

```text
   b  c
   L  R
```

**Iteration 2**

Compare:

```text
s.charAt(1) = 'b'
s.charAt(2) = 'c'
```

Characters don't match.

We have one deletion available.

**Option 1: Delete left character (`b`)**

```java
isPalindrome(s, left + 1, right);
```

Remaining substring:

```text
c  a
```

Not a palindrome → `false`.

**Option 2: Delete right character (`c`)**

```java
isPalindrome(s, left, right - 1);
```

Remaining substring:

```text
b
```

A single character is a palindrome → `true`.

Final result:

```text
false || true = true
```

Therefore, output is:

```text
true
```

---

## 7. Important Code Explanation

### Why `left + 1`?

```java
isPalindrome(s, left + 1, right)
```

We skip the character at the left pointer, simulating its deletion.

### Why `right - 1`?

```java
isPalindrome(s, left, right - 1)
```

We skip the character at the right pointer, simulating its deletion.

### Why use `||`?

```java
return option1 || option2;
```

We only need one valid deletion option.

- `true || false` → `true`
- `false || true` → `true`
- `false || false` → `false`

Java's `||` is short-circuit OR. If the first condition is true, the second method call is not executed.

### Why do we need a helper method?

The helper method checks whether a specific substring is a palindrome without deleting any additional characters.

It keeps the main algorithm clean and avoids duplicating palindrome-checking logic.

### Why return `true` after the loop?

```java
return true;
```

If the loop finishes without finding a mismatch, the original string is already a palindrome. No deletion is required.

---

## 8. Edge Cases

| Input | Output | Reason |
|---|---|---|
| `"a"` | `true` | Single character |
| `"aa"` | `true` | Already palindrome |
| `"ab"` | `true` | Delete one character |
| `"aba"` | `true` | Already palindrome |
| `"abca"` | `true` | Delete `'c'` |
| `"abc"` | `false` | One deletion insufficient |
| `"deeee"` | `true` | Delete `'d'` |
| `"eedede"` | `true` | One deletion can make it a palindrome |

---

## 9. Time and Space Complexity

### Time Complexity: O(n)

- Main two-pointer traversal: O(n).
- Helper palindrome check: O(n) maximum.
- The helper is called at most twice, and only after the first mismatch.

Therefore:

```text
O(n) + O(n) = O(n)
```

### Space Complexity: O(1)

- Only two pointers are used.
- No additional strings or arrays are created.
- Helper method uses constant extra space.

The solution is iterative, so there is no recursive call stack.

---

## 10. Common Mistakes

1. Trying to delete characters before identifying a mismatch.
2. Checking only one deletion possibility.
3. Creating new substring objects unnecessarily.
4. Forgetting that at most one deletion is allowed.
5. Returning `false` immediately on the first mismatch.
6. Using `<=` instead of `<` in the pointer loop is unnecessary.

---

## 11. Key Takeaways

- Use two pointers to compare characters from both ends.
- Matching characters mean both pointers move inward.
- At the first mismatch, there are exactly two useful deletion choices.
- Check both possibilities using a helper method.
- Use logical OR because either deletion can make the string a palindrome.
- The solution runs in O(n) time and O(1) extra space.

## 12. Interview Thought Process

When solving this problem, think:

1. How do I check whether a string is a palindrome? → Two pointers.
2. What changes when one deletion is allowed? → At the first mismatch, try skipping either character.
3. How do I validate the remaining string? → Use a helper palindrome function.
4. Do I need to explore more than one deletion? → No, the problem allows at most one.

**Core idea:** Two Pointers + Greedy Decision at the First Mismatch.
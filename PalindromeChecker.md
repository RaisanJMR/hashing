# Valid Palindrome – Two Pointer Approach

## Problem Statement

A string is a palindrome if it reads the same forward and backward after:

- Converting uppercase letters into lowercase.
- Removing all non-alphanumeric characters.
- Keeping both letters and numbers.

## Approach: Two Pointers

We use two pointers:

- `left` – Starts from the beginning of the string.
- `right` – Starts from the end of the string.

### Program Logic in English

1. Initialize `left` to `0`.
2. Initialize `right` to the last index of the string.
3. Run a while loop as long as `left < right`.
4. Check whether the character at the left pointer is a letter or digit.
   - If not, increment `left` and skip the current iteration.
5. Check whether the character at the right pointer is a letter or digit.
   - If not, decrement `right` and skip the current iteration.
6. Convert both characters to lowercase.
7. Compare the characters.
   - If they are different, return `false`.
8. If they match, move both pointers inward:
   - Increment `left`.
   - Decrement `right`.
9. If the loop completes without finding a mismatch, return `true`.

## Java Program

```java
public class PalindromeChecker {

    public static boolean isPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            // Skip non-alphanumeric characters from the left
            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
                continue;
            }

            // Skip non-alphanumeric characters from the right
            if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
                continue;
            }

            // Compare characters (case-insensitive)
            if (Character.toLowerCase(s.charAt(left)) !=
                Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        String input = "A man, a plan, a canal: Panama";

        boolean result = isPalindrome(input);

        System.out.println("Input: " + input);
        System.out.println("Is Palindrome: " + result);
    }
}
```

## Dry Run

Input:

`A man, a plan, a canal: Panama`

After filtering and converting to lowercase:

`amanaplanacanalpanama`

| Left character | Right character | Result |
|---|---|---|
| a | a | Match |
| m | m | Match |
| a | a | Match |
| n | n | Match |
| a | a | Match |
| p | p | Match |
| l | l | Match |
| a | a | Match |

All characters match.

Output: `true`

## Important Java Methods

| Method | Purpose |
|---|---|
| `charAt(index)` | Gets a character at a particular index. |
| `Character.isLetterOrDigit()` | Checks whether a character is a letter or digit. |
| `Character.toLowerCase()` | Converts a character to lowercase. |

## Complexity Analysis

- Time Complexity: O(n) – Each character is visited at most once.
- Space Complexity: O(1) – No additional string or array is created.

## Key Interview Takeaways

- Two pointers help compare characters from opposite ends.
- Skip invalid characters using `continue`.
- Use `Character.toLowerCase()` for case-insensitive comparison.
- Return `false` immediately when a mismatch occurs.
- Return `true` when all valid characters match.

## Pattern to Remember

**Initialize → Skip → Compare → Move → Return**

This Two Pointer pattern is useful in many coding interview problems.
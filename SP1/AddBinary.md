# LeetCode 67 — Add Binary (Java)

## Problem

Given two binary strings `a` and `b`, return their sum as a binary string.

### Examples

| Input | Output |
|---|---|
| `a = "11", b = "1"` | `"100"` |
| `a = "1010", b = "1011"` | `"10101"` |

## Java solution

```java
public class Main {

    public static String addBinary(String a, String b) {
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        StringBuilder result = new StringBuilder();

        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;

            if (i >= 0) {
                sum += a.charAt(i) - '0';
                i--;
            }

            if (j >= 0) {
                sum += b.charAt(j) - '0';
                j--;
            }

            result.append(sum % 2);
            carry = sum / 2;
        }

        return result.reverse().toString();
    }

    public static void main(String[] args) {
        String a = "1010";
        String b = "1011";

        System.out.println("Binary Sum: " + addBinary(a, b));
    }
}
```

## How it works

1. Start from the rightmost character of each binary string.
2. Add the current digits and the carry.
3. `sum % 2` gives the digit to append to the result.
4. `sum / 2` gives the carry for the next position.
5. Continue while either string has digits left or a carry remains.
6. Reverse the result because digits were processed right to left.

## Binary addition rules

| Addition | Output bit | Carry |
|---|---:|---:|
| `0 + 0` | 0 | 0 |
| `0 + 1` | 1 | 0 |
| `1 + 0` | 1 | 0 |
| `1 + 1` | 0 | 1 |
| `1 + 1 + 1` | 1 | 1 |

## Important Java expressions

- `a.charAt(i) - '0'`: converts the character `'0'` or `'1'` into the integer `0` or `1`.
- `sum % 2`: extracts the current binary digit.
- `sum / 2`: calculates the carry.
- `result.reverse()`: puts the digits in the correct order.

## Complexity

Let `n = a.length()` and `m = b.length()`.

- **Time:** `O(max(n, m))` — each input digit is processed once.
- **Auxiliary space:** `O(max(n, m))` — the result is stored in a `StringBuilder`.

## Common mistake to avoid

Do not stop the loop as soon as both strings are exhausted. A carry may still remain. That is why the loop condition is:

```java
while (i >= 0 || j >= 0 || carry > 0)
```

## Quick practice

For `a = "111"` and `b = "1"`, the answer is `"1000"`.

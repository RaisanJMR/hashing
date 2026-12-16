
# LeetCode 415 — Add Strings

## Approach: Digit-by-digit addition using Carry

### Core idea

Add two numbers from right to left, just like manual addition.

1. Start from the last digit of both strings.
2. Add the two digits and the previous carry.
3. Extract the current digit using `% 10`.
4. Calculate the next carry using `/ 10`.
5. Move towards the left.
6. Reverse the result because digits were appended backwards.

---

## Java Code

```java
class Solution {
    public String addStrings(String num1, String num2) {

        int i = num1.length() - 1;
        int j = num2.length() - 1;

        int carry = 0;

        StringBuilder result = new StringBuilder();

        while (i >= 0 || j >= 0 || carry > 0) {

            int sum = carry;

            if (i >= 0) {
                sum += num1.charAt(i) - '0';
                i--;
            }

            if (j >= 0) {
                sum += num2.charAt(j) - '0';
                j--;
            }

            result.append(sum % 10);

            carry = sum / 10;
        }

        return result.reverse().toString();
    }
}
```

---

## Understand Every Important Line

### 1. Start from the last index

```java
int i = num1.length() - 1;
int j = num2.length() - 1;
```

- `length()` returns the number of characters.
- `- 1` gives the last valid index.
- We process digits from right to left.

Example:

```text
num1 = "456"

Index:  0  1  2
Digit:  4  5  6

i = 2
```

### 2. Initialize carry

```java
int carry = 0;
```

Carry stores the value that must be added to the next digit position.

Example:

```text
  9
+ 5
----
 14
```

Current digit = 4

Carry = 1

### 3. Create the result builder

```java
StringBuilder result = new StringBuilder();
```

Used to append each calculated digit efficiently.

### 4. Understand the while condition

```java
while (i >= 0 || j >= 0 || carry > 0)
```

Continue if:

- First number still has digits.
- OR second number still has digits.
- OR a carry remains.

The `||` operator means OR.

### 5. Initialize the sum

```java
int sum = carry;
```

Start with the carry from the previous calculation.

### 6. Convert character into integer

```java
sum += num1.charAt(i) - '0';
```

Breakdown:

- `charAt(i)` gets the character.
- `- '0'` converts the character into its numeric digit.
- `+=` adds that digit to sum.

Example:

```java
'7' - '0' = 7
```

### 7. Move to the previous digit

```java
i--;
j--;
```

Moves one position to the left.

### 8. Extract the current digit

```java
result.append(sum % 10);
```

`% 10` extracts the last digit.

Example:

```text
sum = 15

15 % 10 = 5
```

Append 5 to the result.

### 9. Calculate the carry

```java
carry = sum / 10;
```

Integer division extracts the carry.

Example:

```text
sum = 15

15 / 10 = 1
```

Carry becomes 1.

### 10. Reverse the result

```java
return result.reverse().toString();
```

We process digits from right to left, so the result is initially backwards.

Reverse it to get the correct number.

---

## Dry Run

Input:

```text
num1 = "456"
num2 = "77"
```

Manual addition:

```text
  456
+  77
-----
  533
```

| Step | Digit 1 | Digit 2 | Carry in | Sum | Result digit | Carry out |
|---|---:|---:|---:|---:|---:|---:|
| 1 | 6 | 7 | 0 | 13 | 3 | 1 |
| 2 | 5 | 7 | 1 | 13 | 3 | 1 |
| 3 | 4 | - | 1 | 5 | 5 | 0 |

StringBuilder before reverse:

```text
335
```

After reverse:

```text
533
```

Output:

```text
"533"
```

---

## Important Operators

| Expression | Meaning | Example |
|---|---|---|
| `i--` | Decrement by 1 | 2 becomes 1 |
| `++` | Increment by 1 | 2 becomes 3 |
| `% 10` | Extract last digit | 17 % 10 = 7 |
| `/ 10` | Integer division | 17 / 10 = 1 |
| `- '0'` | Convert digit character to integer | '8' - '0' = 8 |
| `||` | Logical OR | Either condition can be true |
| `>= 0` | Index is valid | 0 >= 0 is true |

---

## Complexity Analysis

Let:
- n = length of num1
- m = length of num2

**Time Complexity: O(max(n, m))**

We process each digit at most once, then reverse the result.

**Space Complexity: O(max(n, m))**

StringBuilder stores the resulting digits.

---

## Edge Cases

| Input 1 | Input 2 | Output |
|---|---|---|
| "11" | "123" | "134" |
| "456" | "77" | "533" |
| "999" | "1" | "1000" |
| "0" | "0" | "0" |
| "1" | "9999" | "10000" |

---

## Interview Revision

Remember these five important ideas:

1. Start from the rightmost digit.
2. Convert characters using `charAt(i) - '0'`.
3. Use `% 10` to get the current digit.
4. Use `/ 10` to calculate carry.
5. Reverse the result at the end.

**Method name:** String-based addition using two pointers and carry.

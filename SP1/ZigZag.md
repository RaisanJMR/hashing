# Zigzag Conversion (Java)

## Problem

Given a string `s` and an integer `numRows`, write the characters in a zigzag pattern across the requested number of rows, then read the rows from top to bottom.

**Method signature**

```java
public static String convert(String s, int numRows)
```

## Example

**Input**

```text
s = "PAYPALISHIRING"
numRows = 3
```

**Zigzag pattern**

```text
P   A   H   N
A P L S I I G
Y   I   R
```

**Output**

```text
PAHNAPLSIIGYIR
```

## Complete Java program

```java
public class Main {

    public static String convert(String s, int numRows) {
        // If there is only one row, or more rows than characters,
        // the string does not need to be rearranged.
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        // Create one StringBuilder for each row.
        StringBuilder[] rows = new StringBuilder[numRows];

        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        int direction = 1; // 1 = down, -1 = up

        // Place each character into the current row.
        for (char c : s.toCharArray()) {
            rows[currentRow].append(c);

            // Reverse direction at the top or bottom row.
            if (currentRow == 0) {
                direction = 1;
            } else if (currentRow == numRows - 1) {
                direction = -1;
            }

            currentRow += direction;
        }

        // Read the rows from top to bottom.
        StringBuilder result = new StringBuilder();

        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String s = "PAYPALISHIRING";
        int numRows = 3;

        String output = convert(s, numRows);

        System.out.println("Input String: " + s);
        System.out.println("Number of Rows: " + numRows);
        System.out.println("Converted String: " + output);
    }
}
```

## Expected output

```text
Input String: PAYPALISHIRING
Number of Rows: 3
Converted String: PAHNAPLSIIGYIR
```

For Example 2, use `numRows = 4`. The result is `PINALSIGYAHRPI`.

## How the algorithm works

1. Handle the edge case: if `numRows` is `1` or at least the string length, return the original string.
2. Create a `StringBuilder` for every row.
3. Start at row `0`, moving downward.
4. Append each character to the current row.
5. At the bottom row, reverse direction to move upward. At the top row, reverse direction to move downward.
6. Join the row builders in order and return the result.

## Important variables

| Variable | Purpose |
|---|---|
| `rows` | Stores the characters belonging to each zigzag row. |
| `currentRow` | Tracks the row where the next character belongs. |
| `direction` | Controls movement: `1` means down, `-1` means up. |
| `result` | Combines all rows to form the converted string. |

## Complexity analysis

- **Time complexity: `O(n)`** — each character is processed once, and the row contents are combined once.
- **Space complexity: `O(n + numRows)`** — the row builders store all `n` characters, with an additional array of `numRows` references. Since a non-empty input with `numRows` less than its length is processed, this is commonly stated as `O(n)` auxiliary space.

## Common mistakes

- Forgetting the `numRows == 1` case, which can cause incorrect direction handling.
- Reversing direction one row too early or too late.
- Forgetting to append the row builders in order from first row to last row.
- Using `String` concatenation repeatedly instead of `StringBuilder`.

## Quick test cases

| Input string | Rows | Expected result |
|---|---:|---|
| `PAYPALISHIRING` | 3 | `PAHNAPLSIIGYIR` |
| `PAYPALISHIRING` | 4 | `PINALSIGYAHRPI` |
| `A` | 1 | `A` |
| `AB` | 1 | `AB` |
| `AB` | 2 | `AB` |

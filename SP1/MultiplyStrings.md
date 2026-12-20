
# Multiply Strings

## Approach: Grade-School Multiplication

### Core Idea
Simulate normal multiplication by multiplying every digit pair and storing the results in an array.

### Algorithm
1. If either number is "0", return "0".
2. Get the lengths m and n.
3. Create an array of size m + n.
4. Traverse both strings from right to left.
5. Convert characters into digits using `charAt(i) - '0'`.
6. Calculate positions:
   - `p1 = i + j`
   - `p2 = i + j + 1`
7. Calculate:
   - `sum = digit1 * digit2 + result[p2]`
8. Handle carry:
   - `result[p1] += sum / 10`
   - `result[p2] = sum % 10`
9. Convert the array into a string.
10. Skip leading zeros.

### Key Observation
For every pair of digits:
- p1 stores the carry.
- p2 stores the current digit.

### Example
123 × 456 = 56088

Result array:
`[0, 5, 6, 0, 8, 8]`

Final answer: `"56088"`


## Complexity Analysis

Let:
- m = length of num1
- n = length of num2

### Time Complexity: O(m × n)

1. Outer loop executes m times.
2. Inner loop executes n times for every outer iteration.
3. Total nested-loop iterations = m × n.
4. Each iteration performs constant-time operations:
   - Character access and conversion.
   - Digit multiplication.
   - Position calculation.
   - Carry calculation.
   - Array access and update.

Therefore, nested loops take O(m × n).

The final StringBuilder traversal takes O(m + n).

Total:

O(m × n) + O(m + n) = O(m × n).

### Space Complexity: O(m + n)

1. Result array requires O(m + n).
2. StringBuilder requires O(m + n).
3. Temporary variables require O(1).

Total:

O(m + n) + O(m + n) + O(1)
= O(m + n).

### Key Observation

Time grows multiplicatively because every digit of num1 is multiplied by every digit of num2.

Space grows additively because the result contains at most m + n digits.

Final:
- Time: O(m × n)
- Auxiliary Space: O(m + n)


### Important Concepts
- Array manipulation
- Nested loops
- Simulation
- Carry handling
- StringBuilder
- Positional indexing

### Interview Takeaway
The important trick is mapping every digit multiplication to its correct position using:

`p1 = i + j`

`p2 = i + j + 1`

Use division by 10 to extract carry and modulo 10 to extract the current digit.

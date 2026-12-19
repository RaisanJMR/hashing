# Integer to Roman – Greedy Approach

## 1. Approach

**Greedy means:** At every step, choose the largest possible Roman numeral value that does not exceed the remaining number.

### Steps

1. Store Roman numeral values in descending order, including subtractive combinations such as `900 (CM)`, `400 (CD)`, `90 (XC)`, and `4 (IV)`.
2. Start from the largest value (`1000`).
3. Check whether the remaining number is greater than or equal to the current value.
4. If it is:
   - Append the corresponding Roman symbol.
   - Subtract that value from the remaining number.
5. Repeat while possible.
6. Move to the next smaller value.
7. Continue until the remaining number becomes `0`.

## 2. Why Greedy Works

Roman numerals can be constructed using predefined values.

By always choosing the largest valid value, we make the maximum possible progress without needing to reconsider previous choices.

## 3. Example: 3749

| Selected value | Symbol | Remaining |
|---:|:---:|---:|
| 1000 | M | 2749 |
| 1000 | M | 1749 |
| 1000 | M | 749 |
| 500 | D | 249 |
| 100 | C | 149 |
| 100 | C | 49 |
| 40 | XL | 9 |
| 9 | IX | 0 |

**Result:** `MMMDCCXLIX`

## 4. Time Complexity

Let `L` be the length of the resulting Roman numeral.

- We iterate through a fixed array of 13 values.
- Each selected symbol is appended to the output.
- Therefore, time complexity is **O(L)**.
- Since the input range is limited to 1–3999, the output length is bounded.

**Time Complexity: O(L)**  
For this problem's fixed input range: **O(1)**.

## 5. Space Complexity

- The values and symbols arrays have fixed sizes.
- No additional data structure grows with the input.
- `StringBuilder` stores the resulting Roman numeral.

**Auxiliary Space: O(1)**

**Including output storage: O(L)**

## 6. Interview Explanation

"I use a greedy algorithm. I maintain Roman numeral values in descending order, including subtractive combinations. At each step, I select the largest value that is less than or equal to the remaining number, append its corresponding symbol, and subtract that value. I repeat this process until the remaining number becomes zero."
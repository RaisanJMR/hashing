# Roman to Integer — Java Notes

## Problem

Given a Roman numeral string, convert it into an integer.

Example:

- Input: `s = "MCMXCIV"`
- Output: `1994`
- Explanation: `M = 1000`, `CM = 900`, `XC = 90`, and `IV = 4`.

## Roman numeral values

| Symbol | Value |
|---|---:|
| `I` | 1 |
| `V` | 5 |
| `X` | 10 |
| `L` | 50 |
| `C` | 100 |
| `D` | 500 |
| `M` | 1000 |

## Key idea

Traverse the string once and compare each character with the character immediately after it:

- If the current value is **smaller** than the next value, subtract the current value.
- Otherwise, add the current value.

This automatically handles all six subtractive pairs:

| Pair | Calculation | Value |
|---|---:|---:|
| `IV` | 5 - 1 | 4 |
| `IX` | 10 - 1 | 9 |
| `XL` | 50 - 10 | 40 |
| `XC` | 100 - 10 | 90 |
| `CD` | 500 - 100 | 400 |
| `CM` | 1000 - 100 | 900 |

## Java solution with `main()`

```java
import java.util.HashMap;
import java.util.Map;

class Solution {

    public int romanToInt(String s) {

        Map<Character, Integer> map = new HashMap<>();

        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int result = 0;

        for (int i = 0; i < s.length(); i++) {

            int current = map.get(s.charAt(i));

            if (i + 1 < s.length() &&
                current < map.get(s.charAt(i + 1))) {

                result -= current;

            } else {
                result += current;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        String s = "MCMXCIV";

        int result = solution.romanToInt(s);

        System.out.println("Roman: " + s);
        System.out.println("Integer: " + result);
    }
}
```

Output:

```text
Roman: MCMXCIV
Integer: 1994
```

## Understanding `i + 1 < s.length()`

- `i` is the current character's index.
- `i + 1` is the next character's index.
- `s.length()` is the total number of characters.

For `s = "IV"`:

| `i` | Current character | Check | Meaning |
|---:|---|---|---|
| 0 | `I` | `1 < 2` → true | The next character `V` exists. |
| 1 | `V` | `2 < 2` → false | There is no next character. |

The condition prevents accessing an index that is outside the string.

Without the check, accessing `s.charAt(i + 1)` on the last iteration would throw a `StringIndexOutOfBoundsException`.

**Remember:**

```java
// Check whether the next element exists
i + 1 < s.length()

// Check whether the previous element exists
i - 1 >= 0
```

## Dry run: `IV`

| Character | Value | Operation | Running total |
|---|---:|---|---:|
| `I` | 1 | Subtract 1 because 1 < 5 | -1 |
| `V` | 5 | Add 5 | 4 |

Final result: `4`.

## Complexity analysis

| Complexity | Value | Reason |
|---|---|---|
| Time | `O(n)` | The string is traversed once. |
| Auxiliary space | `O(1)` | The map contains a fixed seven symbols. |

## Important interview takeaways

1. Use a `HashMap<Character, Integer>` to map Roman symbols to values.
2. Use a single loop to traverse the string.
3. Look ahead by comparing the current symbol with the next symbol.
4. Subtract when the current value is smaller than the next value; otherwise, add.
5. Check `i + 1 < s.length()` before accessing the next character.
6. The solution takes `O(n)` time and `O(1)` auxiliary space.

## Practice inputs

| Input | Expected output |
|---|---:|
| `III` | 3 |
| `IV` | 4 |
| `IX` | 9 |
| `LVIII` | 58 |
| `MCMXCIV` | 1994 |

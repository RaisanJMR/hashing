# LeetCode 344 — Reverse String

## Problem

Given an array of characters `s`, reverse the array **in-place**.

The solution must use **O(1) auxiliary space**. This means we must modify the original array rather than create another array to store the reversed characters.

### Examples

**Example 1**

```text
Input:  ['h', 'e', 'l', 'l', 'o']
Output: ['o', 'l', 'l', 'e', 'h']
```

**Example 2**

```text
Input:  ['H', 'a', 'n', 'n', 'a', 'h']
Output: ['h', 'a', 'n', 'n', 'a', 'H']
```

---

## Pattern: Two Pointers

Use two pointers that start at opposite ends of the array:

- `left` starts at index `0`.
- `right` starts at index `s.length - 1`.
- Swap the characters at those positions.
- Move `left` one step right and `right` one step left.
- Stop when the pointers meet or cross (`left >= right`).

This works because reversing an array means exchanging its first and last elements, then its second and second-last elements, and so on.

## Java solution

```java
public class ReverseString {

    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            // Swap the characters at the two pointer positions.
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            // Move the pointers toward the center.
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        ReverseString solution = new ReverseString();

        // Hardcoded test case 1
        char[] s1 = "hello".toCharArray();
        solution.reverseString(s1);
        System.out.println("Output 1: " + java.util.Arrays.toString(s1));

        // Hardcoded test case 2
        char[] s2 = "Hannah".toCharArray();
        solution.reverseString(s2);
        System.out.println("Output 2: " + java.util.Arrays.toString(s2));
    }
}
```

### Output

```text
Output 1: [o, l, l, e, h]
Output 2: [h, a, n, n, a, H]
```

> In Java, `"hello"` is a `String`, not a `char[]`. Use `"hello".toCharArray()` to create a character array for a local test. LeetCode already supplies the input as `char[]`, so no conversion is needed in the submitted solution.

---

## Step-by-step walkthrough

Input:

```text
Index:  0   1   2   3   4
Array: ['h','e','l','l','o']
         L           R
```

| Iteration | `left` | `right` | Swap | Array after swap |
|---|---:|---:|---|---|
| 1 | 0 | 4 | `h` ↔ `o` | `['o','e','l','l','h']` |
| 2 | 1 | 3 | `e` ↔ `l` | `['o','l','l','e','h']` |

After the second swap, `left` becomes `2` and `right` becomes `2`. The condition `left < right` is false, so the loop stops.

The middle character of an odd-length array does not need to be moved.

## Why use `while (left < right)`?

The pointers should swap only when they refer to two different positions.

- If `left < right`, the pointers have not met, so swap.
- If `left == right`, both point to the same middle element. Swapping it with itself is unnecessary.
- If `left > right`, the pointers have crossed. All required swaps are complete.

Using `left <= right` would still leave the result correct if the swap is performed, but it would do one unnecessary self-swap for odd-length arrays. `left < right` expresses the required work more precisely.

## Why is a temporary variable needed?

A swap must preserve both original values.

Correct:

```java
char temp = s[left]; // Save the original left character.
s[left] = s[right];  // Copy the right character to the left.
s[right] = temp;    // Put the saved character on the right.
```

Incorrect:

```java
s[left] = s[right];
s[right] = s[left]; // This reads the already-overwritten left value.
```

In the incorrect version, the original value at `s[left]` is lost before it can be assigned to `s[right]`.

---

## Complexity analysis

Let `n` be the number of characters in the input array `s`.

### Time complexity: O(n)

Each loop iteration swaps two characters and moves both pointers one position toward the center.

The number of swaps is:

\[
\left\lfloor \frac{n}{2} \right\rfloor
\]

Therefore, the running time can be expressed as:

\[
T(n) = c_1 + c_2\left\lfloor\frac{n}{2}\right\rfloor
\]

where `c1` and `c2` are constants representing fixed setup and per-iteration work.

Ignoring constant factors and lower-order terms:

\[
\boxed{T(n) = O(n)}
\]

More precisely, the time complexity is **Θ(n)** for the usual implementation: the algorithm performs roughly half as many swaps as there are characters, which still grows linearly with `n`.

It is not O(n/2) in Big-O notation because Big-O ignores constant factors:

\[
O(n/2) = O(n)
\]

### Auxiliary space complexity: O(1)

The algorithm uses only a fixed number of extra variables:

- `left`: one integer pointer.
- `right`: one integer pointer.
- `temp`: one character used during a swap.

The number of these variables does not increase as the input array becomes larger.

\[
S(n) = c
\]

Therefore:

\[
\boxed{S(n) = O(1)}
\]

This is **auxiliary space**: extra memory used by the algorithm, excluding the input array. The input array is modified directly, and no second array or collection is created.

### Complexity summary

| Measure | Complexity | Reason |
|---|---|---|
| Time | **O(n)** (also Θ(n)) | About `n / 2` swaps |
| Auxiliary space | **O(1)** | Only `left`, `right`, and `temp` |
| In-place? | **Yes** | Modifies the original array |

---

## Edge cases to test

| Input | Expected output | What it checks |
|---|---|---|
| `[]` | `[]` | Empty array |
| `['a']` | `['a']` | One character; no swap |
| `['a', 'b']` | `['b', 'a']` | Smallest array requiring a swap |
| `['a', 'b', 'c']` | `['c', 'b', 'a']` | Odd length |
| `['a', 'b', 'c', 'd']` | `['d', 'c', 'b', 'a']` | Even length |

## Interview explanation

“I use the two-pointers approach. One pointer starts at the beginning and the other at the end. While the left pointer is smaller than the right pointer, I swap the two characters and move both pointers toward the center. This reverses the original array in-place. The time complexity is O(n), because there are about n/2 swaps, and the auxiliary space complexity is O(1), because I use only a fixed number of variables.”

## Key takeaways

1. Recognize **Two Pointers** when a problem asks you to reverse an array in-place.
2. Start pointers at opposite ends and move them inward.
3. Use a temporary variable to swap without losing a value.
4. Use `left < right` to avoid an unnecessary middle-element swap.
5. Time: **O(n)**. Auxiliary space: **O(1)**.

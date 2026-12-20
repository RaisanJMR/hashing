# LeetCode 76 — Minimum Window Substring

## Problem

Given strings `s` and `t`, find the smallest substring of `s` containing every character in `t`, including duplicates.

Example:

```text
s = "ADOBECODEBANC"
t = "ABC"

Output = "BANC"
```

## Main idea: Sliding Window

Use two pointers:

- `right`: expands the window.
- `left`: shrinks the window.

First, expand until the window contains all required characters. Then shrink from the left while the window remains valid.

Repeat until `right` reaches the end.

## Approach 1: HashMap

Use two maps:

- `need`: required character frequencies.
- `window`: current window character frequencies.

Use two counters:

- `required`: number of distinct required characters.
- `formed`: number of distinct characters whose required frequencies are satisfied.

The window is valid when:

```java
formed == required
```

### Complexity

- Time: `O(n + m)`
- Auxiliary space: `O(k)`, where `k` is the number of distinct characters stored.

Why is the nested loop still linear?

Both pointers only move forward. Each moves at most `n` times.

## Approach 2: Optimized Frequency Array

Replace both HashMaps with:

```java
int[] need = new int[128];
```

This works because the problem guarantees English letters.

Use:

```java
int missing = t.length();
```

`missing` counts how many required characters are still missing, including duplicates.

### Important logic

```java
if (need[c] > 0) {
    missing--;
}

need[c]--;
```

When adding a character:

- If it is still needed, decrease `missing`.
- Decrease its frequency in `need`.

When the window is valid:

```java
while (missing == 0)
```

Try shrinking it from the left.

When removing a character:

```java
need[leftChar]++;

if (need[leftChar] > 0) {
    missing++;
}
```

If its frequency becomes positive, that character is missing again.

### Complexity

- Time: `O(n + m)`
- Auxiliary space: `O(1)` because the array has a fixed size of 128.

## Comparison

| Approach | Time | Auxiliary space |
|---|---|---|
| HashMap | O(n + m) | O(k) |
| Frequency array | O(n + m) | O(1) |

## What to remember

1. Sliding Window is useful for substring problems.
2. Expand using `right`.
3. Shrink using `left`.
4. Both pointers move only forward.
5. Duplicates must be counted correctly.
6. `missing` counts characters, not distinct character types.
7. The optimized solution uses a fixed-size frequency array.

## Recommended solution

Learn the HashMap approach first because its logic is easier to understand. Then learn the frequency-array approach as an optimization.

**Pattern:** Variable-size Sliding Window + Frequency Counting.
# LeetCode 68 — Text Justification

## 1. Core Algorithmic Ideas

The problem is based on two main concepts:

1. **Greedy Word Selection:** Pack as many words as possible into each line without exceeding `maxWidth`.
2. **Mathematical Space Distribution:** Distribute available spaces evenly between words, giving extra spaces to the leftmost gaps.

---

## 2. Greedy Word Selection

**Key idea:** Always select the maximum number of words that can fit in the current line.

### Greedy Condition

```java
totalLetters + words[j].length() + (j - i) <= maxWidth
```

Where:

- `totalLetters` = total characters in the selected words.
- `words[j].length()` = length of the next word.
- `j - i` = minimum spaces required after adding the next word.
- `maxWidth` = maximum allowed line width.

### Why use `j - i`?

If we already have two words and want to add another, we need two spaces between the three words.

The number of minimum spaces required when adding a new word equals the number of words already selected.

### Two-Pointer Approach

- `i` identifies the first word of the current line.
- `j` identifies the next word to consider.
- Once the current line is complete, update `i = j`.

---

## 3. Mathematical Formulas for Space Distribution

Suppose the selected words are:

```text
["This", "is", "an"]
```

And:

```text
maxWidth = 16
```

### Step 1: Calculate Total Letters

`4 + 2 + 2 = 8`

### Step 2: Calculate Available Spaces

`TotalSpaces = maxWidth - totalLetters`

`TotalSpaces = 16 - 8 = 8`

### Step 3: Calculate the Number of Gaps

`Gaps = numberOfWords - 1`

`Gaps = 3 - 1 = 2`

### Step 4: Calculate Spaces Per Gap

`SpacesPerGap = TotalSpaces / Gaps`

`SpacesPerGap = 8 / 2 = 4`

### Step 5: Calculate Extra Spaces

`ExtraSpaces = TotalSpaces % Gaps`

`ExtraSpaces = 8 % 2 = 0`

### Final Output

```text
"This    is    an"
```

---

## 4. Division and Modulo

When available spaces cannot be distributed evenly, use integer division and modulo.

Example:

```text
words = ["example", "of", "text"]
maxWidth = 16
```

**Step 1: Calculate total letters**

`7 + 2 + 4 = 13`

**Step 2: Calculate available spaces**

`16 - 13 = 3`

**Step 3: Calculate the number of gaps**

`3 - 1 = 2`

**Step 4: Calculate spaces per gap**

`3 / 2 = 1`

**Step 5: Calculate extra spaces**

`3 % 2 = 1`

### Distribution

- Left gap = 2 spaces.
- Right gap = 1 space.

Result:

```text
"example  of text"
```

### Remember

- `/` determines the minimum spaces per gap.
- `%` determines the number of gaps receiving an additional space.
- Extra spaces always go to the leftmost gaps.

---

## 5. Challenging Areas and Edge Cases

### 5.1 Last Line

The last line must be left-justified.

Rules:

- One space between consecutive words.
- Remaining spaces are added at the end.

Example:

```text
"shall be        "
```

### 5.2 Single-Word Line

A line containing only one word must also be left-justified.

Example:

```text
"acknowledgment  "
```

### 5.3 Uneven Space Distribution

When spaces cannot be divided equally, the leftmost gaps receive additional spaces.

### 5.4 Identifying the Last Line

```java
if (j == n)
```

This condition identifies whether all words have been processed.

### 5.5 Moving to the Next Line

```java
i = j;
```

The next line starts immediately after the last word selected for the current line.

---

## 6. Important Java Concepts

### StringBuilder

Used to construct each formatted line efficiently.

```java
StringBuilder line = new StringBuilder();
```

Append words:

```java
line.append(words[k]);
```

Append spaces:

```java
line.append(" ");
```

Convert into a String:

```java
line.toString();
```

### Distributing Extra Spaces

```java
if (k - i < extraSpaces) {
    spaces++;
}
```

This ensures that the leftmost gaps receive one additional space.

---

## 7. Time and Space Complexity

Let:

- `N` = number of words.
- `L` = total number of characters across all words.
- `W` = `maxWidth`.

### Time Complexity: `O(L + N * W)`

**Why?**

1. Every word is examined once during greedy selection.
2. Each output line is constructed using at most `W` characters.
3. There are at most `N` output lines.

Therefore:

`Time Complexity = O(L) + O(N * W)`

`Time Complexity = O(L + N * W)`

### Auxiliary Space: `O(W)`

- The temporary `StringBuilder` stores at most `W` characters.
- Only a fixed number of pointers and variables are maintained.

### Output Space: `O(N * W)`

- The result list stores all formatted lines.
- There can be at most `N` lines, each containing `W` characters.

| Complexity | Result |
|---|---|
| Time | `O(L + N * W)` |
| Auxiliary Space | `O(W)` |
| Output Space | `O(N * W)` |

---

## 8. Algorithm to Remember

1. **Greedy:** Select as many words as possible for the current line.
2. **Calculate:** Find the total letters and available spaces.
3. **Count:** Calculate the number of gaps.
4. **Divide:** Calculate spaces per gap using `/`.
5. **Modulo:** Calculate extra spaces using `%`.
6. **Distribute:** Give extra spaces to the leftmost gaps.
7. **Handle Edge Cases:** Left-justify the last line and single-word lines.
8. **Move:** Update `i = j` to process the next line.

---

## 9. Key Takeaways

| Concept | What to Remember |
|---|---|
| Greedy | Pack the maximum number of words per line. |
| Two Pointers | `i` marks the start; `j` finds the end. |
| Division | Determines minimum spaces per gap. |
| Modulo | Determines extra spaces. |
| Left-to-Right Distribution | Extra spaces go to leftmost gaps. |
| Last Line | Left-justified. |
| Single-Word Line | Left-justified. |
| StringBuilder | Efficiently constructs output lines. |

---

## 10. Five Important Formulas

**1. Total Spaces**

`TotalSpaces = W - totalLetters`

**2. Number of Gaps**

`Gaps = numberOfWords - 1`

**3. Spaces Per Gap**

`SpacesPerGap = TotalSpaces / Gaps`

**4. Extra Spaces**

`ExtraSpaces = TotalSpaces % Gaps`

**5. Greedy Condition**

`totalLetters + wordLength + gaps <= W`

---

## Final Takeaway

Text Justification combines two important algorithmic concepts:

1. **Greedy Word Selection** — deciding how many words fit in each line.
2. **Mathematical Space Distribution** — distributing spaces using division and modulo.

Understanding these two concepts is more important than memorizing the Java implementation.
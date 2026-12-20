
# LeetCode 1768 – Merge Strings Alternately
## Time and Space Complexity Analysis

## 1. Problem Context

Given two strings:
- word1
- word2

Merge their characters alternately, starting with word1. Append any remaining characters from the longer string.

### Java solution

```java
public String mergeAlternately(String word1, String word2) {

    StringBuilder result = new StringBuilder();

    int i = 0;
    int j = 0;

    while (i < word1.length() || j < word2.length()) {

        if (i < word1.length()) {
            result.append(word1.charAt(i));
            i++;
        }

        if (j < word2.length()) {
            result.append(word2.charAt(j));
            j++;
        }
    }

    return result.toString();
}
```

## 2. Define Input Sizes

Let:

- n = word1.length()
- m = word2.length()

Total input characters = n + m.

The final merged string always contains exactly n + m characters.

---

## 3. Time Complexity: O(n + m)

### Step 1: Analyze the loop

```java
while (i < word1.length() || j < word2.length())
```

The loop continues while at least one string has unprocessed characters.

- Pointer i moves exactly n times.
- Pointer j moves exactly m times.

The maximum number of loop iterations is:

```text
max(n, m)
```

### Step 2: Analyze operations inside the loop

```java
result.append(word1.charAt(i));
result.append(word2.charAt(j));
```

Every character is appended exactly once.

- word1 contributes n append operations.
- word2 contributes m append operations.

Total append operations:

```text
n + m
```

StringBuilder.append(char) takes amortized O(1) time.

### Step 3: Analyze toString()

```java
return result.toString();
```

The final result contains n + m characters.

Creating the returned String takes:

```text
O(n + m)
```

### Step 4: Derive final complexity

```text
Appending characters = O(n + m)

String conversion = O(n + m)

Total = O(n + m) + O(n + m)

      = O(2(n + m))

      = O(n + m)
```

### Final Time Complexity

**O(n + m)**

More precisely, the algorithm takes Θ(n + m) time.

### Why not O(n × m)?

Because we do not compare every character of word1 with every character of word2.

Each character is processed only once.

---

## 4. Space Complexity: O(n + m)

Space complexity needs to be analyzed in two parts.

### A. Scalar Working Space: O(1)

Consider these variables:

```java
int i = 0;
int j = 0;
StringBuilder result = new StringBuilder();
```

The two integer pointers and fixed references require constant scalar working space.

```text
O(1)
```

### B. Output Storage: O(n + m)

The StringBuilder stores the merged result.

If:

```text
word1 = "ab"
word2 = "pqrs"
```

The result becomes:

```text
"apbqrs"
```

The result contains 6 characters.

In general:

```text
Result length = n + m
```

Therefore, output storage grows with input size.

```text
O(n + m)
```

The final String created by toString() also requires linear storage.

### Final Space Complexity

```text
Scalar working space = O(1)

Output storage = O(n + m)

Overall extra space including output = O(n + m)
```

**Important:** Do not claim O(1) overall space just because there are only two pointers. The StringBuilder stores a growing result.

---

## 5. Complexity Summary

| Measure | Complexity | Reason |
|---|---|---|
| Time | O(n + m) | Every character is processed once |
| Scalar working space | O(1) | Fixed number of variables |
| Output storage | O(n + m) | Stores the merged string |
| Overall extra space | O(n + m) | Includes output construction |

---

## 6. Concrete Example

```text
word1 = "ab"
word2 = "pqrs"

n = 2
m = 4
```

Expected result:

```text
"apbqrs"
```

Analysis:

```text
Total append operations = 2 + 4 = 6

Loop iterations = max(2, 4) = 4

Result length = 2 + 4 = 6
```

Therefore:

```text
Time  = O(n + m)
Space = O(n + m)
```

---

## 7. Common Interview Mistakes

### Mistake 1: Saying time complexity is O(max(n, m))

The loop runs at most max(n, m) times, and this is asymptotically equivalent to O(n + m).

However, O(n + m) communicates the total character-processing work more clearly.

### Mistake 2: Saying space complexity is O(1)

This ignores StringBuilder's growing output storage.

### Mistake 3: Ignoring toString()

The final conversion takes O(n + m) time and creates the returned String.

### Mistake 4: Assuming every append is worst-case O(1)

StringBuilder append is amortized O(1), because its internal buffer occasionally needs resizing.

---

## 8. Interview-Ready Explanation

"Let n and m represent the lengths of the two input strings.

Every character from both strings is appended exactly once, resulting in n + m append operations.

StringBuilder append takes amortized O(1) time, and converting the builder into the final String takes O(n + m) time.

Therefore, the overall time complexity is O(n + m).

For space complexity, the two index variables require O(1) scalar working space. However, StringBuilder stores all n + m output characters.

Therefore, the overall extra space complexity, including output storage, is O(n + m)."

---

## 9. Final Takeaways

- Time Complexity: O(n + m)
- Scalar Working Space: O(1)
- Output Storage: O(n + m)
- Overall Extra Space: O(n + m)

Remember:

**Never ignore output storage when analyzing space complexity.**

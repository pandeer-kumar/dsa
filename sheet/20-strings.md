# 20 · Strings & Parsing

String problems test **careful implementation**: indexes, edge cases, overflow, and building output efficiently. They're over-represented in phone screens and in AI-assisted rounds, where "the code looks right but misses an edge case" is exactly what interviewers check.

!!! quip "Commentary"
    String parsing: 10% algorithm, 90% arguing with whitespace.

Theory: [Advanced strings](../advanced/strings.md) (KMP, Z-function, rolling hash) · Related: [Sliding Window](03-sliding-window.md) for substring problems

<span data-sheet-page></span>

!!! tip "Java string habits that save you in interviews"
    - Strings are **immutable**, so `s += c` in a loop is O(n²). Use `StringBuilder`.
    - Compare content with `equals`, never `==`.
    - `toCharArray()` when you'll mutate or index heavily; `charAt` is fine for reads.
    - `c - '0'` turns a digit char into its value, `c - 'a'` gives a letter index.
    - `split(" ")` keeps empty strings between double spaces, while `trim().split("\\s+")` doesn't. Say which one you need.
    - Parsing numbers by hand? Check overflow **before** `n * 10 + d`.

---

### 1. Roman to Integer

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sg:roman-to-integer" disabled> Done</label>
[LeetCode 13 ↗](https://leetcode.com/problems/roman-to-integer/) <span class="tag">🟢 Easy</span> <span class="tag">look one ahead</span>
</div>

**Problem.** Convert a Roman numeral to an integer.

**Example.** `"LVIII"` → `58` · `"MCMXCIV"` → `1994`

??? question "Hint 1"
    Usually you add each symbol's value. When do you subtract?

??? question "Hint 2"
    When a symbol is **smaller than the next one** (`IV`, `IX`, `XL`, `XC`, `CD`, `CM`).

??? tip "Approach"
    Scan left to right: subtract `v[i]` if `v[i] < v[i+1]`, else add it. A `switch` beats a map for speed and clarity.

??? success "Java solution · O(n) time"
    ```java title="RomanToInteger.java"
    class Solution {
        public int romanToInt(String s) {
            int total = 0;
            for (int i = 0; i < s.length(); i++) {
                int v = val(s.charAt(i));
                if (i + 1 < s.length() && v < val(s.charAt(i + 1))) total -= v; else total += v;
            }
            return total;
        }
        private int val(char c) {
            switch (c) {
                case 'I': return 1; case 'V': return 5; case 'X': return 10; case 'L': return 50;
                case 'C': return 100; case 'D': return 500; default: return 1000;
            }
        }
    }
    ```

---

### 2. Integer to Roman

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sg:integer-to-roman" disabled> Done</label>
[LeetCode 12 ↗](https://leetcode.com/problems/integer-to-roman/) <span class="tag">🟡 Medium</span> <span class="tag">greedy over a value table</span>
</div>

**Problem.** Convert an integer in `1..3999` to a Roman numeral.

**Example.** `1994` → `"MCMXCIV"`

??? question "Hint 1"
    Like making change with coins: take the biggest value that fits, again and again.

??? question "Hint 2"
    Put the 6 subtractive forms (`CM`, `CD`, `XC`, `XL`, `IX`, `IV`) in the table too. Then plain greedy works.

??? tip "Approach"
    13 (value, symbol) pairs in descending order. While `num ≥ value`, append the symbol and subtract. Greedy is correct here because the Roman system is "canonical", like normal coin denominations.

??? success "Java solution · O(1) time (bounded output)"
    ```java title="IntegerToRoman.java"
    class Solution {
        private static final int[] V = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        private static final String[] S = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        public String intToRoman(int num) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < V.length; i++)
                while (num >= V[i]) { sb.append(S[i]); num -= V[i]; }
            return sb.toString();
        }
    }
    ```

---

### 3. Reverse Words in a String

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sg:reverse-words" disabled> Done</label>
[LeetCode 151 ↗](https://leetcode.com/problems/reverse-words-in-a-string/) <span class="tag">🟡 Medium</span> <span class="tag">manual tokenizing</span>
</div>

**Problem.** Reverse the order of the words. Remove leading, trailing and repeated spaces.

**Example.** `"  the sky  is blue "` → `"blue is sky the"`

??? question "Hint 1"
    The library version is `trim().split("\\s+")` plus a reverse. Interviewers then ask you to do it by hand.

??? question "Hint 2"
    Scan from the **end**: skip spaces, find a word's start, append it, add one space between words.

??? tip "Approach"
    Two indices walking backwards. The follow-up for a mutable char array: O(1) extra space by reversing the whole array, reversing each word, then compacting the spaces (the same trick as [Rotate Array](01-arrays-hashing.md#15-rotate-array)).

??? success "Java solution · O(n) time"
    ```java title="ReverseWords.java"
    class Solution {
        public String reverseWords(String s) {
            StringBuilder sb = new StringBuilder();
            int i = s.length() - 1;
            while (i >= 0) {
                while (i >= 0 && s.charAt(i) == ' ') i--;
                if (i < 0) break;
                int end = i;
                while (i >= 0 && s.charAt(i) != ' ') i--;
                if (sb.length() > 0) sb.append(' ');
                sb.append(s, i + 1, end + 1);
            }
            return sb.toString();
        }
    }
    ```

---

### 4. String Compression

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sg:string-compression" disabled> Done</label>
[LeetCode 443 ↗](https://leetcode.com/problems/string-compression/) <span class="tag">🟡 Medium</span> <span class="tag">read/write pointers on runs</span>
</div>

**Problem.** Compress runs in place: `"aabccc"` → `"a2bc3"` (a run of 1 has no count, and counts ≥ 10 use several chars). Return the new length.

**Example.** `["a","a","b","b","c","c","c"]` → `6`, array starts `["a","2","b","2","c","3"]`

??? question "Hint 1"
    The compressed form is never longer than the original, so writing in place is safe.

??? question "Hint 2"
    A read pointer finds each run, and a write pointer writes the char and then the count's digits.

??? tip "Approach"
    For each run `[i, j)`: write `chars[i]`, and if `j − i > 1`, write the digits of the count from `Integer.toString`. It's a common phone-screen question and a good test of index discipline.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="StringCompression.java"
    class Solution {
        public int compress(char[] chars) {
            int w = 0;
            for (int i = 0; i < chars.length; ) {
                int j = i;
                while (j < chars.length && chars[j] == chars[i]) j++;
                chars[w++] = chars[i];
                if (j - i > 1) for (char d : Integer.toString(j - i).toCharArray()) chars[w++] = d;
                i = j;
            }
            return w;
        }
    }
    ```

---

### 5. Zigzag Conversion

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sg:zigzag-conversion" disabled> Done</label>
[LeetCode 6 ↗](https://leetcode.com/problems/zigzag-conversion/) <span class="tag">🟡 Medium</span> <span class="tag">simulate rows</span>
</div>

**Problem.** Write the string in a zigzag on `numRows` rows (down, then diagonally up, repeat), then read it row by row.

**Example.** `"PAYPALISHIRING", 3` → `"PAHNAPLSIIGYIR"`

??? question "Hint 1"
    You don't need the 2D picture, only which row each character lands in.

??? question "Hint 2"
    One `StringBuilder` per row and a direction that flips at the top and bottom rows.

??? tip "Approach"
    Walk the characters, append to `rows[r]`, and bounce `r` between 0 and `numRows − 1`. Handle `numRows == 1` first (no bouncing). The math alternative uses the cycle length `2·numRows − 2`.

??? success "Java solution · O(n) time"
    ```java title="ZigzagConversion.java"
    class Solution {
        public String convert(String s, int numRows) {
            if (numRows == 1) return s;
            StringBuilder[] rows = new StringBuilder[Math.min(numRows, s.length())];
            for (int i = 0; i < rows.length; i++) rows[i] = new StringBuilder();
            int r = 0, dir = 1;
            for (char c : s.toCharArray()) {
                rows[r].append(c);
                if (r == 0) dir = 1; else if (r == rows.length - 1) dir = -1;
                r += dir;
            }
            StringBuilder out = new StringBuilder();
            for (StringBuilder row : rows) out.append(row);
            return out.toString();
        }
    }
    ```

---

!!! quip "Meanwhile"
    `atoi` has more edge cases than a hedgehog: leading spaces, signs, overflow, and someone typing "42 is the answer" anyway.

### 6. String to Integer (atoi)

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sg:atoi" disabled> Done</label>
[LeetCode 8 ↗](https://leetcode.com/problems/string-to-integer-atoi/) <span class="tag">🟡 Medium</span> <span class="tag">parsing + overflow clamp</span>
</div>

**Problem.** Parse an int: skip leading spaces, read an optional sign, read digits until a non-digit, and clamp to the int range on overflow.

**Example.** `"   -42"` → `-42` · `"4193 with words"` → `4193` · `"-91283472332"` → `-2147483648`

??? question "Hint 1"
    Write the steps as a tiny state machine: spaces → sign → digits → stop.

??? question "Hint 2"
    Check overflow **before** multiplying: if `n > (MAX − d) / 10`, clamp.

??? tip "Approach"
    Accumulate a positive value, then apply the sign. The overflow check `n > (Integer.MAX_VALUE − d) / 10` is the crux. The negative limit is one bigger, which clamping handles. This "spec-heavy parsing" style is very common in AI-assisted rounds.

??? success "Java solution · O(n) time"
    ```java title="StringToInteger.java"
    class Solution {
        public int myAtoi(String s) {
            int i = 0, n = s.length(), sign = 1, val = 0;
            while (i < n && s.charAt(i) == ' ') i++;
            if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) sign = s.charAt(i++) == '-' ? -1 : 1;
            while (i < n && Character.isDigit(s.charAt(i))) {
                int d = s.charAt(i++) - '0';
                if (val > (Integer.MAX_VALUE - d) / 10) return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                val = val * 10 + d;
            }
            return sign * val;
        }
    }
    ```

---

### 7. Find the Index of the First Occurrence in a String

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sg:strstr-kmp" disabled> Done</label>
[LeetCode 28 ↗](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) <span class="tag">🟡 Medium</span> <span class="tag">KMP</span>
</div>

**Problem.** Return the first index where `needle` occurs in `haystack`, or `-1`.

**Example.** `"sadbutsad", "sad"` → `0` · `"leetcode", "leeto"` → `-1`

??? question "Hint 1"
    The brute force is O(n·m). On a mismatch, it throws away everything it already matched. What could you reuse?

??? question "Hint 2"
    The **failure function** `lps[i]` = the length of the longest proper prefix of `needle[0..i]` that is also a suffix. On a mismatch, jump `j = lps[j − 1]` instead of restarting.

??? tip "Approach"
    KMP: build `lps` in O(m), then scan in O(n), and the text pointer never moves backwards. Say the brute force first, then KMP. The same `lps` array solves [Repeated Substring Pattern](#8-repeated-substring-pattern) and Shortest Palindrome. More in [Advanced strings](../advanced/strings.md).

??? success "Java solution · O(n + m) time"
    ```java title="StrStrKMP.java"
    class Solution {
        public int strStr(String haystack, String needle) {
            int m = needle.length();
            if (m == 0) return 0;
            int[] lps = new int[m];
            for (int i = 1, len = 0; i < m; ) {
                if (needle.charAt(i) == needle.charAt(len)) lps[i++] = ++len;
                else if (len > 0) len = lps[len - 1];
                else lps[i++] = 0;
            }
            for (int i = 0, j = 0; i < haystack.length(); ) {
                if (haystack.charAt(i) == needle.charAt(j)) {
                    i++; j++;
                    if (j == m) return i - m;
                } else if (j > 0) j = lps[j - 1];
                else i++;
            }
            return -1;
        }
    }
    ```

---

### 8. Repeated Substring Pattern

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sg:repeated-substring" disabled> Done</label>
[LeetCode 459 ↗](https://leetcode.com/problems/repeated-substring-pattern/) <span class="tag">🟢 Easy</span> <span class="tag">lps / period</span>
</div>

**Problem.** Can `s` be built by repeating one of its substrings several times?

**Example.** `"abab"` → `true` · `"aba"` → `false` · `"abcabcabcabc"` → `true`

??? question "Hint 1"
    The doubling trick: `s` is repeated exactly when it appears inside `(s + s)` with the first and last characters removed.

??? question "Hint 2"
    With KMP: let `p = n − lps[n−1]` be the smallest period. The answer is `lps[n−1] > 0 && n % p == 0`.

??? tip "Approach"
    The period formula is the interview-worthy insight: a string with a border of length `L` has period `n − L`. Know the doubling trick as the one-liner and KMP as the proof.

??? success "Java solution · O(n) time"
    ```java title="RepeatedSubstringPattern.java"
    class Solution {
        public boolean repeatedSubstringPattern(String s) {
            int n = s.length();
            int[] lps = new int[n];
            for (int i = 1, len = 0; i < n; ) {
                if (s.charAt(i) == s.charAt(len)) lps[i++] = ++len;
                else if (len > 0) len = lps[len - 1];
                else lps[i++] = 0;
            }
            int border = lps[n - 1];
            return border > 0 && n % (n - border) == 0;
        }
    }
    ```

---

### 9. Text Justification

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="sg:text-justification" disabled> Done</label>
[LeetCode 68 ↗](https://leetcode.com/problems/text-justification/) <span class="tag">🔴 Hard</span> <span class="tag">greedy lines + careful spacing</span> <span class="tag">frequent at Google, Airbnb, Uber</span>
</div>

**Problem.** Pack words greedily into lines of exactly `maxWidth` characters. Spread spaces as evenly as possible, with extra spaces going to the **left** gaps. The last line and any one-word line are left-justified and padded on the right.

**Example.** `["This","is","an","example","of","text","justification."], 16` → `["This    is    an","example  of text","justification.  "]`

??? question "Hint 1"
    Split it into two problems: (1) which words go on each line, (2) how to space one line.

??? question "Hint 2"
    For a line with `gaps = words − 1` and `spaces = maxWidth − letters`: each gap gets `spaces / gaps`, and the first `spaces % gaps` gaps get one extra.

??? tip "Approach"
    Greedy line breaking: add words while `letters + words + next.length ≤ maxWidth` (the minimum is one space per gap). Then branch on whether it's the last line or a single word (left-justify) or a normal line (distribute). No algorithmic trick, only precise implementation, which is why it's a favorite.

??? success "Java solution · O(total characters) time"
    ```java title="TextJustification.java"
    class Solution {
        public List<String> fullJustify(String[] words, int maxWidth) {
            List<String> out = new ArrayList<>();
            for (int i = 0; i < words.length; ) {
                int j = i, letters = 0;
                while (j < words.length && letters + words[j].length() + (j - i) <= maxWidth) letters += words[j++].length();
                StringBuilder line = new StringBuilder(words[i]);
                int gaps = j - i - 1;
                if (j == words.length || gaps == 0) {               // last line or one word: left-justify
                    for (int k = i + 1; k < j; k++) line.append(' ').append(words[k]);
                    while (line.length() < maxWidth) line.append(' ');
                } else {
                    int spaces = maxWidth - letters, each = spaces / gaps, extra = spaces % gaps;
                    for (int k = i + 1; k < j; k++) {
                        line.append(" ".repeat(each + (k - i <= extra ? 1 : 0)));
                        line.append(words[k]);
                    }
                }
                out.add(line.toString());
                i = j;
            }
            return out;
        }
    }
    ```

!!! quip "Before you go"
    Text Justification is the final boss because it asks the hardest question in computing: how many spaces go where?

---

**Back to:** [Sheet overview](index.md) · **Company favorites:** [Company Question Bank](company-bank.md)

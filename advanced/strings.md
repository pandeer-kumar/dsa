# String Algorithms

`indexOf` is O(n·m) in the worst case. When a Hard asks about **repeated patterns, prefixes that are also suffixes, or longest palindromes**, it wants a linear-time string algorithm.

!!! quip "Commentary"
    KMP, Z-function, rolling hashes: the string algorithms that make `indexOf` look like it's still learning to read.

---

## Which algorithm?

| Problem says | Use |
|---|---|
| Find pattern in text, all occurrences | KMP or Z-function |
| Longest prefix that's also a suffix | KMP prefix function |
| Shortest palindrome by adding to the front | KMP on `s + "#" + reverse(s)` |
| Repeated substring pattern | KMP: `n % (n - pi[n-1]) == 0` |
| Compare many substrings for equality fast | Rolling hash |
| Longest duplicate substring | Binary search on length + rolling hash |
| Longest palindromic substring in O(n) | Manacher (or expand-around-center O(n²) in interviews) |
| Count distinct substrings | Rolling hash with a set (or a suffix automaton, beyond interviews) |

---

## KMP prefix function

`pi[i]` = the length of the longest proper prefix of `s[0..i]` that is also a suffix of it.

```java
static int[] prefixFunction(String s) {
    int n = s.length();
    int[] pi = new int[n];
    for (int i = 1; i < n; i++) {
        int k = pi[i - 1];
        while (k > 0 && s.charAt(i) != s.charAt(k)) k = pi[k - 1];   // fall back
        if (s.charAt(i) == s.charAt(k)) k++;
        pi[i] = k;
    }
    return pi;
}

// All occurrences of pattern p in text t: run on p + '#' + t
static List<Integer> kmpSearch(String t, String p) {
    int[] pi = prefixFunction(p + "#" + t);
    List<Integer> res = new ArrayList<>();
    for (int i = p.length() + 1; i < pi.length; i++)
        if (pi[i] == p.length()) res.add(i - 2 * p.length());
    return res;
}
```

**Intuition:** when a mismatch happens, you don't restart from scratch. You fall back to the longest border that could still match. Each character is processed O(1) times amortized → O(n + m).

```java
// Shortest Palindrome (LC 214): longest palindromic PREFIX via KMP
public String shortestPalindrome(String s) {
    String rev = new StringBuilder(s).reverse().toString();
    int[] pi = prefixFunction(s + "#" + rev);
    int palPrefix = pi[pi.length - 1];
    return rev.substring(0, s.length() - palPrefix) + s;
}
```

---

## Z-function

`z[i]` = the length of the longest substring starting at `i` that matches a prefix of `s`.

```java
static int[] zFunction(String s) {
    int n = s.length();
    int[] z = new int[n];
    for (int i = 1, l = 0, r = 0; i < n; i++) {
        if (i < r) z[i] = Math.min(r - i, z[i - l]);
        while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) z[i]++;
        if (i + z[i] > r) { l = i; r = i + z[i]; }
    }
    return z;
}
// Pattern search: z of p + "#" + t, matches where z[i] == p.length()
```

The Z-function is often easier to reason about than KMP for "prefix matches at every position" (e.g. *Sum of Scores of Built Strings*, LC 2223: the answer is `n + sum(z)`).

---

## Rolling hash (Rabin-Karp)

Compare any two substrings in O(1) after O(n) preprocessing.

```java
class RollingHash {
    private static final long MOD = 1_000_000_007L, BASE = 131;
    private final long[] h, pw;
    RollingHash(String s) {
        int n = s.length();
        h = new long[n + 1]; pw = new long[n + 1];
        pw[0] = 1;
        for (int i = 0; i < n; i++) {
            h[i + 1] = (h[i] * BASE + s.charAt(i)) % MOD;
            pw[i + 1] = pw[i] * BASE % MOD;
        }
    }
    long get(int l, int r) {                // hash of s[l..r)
        return ((h[r] - h[l] * pw[r - l]) % MOD + MOD) % MOD;
    }
}
```

!!! warning "Trap"
    Hash collisions exist. In interviews, mention them and offer either **double hashing** (two different MOD/BASE pairs) or verifying candidate matches directly. A single 64-bit mod with a random base is usually fine in practice.

### Longest Duplicate Substring (LC 1044): binary search + hashing

If a duplicate of length L exists, a duplicate of length L−1 also exists (monotonic!), so binary search on L and check with a HashSet of substring hashes.

```java
public String longestDupSubstring(String s) {
    RollingHash rh = new RollingHash(s);
    int lo = 1, hi = s.length() - 1, bestStart = -1, bestLen = 0;
    while (lo <= hi) {
        int len = lo + (hi - lo) / 2;
        int start = findDup(rh, s.length(), len);
        if (start >= 0) { bestStart = start; bestLen = len; lo = len + 1; }
        else hi = len - 1;
    }
    return bestStart < 0 ? "" : s.substring(bestStart, bestStart + bestLen);
}
private int findDup(RollingHash rh, int n, int len) {
    Set<Long> seen = new HashSet<>();
    for (int i = 0; i + len <= n; i++)
        if (!seen.add(rh.get(i, i + len))) return i;
    return -1;
}
```

---

## Palindromes

### Expand around center: O(n²), the interview default

```java
public String longestPalindrome(String s) {
    int start = 0, len = 0;
    for (int c = 0; c < s.length(); c++) {
        for (int odd = 0; odd < 2; odd++) {          // odd and even centers
            int l = c, r = c + odd;
            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) { l--; r++; }
            if (r - l - 1 > len) { len = r - l - 1; start = l + 1; }
        }
    }
    return s.substring(start, start + len);
}
```

### Manacher: O(n). Know that it exists and the idea behind it

Reuse palindromes you've already found: inside a known palindrome `[l, r]` centered at `c`, the radius at `i` is at least the radius at its mirror `2c - i`, capped at `r - i`. Then expand. It's rarely required in interviews; mention it as the follow-up answer.

---

## Problem ladder

### 🟡 Core
- [Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/): implement KMP
- [Repeated Substring Pattern](https://leetcode.com/problems/repeated-substring-pattern/)
- [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/)
- [Repeated DNA Sequences](https://leetcode.com/problems/repeated-dna-sequences/): rolling hash / bitmask
- [Longest Happy Prefix](https://leetcode.com/problems/longest-happy-prefix/): prefix function

### 🔴 Stretch
- [Shortest Palindrome](https://leetcode.com/problems/shortest-palindrome/)
- [Longest Duplicate Substring](https://leetcode.com/problems/longest-duplicate-substring/)
- [Sum of Scores of Built Strings](https://leetcode.com/problems/sum-of-scores-of-built-strings/): Z-function
- [Distinct Echo Substrings](https://leetcode.com/problems/distinct-echo-substrings/)
- [Palindrome Pairs](https://leetcode.com/problems/palindrome-pairs/)
- [Minimum Time to Revert Word to Initial State II](https://leetcode.com/problems/minimum-time-to-revert-word-to-initial-state-ii/): Z-function

!!! quip "Before you go"
    Rolling-hash collisions are rare, which is exactly what someone said right before theirs collided in a contest.

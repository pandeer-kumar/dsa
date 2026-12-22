# Java Gotchas & Idioms

The bugs that cost people offers. Each one has happened in a real interview.

!!! quip "Commentary"
    Every gotcha on this page was discovered the traditional way: at 2 a.m., by someone printing `here`, `here2` and `here3`.

---

## 1. `Integer == Integer` is broken above 127

```java
Map<Character, Integer> a = ..., b = ...;
if (a.get('x') == b.get('x'))  // ❌ compares REFERENCES. Works for -128..127 (cached), fails for 1000!
if (a.get('x').equals(b.get('x')))   // ✅
if ((int) a.get('x') == b.get('x'))  // ✅ unboxes
```

This shows up in **Minimum Window Substring** and similar "compare two frequency maps" problems. It's the single most common Java DSA bug.

## 2. Integer overflow

```java
int mid = (lo + hi) / 2;          // ❌ overflows when lo + hi > 2^31-1
int mid = lo + (hi - lo) / 2;     // ✅
long product = (long) a * b;      // ✅ cast BEFORE multiplying
int sum = ...; // sum of 1e5 values up to 1e9 → use long
```

## 3. Modular arithmetic

```java
static final int MOD = 1_000_000_007;
ans = (ans + x) % MOD;
ans = (int) ((long) a * b % MOD);    // cast before multiply
int r = ((a % m) + m) % m;            // positive remainder for negative a (or Math.floorMod)
```

## 4. `List.remove(int)` vs `remove(Object)`

```java
List<Integer> list = new ArrayList<>(List.of(10, 20, 30));
list.remove(1);                   // removes INDEX 1 → [10, 30]
list.remove(Integer.valueOf(10)); // removes VALUE 10
```

## 5. Adding a mutable list to results (backtracking)

```java
res.add(path);                    // ❌ every entry is the SAME list; it ends up empty
res.add(new ArrayList<>(path));   // ✅ snapshot
```

## 6. Modifying a collection while iterating

```java
for (int x : list) if (x == 0) list.remove(...);  // ❌ ConcurrentModificationException
list.removeIf(x -> x == 0);                        // ✅
// For maps: map.entrySet().removeIf(e -> e.getValue() == 0);
```

## 7. `char` arithmetic gives an `int`

```java
char c = 'a' + 1;          // OK (compile-time constant)
char d = c + 1;            // ❌ compile error: int → char
char d = (char) (c + 1);   // ✅
System.out.println('a' + 'b');  // prints 195, not "ab"
```

## 8. Arrays in HashSets / as HashMap keys

```java
Set<int[]> set;  // ❌ arrays use identity hashCode; contains(new int[]{1,2}) is always false
Set<List<Integer>> set;              // ✅ List has value equality
Set<String> set; set.add(r + "," + c);  // ✅
record P(int r, int c) {}            // ✅ best
```

## 9. Recursion depth

The default JVM stack handles roughly 10⁴ frames (it varies). DFS on a 10⁵-node path graph can throw `StackOverflowError`. Options: an iterative version with an explicit `Deque`, or mention it to the interviewer. Most interview inputs are fine.

## 10. `Math.pow` returns `double`

Use `1 << k` for powers of two and `1L << k` for k ≥ 31. For other bases, multiply in a loop with `long`.

## 11. `String.split` takes a regex

```java
"a.b.c".split(".");    // ❌ empty array: '.' matches everything
"a.b.c".split("\\.");  // ✅
"a|b".split("\\|");    // ✅
```

## 12. `PriorityQueue` with `(a, b) -> a - b` on large or negative values

This overflows. Use `Integer.compare(a, b)` or `Comparator.comparingInt`.

---

## Idioms that make code look senior

```java
// Early return for edge cases
if (nums == null || nums.length == 0) return 0;

// Infinity sentinels
int best = Integer.MAX_VALUE;
long INF = Long.MAX_VALUE / 2;   // safe to add to

// Swap
int tmp = a[i]; a[i] = a[j]; a[j] = tmp;

// Enhanced for + index-free code where possible
for (int x : nums) { ... }

// Ternary for small branches
int sign = x >= 0 ? 1 : -1;

// Helper methods with clear names
private boolean inBounds(int r, int c) { ... }
```

## A clean solution skeleton

```java
import java.util.*;

class Solution {
    private static final int[][] DIRS = {{1,0},{-1,0},{0,1},{0,-1}};

    public int solve(int[] nums) {
        // 1. edge cases
        // 2. data structures
        // 3. main loop
        // 4. return
        return 0;
    }

    // helpers below
}
```

## Running your own Java locally

```bash
# Single-file programs run directly (Java 11+)
java Main.java
```

```java
public class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.solve(new int[]{1, 2, 3}));
    }
}
class Solution { int solve(int[] a) { return a.length; } }
```

!!! quip "Before you go"
    `Integer` comparison with `==` works up to 127 and then quietly betrays you. Java's cache is like a friend who only remembers you up to a point.

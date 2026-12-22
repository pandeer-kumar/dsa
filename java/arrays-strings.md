# Arrays, Strings & Sorting in Java

---

!!! quip "Commentary"
    Strings in Java are immutable, a lot like your opinions after a code review: you can't change them, you can only make new ones.

## `java.util.Arrays`

```java
int[] a = new int[n];               // zeros
int[] b = {3, 1, 2};
int[][] grid = new int[rows][cols];

Arrays.fill(a, -1);                  // memo init
for (int[] row : dp) Arrays.fill(row, -1);   // 2D fill
Arrays.sort(a);                      // ascending, O(n log n)
Arrays.sort(a, from, to);            // sort subrange [from, to)
int[] c = Arrays.copyOf(a, a.length);
int[] d = Arrays.copyOfRange(a, l, r);   // [l, r)
Arrays.equals(a, b);
Arrays.toString(a);                  // "[1, 2, 3]"  debugging
Arrays.deepToString(grid);           // 2D debugging
int idx = Arrays.binarySearch(a, key);   // sorted array only; negative if absent
int sum = Arrays.stream(a).sum();
int max = Arrays.stream(a).max().getAsInt();
```

### Sorting with custom order

`Arrays.sort(int[])` **cannot** take a comparator. You need `Integer[]` or `int[][]`.

```java
// Sort int[] descending: box it, or sort then reverse
Integer[] boxed = Arrays.stream(a).boxed().toArray(Integer[]::new);
Arrays.sort(boxed, Collections.reverseOrder());

// Sort intervals by start
int[][] intervals = ...;
Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0]));
// by start, then by end descending
Arrays.sort(intervals, (x, y) -> x[0] != y[0] ? Integer.compare(x[0], y[0])
                                               : Integer.compare(y[1], x[1]));

// Comparator chaining (readable!)
Arrays.sort(intervals, Comparator.<int[]>comparingInt(x -> x[0])
                                 .thenComparingInt(x -> -x[1]));

// Sort strings by length, then alphabetically
List<String> words = ...;
words.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));

// Sort indices by value (argsort)
Integer[] idx = new Integer[n];
for (int i = 0; i < n; i++) idx[i] = i;
Arrays.sort(idx, (i, j) -> Integer.compare(nums[i], nums[j]));

// Custom objects
people.sort(Comparator.comparing(Person::age).reversed());
```

!!! warning "Trap"
    `(a, b) -> a - b` **overflows** when values can be near ±2·10⁹, e.g. `a = 2_000_000_000, b = -2_000_000_000`. Use `Integer.compare(a, b)` whenever values aren't small.

### Sort stability

- `Arrays.sort(int[])` → dual-pivot quicksort (not stable, but primitives don't care).
- `Arrays.sort(Object[])`, `Collections.sort`, `List.sort` → TimSort, **stable**: equal elements keep their order. Useful for multi-key sorting.

---

## String

```java
String s = "hello";
s.length();  s.charAt(i);  s.isEmpty();
s.substring(l, r);          // [l, r)   O(r-l)
s.substring(l);             // to end
s.indexOf("ll"); s.indexOf('l', from);
s.contains("ell"); s.startsWith("he"); s.endsWith("lo");
s.equals(t);                // NEVER s == t
s.compareTo(t);             // lexicographic: <0, 0, >0
s.toCharArray();            // char[] — mutate, sort, then new String(arr)
s.toLowerCase(); s.toUpperCase(); s.trim(); s.strip();
s.split(" ");               // regex! s.split("\\s+") for multiple spaces
String.join(",", list);
String.valueOf(42); Integer.parseInt("42"); Long.parseLong("42");
s.repeat(3);                 // Java 11+
s.chars();                   // IntStream of chars

// Sorted signature (anagrams)
char[] arr = s.toCharArray();
Arrays.sort(arr);
String key = new String(arr);
```

### Characters

```java
char c = s.charAt(i);
int idx = c - 'a';                    // 'a'..'z' → 0..25
char back = (char) ('a' + idx);
int digit = c - '0';                  // '7' → 7
Character.isDigit(c); Character.isLetter(c); Character.isLetterOrDigit(c);
Character.isUpperCase(c); Character.toLowerCase(c);
Character.isWhitespace(c);

// Frequency signature: faster anagram key than sorting
int[] freq = new int[26];
for (char ch : s.toCharArray()) freq[ch - 'a']++;
String key = Arrays.toString(freq);
```

### StringBuilder: always use it when building strings

```java
StringBuilder sb = new StringBuilder();
sb.append('a').append("bc").append(42);
sb.insert(0, 'x');
sb.charAt(i); sb.setCharAt(i, 'z');
sb.deleteCharAt(sb.length() - 1);   // backtracking "undo"
sb.setLength(sb.length() - 1);      // also undo
sb.reverse();
sb.length();
sb.toString();
```

!!! warning "Trap"
    `result += ch` in a loop is O(n²) because every `+=` copies the whole string. Interviewers at top companies **will** call this out.

---

## Number utilities

```java
Integer.MAX_VALUE;  // 2147483647  (~2.1e9)
Integer.MIN_VALUE;  // -2147483648
Long.MAX_VALUE;     // ~9.2e18
Math.max(a, b); Math.min(a, b); Math.abs(a);
Math.pow(2, 10);    // returns double! cast: (int) Math.pow(...) — or use 1 << 10
Math.sqrt(x); Math.floorMod(a, m);   // floorMod handles negatives correctly
Math.ceil((double) a / b);           // or integer: (a + b - 1) / b
Integer.toBinaryString(n);
Integer.bitCount(n);                 // popcount
Integer.highestOneBit(n);
Integer.numberOfTrailingZeros(n);
Long.MAX_VALUE / 2                   // safe "infinity" for long sums (no overflow on +)
```

---

## 2D grid boilerplate

```java
int m = grid.length, n = grid[0].length;
int[][] DIRS = {{1,0},{-1,0},{0,1},{0,-1}};   // as a static field

for (int[] d : DIRS) {
    int nr = r + d[0], nc = c + d[1];
    if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
    // ...
}

// Encode cell as single int (for visited sets / union-find)
int id = r * n + c;   int r2 = id / n, c2 = id % n;
```

!!! quip "Before you go"
    `Arrays.sort` on `int[]` and on `Integer[]` uses different algorithms. Java hides its plot twists in the primitive types.

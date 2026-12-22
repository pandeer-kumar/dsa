# 18 · Bit Manipulation, Math & Matrices

Small, self-contained tricks that come up as warm-ups or as the key step inside a bigger problem. Know the core identities cold:

| Trick | Meaning |
|---|---|
| `x ^ x = 0`, `x ^ 0 = x` | XOR cancels pairs |
| `x & (x - 1)` | clears the lowest set bit |
| `x & -x` | isolates the lowest set bit |
| `(x >> i) & 1` | bit `i` of `x` |
| `>>>` | unsigned right shift in Java (`>>` copies the sign bit) |

!!! quip "Commentary"
    There are 10 kinds of people: those who understand binary and those who don't. After this chapter you'll be insufferable at parties.

Theory and templates: [Bits & Math pattern](../patterns/bits-math.md)

<span data-sheet-page></span>

---

### 1. Single Number

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:single-number" disabled> Done</label>
[LeetCode 136 ↗](https://leetcode.com/problems/single-number/) <span class="tag">🟢 Easy</span> <span class="tag">XOR cancels pairs</span>
</div>

**Problem.** Every element appears twice except one. Find it in O(n) time and O(1) space.

??? question "Hint 1"
    Which operation makes a pair of equal numbers disappear?

??? question "Hint 2"
    XOR is commutative and `a ^ a = 0`.

??? tip "Approach"
    XOR everything; the pairs cancel and the single number remains. Follow-up (Single Number II, every other number appears 3 times): count each bit position mod 3.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="SingleNumber.java"
    class Solution {
        public int singleNumber(int[] nums) {
            int x = 0;
            for (int v : nums) x ^= v;
            return x;
        }
    }
    ```

---

### 2. Number of 1 Bits

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:hamming-weight" disabled> Done</label>
[LeetCode 191 ↗](https://leetcode.com/problems/number-of-1-bits/) <span class="tag">🟢 Easy</span> <span class="tag">clear lowest bit</span>
</div>

**Problem.** Count the set bits of `n`.

??? question "Hint 1"
    You could check all 32 bits one by one.

??? question "Hint 2"
    `n & (n - 1)` removes exactly one set bit. Count how many times you can do it.

??? tip "Approach"
    Loops once per set bit (Kernighan's trick). In real code: `Integer.bitCount(n)`, but write it by hand in the interview.

??? success "Java solution · O(set bits) time"
    ```java title="HammingWeight.java"
    class Solution {
        public int hammingWeight(int n) {
            int count = 0;
            while (n != 0) { n &= n - 1; count++; }
            return count;
        }
    }
    ```

---

### 3. Counting Bits

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:counting-bits" disabled> Done</label>
[LeetCode 338 ↗](https://leetcode.com/problems/counting-bits/) <span class="tag">🟢 Easy</span> <span class="tag">DP on bits</span>
</div>

**Problem.** Return `ans[i]` = number of set bits of `i`, for `0..n`, in O(n).

??? question "Hint 1"
    Relate `i` to a smaller number you've already computed.

??? question "Hint 2"
    `i >> 1` drops the last bit: `bits[i] = bits[i >> 1] + (i & 1)`.

??? tip "Approach"
    A one-line DP. Equivalent: `bits[i] = bits[i & (i - 1)] + 1`.

??? success "Java solution · O(n) time"
    ```java title="CountingBits.java"
    class Solution {
        public int[] countBits(int n) {
            int[] bits = new int[n + 1];
            for (int i = 1; i <= n; i++) bits[i] = bits[i >> 1] + (i & 1);
            return bits;
        }
    }
    ```

---

### 4. Reverse Bits

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:reverse-bits" disabled> Done</label>
[LeetCode 190 ↗](https://leetcode.com/problems/reverse-bits/) <span class="tag">🟢 Easy</span> <span class="tag">shift in, shift out</span>
</div>

**Problem.** Reverse the 32 bits of an integer (treat it as unsigned).

??? question "Hint 1"
    Take bits off the right end of `n` and push them onto the right end of the result.

??? question "Hint 2"
    Loop exactly 32 times. Use `>>>` so the sign bit isn't copied.

??? tip "Approach"
    `res = (res << 1) | (n & 1); n >>>= 1;`. Follow-up "called many times" → cache reversed bytes in a 256-entry table and combine four lookups.

??? success "Java solution · O(32) time"
    ```java title="ReverseBits.java"
    class Solution {
        public int reverseBits(int n) {
            int res = 0;
            for (int i = 0; i < 32; i++) {
                res = (res << 1) | (n & 1);
                n >>>= 1;
            }
            return res;
        }
    }
    ```

---

### 5. Missing Number

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:missing-number" disabled> Done</label>
[LeetCode 268 ↗](https://leetcode.com/problems/missing-number/) <span class="tag">🟢 Easy</span> <span class="tag">XOR with indices</span>
</div>

**Problem.** `nums` holds `n` distinct numbers from `0..n`. Which one is missing?

??? question "Hint 1"
    The sum of `0..n` is `n(n+1)/2`. Subtract the array's sum.

??? question "Hint 2"
    Overflow-free alternative: XOR all indices `0..n` and all values; everything cancels except the missing number.

??? tip "Approach"
    Mention both. The XOR version can't overflow, which is a good point to make even though `int` is fine here.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="MissingNumber.java"
    class Solution {
        public int missingNumber(int[] nums) {
            int x = nums.length;
            for (int i = 0; i < nums.length; i++) x ^= i ^ nums[i];
            return x;
        }
    }
    ```

---

### 6. Sum of Two Integers

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:sum-two-integers" disabled> Done</label>
[LeetCode 371 ↗](https://leetcode.com/problems/sum-of-two-integers/) <span class="tag">🟡 Medium</span> <span class="tag">XOR + carry</span>
</div>

**Problem.** Add two integers without using `+` or `-`.

??? question "Hint 1"
    Bit by bit: XOR gives the sum without carries; AND gives where carries happen.

??? question "Hint 2"
    `carry = (a & b) << 1`, `a = a ^ b`, `b = carry`; repeat until there's no carry.

??? tip "Approach"
    Works for negatives in Java because `int` is two's complement and overflow wraps (at most 32 iterations).

??? success "Java solution · O(32) time"
    ```java title="SumTwoIntegers.java"
    class Solution {
        public int getSum(int a, int b) {
            while (b != 0) {
                int carry = (a & b) << 1;
                a ^= b;
                b = carry;
            }
            return a;
        }
    }
    ```

---

### 7. Pow(x, n)

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:pow" disabled> Done</label>
[LeetCode 50 ↗](https://leetcode.com/problems/powx-n/) <span class="tag">🟡 Medium</span> <span class="tag">fast exponentiation</span> <span class="tag">Meta favorite</span>
</div>

**Problem.** Compute `xⁿ` for a double `x` and an int `n` (can be negative).

??? question "Hint 1"
    `x¹⁰ = (x⁵)²`. Halving the exponent each step gives O(log n).

??? question "Hint 2"
    Iteratively: walk the bits of `n`; multiply the result by the current power of `x` when the bit is 1, and square the power each step.

??? tip "Approach"
    Negative `n` → compute `(1/x)^(-n)`. The trap: `-Integer.MIN_VALUE` overflows, so convert `n` to `long` first. Interviewers specifically check this.

??? success "Java solution · O(log n) time"
    ```java title="PowXN.java"
    class Solution {
        public double myPow(double x, int n) {
            long e = n;                                // long: -MIN_VALUE overflows int
            if (e < 0) { x = 1 / x; e = -e; }
            double result = 1;
            while (e > 0) {
                if ((e & 1) == 1) result *= x;
                x *= x;
                e >>= 1;
            }
            return result;
        }
    }
    ```

---

### 8. Rotate Image

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:rotate-image" disabled> Done</label>
[LeetCode 48 ↗](https://leetcode.com/problems/rotate-image/) <span class="tag">🟡 Medium</span> <span class="tag">transpose + reverse rows</span>
</div>

**Problem.** Rotate an `n × n` matrix 90° clockwise, in place.

??? question "Hint 1"
    Where does cell `(r, c)` end up? At `(c, n - 1 - r)`.

??? question "Hint 2"
    That's a transpose (`(r, c) → (c, r)`) followed by reversing each row.

??? tip "Approach"
    Two simple in-place passes are much easier to get right than rotating four cells at a time. Counter-clockwise: transpose, then reverse each column (or reverse rows first, then transpose).

??? success "Java solution · O(n²) time · O(1) space"
    ```java title="RotateImage.java"
    class Solution {
        public void rotate(int[][] m) {
            int n = m.length;
            for (int r = 0; r < n; r++)
                for (int c = r + 1; c < n; c++) { int t = m[r][c]; m[r][c] = m[c][r]; m[c][r] = t; }
            for (int[] row : m)
                for (int l = 0, r = n - 1; l < r; l++, r--) { int t = row[l]; row[l] = row[r]; row[r] = t; }
        }
    }
    ```

---

### 9. Spiral Matrix

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:spiral-matrix" disabled> Done</label>
[LeetCode 54 ↗](https://leetcode.com/problems/spiral-matrix/) <span class="tag">🟡 Medium</span> <span class="tag">shrinking boundaries</span>
</div>

**Problem.** Return all elements of an `m × n` matrix in clockwise spiral order.

??? question "Hint 1"
    Keep four boundaries: `top`, `bottom`, `left`, `right`.

??? question "Hint 2"
    Walk the top row, then the right column, then the bottom row, then the left column, shrinking the boundary after each. Re-check the bounds before the bottom row and the left column.

??? tip "Approach"
    The re-check (`top <= bottom`, `left <= right`) prevents double-counting the middle row or column of non-square matrices. Test it on a 1-row and a 1-column matrix.

??? success "Java solution · O(m·n) time"
    ```java title="SpiralMatrix.java"
    class Solution {
        public List<Integer> spiralOrder(int[][] m) {
            List<Integer> res = new ArrayList<>();
            int top = 0, bottom = m.length - 1, left = 0, right = m[0].length - 1;
            while (top <= bottom && left <= right) {
                for (int c = left; c <= right; c++) res.add(m[top][c]);
                top++;
                for (int r = top; r <= bottom; r++) res.add(m[r][right]);
                right--;
                if (top <= bottom) { for (int c = right; c >= left; c--) res.add(m[bottom][c]); bottom--; }
                if (left <= right) { for (int r = bottom; r >= top; r--) res.add(m[r][left]); left++; }
            }
            return res;
        }
    }
    ```

---

### 10. Set Matrix Zeroes

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:set-matrix-zeroes" disabled> Done</label>
[LeetCode 73 ↗](https://leetcode.com/problems/set-matrix-zeroes/) <span class="tag">🟡 Medium</span> <span class="tag">use row 0 / col 0 as markers</span>
</div>

**Problem.** If a cell is 0, set its whole row and column to 0. In place, ideally O(1) extra space.

??? question "Hint 1"
    O(m + n) space: two boolean arrays for "this row has a zero" and "this column has a zero".

??? question "Hint 2"
    For O(1) space, store those markers in the first row and first column themselves. Remember separately whether row 0 / column 0 originally had a zero.

??? tip "Approach"
    1. Record `firstRowZero`, `firstColZero`. 2. Mark `m[r][0]` and `m[0][c]` for every zero in the rest. 3. Zero inner cells by their markers. 4. Zero the first row and column if needed. Order matters: do step 4 last.

??? success "Java solution · O(m·n) time · O(1) space"
    ```java title="SetMatrixZeroes.java"
    class Solution {
        public void setZeroes(int[][] m) {
            int R = m.length, C = m[0].length;
            boolean firstRow = false, firstCol = false;
            for (int c = 0; c < C; c++) if (m[0][c] == 0) firstRow = true;
            for (int r = 0; r < R; r++) if (m[r][0] == 0) firstCol = true;
            for (int r = 1; r < R; r++)
                for (int c = 1; c < C; c++)
                    if (m[r][c] == 0) { m[r][0] = 0; m[0][c] = 0; }
            for (int r = 1; r < R; r++)
                for (int c = 1; c < C; c++)
                    if (m[r][0] == 0 || m[0][c] == 0) m[r][c] = 0;
            if (firstRow) Arrays.fill(m[0], 0);
            if (firstCol) for (int r = 0; r < R; r++) m[r][0] = 0;
        }
    }
    ```


---

!!! quip "Meanwhile"
    XOR: the only operator that cancels out drama. `a ^ a = 0`. If only meetings worked like that.

## Round 2: more practice

The problems above are the core. These widen your coverage: more variants of the same patterns, and more company favorites. Do them after the core set, or when a company you're targeting asks them often (see the [Company Question Bank](company-bank.md)).

### 11. Add Binary

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:add-binary" disabled> Done</label>
[LeetCode 67 ↗](https://leetcode.com/problems/add-binary/) <span class="tag">🟢 Easy</span> <span class="tag">digit-by-digit with carry</span> <span class="tag">Meta favorite</span>
</div>

**Problem.** Add two binary strings and return the sum as a binary string.

**Example.** `"1010" + "1011"` → `"10101"`

??? question "Hint 1"
    Converting to `int` overflows for long strings. Add the way you would by hand.

??? question "Hint 2"
    Walk both strings from the end with a carry. Append `sum % 2`, carry `sum / 2`, and reverse at the end.

??? tip "Approach"
    The same loop handles [Add Two Numbers](07-linked-list.md#6-add-two-numbers) and Add Strings (415): `while (i ≥ 0 || j ≥ 0 || carry > 0)`. Meta follow-up: do it without `+` (use XOR and AND per bit).

??? success "Java solution · O(max(m, n)) time"
    ```java title="AddBinary.java"
    class Solution {
        public String addBinary(String a, String b) {
            StringBuilder sb = new StringBuilder();
            int i = a.length() - 1, j = b.length() - 1, carry = 0;
            while (i >= 0 || j >= 0 || carry > 0) {
                int sum = carry;
                if (i >= 0) sum += a.charAt(i--) - '0';
                if (j >= 0) sum += b.charAt(j--) - '0';
                sb.append(sum % 2);
                carry = sum / 2;
            }
            return sb.reverse().toString();
        }
    }
    ```

---

### 12. Happy Number

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:happy-number" disabled> Done</label>
[LeetCode 202 ↗](https://leetcode.com/problems/happy-number/) <span class="tag">🟢 Easy</span> <span class="tag">cycle detection on numbers</span>
</div>

**Problem.** Repeatedly replace `n` with the sum of the squares of its digits. It's happy if this reaches 1. Otherwise it loops forever.

**Example.** `19` → `true` (1+81 = 82 → 68 → 100 → 1) · `2` → `false`

??? question "Hint 1"
    The sequence either reaches 1 or repeats. How do you detect a repeat?

??? question "Hint 2"
    A `HashSet` of seen values, or Floyd's slow/fast pointers on the sequence (O(1) space).

??? tip "Approach"
    Treat `next(n)` as a linked list's `next` pointer: [Linked List Cycle](07-linked-list.md#3-linked-list-cycle) in disguise. Slow moves once and fast moves twice; they meet at 1 or inside a cycle.

??? success "Java solution · O(log n) per step · O(1) space"
    ```java title="HappyNumber.java"
    class Solution {
        public boolean isHappy(int n) {
            int slow = n, fast = next(n);
            while (fast != 1 && slow != fast) {
                slow = next(slow);
                fast = next(next(fast));
            }
            return fast == 1;
        }
        private int next(int n) {
            int s = 0;
            for (; n > 0; n /= 10) s += (n % 10) * (n % 10);
            return s;
        }
    }
    ```

---

### 13. Single Number II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:single-number-ii" disabled> Done</label>
[LeetCode 137 ↗](https://leetcode.com/problems/single-number-ii/) <span class="tag">🟡 Medium</span> <span class="tag">count bits mod 3</span>
</div>

**Problem.** Every element appears **three** times except one, which appears once. Find it in O(1) space.

**Example.** `[0,1,0,1,0,1,99]` → `99`

??? question "Hint 1"
    XOR cancels pairs, not triples. Think about each bit position separately.

??? question "Hint 2"
    For each bit, count how many numbers have it set. Mod 3, what's left is the single number's bit.

??? tip "Approach"
    32 passes of bit counting is O(32n) and easy to explain. The slicker version keeps two masks `ones` and `twos` as a per-bit counter mod 3. Know that one exists, but the counting version is fine in an interview. It handles negative numbers naturally (bit 31).

??? success "Java solution · O(32n) time · O(1) space"
    ```java title="SingleNumberII.java"
    class Solution {
        public int singleNumber(int[] nums) {
            int result = 0;
            for (int b = 0; b < 32; b++) {
                int count = 0;
                for (int x : nums) count += (x >> b) & 1;
                if (count % 3 != 0) result |= 1 << b;
            }
            return result;
        }
    }
    ```

---

### 14. Bitwise AND of Numbers Range

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:range-bitwise-and" disabled> Done</label>
[LeetCode 201 ↗](https://leetcode.com/problems/bitwise-and-of-numbers-range/) <span class="tag">🟡 Medium</span> <span class="tag">common prefix of the endpoints</span>
</div>

**Problem.** Return the bitwise AND of every number in `[left, right]`.

**Example.** `[5, 7]` → `4` · `[1, 2147483647]` → `0`

??? question "Hint 1"
    Iterating over up to 2³¹ numbers is too slow. If a bit flips anywhere in the range, it's 0 in the result.

??? question "Hint 2"
    The result is the **common binary prefix** of `left` and `right`, padded with zeros.

??? tip "Approach"
    Shift both right until they're equal, counting the shifts, then shift back. Or repeatedly clear the lowest set bit of `right` (`right &= right − 1`) while `right > left`.

??? success "Java solution · O(log n) time"
    ```java title="RangeBitwiseAnd.java"
    class Solution {
        public int rangeBitwiseAnd(int left, int right) {
            int shift = 0;
            while (left != right) { left >>= 1; right >>= 1; shift++; }
            return left << shift;
        }
    }
    ```

---

### 15. Count Primes

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:count-primes" disabled> Done</label>
[LeetCode 204 ↗](https://leetcode.com/problems/count-primes/) <span class="tag">🟡 Medium</span> <span class="tag">Sieve of Eratosthenes</span>
</div>

**Problem.** Count the primes strictly less than `n`.

**Example.** `10` → `4` (2, 3, 5, 7)

??? question "Hint 1"
    Testing each number by trial division is O(n√n). Cross out the composites instead.

??? question "Hint 2"
    For each prime `p`, mark `p², p² + p, …` as composite. Stop when `p² ≥ n`.

??? tip "Approach"
    The sieve runs in O(n log log n). Starting at `p²` is the detail interviewers check: smaller multiples were already crossed out by smaller primes. Use `long` or check `p ≤ n / p` to avoid overflow on `p * p`.

??? success "Java solution · O(n log log n) time"
    ```java title="CountPrimes.java"
    class Solution {
        public int countPrimes(int n) {
            if (n < 3) return 0;
            boolean[] composite = new boolean[n];
            int count = 0;
            for (int p = 2; p < n; p++) {
                if (composite[p]) continue;
                count++;
                for (long m = (long) p * p; m < n; m += p) composite[(int) m] = true;
            }
            return count;
        }
    }
    ```

---

### 16. Multiply Strings

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:multiply-strings" disabled> Done</label>
[LeetCode 43 ↗](https://leetcode.com/problems/multiply-strings/) <span class="tag">🟡 Medium</span> <span class="tag">grade-school multiplication</span>
</div>

**Problem.** Multiply two non-negative integers given as strings, without converting them to numbers.

**Example.** `"123" × "456"` → `"56088"`

??? question "Hint 1"
    How many digits can the product have at most?

??? question "Hint 2"
    `m + n`. The product of digits `i` and `j` lands at positions `i + j` (carry) and `i + j + 1` (ones).

??? tip "Approach"
    An int array `res[m + n]`. For each digit pair, add the product to `res[i+j+1]`, then push the carry into `res[i+j]`. Skip leading zeros at the end, and return `"0"` if everything is zero.

??? success "Java solution · O(m·n) time"
    ```java title="MultiplyStrings.java"
    class Solution {
        public String multiply(String num1, String num2) {
            int m = num1.length(), n = num2.length();
            int[] res = new int[m + n];
            for (int i = m - 1; i >= 0; i--)
                for (int j = n - 1; j >= 0; j--) {
                    int sum = (num1.charAt(i) - '0') * (num2.charAt(j) - '0') + res[i + j + 1];
                    res[i + j + 1] = sum % 10;
                    res[i + j] += sum / 10;
                }
            StringBuilder sb = new StringBuilder();
            for (int d : res) if (sb.length() > 0 || d != 0) sb.append(d);
            return sb.length() == 0 ? "0" : sb.toString();
        }
    }
    ```

---

### 17. Game of Life

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bm:game-of-life" disabled> Done</label>
[LeetCode 289 ↗](https://leetcode.com/problems/game-of-life/) <span class="tag">🟡 Medium</span> <span class="tag">in-place with 2-bit states</span>
</div>

**Problem.** Apply one step of Conway's Game of Life **in place**. A live cell with 2 or 3 live neighbors survives; a dead cell with exactly 3 becomes alive; everything else dies or stays dead.

**Example.** `[[0,1,0],[0,0,1],[1,1,1],[0,0,0]]` → `[[0,0,0],[1,0,1],[0,1,1],[0,1,0]]`

??? question "Hint 1"
    Updating cells one by one corrupts the neighbor counts of cells you haven't processed yet.

??? question "Hint 2"
    Use bit 0 for the current state and bit 1 for the next state. Count neighbors with `& 1`, then shift everything right at the end.

??? tip "Approach"
    Encoding two states in one int gives O(1) extra space. Follow-ups: an infinite board (store only the live cells in a set) and a huge board (process it in chunks, or in parallel by rows with halo rows).

??? success "Java solution · O(m·n) time · O(1) space"
    ```java title="GameOfLife.java"
    class Solution {
        public void gameOfLife(int[][] board) {
            int m = board.length, n = board[0].length;
            for (int r = 0; r < m; r++)
                for (int c = 0; c < n; c++) {
                    int live = 0;
                    for (int dr = -1; dr <= 1; dr++)
                        for (int dc = -1; dc <= 1; dc++) {
                            if (dr == 0 && dc == 0) continue;
                            int nr = r + dr, nc = c + dc;
                            if (nr >= 0 && nc >= 0 && nr < m && nc < n) live += board[nr][nc] & 1;
                        }
                    if (live == 3 || (live == 2 && (board[r][c] & 1) == 1)) board[r][c] |= 2;
                }
            for (int[] row : board) for (int c = 0; c < n; c++) row[c] >>= 1;
        }
    }
    ```

!!! quip "Before you go"
    To rotate a matrix: transpose, then reverse each row. To rotate your sleep schedule back: no known algorithm.

---

**Next:** [19 · Design & Practical Builds](19-design.md)

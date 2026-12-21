# 11 · Backtracking

Backtracking = DFS over a tree of **choices**. At each step: choose, recurse, un-choose. Signals: **"all subsets / permutations / combinations / partitions"**, "generate every valid…", and small inputs (n ≤ 15–20).

Theory and templates: [Backtracking pattern](../patterns/backtracking.md)

<span data-sheet-page></span>

!!! focus "The template"
    ```java
    void backtrack(int start, List<Integer> path) {
        if (goal(path)) { res.add(new ArrayList<>(path)); return; }   // copy!
        for (int i = start; i < n; i++) {
            if (invalid(i)) continue;          // prune
            path.add(choice(i));               // choose
            backtrack(i + 1, path);            // explore (i for "reuse allowed")
            path.remove(path.size() - 1);      // un-choose
        }
    }
    ```
    Three switches cover every variant: **start index** (combinations) vs **used[]** (permutations); **`i` vs `i + 1`** (reuse allowed or not); **sort + skip `nums[i] == nums[i-1]`** (input has duplicates).

---

### 1. Subsets

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bt:subsets" disabled> Done</label>
[LeetCode 78 ↗](https://leetcode.com/problems/subsets/) <span class="tag">🟡 Medium</span> <span class="tag">start index</span>
</div>

**Problem.** Return all subsets of distinct integers.

**Example.** `[1,2,3]` → `[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]`

??? question "Hint 1"
    Every node of the recursion tree is a subset, not just the leaves.

??? question "Hint 2"
    Add a copy of `path` at the **start** of every call, then try each next element from `start` onward.

??? tip "Approach"
    2ⁿ subsets, each copied in O(n) → O(n·2ⁿ). Alternative: bitmask from `0` to `2ⁿ - 1`, where bit `i` means "include `nums[i]`".

??? success "Java solution · O(n·2ⁿ) time"
    ```java title="Subsets.java"
    class Solution {
        public List<List<Integer>> subsets(int[] nums) {
            List<List<Integer>> res = new ArrayList<>();
            go(nums, 0, new ArrayList<>(), res);
            return res;
        }
        private void go(int[] nums, int start, List<Integer> path, List<List<Integer>> res) {
            res.add(new ArrayList<>(path));
            for (int i = start; i < nums.length; i++) {
                path.add(nums[i]);
                go(nums, i + 1, path, res);
                path.remove(path.size() - 1);
            }
        }
    }
    ```

---

### 2. Subsets II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bt:subsets-ii" disabled> Done</label>
[LeetCode 90 ↗](https://leetcode.com/problems/subsets-ii/) <span class="tag">🟡 Medium</span> <span class="tag">sort + skip duplicates</span>
</div>

**Problem.** Same as Subsets, but `nums` may contain duplicates; no duplicate subsets in the output.

**Example.** `[1,2,2]` → `[[],[1],[1,2],[1,2,2],[2],[2,2]]`

??? question "Hint 1"
    Sort first so equal values are adjacent.

??? question "Hint 2"
    At one level of the recursion, use each distinct value only once: skip `i` when `i > start && nums[i] == nums[i-1]`.

??? tip "Approach"
    The condition is `i > start`, not `i > 0`: the second `2` is allowed *deeper* in the tree (giving `[2,2]`), just not as an alternative choice at the same level. This exact line appears in every "with duplicates" problem.

??? success "Java solution · O(n·2ⁿ) time"
    ```java title="SubsetsII.java"
    class Solution {
        public List<List<Integer>> subsetsWithDup(int[] nums) {
            Arrays.sort(nums);
            List<List<Integer>> res = new ArrayList<>();
            go(nums, 0, new ArrayList<>(), res);
            return res;
        }
        private void go(int[] nums, int start, List<Integer> path, List<List<Integer>> res) {
            res.add(new ArrayList<>(path));
            for (int i = start; i < nums.length; i++) {
                if (i > start && nums[i] == nums[i - 1]) continue;
                path.add(nums[i]);
                go(nums, i + 1, path, res);
                path.remove(path.size() - 1);
            }
        }
    }
    ```

---

### 3. Permutations

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bt:permutations" disabled> Done</label>
[LeetCode 46 ↗](https://leetcode.com/problems/permutations/) <span class="tag">🟡 Medium</span> <span class="tag">used[] array</span>
</div>

**Problem.** All orderings of distinct integers.

??? question "Hint 1"
    Order matters now, so every position can take **any** unused element, not just later ones.

??? question "Hint 2"
    Track `used[i]`. A permutation is complete when `path.size() == n`.

??? tip "Approach"
    n! results, each copied in O(n). For duplicates (Permutations II), sort and skip `nums[i] == nums[i-1] && !used[i-1]`.

??? success "Java solution · O(n·n!) time"
    ```java title="Permutations.java"
    class Solution {
        public List<List<Integer>> permute(int[] nums) {
            List<List<Integer>> res = new ArrayList<>();
            go(nums, new boolean[nums.length], new ArrayList<>(), res);
            return res;
        }
        private void go(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> res) {
            if (path.size() == nums.length) { res.add(new ArrayList<>(path)); return; }
            for (int i = 0; i < nums.length; i++) {
                if (used[i]) continue;
                used[i] = true; path.add(nums[i]);
                go(nums, used, path, res);
                used[i] = false; path.remove(path.size() - 1);
            }
        }
    }
    ```

---

### 4. Combination Sum

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bt:combination-sum" disabled> Done</label>
[LeetCode 39 ↗](https://leetcode.com/problems/combination-sum/) <span class="tag">🟡 Medium</span> <span class="tag">reuse allowed</span>
</div>

**Problem.** Distinct positive `candidates`; each may be used **unlimited** times. Return all unique combinations summing to `target`.

**Example.** `candidates = [2,3,6,7], target = 7` → `[[2,2,3],[7]]`

??? question "Hint 1"
    To avoid `[2,3,2]` and `[3,2,2]` both appearing, only allow choosing candidates at index `>= start`.

??? question "Hint 2"
    Reuse is allowed, so recurse with `i` (not `i + 1`). Sort and `break` once a candidate exceeds the remaining target.

??? tip "Approach"
    The sorted `break` is a real pruning: every later candidate is even larger.

??? success "Java solution · exponential, pruned"
    ```java title="CombinationSum.java"
    class Solution {
        public List<List<Integer>> combinationSum(int[] candidates, int target) {
            Arrays.sort(candidates);
            List<List<Integer>> res = new ArrayList<>();
            go(candidates, 0, target, new ArrayList<>(), res);
            return res;
        }
        private void go(int[] c, int start, int remain, List<Integer> path, List<List<Integer>> res) {
            if (remain == 0) { res.add(new ArrayList<>(path)); return; }
            for (int i = start; i < c.length && c[i] <= remain; i++) {
                path.add(c[i]);
                go(c, i, remain - c[i], path, res);       // i: same candidate may repeat
                path.remove(path.size() - 1);
            }
        }
    }
    ```

---

### 5. Combination Sum II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bt:combination-sum-ii" disabled> Done</label>
[LeetCode 40 ↗](https://leetcode.com/problems/combination-sum-ii/) <span class="tag">🟡 Medium</span> <span class="tag">each once + duplicates</span>
</div>

**Problem.** Candidates may contain duplicates; each element used **at most once**; no duplicate combinations.

**Example.** `[10,1,2,7,6,1,5], target = 8` → `[[1,1,6],[1,2,5],[1,7],[2,6]]`

??? question "Hint 1"
    Combine two switches: `i + 1` (no reuse) and the "skip duplicates at the same level" rule.

??? question "Hint 2"
    Sort, then `if (i > start && c[i] == c[i-1]) continue;`.

??? tip "Approach"
    Same skeleton as Subsets II with a target. Learn to see these as one template with switches, not as separate problems.

??? success "Java solution · exponential, pruned"
    ```java title="CombinationSumII.java"
    class Solution {
        public List<List<Integer>> combinationSum2(int[] candidates, int target) {
            Arrays.sort(candidates);
            List<List<Integer>> res = new ArrayList<>();
            go(candidates, 0, target, new ArrayList<>(), res);
            return res;
        }
        private void go(int[] c, int start, int remain, List<Integer> path, List<List<Integer>> res) {
            if (remain == 0) { res.add(new ArrayList<>(path)); return; }
            for (int i = start; i < c.length && c[i] <= remain; i++) {
                if (i > start && c[i] == c[i - 1]) continue;
                path.add(c[i]);
                go(c, i + 1, remain - c[i], path, res);
                path.remove(path.size() - 1);
            }
        }
    }
    ```

---

### 6. Letter Combinations of a Phone Number

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bt:letter-combinations" disabled> Done</label>
[LeetCode 17 ↗](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) <span class="tag">🟡 Medium</span> <span class="tag">one choice per position</span>
</div>

**Problem.** Digits `2-9` map to letters as on a phone keypad. Return every possible letter string.

**Example.** `"23"` → `["ad","ae","af","bd","be","bf","cd","ce","cf"]`

??? question "Hint 1"
    Position `i` of the output chooses one letter from the keys of `digits[i]`.

??? question "Hint 2"
    Recurse on the position index with a `StringBuilder`; append, recurse, delete the last char.

??? tip "Approach"
    Up to 4ⁿ results. Return an empty list for empty input (not `[""]`). That edge case is the usual bug.

??? success "Java solution · O(n·4ⁿ) time"
    ```java title="LetterCombinations.java"
    class Solution {
        private static final String[] KEYS = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        public List<String> letterCombinations(String digits) {
            List<String> res = new ArrayList<>();
            if (!digits.isEmpty()) go(digits, 0, new StringBuilder(), res);
            return res;
        }
        private void go(String d, int i, StringBuilder sb, List<String> res) {
            if (i == d.length()) { res.add(sb.toString()); return; }
            for (char c : KEYS[d.charAt(i) - '0'].toCharArray()) {
                sb.append(c);
                go(d, i + 1, sb, res);
                sb.deleteCharAt(sb.length() - 1);
            }
        }
    }
    ```

---

### 7. Generate Parentheses

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bt:generate-parentheses" disabled> Done</label>
[LeetCode 22 ↗](https://leetcode.com/problems/generate-parentheses/) <span class="tag">🟡 Medium</span> <span class="tag">constrained choices</span>
</div>

**Problem.** All well-formed strings of `n` pairs of parentheses.

**Example.** `n = 3` → `["((()))","(()())","(())()","()(())","()()()"]`

??? question "Hint 1"
    Don't generate all 2²ⁿ strings and filter. Only make moves that keep the string valid.

??? question "Hint 2"
    You may add `(` if `open < n`, and `)` if `close < open`.

??? tip "Approach"
    Pruning by construction: invalid prefixes are never built. The number of results is the n-th Catalan number.

??? success "Java solution · O(4ⁿ/√n) time"
    ```java title="GenerateParentheses.java"
    class Solution {
        public List<String> generateParenthesis(int n) {
            List<String> res = new ArrayList<>();
            go(n, 0, 0, new StringBuilder(), res);
            return res;
        }
        private void go(int n, int open, int close, StringBuilder sb, List<String> res) {
            if (sb.length() == 2 * n) { res.add(sb.toString()); return; }
            if (open < n) { sb.append('('); go(n, open + 1, close, sb, res); sb.deleteCharAt(sb.length() - 1); }
            if (close < open) { sb.append(')'); go(n, open, close + 1, sb, res); sb.deleteCharAt(sb.length() - 1); }
        }
    }
    ```

---

### 8. Word Search

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bt:word-search" disabled> Done</label>
[LeetCode 79 ↗](https://leetcode.com/problems/word-search/) <span class="tag">🟡 Medium</span> <span class="tag">grid DFS + mark/unmark</span>
</div>

**Problem.** Can `word` be formed from horizontally/vertically adjacent cells, using each cell at most once?

??? question "Hint 1"
    Try every cell as a start, then DFS matching one character at a time.

??? question "Hint 2"
    Mark the cell as visited (e.g. overwrite with `'#'`) before recursing, and restore it afterwards.

??? tip "Approach"
    Restoring the cell is the "un-choose" step. Pruning ideas worth mentioning: check the board has enough of each letter first, and start from the end of the word if its last letter is rarer.

??? success "Java solution · O(m·n·3ᴸ) time"
    ```java title="WordSearch.java"
    class Solution {
        public boolean exist(char[][] board, String word) {
            for (int r = 0; r < board.length; r++)
                for (int c = 0; c < board[0].length; c++)
                    if (dfs(board, word, 0, r, c)) return true;
            return false;
        }
        private boolean dfs(char[][] b, String w, int i, int r, int c) {
            if (i == w.length()) return true;
            if (r < 0 || c < 0 || r >= b.length || c >= b[0].length || b[r][c] != w.charAt(i)) return false;
            char saved = b[r][c];
            b[r][c] = '#';                                      // choose
            boolean found = dfs(b, w, i + 1, r + 1, c) || dfs(b, w, i + 1, r - 1, c)
                         || dfs(b, w, i + 1, r, c + 1) || dfs(b, w, i + 1, r, c - 1);
            b[r][c] = saved;                                    // un-choose
            return found;
        }
    }
    ```

---

### 9. Palindrome Partitioning

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bt:palindrome-partitioning" disabled> Done</label>
[LeetCode 131 ↗](https://leetcode.com/problems/palindrome-partitioning/) <span class="tag">🟡 Medium</span> <span class="tag">choose the next cut</span>
</div>

**Problem.** Split `s` so every piece is a palindrome; return all such splits.

**Example.** `"aab"` → `[["a","a","b"],["aa","b"]]`

??? question "Hint 1"
    The choice at each step is: where does the next piece end?

??? question "Hint 2"
    From `start`, try every `end`. If `s[start..end]` is a palindrome, take it and recurse from `end + 1`.

??? tip "Approach"
    Precompute `isPal[i][j]` with DP (`s[i] == s[j] && isPal[i+1][j-1]`) so each check is O(1). Good to mention even if you code the simple check.

??? success "Java solution · O(n·2ⁿ) time"
    ```java title="PalindromePartitioning.java"
    class Solution {
        public List<List<String>> partition(String s) {
            int n = s.length();
            boolean[][] pal = new boolean[n][n];
            for (int i = n - 1; i >= 0; i--)
                for (int j = i; j < n; j++)
                    pal[i][j] = s.charAt(i) == s.charAt(j) && (j - i < 2 || pal[i + 1][j - 1]);
            List<List<String>> res = new ArrayList<>();
            go(s, 0, pal, new ArrayList<>(), res);
            return res;
        }
        private void go(String s, int start, boolean[][] pal, List<String> path, List<List<String>> res) {
            if (start == s.length()) { res.add(new ArrayList<>(path)); return; }
            for (int end = start; end < s.length(); end++) {
                if (!pal[start][end]) continue;
                path.add(s.substring(start, end + 1));
                go(s, end + 1, pal, path, res);
                path.remove(path.size() - 1);
            }
        }
    }
    ```

---

### 10. N-Queens

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="bt:n-queens" disabled> Done</label>
[LeetCode 51 ↗](https://leetcode.com/problems/n-queens/) <span class="tag">🔴 Hard</span> <span class="tag">row by row + O(1) conflict check</span>
</div>

**Problem.** Place `n` queens on an `n×n` board so none attack each other. Return all boards.

??? question "Hint 1"
    Exactly one queen per row, so recurse over rows and choose a column for each.

??? question "Hint 2"
    Cells on the same diagonal share `r - c`; on the same anti-diagonal they share `r + c`. Three boolean arrays make the conflict check O(1).

??? tip "Approach"
    `cols[c]`, `diag[r - c + n]` (shifted so the index is never negative), `anti[r + c]`. Place, recurse to the next row, remove. Build the output strings only at the leaves.

??? success "Java solution · O(n!) time"
    ```java title="NQueens.java"
    class Solution {
        public List<List<String>> solveNQueens(int n) {
            List<List<String>> res = new ArrayList<>();
            go(0, n, new int[n], new boolean[n], new boolean[2 * n], new boolean[2 * n], res);
            return res;
        }
        private void go(int r, int n, int[] colOf, boolean[] cols, boolean[] diag, boolean[] anti, List<List<String>> res) {
            if (r == n) {
                List<String> board = new ArrayList<>();
                for (int c : colOf) { char[] row = new char[n]; Arrays.fill(row, '.'); row[c] = 'Q'; board.add(new String(row)); }
                res.add(board);
                return;
            }
            for (int c = 0; c < n; c++) {
                if (cols[c] || diag[r - c + n] || anti[r + c]) continue;
                cols[c] = diag[r - c + n] = anti[r + c] = true;
                colOf[r] = c;
                go(r + 1, n, colOf, cols, diag, anti, res);
                cols[c] = diag[r - c + n] = anti[r + c] = false;
            }
        }
    }
    ```

---

**Next:** [12 · Graphs](12-graphs.md)

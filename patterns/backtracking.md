# Backtracking

Explore a decision tree: **choose → explore → un-choose**. One template covers subsets, permutations, combinations, and constraint puzzles.

!!! quip "Commentary"
    Backtracking: choose, explore, un-choose. Like online shopping with a very generous return policy.

---

## Signals

- "Return **all** possible ..." (subsets, permutations, combinations, partitions)
- "Generate all valid ..." (parentheses, IP addresses)
- Constraint puzzles: N-Queens, Sudoku, word search
- **Small n** (≤ 15–20): exponential time is expected

## Mental model

Draw the **decision tree**. At each node, ask: *what choices do I have here?* Backtracking is a DFS over that tree in which you:

1. **Choose:** add a choice to `path`
2. **Explore:** recurse
3. **Un-choose:** remove it (restore state)

and **prune** branches that can't lead to a valid answer.

---

## The universal template

```java
List<List<Integer>> res = new ArrayList<>();

void backtrack(/* state */ List<Integer> path, /* where we are */ int start) {
    if (/* goal reached */) {
        res.add(new ArrayList<>(path));     // SNAPSHOT
        return;
    }
    for (/* each choice from start */) {
        if (/* choice invalid */) continue; // prune
        path.add(choice);                   // choose
        backtrack(path, /* next */);        // explore
        path.remove(path.size() - 1);       // un-choose
    }
}
```

---

## The four classic shapes

### 1. Subsets (each element: take it or skip it)

```java
public List<List<Integer>> subsets(int[] nums) {
    List<List<Integer>> res = new ArrayList<>();
    dfs(nums, 0, new ArrayList<>(), res);
    return res;
}
private void dfs(int[] nums, int start, List<Integer> path, List<List<Integer>> res) {
    res.add(new ArrayList<>(path));                 // every node is a valid subset
    for (int i = start; i < nums.length; i++) {
        path.add(nums[i]);
        dfs(nums, i + 1, path, res);
        path.remove(path.size() - 1);
    }
}
```

**With duplicates (Subsets II):** sort first, then `if (i > start && nums[i] == nums[i-1]) continue;`

### 2. Combinations / combination sum

```java
// Combination Sum: reuse allowed → recurse with i (not i + 1)
private void dfs(int[] cands, int start, int remain, List<Integer> path, List<List<Integer>> res) {
    if (remain == 0) { res.add(new ArrayList<>(path)); return; }
    for (int i = start; i < cands.length; i++) {
        if (cands[i] > remain) break;             // prune (requires sorted cands)
        path.add(cands[i]);
        dfs(cands, i, remain - cands[i], path, res);   // i: same element may repeat
        path.remove(path.size() - 1);
    }
}
```

### 3. Permutations (order matters, use a `used[]`)

```java
public List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> res = new ArrayList<>();
    dfs(nums, new boolean[nums.length], new ArrayList<>(), res);
    return res;
}
private void dfs(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> res) {
    if (path.size() == nums.length) { res.add(new ArrayList<>(path)); return; }
    for (int i = 0; i < nums.length; i++) {
        if (used[i]) continue;
        // Permutations II (duplicates): sort, then add:
        // if (i > 0 && nums[i] == nums[i-1] && !used[i-1]) continue;
        used[i] = true; path.add(nums[i]);
        dfs(nums, used, path, res);
        used[i] = false; path.remove(path.size() - 1);
    }
}
```

### 4. Grid search (word search)

```java
public boolean exist(char[][] board, String word) {
    for (int r = 0; r < board.length; r++)
        for (int c = 0; c < board[0].length; c++)
            if (dfs(board, word, r, c, 0)) return true;
    return false;
}
private boolean dfs(char[][] b, String w, int r, int c, int i) {
    if (i == w.length()) return true;
    if (r < 0 || c < 0 || r >= b.length || c >= b[0].length || b[r][c] != w.charAt(i)) return false;
    char tmp = b[r][c];
    b[r][c] = '#';                                     // mark visited (choose)
    boolean found = dfs(b, w, r + 1, c, i + 1) || dfs(b, w, r - 1, c, i + 1)
                 || dfs(b, w, r, c + 1, i + 1) || dfs(b, w, r, c - 1, i + 1);
    b[r][c] = tmp;                                     // restore (un-choose)
    return found;
}
```

---

## Worked example: N-Queens

> Place n queens on an n×n board so that no two attack each other. Return all boards.

**Decision tree:** row by row, choose a column. **Pruning:** track used columns, diagonals (`r - c` is constant) and anti-diagonals (`r + c` is constant) in boolean arrays for O(1) checks.

```java
public List<List<String>> solveNQueens(int n) {
    List<List<String>> res = new ArrayList<>();
    char[][] board = new char[n][n];
    for (char[] row : board) Arrays.fill(row, '.');
    place(0, n, board, new boolean[n], new boolean[2 * n], new boolean[2 * n], res);
    return res;
}
private void place(int r, int n, char[][] board, boolean[] cols, boolean[] d1, boolean[] d2,
                   List<List<String>> res) {
    if (r == n) {
        List<String> snap = new ArrayList<>();
        for (char[] row : board) snap.add(new String(row));
        res.add(snap);
        return;
    }
    for (int c = 0; c < n; c++) {
        if (cols[c] || d1[r - c + n] || d2[r + c]) continue;
        cols[c] = d1[r - c + n] = d2[r + c] = true; board[r][c] = 'Q';
        place(r + 1, n, board, cols, d1, d2, res);
        cols[c] = d1[r - c + n] = d2[r + c] = false; board[r][c] = '.';
    }
}
```

---

## Complexity: what to say

- Subsets: O(n · 2ⁿ), since there are 2ⁿ subsets and copying each takes O(n)
- Permutations: O(n · n!)
- Combinations C(n, k): O(k · C(n, k))
- Word search: O(m·n · 4ᴸ), or more tightly O(m·n · 3ᴸ)

---

## Traps

!!! warning "Trap"
    - `res.add(path)` instead of `res.add(new ArrayList<>(path))`: every result ends up empty.
    - Forgetting to un-choose, so state leaks between branches.
    - Duplicate handling: **sort first**, and skip with `i > start` (not `i > 0`) for subsets and combinations.
    - Using `i + 1` vs `i` in combination sum decides whether elements can be reused.

---

## Problem ladder

### 🟢 Warm-up
- [Subsets](https://leetcode.com/problems/subsets/)
- [Letter Case Permutation](https://leetcode.com/problems/letter-case-permutation/)
- [Binary Watch](https://leetcode.com/problems/binary-watch/)

### 🟡 Core
- [Permutations](https://leetcode.com/problems/permutations/)
- [Combinations](https://leetcode.com/problems/combinations/)
- [Combination Sum](https://leetcode.com/problems/combination-sum/)
- [Combination Sum II](https://leetcode.com/problems/combination-sum-ii/)
- [Subsets II](https://leetcode.com/problems/subsets-ii/)
- [Permutations II](https://leetcode.com/problems/permutations-ii/)
- [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/)
- [Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/)
- [Palindrome Partitioning](https://leetcode.com/problems/palindrome-partitioning/)
- [Word Search](https://leetcode.com/problems/word-search/)
- [Restore IP Addresses](https://leetcode.com/problems/restore-ip-addresses/)

### 🔴 Stretch
- [N-Queens](https://leetcode.com/problems/n-queens/)
- [Sudoku Solver](https://leetcode.com/problems/sudoku-solver/)
- [Word Search II](https://leetcode.com/problems/word-search-ii/): backtracking + trie
- [Partition to K Equal Sum Subsets](https://leetcode.com/problems/partition-to-k-equal-sum-subsets/)
- [Expression Add Operators](https://leetcode.com/problems/expression-add-operators/)
- [Remove Invalid Parentheses](https://leetcode.com/problems/remove-invalid-parentheses/)

!!! quip "Before you go"
    Pruning makes backtracking fast. Pruning your watch list makes weekends productive. Same principle.

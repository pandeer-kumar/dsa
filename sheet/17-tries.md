# 17 · Tries

A trie stores strings character by character in a tree, so all words sharing a prefix share a path. Signals: **prefix queries, autocomplete, "words in a grid", wildcard search, XOR maximization (binary trie)**.

Theory and templates: [Tries pattern](../patterns/tries.md)

<span data-sheet-page></span>

---

### 1. Implement Trie (Prefix Tree)

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tt:implement-trie" disabled> Done</label>
[LeetCode 208 ↗](https://leetcode.com/problems/implement-trie-prefix-tree/) <span class="tag">🟡 Medium</span> <span class="tag">node[26] + end flag</span>
</div>

**Problem.** Implement `insert(word)`, `search(word)` (exact), and `startsWith(prefix)`.

??? question "Hint 1"
    Each node has up to 26 children and a flag "a word ends here".

??? question "Hint 2"
    `search` and `startsWith` share one walk; they only differ in whether the end flag must be set.

??? tip "Approach"
    Write a private `walk(s)` that returns the node after following `s`, or `null`. Each operation is O(length). For larger alphabets, use `HashMap<Character, Node>` children.

??? success "Java solution · O(L) per operation"
    ```java title="Trie.java"
    class Trie {
        private static class Node { Node[] next = new Node[26]; boolean end; }
        private final Node root = new Node();

        public void insert(String word) {
            Node cur = root;
            for (char c : word.toCharArray()) {
                int i = c - 'a';
                if (cur.next[i] == null) cur.next[i] = new Node();
                cur = cur.next[i];
            }
            cur.end = true;
        }
        public boolean search(String word) { Node n = walk(word); return n != null && n.end; }
        public boolean startsWith(String prefix) { return walk(prefix) != null; }

        private Node walk(String s) {
            Node cur = root;
            for (char c : s.toCharArray()) {
                cur = cur.next[c - 'a'];
                if (cur == null) return null;
            }
            return cur;
        }
    }
    ```

---

### 2. Design Add and Search Words Data Structure

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tt:word-dictionary" disabled> Done</label>
[LeetCode 211 ↗](https://leetcode.com/problems/design-add-and-search-words-data-structure/) <span class="tag">🟡 Medium</span> <span class="tag">trie + DFS on wildcard</span>
</div>

**Problem.** `addWord(word)` and `search(pattern)` where `.` matches any single letter.

??? question "Hint 1"
    Normal letters follow one child. What does `.` do?

??? question "Hint 2"
    On `.`, try **every** non-null child recursively.

??? tip "Approach"
    Recursive `match(word, i, node)`. Worst case is exponential in the number of dots, but fine for the constraints. Follow-up: bucket words by length first, which prunes a lot.

??? success "Java solution · O(L) without dots"
    ```java title="WordDictionary.java"
    class WordDictionary {
        private static class Node { Node[] next = new Node[26]; boolean end; }
        private final Node root = new Node();

        public void addWord(String word) {
            Node cur = root;
            for (char c : word.toCharArray()) {
                if (cur.next[c - 'a'] == null) cur.next[c - 'a'] = new Node();
                cur = cur.next[c - 'a'];
            }
            cur.end = true;
        }
        public boolean search(String word) { return match(word, 0, root); }

        private boolean match(String w, int i, Node node) {
            if (node == null) return false;
            if (i == w.length()) return node.end;
            char c = w.charAt(i);
            if (c != '.') return match(w, i + 1, node.next[c - 'a']);
            for (Node child : node.next) if (match(w, i + 1, child)) return true;
            return false;
        }
    }
    ```

---

### 3. Word Search II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tt:word-search-ii" disabled> Done</label>
[LeetCode 212 ↗](https://leetcode.com/problems/word-search-ii/) <span class="tag">🔴 Hard</span> <span class="tag">trie-guided grid DFS</span>
</div>

**Problem.** Return every dictionary word that can be traced in the grid (adjacent cells, no reuse within a word).

??? question "Hint 1"
    Running Word Search once per word repeats the same grid walks over and over.

??? question "Hint 2"
    Put all words in a trie and do **one** DFS from each cell, walking the trie alongside. Stop as soon as the current path isn't a prefix of any word.

??? tip "Approach"
    Store the full word at its end node; when you reach it, add it and set it to `null` (avoids duplicates). Optimization worth mentioning: prune trie leaves after a word is found so later searches skip dead branches.

??? success "Java solution · O(R·C·4·3ᴸ⁻¹) worst case"
    ```java title="WordSearchII.java"
    class Solution {
        private static class Node { Node[] next = new Node[26]; String word; }

        public List<String> findWords(char[][] board, String[] words) {
            Node root = new Node();
            for (String w : words) {
                Node cur = root;
                for (char c : w.toCharArray()) {
                    if (cur.next[c - 'a'] == null) cur.next[c - 'a'] = new Node();
                    cur = cur.next[c - 'a'];
                }
                cur.word = w;
            }
            List<String> res = new ArrayList<>();
            for (int r = 0; r < board.length; r++)
                for (int c = 0; c < board[0].length; c++)
                    dfs(board, r, c, root, res);
            return res;
        }
        private void dfs(char[][] b, int r, int c, Node parent, List<String> res) {
            if (r < 0 || c < 0 || r >= b.length || c >= b[0].length || b[r][c] == '#') return;
            char ch = b[r][c];
            Node node = parent.next[ch - 'a'];
            if (node == null) return;                        // no word continues this way
            if (node.word != null) { res.add(node.word); node.word = null; }
            b[r][c] = '#';
            dfs(b, r + 1, c, node, res); dfs(b, r - 1, c, node, res);
            dfs(b, r, c + 1, node, res); dfs(b, r, c - 1, node, res);
            b[r][c] = ch;
        }
    }
    ```

---

**Next:** [18 · Bit Manipulation & Math](18-bits-math.md)

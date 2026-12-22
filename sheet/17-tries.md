# 17 · Tries

A trie stores strings character by character in a tree, so all words sharing a prefix share a path. Signals: **prefix queries, autocomplete, "words in a grid", wildcard search, XOR maximization (binary trie)**.

!!! quip "Commentary"
    Tries: pronounced "tree", spelled like "try", designed to confuse everyone who hears the word in a meeting.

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

!!! quip "Meanwhile"
    Every autocomplete you've ever shouted at was probably a trie doing its best.

## Round 2: more practice

The problems above are the core. These widen your coverage: more variants of the same patterns, and more company favorites. Do them after the core set, or when a company you're targeting asks them often (see the [Company Question Bank](company-bank.md)).

### 4. Longest Word in Dictionary

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tt:longest-word-dictionary" disabled> Done</label>
[LeetCode 720 ↗](https://leetcode.com/problems/longest-word-in-dictionary/) <span class="tag">🟡 Medium</span> <span class="tag">trie + DFS through word-ends</span>
</div>

**Problem.** Return the longest word that can be built one character at a time, where every prefix is also a word in the list. Ties: the lexicographically smallest.

**Example.** `["w","wo","wor","worl","world"]` → `"world"` · `["a","banana","app","appl","ap","apply","apple"]` → `"apple"`

??? question "Hint 1"
    Put every word in a trie. Which paths are valid?

??? question "Hint 2"
    Paths where **every** node along the way ends a word. DFS only into such children, visiting children in `a..z` order so ties resolve automatically.

??? tip "Approach"
    Build the trie, then DFS from the root, descending only into children with `isWord`. Track the deepest path. Because children are visited alphabetically, the first word found at a new maximum depth is the smallest. Alternative: sort the words and use a set of buildable words.

??? success "Java solution · O(total characters) time"
    ```java title="LongestWordDictionary.java"
    class Solution {
        static class TrieNode { TrieNode[] kids = new TrieNode[26]; String word; }

        private String best = "";

        public String longestWord(String[] words) {
            TrieNode root = new TrieNode();
            for (String w : words) {
                TrieNode n = root;
                for (char c : w.toCharArray()) {
                    if (n.kids[c - 'a'] == null) n.kids[c - 'a'] = new TrieNode();
                    n = n.kids[c - 'a'];
                }
                n.word = w;
            }
            dfs(root);
            return best;
        }
        private void dfs(TrieNode n) {
            for (TrieNode k : n.kids) {
                if (k == null || k.word == null) continue;
                if (k.word.length() > best.length()) best = k.word;
                dfs(k);
            }
        }
    }
    ```

---

### 5. Replace Words

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tt:replace-words" disabled> Done</label>
[LeetCode 648 ↗](https://leetcode.com/problems/replace-words/) <span class="tag">🟡 Medium</span> <span class="tag">shortest prefix lookup</span>
</div>

**Problem.** Given root words, replace each word in the sentence with the **shortest** root that is its prefix (leave it alone if there's none).

**Example.** `["cat","bat","rat"], "the cattle was rattled by the battery"` → `"the cat was rat by the bat"`

??? question "Hint 1"
    Checking every root against every word is O(roots × words). A trie answers "the shortest root that prefixes this word" in O(word length).

??? question "Hint 2"
    Walk the word down the trie and stop at the **first** node marked as the end of a root.

??? tip "Approach"
    Insert the roots. For each word, walk until you hit a root end (replace) or a missing child (keep the word). A typical "use a trie when many prefix queries share one dictionary" problem.

??? success "Java solution · O(total characters) time"
    ```java title="ReplaceWords.java"
    class Solution {
        static class TrieNode { TrieNode[] kids = new TrieNode[26]; boolean end; }

        public String replaceWords(List<String> dictionary, String sentence) {
            TrieNode root = new TrieNode();
            for (String w : dictionary) {
                TrieNode n = root;
                for (char c : w.toCharArray()) {
                    if (n.kids[c - 'a'] == null) n.kids[c - 'a'] = new TrieNode();
                    n = n.kids[c - 'a'];
                }
                n.end = true;
            }
            StringBuilder out = new StringBuilder();
            for (String word : sentence.split(" ")) {
                if (out.length() > 0) out.append(' ');
                TrieNode n = root;
                int i = 0;
                while (n != null && !n.end && i < word.length()) n = n.kids[word.charAt(i++) - 'a'];
                out.append(n != null && n.end ? word.substring(0, i) : word);
            }
            return out.toString();
        }
    }
    ```

---

### 6. Search Suggestions System

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tt:search-suggestions" disabled> Done</label>
[LeetCode 1268 ↗](https://leetcode.com/problems/search-suggestions-system/) <span class="tag">🟡 Medium</span> <span class="tag">sorted + binary search (or trie)</span> <span class="tag">Amazon favorite</span>
</div>

**Problem.** As the user types `searchWord` one letter at a time, return up to 3 lexicographically smallest products that start with the current prefix.

**Example.** `products = ["mobile","mouse","moneypot","monitor","mousepad"], searchWord = "mouse"` → `[["mobile","moneypot","monitor"],["mobile","moneypot","monitor"],["mouse","mousepad"],["mouse","mousepad"],["mouse","mousepad"]]`

??? question "Hint 1"
    If the products are sorted, all words with a given prefix form a **contiguous block**.

??? question "Hint 2"
    Binary-search for the first word `≥ prefix`, then take up to 3 words that still start with the prefix.

??? tip "Approach"
    Sort once, then for each prefix lower-bound with `Collections.binarySearch` or a manual search. O(n log n + L log n). The trie version stores the top 3 words at each node and gives O(L) per query. Know both. It's the autocomplete interview classic, and "design autocomplete" is its system-design big brother.

??? success "Java solution · O(n log n + L log n) time"
    ```java title="SearchSuggestions.java"
    class Solution {
        public List<List<String>> suggestedProducts(String[] products, String searchWord) {
            Arrays.sort(products);
            List<List<String>> out = new ArrayList<>();
            String prefix = "";
            for (char c : searchWord.toCharArray()) {
                prefix += c;
                int lo = 0, hi = products.length;
                while (lo < hi) {
                    int mid = (lo + hi) >>> 1;
                    if (products[mid].compareTo(prefix) < 0) lo = mid + 1; else hi = mid;
                }
                List<String> s = new ArrayList<>();
                for (int i = lo; i < Math.min(lo + 3, products.length) && products[i].startsWith(prefix); i++) s.add(products[i]);
                out.add(s);
            }
            return out;
        }
    }
    ```

---

### 7. Maximum XOR of Two Numbers in an Array

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tt:max-xor-two-numbers" disabled> Done</label>
[LeetCode 421 ↗](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/) <span class="tag">🔴 Hard</span> <span class="tag">binary trie, greedy bits</span>
</div>

**Problem.** Return the maximum `nums[i] XOR nums[j]`.

**Example.** `[3,10,5,25,2,8]` → `28` (5 XOR 25)

??? question "Hint 1"
    XOR is maximized by making the **highest** bits 1 first. A high bit beats all lower bits combined.

??? question "Hint 2"
    Insert every number into a binary trie (bit 30 down to bit 0). For each number, walk the trie preferring the **opposite** bit at every level.

??? tip "Approach"
    A trie over bits instead of letters. Each query is 31 steps, so O(31·n) total. The same structure solves "max XOR with an element from a range" offline. It shows up in harder Google and Amazon rounds.

??? success "Java solution · O(31 · n) time"
    ```java title="MaxXorTwoNumbers.java"
    class Solution {
        public int findMaximumXOR(int[] nums) {
            int[][] kids = new int[nums.length * 31 + 1][2];      // node -> child per bit (0 = none)
            int nodes = 1, best = 0;
            for (int x : nums) {
                int n = 0;
                for (int b = 30; b >= 0; b--) {
                    int bit = (x >> b) & 1;
                    if (kids[n][bit] == 0) kids[n][bit] = nodes++;
                    n = kids[n][bit];
                }
                int q = 0, xor = 0;
                for (int b = 30; b >= 0; b--) {
                    int want = ((x >> b) & 1) ^ 1;
                    if (kids[q][want] != 0) { xor |= 1 << b; q = kids[q][want]; }
                    else q = kids[q][want ^ 1];
                }
                best = Math.max(best, xor);
            }
            return best;
        }
    }
    ```

!!! quip "Before you go"
    You now understand exactly how your phone keeps suggesting "ducking". You're welcome. Sort of.

---

**Next:** [18 · Bit Manipulation & Math](18-bits-math.md)

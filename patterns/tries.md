# Tries (Prefix Trees)

---

!!! quip "Commentary"
    A trie is a tree where every path spells something. Unlike most family trees, which mostly spell trouble.

## Signals

- "Starts with", "prefix", "autocomplete", "search suggestions"
- Many words checked against the same dictionary
- Word search on a board with **many** words (Word Search II)
- Wildcard search (`.` matches any letter)
- Maximum XOR of two numbers (a binary trie over bits)

## Mental model

A tree where each edge is a character and each path from the root spells a prefix. Lookup is O(L) in the word length, independent of how many words are stored.

---

## Template

```java
class Trie {
    private static class Node {
        Node[] next = new Node[26];
        boolean isWord;
        // optional: int count (words passing through), String word (store at the end node)
    }
    private final Node root = new Node();

    public void insert(String word) {
        Node cur = root;
        for (char c : word.toCharArray()) {
            int i = c - 'a';
            if (cur.next[i] == null) cur.next[i] = new Node();
            cur = cur.next[i];
        }
        cur.isWord = true;
    }

    public boolean search(String word) { Node n = walk(word); return n != null && n.isWord; }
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

For a non-lowercase alphabet, use `Map<Character, Node> next = new HashMap<>()`.

### Wildcard search (Design Add and Search Words)

```java
private boolean match(String w, int i, Node node) {
    if (node == null) return false;
    if (i == w.length()) return node.isWord;
    char c = w.charAt(i);
    if (c == '.') {
        for (Node child : node.next) if (match(w, i + 1, child)) return true;
        return false;
    }
    return match(w, i + 1, node.next[c - 'a']);
}
```

### Word Search II: trie + backtracking

The idea: insert every word into a trie, then DFS from each cell **while walking the trie**. Stop as soon as the current path isn't a prefix of any word. Store the full word at its end node, and set it to null after it's found to avoid duplicates.

```java
public List<String> findWords(char[][] board, String[] words) {
    TNode root = new TNode();
    for (String w : words) {
        TNode cur = root;
        for (char c : w.toCharArray()) {
            if (cur.next[c - 'a'] == null) cur.next[c - 'a'] = new TNode();
            cur = cur.next[c - 'a'];
        }
        cur.word = w;
    }
    List<String> res = new ArrayList<>();
    for (int r = 0; r < board.length; r++)
        for (int c = 0; c < board[0].length; c++) dfs(board, r, c, root, res);
    return res;
}
private static class TNode { TNode[] next = new TNode[26]; String word; }

private void dfs(char[][] b, int r, int c, TNode parent, List<String> res) {
    if (r < 0 || c < 0 || r >= b.length || c >= b[0].length) return;
    char ch = b[r][c];
    if (ch == '#' || parent.next[ch - 'a'] == null) return;
    TNode node = parent.next[ch - 'a'];
    if (node.word != null) { res.add(node.word); node.word = null; }
    b[r][c] = '#';
    dfs(b, r + 1, c, node, res); dfs(b, r - 1, c, node, res);
    dfs(b, r, c + 1, node, res); dfs(b, r, c - 1, node, res);
    b[r][c] = ch;
}
```

---

## Problem ladder

### 🟡 Core
- [Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/)
- [Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/)
- [Replace Words](https://leetcode.com/problems/replace-words/)
- [Search Suggestions System](https://leetcode.com/problems/search-suggestions-system/)
- [Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/): with and without a trie

### 🔴 Stretch
- [Word Search II](https://leetcode.com/problems/word-search-ii/)
- [Maximum XOR of Two Numbers in an Array](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/)
- [Palindrome Pairs](https://leetcode.com/problems/palindrome-pairs/)
- [Design Search Autocomplete System](https://leetcode.com/problems/design-search-autocomplete-system/) (premium)

!!! quip "Before you go"
    Store `isEnd` or regret it. Many a trie has confidently claimed "app" was a word just because "apple" was.

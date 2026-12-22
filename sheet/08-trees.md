# 8 · Trees

Nearly every tree problem is one of two shapes:

- **Bottom-up (post-order):** "ask both children, combine their answers." Height, diameter, balanced, max path sum.
- **Top-down (pre-order):** "pass information down." Validate BST (allowed range), good nodes (max so far), path sums.

Plus **BFS by level** for anything that mentions levels, layers, or the "view" of a tree.

!!! quip "Commentary"
    In nature, trees grow up. In computer science they grow down. Nobody has ever explained why, and nobody ever will.

Theory and templates: [Trees pattern](../patterns/trees.md)

<span data-sheet-page></span>

!!! focus "The recursion leap of faith"
    Write the function's contract in one sentence ("returns the height of this subtree"). Then **trust** the recursive calls to honor it, and only think about how to combine the results for the current node.

---

### 1. Invert Binary Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:invert" disabled> Done</label>
[LeetCode 226 ↗](https://leetcode.com/problems/invert-binary-tree/) <span class="tag">🟢 Easy</span> <span class="tag">recursion</span>
</div>

**Problem.** Mirror the tree: swap every node's left and right children.

??? question "Hint 1"
    Mirroring a tree = swap the root's children, then mirror each subtree.

??? question "Hint 2"
    Base case: `null` → return `null`.

??? tip "Approach"
    Your first leap of faith: `invert(left)` and `invert(right)` already work; just swap them.

??? success "Java solution · O(n) time · O(h) stack"
    ```java title="InvertTree.java"
    class Solution {
        public TreeNode invertTree(TreeNode root) {
            if (root == null) return null;
            TreeNode left = invertTree(root.left);
            root.left = invertTree(root.right);
            root.right = left;
            return root;
        }
    }
    ```

---

### 2. Maximum Depth of Binary Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:max-depth" disabled> Done</label>
[LeetCode 104 ↗](https://leetcode.com/problems/maximum-depth-of-binary-tree/) <span class="tag">🟢 Easy</span> <span class="tag">bottom-up</span>
</div>

**Problem.** Number of nodes on the longest root-to-leaf path.

??? question "Hint 1"
    Depth of a tree = 1 + the deeper of its two subtrees.

??? question "Hint 2"
    Empty tree has depth 0.

??? tip "Approach"
    The template for every bottom-up problem. BFS counting levels also works and avoids deep recursion on a skewed tree (a good point to mention).

??? success "Java solution · O(n) time · O(h) stack"
    ```java title="MaxDepth.java"
    class Solution {
        public int maxDepth(TreeNode root) {
            if (root == null) return 0;
            return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
        }
    }
    ```

---

### 3. Same Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:same-tree" disabled> Done</label>
[LeetCode 100 ↗](https://leetcode.com/problems/same-tree/) <span class="tag">🟢 Easy</span> <span class="tag">parallel recursion</span>
</div>

**Problem.** Are two trees identical in shape and values?

??? question "Hint 1"
    Recurse on both trees at the same time.

??? question "Hint 2"
    Handle the nulls first: both null → same; exactly one null → different.

??? tip "Approach"
    Compare roots, then `same(p.left, q.left) && same(p.right, q.right)`. This helper is reused in the next problem.

??? success "Java solution · O(n) time"
    ```java title="SameTree.java"
    class Solution {
        public boolean isSameTree(TreeNode p, TreeNode q) {
            if (p == null || q == null) return p == q;
            return p.val == q.val && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
        }
    }
    ```

---

### 4. Subtree of Another Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:subtree" disabled> Done</label>
[LeetCode 572 ↗](https://leetcode.com/problems/subtree-of-another-tree/) <span class="tag">🟢 Easy</span> <span class="tag">recursion + helper</span>
</div>

**Problem.** Is `sub` identical to some subtree of `root`?

??? question "Hint 1"
    Try every node of `root` as the starting point.

??? question "Hint 2"
    At each node, run the Same Tree check.

??? tip "Approach"
    O(m·n) in the worst case, and that's the expected answer. Follow-up for O(m + n): serialize both trees with null markers and run a string search (KMP), or compare subtree hashes.

??? success "Java solution · O(m·n) time"
    ```java title="SubtreeOfAnother.java"
    class Solution {
        public boolean isSubtree(TreeNode root, TreeNode sub) {
            if (root == null) return false;
            return same(root, sub) || isSubtree(root.left, sub) || isSubtree(root.right, sub);
        }
        private boolean same(TreeNode a, TreeNode b) {
            if (a == null || b == null) return a == b;
            return a.val == b.val && same(a.left, b.left) && same(a.right, b.right);
        }
    }
    ```

---

### 5. Diameter of Binary Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:diameter" disabled> Done</label>
[LeetCode 543 ↗](https://leetcode.com/problems/diameter-of-binary-tree/) <span class="tag">🟢 Easy</span> <span class="tag">return one thing, record another</span>
</div>

**Problem.** Length (in edges) of the longest path between any two nodes.

**Example.** `[1,2,3,4,5]` → `3` (path 4→2→1→3)

??? question "Hint 1"
    Every path has a highest node, where it "bends". At that node, the path length = left height + right height.

??? question "Hint 2"
    The recursion should **return** the height (to its parent) but **record** `left + right` in a global best.

??? tip "Approach"
    This split, *return what the parent needs, record what the answer needs*, is the key to all the "path" problems (Max Path Sum, Longest Univalue Path). Learn it here on the easy version.

??? success "Java solution · O(n) time"
    ```java title="DiameterOfTree.java"
    class Solution {
        private int best = 0;
        public int diameterOfBinaryTree(TreeNode root) {
            height(root);
            return best;
        }
        private int height(TreeNode node) {
            if (node == null) return 0;
            int l = height(node.left), r = height(node.right);
            best = Math.max(best, l + r);          // path bending at this node
            return 1 + Math.max(l, r);
        }
    }
    ```

---

### 6. Balanced Binary Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:balanced" disabled> Done</label>
[LeetCode 110 ↗](https://leetcode.com/problems/balanced-binary-tree/) <span class="tag">🟢 Easy</span> <span class="tag">height with sentinel</span>
</div>

**Problem.** Is every node's left and right subtree height within 1 of each other?

??? question "Hint 1"
    Calling `height()` separately at every node is O(n²).

??? question "Hint 2"
    Compute heights bottom-up once, and return `-1` as soon as any subtree is unbalanced.

??? tip "Approach"
    Using `-1` as a "failed" sentinel lets one recursion carry two pieces of information. Short-circuit as soon as a child returns `-1`.

??? success "Java solution · O(n) time"
    ```java title="BalancedTree.java"
    class Solution {
        public boolean isBalanced(TreeNode root) { return height(root) != -1; }
        private int height(TreeNode n) {
            if (n == null) return 0;
            int l = height(n.left);
            if (l == -1) return -1;
            int r = height(n.right);
            if (r == -1 || Math.abs(l - r) > 1) return -1;
            return 1 + Math.max(l, r);
        }
    }
    ```

---

### 7. Binary Tree Level Order Traversal

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:level-order" disabled> Done</label>
[LeetCode 102 ↗](https://leetcode.com/problems/binary-tree-level-order-traversal/) <span class="tag">🟡 Medium</span> <span class="tag">BFS by level</span>
</div>

**Problem.** Return the values level by level, left to right.

**Example.** `[3,9,20,null,null,15,7]` → `[[3],[9,20],[15,7]]`

??? question "Hint 1"
    A queue processes nodes in the order they were discovered, which is level by level.

??? question "Hint 2"
    At the start of each level, `queue.size()` is exactly the number of nodes on that level.

??? tip "Approach"
    The "snapshot the size" trick turns plain BFS into level-aware BFS. Variants: zigzag (reverse every other level), averages, right side view, max per level.

??? success "Java solution · O(n) time · O(width) space"
    ```java title="LevelOrder.java"
    class Solution {
        public List<List<Integer>> levelOrder(TreeNode root) {
            List<List<Integer>> res = new ArrayList<>();
            if (root == null) return res;
            Deque<TreeNode> q = new ArrayDeque<>();
            q.offer(root);
            while (!q.isEmpty()) {
                List<Integer> level = new ArrayList<>();
                for (int size = q.size(); size > 0; size--) {
                    TreeNode n = q.poll();
                    level.add(n.val);
                    if (n.left != null) q.offer(n.left);
                    if (n.right != null) q.offer(n.right);
                }
                res.add(level);
            }
            return res;
        }
    }
    ```

---

### 8. Binary Tree Right Side View

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:right-side-view" disabled> Done</label>
[LeetCode 199 ↗](https://leetcode.com/problems/binary-tree-right-side-view/) <span class="tag">🟡 Medium</span> <span class="tag">last node per level</span>
</div>

**Problem.** Values you'd see standing on the right of the tree, top to bottom.

**Example.** `[1,2,3,null,5,null,4]` → `[1,3,4]`

??? question "Hint 1"
    It's **not** "follow the right pointers": a left subtree can stick out below a short right subtree.

??? question "Hint 2"
    Level-order BFS, keep the last node of each level. Or DFS visiting right first, recording the first node seen at each new depth.

??? tip "Approach"
    The DFS version is short: when `depth == result.size()`, this is the first node at that depth, and with right-first order it's the rightmost.

??? success "Java solution · O(n) time"
    ```java title="RightSideView.java"
    class Solution {
        public List<Integer> rightSideView(TreeNode root) {
            List<Integer> res = new ArrayList<>();
            dfs(root, 0, res);
            return res;
        }
        private void dfs(TreeNode n, int depth, List<Integer> res) {
            if (n == null) return;
            if (depth == res.size()) res.add(n.val);    // first node seen at this depth
            dfs(n.right, depth + 1, res);
            dfs(n.left, depth + 1, res);
        }
    }
    ```

---

### 9. Lowest Common Ancestor of a BST

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:lca-bst" disabled> Done</label>
[LeetCode 235 ↗](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) <span class="tag">🟡 Medium</span> <span class="tag">BST split point</span>
</div>

**Problem.** In a BST, find the lowest node that has both `p` and `q` as descendants (a node is its own descendant).

??? question "Hint 1"
    If both values are smaller than the current node, where must the LCA be?

??? question "Hint 2"
    Walk down from the root. The first node where `p` and `q` go different ways (or one of them equals the node) is the LCA.

??? tip "Approach"
    Iterative, O(h), no recursion needed. Use the BST property whenever the tree is a BST; interviewers check whether you notice it.

??? success "Java solution · O(h) time · O(1) space"
    ```java title="LcaBst.java"
    class Solution {
        public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
            TreeNode cur = root;
            while (cur != null) {
                if (p.val < cur.val && q.val < cur.val) cur = cur.left;
                else if (p.val > cur.val && q.val > cur.val) cur = cur.right;
                else return cur;
            }
            return null;
        }
    }
    ```

---

### 10. Validate Binary Search Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:validate-bst" disabled> Done</label>
[LeetCode 98 ↗](https://leetcode.com/problems/validate-binary-search-tree/) <span class="tag">🟡 Medium</span> <span class="tag">top-down range</span>
</div>

**Problem.** Is the tree a valid BST (left subtree strictly smaller, right subtree strictly larger, recursively)?

??? question "Hint 1"
    Checking only `left.val < node.val < right.val` is wrong. Example: a node deep in the left subtree that's larger than the root.

??? question "Hint 2"
    Pass down the allowed range `(low, high)`. Going left tightens `high`; going right tightens `low`.

??? tip "Approach"
    Use `long` bounds (or nullable `Integer`) so nodes equal to `Integer.MIN_VALUE`/`MAX_VALUE` work. Alternative: an in-order traversal must be strictly increasing.

??? success "Java solution · O(n) time"
    ```java title="ValidateBst.java"
    class Solution {
        public boolean isValidBST(TreeNode root) { return valid(root, Long.MIN_VALUE, Long.MAX_VALUE); }
        private boolean valid(TreeNode n, long low, long high) {
            if (n == null) return true;
            if (n.val <= low || n.val >= high) return false;
            return valid(n.left, low, n.val) && valid(n.right, n.val, high);
        }
    }
    ```

---

### 11. Kth Smallest Element in a BST

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:kth-smallest-bst" disabled> Done</label>
[LeetCode 230 ↗](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) <span class="tag">🟡 Medium</span> <span class="tag">iterative in-order</span>
</div>

**Problem.** Return the `k`-th smallest value (1-indexed).

??? question "Hint 1"
    In-order traversal of a BST visits values in sorted order.

??? question "Hint 2"
    Do it iteratively with a stack so you can stop as soon as you've visited `k` nodes.

??? tip "Approach"
    Iterative in-order: push the whole left spine, pop, count, then move to the right child. O(h + k).

    **Follow-up they ask:** "The tree is modified often and kth is queried often" → store subtree sizes in each node, then walk down in O(h).

??? success "Java solution · O(h + k) time"
    ```java title="KthSmallestBst.java"
    class Solution {
        public int kthSmallest(TreeNode root, int k) {
            Deque<TreeNode> st = new ArrayDeque<>();
            TreeNode cur = root;
            while (true) {
                while (cur != null) { st.push(cur); cur = cur.left; }
                cur = st.pop();
                if (--k == 0) return cur.val;
                cur = cur.right;
            }
        }
    }
    ```

---

### 12. Count Good Nodes in Binary Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:good-nodes" disabled> Done</label>
[LeetCode 1448 ↗](https://leetcode.com/problems/count-good-nodes-in-binary-tree/) <span class="tag">🟡 Medium</span> <span class="tag">top-down max</span>
</div>

**Problem.** A node is *good* if no node on the path from the root to it has a greater value. Count the good nodes.

??? question "Hint 1"
    What does a node need to know about its ancestors? Only one number.

??? question "Hint 2"
    Pass `maxSoFar` down. The node is good if `val >= maxSoFar`.

??? tip "Approach"
    The cleanest example of top-down recursion: information flows from parent to child as a parameter.

??? success "Java solution · O(n) time"
    ```java title="GoodNodes.java"
    class Solution {
        public int goodNodes(TreeNode root) { return count(root, Integer.MIN_VALUE); }
        private int count(TreeNode n, int maxSoFar) {
            if (n == null) return 0;
            int good = n.val >= maxSoFar ? 1 : 0;
            int m = Math.max(maxSoFar, n.val);
            return good + count(n.left, m) + count(n.right, m);
        }
    }
    ```

---

### 13. Lowest Common Ancestor of a Binary Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:lca" disabled> Done</label>
[LeetCode 236 ↗](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) <span class="tag">🟡 Medium</span> <span class="tag">bottom-up search</span> <span class="tag">top-asked</span>
</div>

**Problem.** Same as #9, but the tree is **not** a BST. Both nodes exist in the tree.

??? question "Hint 1"
    Let `f(node)` return `p` or `q` if it finds one in that subtree, otherwise `null`.

??? question "Hint 2"
    If the left and right subtrees **both** return non-null, the current node is where the paths split: it's the LCA.

??? tip "Approach"
    If `node` is `null`, `p`, or `q`, return it. Recurse on both sides. Both non-null → return `node`; otherwise return whichever is non-null.

    Meta variant (LeetCode 1650): nodes have **parent pointers**. Walk up from both with two pointers that switch heads, like Intersection of Two Linked Lists.

??? success "Java solution · O(n) time"
    ```java title="LcaBinaryTree.java"
    class Solution {
        public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
            if (root == null || root == p || root == q) return root;
            TreeNode l = lowestCommonAncestor(root.left, p, q);
            TreeNode r = lowestCommonAncestor(root.right, p, q);
            if (l != null && r != null) return root;
            return l != null ? l : r;
        }
    }
    ```

---

### 14. Binary Tree Vertical Order Traversal

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:vertical-order" disabled> Done</label>
[LeetCode 314 ↗](https://leetcode.com/problems/binary-tree-vertical-order-traversal/) <span class="tag">🟡 Medium</span> <span class="tag">BFS + column index</span> <span class="tag">Meta favorite</span>
</div>

**Problem.** Group nodes by column (root = 0, left child = col − 1, right child = col + 1), columns left to right; within a column, top to bottom, and left to right for the same row. (Premium; the free sibling is LeetCode 987, which sorts ties by value.)

**Example.** `[3,9,20,null,null,15,7]` → `[[9],[3,15],[20],[7]]`

??? question "Hint 1"
    "Top to bottom, left to right within a column" is exactly the order BFS visits nodes.

??? question "Hint 2"
    BFS with `(node, col)` pairs, appending to `Map<col, List>`. Track `minCol` and `maxCol` to output columns in order without sorting.

??? tip "Approach"
    DFS is a trap here: it visits a deeper left node before a shallower right node in the same column. BFS gives the correct order for free. Tracking min/max column makes it O(n) instead of O(n log n).

??? success "Java solution · O(n) time"
    ```java title="VerticalOrder.java"
    class Solution {
        public List<List<Integer>> verticalOrder(TreeNode root) {
            List<List<Integer>> res = new ArrayList<>();
            if (root == null) return res;
            Map<Integer, List<Integer>> cols = new HashMap<>();
            Deque<TreeNode> q = new ArrayDeque<>();
            Deque<Integer> qc = new ArrayDeque<>();
            q.offer(root); qc.offer(0);
            int min = 0, max = 0;
            while (!q.isEmpty()) {
                TreeNode n = q.poll();
                int c = qc.poll();
                cols.computeIfAbsent(c, k -> new ArrayList<>()).add(n.val);
                min = Math.min(min, c); max = Math.max(max, c);
                if (n.left != null) { q.offer(n.left); qc.offer(c - 1); }
                if (n.right != null) { q.offer(n.right); qc.offer(c + 1); }
            }
            for (int c = min; c <= max; c++) res.add(cols.get(c));
            return res;
        }
    }
    ```

---

### 15. Construct Binary Tree from Preorder and Inorder

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:build-pre-in" disabled> Done</label>
[LeetCode 105 ↗](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) <span class="tag">🟡 Medium</span> <span class="tag">divide by root index</span>
</div>

**Problem.** Rebuild the tree from its preorder and inorder traversals (values are unique).

??? question "Hint 1"
    `preorder[0]` is the root. Where is it in `inorder`? Everything to its left is the left subtree.

??? question "Hint 2"
    Store `value → inorder index` in a map for O(1) lookups. Consume preorder from left to right with a shared index.

??? tip "Approach"
    `build(inLo, inHi)`: take the next preorder value as the root, find its inorder position `mid`, build left from `(inLo, mid-1)` **first**, then right from `(mid+1, inHi)`. Building left first matches the preorder sequence.

??? success "Java solution · O(n) time"
    ```java title="BuildTreePreIn.java"
    class Solution {
        private int pre = 0;
        private int[] preorder;
        private final Map<Integer, Integer> inIndex = new HashMap<>();

        public TreeNode buildTree(int[] preorder, int[] inorder) {
            this.preorder = preorder;
            for (int i = 0; i < inorder.length; i++) inIndex.put(inorder[i], i);
            return build(0, inorder.length - 1);
        }
        private TreeNode build(int lo, int hi) {
            if (lo > hi) return null;
            TreeNode root = new TreeNode(preorder[pre++]);
            int mid = inIndex.get(root.val);
            root.left = build(lo, mid - 1);
            root.right = build(mid + 1, hi);
            return root;
        }
    }
    ```

---

### 16. Binary Tree Maximum Path Sum

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:max-path-sum" disabled> Done</label>
[LeetCode 124 ↗](https://leetcode.com/problems/binary-tree-maximum-path-sum/) <span class="tag">🔴 Hard</span> <span class="tag">return one thing, record another</span>
</div>

**Problem.** A path is any sequence of connected nodes (no node repeated, it need not pass through the root). Values can be negative. Return the maximum path sum.

**Example.** `[-10,9,20,null,null,15,7]` → `42` (15 → 20 → 7)

??? question "Hint 1"
    It's Diameter of Binary Tree (#5) with values instead of edge counts.

??? question "Hint 2"
    Return to the parent the best **one-sided** path going down. A negative branch is worth 0 (just don't take it).

??? tip "Approach"
    `gain(node) = node.val + max(0, gain(left), gain(right))` is returned. The best path bending at `node` = `node.val + max(0, gainL) + max(0, gainR)` is recorded. Initialize the best to `Integer.MIN_VALUE` for all-negative trees.

??? success "Java solution · O(n) time"
    ```java title="MaxPathSum.java"
    class Solution {
        private int best = Integer.MIN_VALUE;
        public int maxPathSum(TreeNode root) {
            gain(root);
            return best;
        }
        private int gain(TreeNode n) {
            if (n == null) return 0;
            int l = Math.max(0, gain(n.left)), r = Math.max(0, gain(n.right));
            best = Math.max(best, n.val + l + r);
            return n.val + Math.max(l, r);
        }
    }
    ```

---

### 17. Serialize and Deserialize Binary Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:serialize" disabled> Done</label>
[LeetCode 297 ↗](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) <span class="tag">🔴 Hard</span> <span class="tag">preorder with null markers</span>
</div>

**Problem.** Convert a tree to a string and back.

??? question "Hint 1"
    A single traversal is ambiguous, unless you also record where the children are missing.

??? question "Hint 2"
    Preorder with `#` for null: `1,2,#,#,3,4,#,#,5,#,#`. Deserializing reads tokens in the same order with a recursive function.

??? tip "Approach"
    Serialize: preorder DFS appending `val,` or `#,`. Deserialize: an iterator over the tokens; `build()` reads one token: `#` → null, otherwise make a node, then `build()` the left and `build()` the right.

    It's a practical-round favorite: the follow-ups are "make it compact" (binary encoding) and "what about very deep trees?" (use BFS / an explicit stack).

??? success "Java solution · O(n) time"
    ```java title="TreeCodec.java"
    class TreeCodec {
        public String serialize(TreeNode root) {
            StringBuilder sb = new StringBuilder();
            write(root, sb);
            return sb.toString();
        }
        private void write(TreeNode n, StringBuilder sb) {
            if (n == null) { sb.append("#,"); return; }
            sb.append(n.val).append(',');
            write(n.left, sb);
            write(n.right, sb);
        }

        public TreeNode deserialize(String data) {
            Iterator<String> it = Arrays.asList(data.split(",")).iterator();
            return read(it);
        }
        private TreeNode read(Iterator<String> it) {
            String tok = it.next();
            if (tok.equals("#")) return null;
            TreeNode n = new TreeNode(Integer.parseInt(tok));
            n.left = read(it);
            n.right = read(it);
            return n;
        }
    }
    ```
    (On LeetCode, name the class `Codec`.)


---

!!! quip "Meanwhile"
    Recursion mantra: trust the function, handle the base case, and never trace more than three levels deep by hand. That way lies madness.

## Round 2: more practice

The problems above are the core. These widen your coverage: more variants of the same patterns, and more company favorites. Do them after the core set, or when a company you're targeting asks them often (see the [Company Question Bank](company-bank.md)).

### 18. Symmetric Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:symmetric-tree" disabled> Done</label>
[LeetCode 101 ↗](https://leetcode.com/problems/symmetric-tree/) <span class="tag">🟢 Easy</span> <span class="tag">mirror recursion</span>
</div>

**Problem.** Is the tree a mirror image of itself?

**Example.** `[1,2,2,3,4,4,3]` → `true` · `[1,2,2,null,3,null,3]` → `false`

??? question "Hint 1"
    Compare the left subtree with the right subtree, but mirrored.

??? question "Hint 2"
    `mirror(a, b)`: same value, `mirror(a.left, b.right)` and `mirror(a.right, b.left)`.

??? tip "Approach"
    It's [Same Tree](#3-same-tree) with the children crossed. The iterative version pushes pairs onto a queue.

??? success "Java solution · O(n) time"
    ```java title="SymmetricTree.java"
    class Solution {
        public boolean isSymmetric(TreeNode root) {
            return root == null || mirror(root.left, root.right);
        }
        private boolean mirror(TreeNode a, TreeNode b) {
            if (a == null || b == null) return a == b;
            return a.val == b.val && mirror(a.left, b.right) && mirror(a.right, b.left);
        }
    }
    ```

---

### 19. Convert Sorted Array to Binary Search Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:sorted-array-to-bst" disabled> Done</label>
[LeetCode 108 ↗](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) <span class="tag">🟢 Easy</span> <span class="tag">divide at the middle</span>
</div>

**Problem.** Build a **height-balanced** BST from a sorted array.

**Example.** `[-10,-3,0,5,9]` → a balanced BST with root `0`

??? question "Hint 1"
    Which element should be the root so both sides have about the same size?

??? question "Hint 2"
    The middle one. Recurse on the left half and the right half.

??? tip "Approach"
    `build(lo, hi)`: `mid = (lo + hi) / 2`, the root is `a[mid]`, and the children are `build(lo, mid−1)` and `build(mid+1, hi)`. The halves differ in size by at most 1, so it's balanced. Each element is visited once: O(n).

??? success "Java solution · O(n) time"
    ```java title="SortedArrayToBST.java"
    class Solution {
        public TreeNode sortedArrayToBST(int[] nums) { return build(nums, 0, nums.length - 1); }
        private TreeNode build(int[] a, int lo, int hi) {
            if (lo > hi) return null;
            int mid = (lo + hi) >>> 1;
            TreeNode node = new TreeNode(a[mid]);
            node.left = build(a, lo, mid - 1);
            node.right = build(a, mid + 1, hi);
            return node;
        }
    }
    ```

---

### 20. Range Sum of BST

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:range-sum-bst" disabled> Done</label>
[LeetCode 938 ↗](https://leetcode.com/problems/range-sum-of-bst/) <span class="tag">🟢 Easy</span> <span class="tag">prune with BST order</span> <span class="tag">Meta favorite</span>
</div>

**Problem.** Sum the values of all BST nodes within `[low, high]`.

**Example.** `[10,5,15,3,7,null,18], low = 7, high = 15` → `32`

??? question "Hint 1"
    Visiting every node works. Which subtrees can you skip?

??? question "Hint 2"
    If `node.val < low`, the whole left subtree is too small. If `node.val > high`, the right subtree is too big.

??? tip "Approach"
    DFS that only goes left when `val > low` and only right when `val < high`. That's O(h + k) where `k` is the number of nodes in range. Meta follow-up: do it iteratively with a stack.

??? success "Java solution · O(h + k) time"
    ```java title="RangeSumBST.java"
    class Solution {
        public int rangeSumBST(TreeNode root, int low, int high) {
            if (root == null) return 0;
            int sum = (root.val >= low && root.val <= high) ? root.val : 0;
            if (root.val > low) sum += rangeSumBST(root.left, low, high);
            if (root.val < high) sum += rangeSumBST(root.right, low, high);
            return sum;
        }
    }
    ```

---

### 21. Binary Tree Zigzag Level Order Traversal

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:zigzag-level-order" disabled> Done</label>
[LeetCode 103 ↗](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/) <span class="tag">🟡 Medium</span> <span class="tag">BFS + alternate direction</span>
</div>

**Problem.** Level order traversal, alternating left→right and right→left.

**Example.** `[3,9,20,null,null,15,7]` → `[[3],[20,9],[15,7]]`

??? question "Hint 1"
    Do a normal BFS by levels ([Level Order](#7-binary-tree-level-order-traversal)). What changes per level?

??? question "Hint 2"
    Only how you *write* the level: add to the front or to the back of a `LinkedList`, depending on the level's parity.

??? tip "Approach"
    Keep the BFS itself identical and flip only the insertion side. That's simpler and less error-prone than changing the order children are enqueued in.

??? success "Java solution · O(n) time"
    ```java title="ZigzagLevelOrder.java"
    class Solution {
        public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
            List<List<Integer>> out = new ArrayList<>();
            if (root == null) return out;
            Deque<TreeNode> q = new ArrayDeque<>(List.of(root));
            boolean leftToRight = true;
            while (!q.isEmpty()) {
                LinkedList<Integer> level = new LinkedList<>();
                for (int i = q.size(); i > 0; i--) {
                    TreeNode n = q.poll();
                    if (leftToRight) level.addLast(n.val); else level.addFirst(n.val);
                    if (n.left != null) q.add(n.left);
                    if (n.right != null) q.add(n.right);
                }
                out.add(level);
                leftToRight = !leftToRight;
            }
            return out;
        }
    }
    ```

---

### 22. Path Sum II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:path-sum-ii" disabled> Done</label>
[LeetCode 113 ↗](https://leetcode.com/problems/path-sum-ii/) <span class="tag">🟡 Medium</span> <span class="tag">DFS + backtracking</span>
</div>

**Problem.** Return every root-to-leaf path whose values sum to `targetSum`.

**Example.** `[5,4,8,11,null,13,4,7,2,null,null,5,1], 22` → `[[5,4,11,2],[5,8,4,5]]`

??? question "Hint 1"
    Carry the current path and the remaining sum down the recursion.

??? question "Hint 2"
    At a **leaf** with `remaining == 0`, copy the path into the answer. Remove the node from the path on the way back up.

??? tip "Approach"
    A backtracking DFS: add the node, recurse into the children, remove the node. Copy only at a leaf, since the path list is shared. "Leaf" means both children are null; a node with one child isn't one.

??? success "Java solution · O(n²) worst case (copying paths)"
    ```java title="PathSumII.java"
    class Solution {
        public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
            List<List<Integer>> out = new ArrayList<>();
            dfs(root, targetSum, new ArrayList<>(), out);
            return out;
        }
        private void dfs(TreeNode n, int rem, List<Integer> path, List<List<Integer>> out) {
            if (n == null) return;
            path.add(n.val);
            rem -= n.val;
            if (n.left == null && n.right == null && rem == 0) out.add(new ArrayList<>(path));
            dfs(n.left, rem, path, out);
            dfs(n.right, rem, path, out);
            path.remove(path.size() - 1);
        }
    }
    ```

---

### 23. Path Sum III

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:path-sum-iii" disabled> Done</label>
[LeetCode 437 ↗](https://leetcode.com/problems/path-sum-iii/) <span class="tag">🟡 Medium</span> <span class="tag">prefix sums on a tree path</span>
</div>

**Problem.** Count downward paths (any start, any end, parent→child direction) that sum to `targetSum`.

**Example.** `[10,5,-3,3,2,null,11,3,-2,null,1], 8` → `3`

??? question "Hint 1"
    A root-to-node path is just an array. How do you count subarrays with sum `k` in an array?

??? question "Hint 2"
    [Subarray Sum Equals K](04-prefix-sums.md): a map of prefix-sum counts. On a tree, **undo** the map entry when the DFS leaves a node.

??? tip "Approach"
    DFS with a running sum `s`. Add `count[s − target]` to the answer, increment `count[s]`, recurse into the children, then decrement `count[s]` (backtrack). Use `long` for the sums. O(n), versus O(n²) for "start a DFS from every node".

??? success "Java solution · O(n) time"
    ```java title="PathSumIII.java"
    class Solution {
        public int pathSum(TreeNode root, int targetSum) {
            Map<Long, Integer> count = new HashMap<>();
            count.put(0L, 1);
            return dfs(root, 0L, targetSum, count);
        }
        private int dfs(TreeNode n, long s, int target, Map<Long, Integer> count) {
            if (n == null) return 0;
            s += n.val;
            int total = count.getOrDefault(s - target, 0);
            count.merge(s, 1, Integer::sum);
            total += dfs(n.left, s, target, count) + dfs(n.right, s, target, count);
            count.merge(s, -1, Integer::sum);
            return total;
        }
    }
    ```

---

### 24. All Nodes Distance K in Binary Tree

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:distance-k" disabled> Done</label>
[LeetCode 863 ↗](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/) <span class="tag">🟡 Medium</span> <span class="tag">tree → graph, then BFS</span>
</div>

**Problem.** Return the values of all nodes exactly `k` edges from `target`.

**Example.** `[3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2` → `[7,4,1]` (any order)

??? question "Hint 1"
    Distance can go **up** through a parent. Trees don't have parent pointers. Add them.

??? question "Hint 2"
    One DFS records each node's parent. Then BFS from `target` over three neighbors (left, right, parent) for `k` levels.

??? tip "Approach"
    Turning the tree into an undirected graph is the general trick whenever paths can go upward. Keep a `visited` set so the BFS doesn't bounce back. The nodes in the queue after `k` levels are the answer.

??? success "Java solution · O(n) time"
    ```java title="DistanceK.java"
    class Solution {
        public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
            Map<TreeNode, TreeNode> parent = new HashMap<>();
            Deque<TreeNode> st = new ArrayDeque<>(List.of(root));
            while (!st.isEmpty()) {
                TreeNode n = st.pop();
                if (n.left != null) { parent.put(n.left, n); st.push(n.left); }
                if (n.right != null) { parent.put(n.right, n); st.push(n.right); }
            }
            Set<TreeNode> seen = new HashSet<>(List.of(target));
            Deque<TreeNode> q = new ArrayDeque<>(List.of(target));
            for (int d = 0; d < k && !q.isEmpty(); d++) {
                for (int i = q.size(); i > 0; i--) {
                    TreeNode n = q.poll();
                    for (TreeNode nb : new TreeNode[]{n.left, n.right, parent.get(n)})
                        if (nb != null && seen.add(nb)) q.add(nb);
                }
            }
            List<Integer> out = new ArrayList<>();
            for (TreeNode n : q) out.add(n.val);
            return out;
        }
    }
    ```

---

### 25. Flatten Binary Tree to Linked List

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:flatten-tree" disabled> Done</label>
[LeetCode 114 ↗](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/) <span class="tag">🟡 Medium</span> <span class="tag">Morris-style rewiring</span>
</div>

**Problem.** Flatten the tree in place into a "linked list" in **preorder**, using `right` pointers (all `left` set to null).

**Example.** `[1,2,5,3,4,null,6]` → `1→2→3→4→5→6`

??? question "Hint 1"
    In preorder, the left subtree comes right after the node, and then the right subtree. Where should the old right subtree be attached?

??? question "Hint 2"
    After the **rightmost** node of the left subtree, which is the last node of the left part in preorder.

??? tip "Approach"
    For each node with a left child: find the left subtree's rightmost node, attach the node's right subtree there, move the left subtree to the right, and null the left. Then step right. O(n) time and O(1) space. Each edge is walked a constant number of times.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="FlattenTree.java"
    class Solution {
        public void flatten(TreeNode root) {
            for (TreeNode cur = root; cur != null; cur = cur.right) {
                if (cur.left != null) {
                    TreeNode pre = cur.left;
                    while (pre.right != null) pre = pre.right;
                    pre.right = cur.right;
                    cur.right = cur.left;
                    cur.left = null;
                }
            }
        }
    }
    ```

---

### 26. Delete Node in a BST

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:delete-node-bst" disabled> Done</label>
[LeetCode 450 ↗](https://leetcode.com/problems/delete-node-in-a-bst/) <span class="tag">🟡 Medium</span> <span class="tag">three cases</span>
</div>

**Problem.** Delete the node with value `key` from a BST and return the new root.

**Example.** `[5,3,6,2,4,null,7], key = 3` → `[5,4,6,2,null,null,7]` (one valid answer)

??? question "Hint 1"
    Find the node by BST search. What are the cases for the node you delete?

??? question "Hint 2"
    No children: remove it. One child: replace the node with that child. Two children: copy in the **successor** (the smallest node in the right subtree), then delete the successor from the right subtree.

??? tip "Approach"
    A recursive function returns the new subtree root, so parents relink automatically: `root.left = delete(root.left, key)`. The successor has no left child, so deleting it is always the easy case. O(h).

??? success "Java solution · O(h) time"
    ```java title="DeleteNodeBST.java"
    class Solution {
        public TreeNode deleteNode(TreeNode root, int key) {
            if (root == null) return null;
            if (key < root.val) root.left = deleteNode(root.left, key);
            else if (key > root.val) root.right = deleteNode(root.right, key);
            else {
                if (root.left == null) return root.right;
                if (root.right == null) return root.left;
                TreeNode succ = root.right;
                while (succ.left != null) succ = succ.left;
                root.val = succ.val;
                root.right = deleteNode(root.right, succ.val);
            }
            return root;
        }
    }
    ```

---

### 27. Binary Search Tree Iterator

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="tr:bst-iterator" disabled> Done</label>
[LeetCode 173 ↗](https://leetcode.com/problems/binary-search-tree-iterator/) <span class="tag">🟡 Medium</span> <span class="tag">controlled inorder</span>
</div>

**Problem.** An iterator over a BST in ascending order: `next()` and `hasNext()` in amortized O(1) time and O(h) memory.

**Example.** `[7,3,15,null,null,9,20]` → `3, 7, 9, 15, 20`

??? question "Hint 1"
    Flattening the whole tree into a list is O(n) memory. Can you do inorder lazily?

??? question "Hint 2"
    A stack holding the "left spine". `next()` pops a node, then pushes the left spine of its right child.

??? tip "Approach"
    This is iterative inorder split across calls. Each node is pushed and popped once, so it's amortized O(1) per `next()`, and the stack never exceeds the height `h`.

??? success "Java solution · amortized O(1) · O(h) space"
    ```java title="BSTIterator.java"
    class BSTIterator {
        private final Deque<TreeNode> stack = new ArrayDeque<>();

        public BSTIterator(TreeNode root) { pushLeft(root); }

        public int next() {
            TreeNode n = stack.pop();
            pushLeft(n.right);
            return n.val;
        }

        public boolean hasNext() { return !stack.isEmpty(); }

        private void pushLeft(TreeNode n) {
            for (; n != null; n = n.left) stack.push(n);
        }
    }
    ```

!!! quip "Before you go"
    You've now traversed more trees than a squirrel on espresso. Preorder, inorder, postorder, level order: the squirrel is impressed.

---

**Next:** [9 · Heaps & Top-K](09-heaps.md)

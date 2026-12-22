# Trees (Binary Trees & BSTs)

Almost every tree problem is one recursive question: **"What do I need from my left and right children to answer for myself?"**

!!! quip "Commentary"
    Every tree problem is the same: handle `null`, recurse left, recurse right, combine. The other 90% is remembering in which order.

---

## The recursion mindset (read this if recursion scares you)

Don't trace the whole recursion in your head. Use the **leap of faith**:

1. **Base case:** what do I return for `null` (or a leaf)?
2. **Trust:** assume `solve(root.left)` and `solve(root.right)` already return correct answers for their subtrees.
3. **Combine:** using those two answers and `root.val`, what's the answer for `root`?

```java
int maxDepth(TreeNode root) {
    if (root == null) return 0;                    // 1. base
    int l = maxDepth(root.left);                   // 2. trust
    int r = maxDepth(root.right);
    return 1 + Math.max(l, r);                     // 3. combine
}
```

### Two kinds of tree recursion

| Type | Info flows | Use for | Example |
|---|---|---|---|
| **Bottom-up** (return values) | children → parent | heights, sums, diameters, "is balanced" | Max depth, Diameter |
| **Top-down** (parameters) | parent → children | path from root, bounds, depth so far | Validate BST, Path Sum |

Many hard problems need **both**: return one thing upward (the best path *through* a child) while updating a global answer (the best path *anywhere*).

```java
class TreeNode { int val; TreeNode left, right; TreeNode(int v) { val = v; } }
```

---

## Templates

### 1. DFS traversals

```java
void preorder(TreeNode n)  { if (n == null) return; visit(n); preorder(n.left); preorder(n.right); }
void inorder(TreeNode n)   { if (n == null) return; inorder(n.left); visit(n); inorder(n.right); }  // BST → sorted!
void postorder(TreeNode n) { if (n == null) return; postorder(n.left); postorder(n.right); visit(n); }

// Iterative inorder (kth smallest in BST, BST iterator)
Deque<TreeNode> st = new ArrayDeque<>();
TreeNode cur = root;
while (cur != null || !st.isEmpty()) {
    while (cur != null) { st.push(cur); cur = cur.left; }
    cur = st.pop();
    visit(cur);
    cur = cur.right;
}
```

### 2. BFS level order

```java
public List<List<Integer>> levelOrder(TreeNode root) {
    List<List<Integer>> res = new ArrayList<>();
    if (root == null) return res;
    Queue<TreeNode> q = new ArrayDeque<>();
    q.offer(root);
    while (!q.isEmpty()) {
        int size = q.size();                 // freeze the level size
        List<Integer> level = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            TreeNode n = q.poll();
            level.add(n.val);
            if (n.left != null) q.offer(n.left);
            if (n.right != null) q.offer(n.right);
        }
        res.add(level);
    }
    return res;
}
// Right side view = last element of each level. Zigzag = reverse every other level.
```

### 3. Bottom-up with a global answer (diameter, max path sum)

```java
private int best = Integer.MIN_VALUE;

public int maxPathSum(TreeNode root) { gain(root); return best; }

// returns the best path sum going DOWN from n (one branch only)
private int gain(TreeNode n) {
    if (n == null) return 0;
    int l = Math.max(0, gain(n.left));     // ignore negative branches
    int r = Math.max(0, gain(n.right));
    best = Math.max(best, n.val + l + r);  // path that bends at n
    return n.val + Math.max(l, r);         // path that continues to the parent
}
```

### 4. Top-down with bounds (validate BST)

```java
public boolean isValidBST(TreeNode root) { return valid(root, Long.MIN_VALUE, Long.MAX_VALUE); }
private boolean valid(TreeNode n, long lo, long hi) {
    if (n == null) return true;
    if (n.val <= lo || n.val >= hi) return false;
    return valid(n.left, lo, n.val) && valid(n.right, n.val, hi);
}
```

### 5. Lowest common ancestor

```java
public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
    if (root == null || root == p || root == q) return root;
    TreeNode l = lowestCommonAncestor(root.left, p, q);
    TreeNode r = lowestCommonAncestor(root.right, p, q);
    if (l != null && r != null) return root;   // p and q are on different sides
    return l != null ? l : r;
}
// For a BST: walk down. If both < root go left, if both > root go right, else root.
```

### 6. Build a tree from traversals

```java
// Preorder + inorder
private int preIdx = 0;
private Map<Integer, Integer> inPos = new HashMap<>();

public TreeNode buildTree(int[] preorder, int[] inorder) {
    for (int i = 0; i < inorder.length; i++) inPos.put(inorder[i], i);
    return build(preorder, 0, inorder.length - 1);
}
private TreeNode build(int[] pre, int lo, int hi) {
    if (lo > hi) return null;
    TreeNode root = new TreeNode(pre[preIdx++]);
    int mid = inPos.get(root.val);
    root.left = build(pre, lo, mid - 1);     // left first: preorder is root, left, right
    root.right = build(pre, mid + 1, hi);
    return root;
}
```

### 7. Serialize / deserialize (preorder with null markers)

```java
public String serialize(TreeNode root) {
    StringBuilder sb = new StringBuilder();
    ser(root, sb);
    return sb.toString();
}
private void ser(TreeNode n, StringBuilder sb) {
    if (n == null) { sb.append("#,"); return; }
    sb.append(n.val).append(',');
    ser(n.left, sb); ser(n.right, sb);
}
public TreeNode deserialize(String data) {
    Deque<String> q = new ArrayDeque<>(Arrays.asList(data.split(",")));
    return de(q);
}
private TreeNode de(Deque<String> q) {
    String s = q.poll();
    if (s.equals("#")) return null;
    TreeNode n = new TreeNode(Integer.parseInt(s));
    n.left = de(q); n.right = de(q);
    return n;
}
```

---

## Worked example: Diameter of Binary Tree

> The longest path between any two nodes, counted in edges.

**Reading:** the longest path *bends* at some node: it goes down-left plus down-right. For each node, that's `height(left) + height(right)`. So compute heights bottom-up and update a global max.

```java
private int diameter = 0;
public int diameterOfBinaryTree(TreeNode root) { height(root); return diameter; }
private int height(TreeNode n) {
    if (n == null) return 0;
    int l = height(n.left), r = height(n.right);
    diameter = Math.max(diameter, l + r);
    return 1 + Math.max(l, r);
}
```

This exact shape (*return one thing, track another globally*) solves Max Path Sum, Longest Univalue Path, Binary Tree Cameras, and more.

---

## Traps

!!! warning "Trap"
    - Validate BST using only `left.val < root.val < right.val` is **wrong**: the constraint applies to the whole subtree. Pass bounds down.
    - Use `long` bounds: node values can be `Integer.MIN_VALUE`/`MAX_VALUE`.
    - Forgetting `size = q.size()` before the level loop mixes levels together.
    - Recursion depth for a skewed tree is O(n). Mention it.

---

## Problem ladder

### 🟢 Warm-up
- [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/)
- [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/)
- [Same Tree](https://leetcode.com/problems/same-tree/)
- [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/)
- [Path Sum](https://leetcode.com/problems/path-sum/)
- [Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/)

### 🟡 Core
- [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/)
- [Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/)
- [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/)
- [Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/)
- [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/)
- [Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/)
- [Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/)
- [Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/)
- [Count Good Nodes in Binary Tree](https://leetcode.com/problems/count-good-nodes-in-binary-tree/)
- [Path Sum III](https://leetcode.com/problems/path-sum-iii/): prefix sums on a tree
- [All Nodes Distance K in Binary Tree](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/)
- [Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/)

### 🔴 Stretch
- [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/)
- [Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/)
- [Binary Tree Cameras](https://leetcode.com/problems/binary-tree-cameras/)
- [Vertical Order Traversal of a Binary Tree](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/)

!!! quip "Before you go"
    BST stands for binary search tree, or "basically sorted, trust me". An inorder traversal will verify the trust.

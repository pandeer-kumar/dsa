# Linked Lists

Linked list problems test **pointer discipline**. Draw boxes and arrows on paper every single time.

!!! quip "Commentary"
    A linked list walks into a bar. It can't jump to stool 7, so it starts at the door and checks every stool on the way.

---

## Signals & tools

| Problem says | Tool |
|---|---|
| Middle, cycle, k-th from end | **Fast / slow pointers** |
| Reverse (whole, part, in groups) | **Iterative reversal** with `prev / cur / next` |
| Removing nodes, head might change | **Dummy head** |
| Merge sorted lists | Dummy head + compare |
| Merge K lists | Min-heap |
| Reorder / palindrome | Find middle → reverse second half → merge / compare |
| O(1) get + ordered eviction | HashMap + doubly linked list (LRU) |

```java
// LeetCode's definition
class ListNode {
    int val; ListNode next;
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
```

---

## Templates

### 1. Reverse a list: memorize this exactly

```java
public ListNode reverse(ListNode head) {
    ListNode prev = null, cur = head;
    while (cur != null) {
        ListNode next = cur.next;   // 1. save
        cur.next = prev;            // 2. reverse the arrow
        prev = cur;                 // 3. advance prev
        cur = next;                 // 4. advance cur
    }
    return prev;
}
```

### 2. Fast / slow pointers

```java
// Middle (for even length, returns the second middle)
ListNode slow = head, fast = head;
while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }

// Cycle detection + cycle start (Floyd)
public ListNode detectCycle(ListNode head) {
    ListNode slow = head, fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next; fast = fast.next.next;
        if (slow == fast) {                 // they met inside the cycle
            ListNode p = head;
            while (p != slow) { p = p.next; slow = slow.next; }
            return p;                       // cycle start
        }
    }
    return null;
}
```

### 3. Dummy head + remove n-th from end

```java
public ListNode removeNthFromEnd(ListNode head, int n) {
    ListNode dummy = new ListNode(0, head);
    ListNode fast = dummy, slow = dummy;
    for (int i = 0; i <= n; i++) fast = fast.next;   // gap of n+1
    while (fast != null) { fast = fast.next; slow = slow.next; }
    slow.next = slow.next.next;                     // slow is just before the target
    return dummy.next;
}
```

### 4. Merge two sorted lists

```java
public ListNode mergeTwoLists(ListNode a, ListNode b) {
    ListNode dummy = new ListNode(0), tail = dummy;
    while (a != null && b != null) {
        if (a.val <= b.val) { tail.next = a; a = a.next; }
        else { tail.next = b; b = b.next; }
        tail = tail.next;
    }
    tail.next = (a != null) ? a : b;
    return dummy.next;
}
```

### 5. Merge K sorted lists (heap)

```java
public ListNode mergeKLists(ListNode[] lists) {
    PriorityQueue<ListNode> pq = new PriorityQueue<>((x, y) -> Integer.compare(x.val, y.val));
    for (ListNode l : lists) if (l != null) pq.offer(l);
    ListNode dummy = new ListNode(0), tail = dummy;
    while (!pq.isEmpty()) {
        ListNode node = pq.poll();
        tail.next = node; tail = node;
        if (node.next != null) pq.offer(node.next);
    }
    return dummy.next;
}
// O(N log k)
```

### 6. Reverse in k-groups

```java
public ListNode reverseKGroup(ListNode head, int k) {
    ListNode dummy = new ListNode(0, head), groupPrev = dummy;
    while (true) {
        ListNode kth = groupPrev;
        for (int i = 0; i < k && kth != null; i++) kth = kth.next;
        if (kth == null) break;                       // fewer than k left
        ListNode groupNext = kth.next;
        // reverse the group, pointing its tail to groupNext
        ListNode prev = groupNext, cur = groupPrev.next;
        while (cur != groupNext) {
            ListNode nxt = cur.next; cur.next = prev; prev = cur; cur = nxt;
        }
        ListNode oldFirst = groupPrev.next;           // becomes the group's tail
        groupPrev.next = kth;
        groupPrev = oldFirst;
    }
    return dummy.next;
}
```

---

## LRU Cache from scratch

A frequent interview question at basically every top company. Use a HashMap for O(1) lookup and a doubly linked list for O(1) move-to-front and eviction.

```java
class LRUCache {
    private class Node { int key, val; Node prev, next; Node(int k, int v) { key = k; val = v; } }

    private final int capacity;
    private final Map<Integer, Node> map = new HashMap<>();
    private final Node head = new Node(0, 0), tail = new Node(0, 0);   // sentinels

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail; tail.prev = head;
    }

    public int get(int key) {
        Node n = map.get(key);
        if (n == null) return -1;
        remove(n); addFront(n);
        return n.val;
    }

    public void put(int key, int value) {
        Node n = map.get(key);
        if (n != null) { n.val = value; remove(n); addFront(n); return; }
        if (map.size() == capacity) {
            Node lru = tail.prev;
            remove(lru); map.remove(lru.key);
        }
        n = new Node(key, value);
        addFront(n); map.put(key, n);
    }

    private void remove(Node n) { n.prev.next = n.next; n.next.prev = n.prev; }
    private void addFront(Node n) {
        n.next = head.next; n.prev = head;
        head.next.prev = n; head.next = n;
    }
}
```

!!! tip
    Sentinel `head` and `tail` nodes remove every null check. Mention that you're using them on purpose.

---

## Traps

!!! warning "Trap"
    - Losing the rest of the list: always save `next` before changing `cur.next`.
    - Head changes (deleting the first node, reversing) → use a dummy node.
    - `fast != null && fast.next != null`: check both, in that order.
    - Forgetting to set the new tail's `next = null` creates a cycle (e.g. in Reorder List).

---

## Problem ladder

### 🟢 Warm-up
- [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/): iterative **and** recursive
- [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/)
- [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/)
- [Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/)
- [Remove Duplicates from Sorted List](https://leetcode.com/problems/remove-duplicates-from-sorted-list/)

### 🟡 Core
- [Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/)
- [Reorder List](https://leetcode.com/problems/reorder-list/)
- [Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/)
- [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/)
- [Copy List with Random Pointer](https://leetcode.com/problems/copy-list-with-random-pointer/)
- [Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/)
- [Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/): Floyd on an array!
- [Reverse Linked List II](https://leetcode.com/problems/reverse-linked-list-ii/)
- [LRU Cache](https://leetcode.com/problems/lru-cache/)
- [Sort List](https://leetcode.com/problems/sort-list/): merge sort on a list

### 🔴 Stretch
- [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/)
- [Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/)
- [LFU Cache](https://leetcode.com/problems/lfu-cache/)

!!! quip "Before you go"
    Floyd's cycle detection: the tortoise and the hare, except this time the hare lapping the tortoise is the whole *point*.

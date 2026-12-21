# 7 · Linked Lists

Linked list problems test pointer discipline more than cleverness. Three tools solve nearly all of them: a **dummy head** (no special case for the first node), **fast/slow pointers** (middle, cycles, k-th from end), and **in-place reversal**.

Theory and templates: [Linked Lists pattern](../patterns/linked-list.md)

<span data-sheet-page></span>

!!! tip "Draw it"
    Before writing pointer code, draw 3 boxes and arrows on paper and walk through one iteration. Most bugs are a lost `next` pointer.

---

### 1. Reverse Linked List

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:reverse" disabled> Done</label>
[LeetCode 206 ↗](https://leetcode.com/problems/reverse-linked-list/) <span class="tag">🟢 Easy</span> <span class="tag">in-place reversal</span>
</div>

**Problem.** Reverse a singly linked list.

**Example.** `1→2→3→4→5` → `5→4→3→2→1`

??? question "Hint 1"
    Walk the list and flip each `next` pointer to point backwards. What do you lose when you flip it?

??? question "Hint 2"
    Keep three pointers: `prev`, `cur`, and `next` (saved **before** flipping).

??? tip "Approach"
    The four-line loop: save `next`, point `cur.next` to `prev`, advance `prev`, advance `cur`. Memorize it; it's a building block for Reorder List, Palindrome List, and Reverse k-Group.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="ReverseList.java"
    class Solution {
        public ListNode reverseList(ListNode head) {
            ListNode prev = null, cur = head;
            while (cur != null) {
                ListNode next = cur.next;
                cur.next = prev;
                prev = cur;
                cur = next;
            }
            return prev;
        }
    }
    ```

---

### 2. Merge Two Sorted Lists

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:merge-two" disabled> Done</label>
[LeetCode 21 ↗](https://leetcode.com/problems/merge-two-sorted-lists/) <span class="tag">🟢 Easy</span> <span class="tag">dummy head</span>
</div>

**Problem.** Merge two sorted lists into one sorted list by splicing nodes.

??? question "Hint 1"
    Which node goes first in the result? You don't know until you compare, and that's what makes the head awkward.

??? question "Hint 2"
    Start from a `dummy` node and always append to `tail`. Return `dummy.next`.

??? tip "Approach"
    Take the smaller head each step; when one list runs out, attach the rest of the other in one step.

??? success "Java solution · O(m + n) time · O(1) space"
    ```java title="MergeTwoLists.java"
    class Solution {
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
    }
    ```

---

### 3. Linked List Cycle

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:cycle" disabled> Done</label>
[LeetCode 141 ↗](https://leetcode.com/problems/linked-list-cycle/) <span class="tag">🟢 Easy</span> <span class="tag">Floyd fast/slow</span>
</div>

**Problem.** Does the list contain a cycle? O(1) memory.

??? question "Hint 1"
    A `HashSet` of visited nodes works, but uses O(n) memory.

??? question "Hint 2"
    Two runners on a circular track: the faster one eventually laps the slower one.

??? tip "Approach"
    `slow` moves 1, `fast` moves 2. If `fast` reaches `null`, there is no cycle. If they meet, there is one. Inside the cycle the gap shrinks by 1 each step, so they must meet.

    **Follow-up (LeetCode 142):** to find where the cycle starts, reset one pointer to `head` after they meet and move both by 1; they meet at the cycle entry.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="LinkedListCycle.java"
    class Solution {
        public boolean hasCycle(ListNode head) {
            ListNode slow = head, fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if (slow == fast) return true;
            }
            return false;
        }
    }
    ```

---

### 4. Remove Nth Node From End of List

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:remove-nth" disabled> Done</label>
[LeetCode 19 ↗](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) <span class="tag">🟡 Medium</span> <span class="tag">gap pointers</span>
</div>

**Problem.** Remove the `n`-th node from the end in one pass.

**Example.** `1→2→3→4→5, n = 2` → `1→2→3→5`

??? question "Hint 1"
    If one pointer is `n` steps ahead of another, when the leader reaches the end, where is the follower?

??? question "Hint 2"
    You need the node **before** the one to delete. Start both at a dummy node and move the leader `n + 1` steps first.

??? tip "Approach"
    The dummy handles deleting the head itself (e.g. `n` = length). Then `follower.next = follower.next.next`.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="RemoveNthFromEnd.java"
    class Solution {
        public ListNode removeNthFromEnd(ListNode head, int n) {
            ListNode dummy = new ListNode(0, head), lead = dummy, follow = dummy;
            for (int i = 0; i <= n; i++) lead = lead.next;      // gap of n + 1
            while (lead != null) { lead = lead.next; follow = follow.next; }
            follow.next = follow.next.next;
            return dummy.next;
        }
    }
    ```

---

### 5. Reorder List

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:reorder" disabled> Done</label>
[LeetCode 143 ↗](https://leetcode.com/problems/reorder-list/) <span class="tag">🟡 Medium</span> <span class="tag">middle + reverse + merge</span>
</div>

**Problem.** Reorder `L0→L1→…→Ln` to `L0→Ln→L1→Ln-1→…` in place.

**Example.** `1→2→3→4→5` → `1→5→2→4→3`

??? question "Hint 1"
    The second half is taken in reverse order. So reverse it.

??? question "Hint 2"
    Three building blocks you already know: find the middle (fast/slow), reverse the second half, then interleave the two halves.

??? tip "Approach"
    This problem is graded on combining known pieces cleanly. Cut the list after the middle (`slow.next = null`) so the halves don't stay linked.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="ReorderList.java"
    class Solution {
        public void reorderList(ListNode head) {
            if (head == null || head.next == null) return;
            ListNode slow = head, fast = head;
            while (fast.next != null && fast.next.next != null) { slow = slow.next; fast = fast.next.next; }
            ListNode second = reverse(slow.next);
            slow.next = null;                                  // cut
            for (ListNode first = head; second != null; ) {
                ListNode n1 = first.next, n2 = second.next;
                first.next = second;
                second.next = n1;
                first = n1;
                second = n2;
            }
        }
        private ListNode reverse(ListNode cur) {
            ListNode prev = null;
            while (cur != null) { ListNode nx = cur.next; cur.next = prev; prev = cur; cur = nx; }
            return prev;
        }
    }
    ```

---

### 6. Add Two Numbers

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:add-two-numbers" disabled> Done</label>
[LeetCode 2 ↗](https://leetcode.com/problems/add-two-numbers/) <span class="tag">🟡 Medium</span> <span class="tag">digit-by-digit with carry</span>
</div>

**Problem.** Two numbers stored as lists of digits in **reverse** order. Return their sum in the same form.

**Example.** `2→4→3` + `5→6→4` → `7→0→8` (342 + 465 = 807)

??? question "Hint 1"
    Reverse order means the least significant digit comes first, which is exactly the order you add in by hand.

??? question "Hint 2"
    Loop while either list has nodes **or** there's a carry left.

??? tip "Approach"
    `sum = carry + a + b`, append `sum % 10`, `carry = sum / 10`. Including `carry != 0` in the loop condition handles `5 + 5 = 10` without a special case.

??? success "Java solution · O(max(m, n)) time"
    ```java title="AddTwoNumbers.java"
    class Solution {
        public ListNode addTwoNumbers(ListNode a, ListNode b) {
            ListNode dummy = new ListNode(0), tail = dummy;
            int carry = 0;
            while (a != null || b != null || carry != 0) {
                int sum = carry;
                if (a != null) { sum += a.val; a = a.next; }
                if (b != null) { sum += b.val; b = b.next; }
                tail.next = new ListNode(sum % 10);
                tail = tail.next;
                carry = sum / 10;
            }
            return dummy.next;
        }
    }
    ```

---

### 7. Copy List with Random Pointer

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:copy-random" disabled> Done</label>
[LeetCode 138 ↗](https://leetcode.com/problems/copy-list-with-random-pointer/) <span class="tag">🟡 Medium</span> <span class="tag">old → new map</span>
</div>

**Problem.** Each node has `next` and `random` (any node or `null`). Return a deep copy.

??? question "Hint 1"
    The hard part: when you copy a node, its `random` target may not have been copied yet.

??? question "Hint 2"
    Two passes. First create every copy and store `original → copy` in a map. Then wire `next` and `random` through the map.

??? tip "Approach"
    The map version is what you should write first. O(1)-space follow-up: interleave copies (`A→A'→B→B'`), set `A'.random = A.random.next`, then unweave the two lists.

??? success "Java solution · O(n) time · O(n) space"
    ```java title="CopyRandomList.java"
    class Solution {
        public Node copyRandomList(Node head) {
            Map<Node, Node> copy = new HashMap<>();
            for (Node cur = head; cur != null; cur = cur.next) copy.put(cur, new Node(cur.val));
            for (Node cur = head; cur != null; cur = cur.next) {
                copy.get(cur).next = copy.get(cur.next);       // get(null) returns null
                copy.get(cur).random = copy.get(cur.random);
            }
            return copy.get(head);
        }
    }
    ```

---

### 8. Merge k Sorted Lists

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:merge-k" disabled> Done</label>
[LeetCode 23 ↗](https://leetcode.com/problems/merge-k-sorted-lists/) <span class="tag">🔴 Hard</span> <span class="tag">min-heap of heads</span>
</div>

**Problem.** Merge `k` sorted linked lists into one sorted list.

??? question "Hint 1"
    At each step the next node is the smallest among the `k` current heads. Scanning all `k` heads per node is O(N·k).

??? question "Hint 2"
    Keep the heads in a min-heap: O(log k) per node.

??? tip "Approach"
    Push every non-null head. Poll the min, append it, push its `next`. Total O(N log k) for N nodes in all.

    Alternative: divide and conquer, merging pairs of lists like merge sort; also O(N log k) and O(1) extra space. Mention both.

??? success "Java solution · O(N log k) time · O(k) space"
    ```java title="MergeKLists.java"
    class Solution {
        public ListNode mergeKLists(ListNode[] lists) {
            PriorityQueue<ListNode> pq = new PriorityQueue<>((x, y) -> Integer.compare(x.val, y.val));
            for (ListNode l : lists) if (l != null) pq.offer(l);
            ListNode dummy = new ListNode(0), tail = dummy;
            while (!pq.isEmpty()) {
                ListNode node = pq.poll();
                tail.next = node;
                tail = node;
                if (node.next != null) pq.offer(node.next);
            }
            return dummy.next;
        }
    }
    ```

---

### 9. Reverse Nodes in k-Group

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:reverse-k-group" disabled> Done</label>
[LeetCode 25 ↗](https://leetcode.com/problems/reverse-nodes-in-k-group/) <span class="tag">🔴 Hard</span> <span class="tag">reverse segments</span>
</div>

**Problem.** Reverse the nodes in groups of `k`. A last group shorter than `k` stays as is.

**Example.** `1→2→3→4→5, k = 2` → `2→1→4→3→5`

??? question "Hint 1"
    Before reversing a group, check that `k` nodes actually remain.

??? question "Hint 2"
    Keep `groupPrev` (the node before the group). Reverse exactly `k` nodes, then reconnect: `groupPrev.next` becomes the new group head, and the old group head becomes the new `groupPrev`.

??? tip "Approach"
    Reversing a segment whose `prev` starts as the node *after* the segment connects the tail automatically. Walk through `k = 2` on paper once.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="ReverseKGroup.java"
    class Solution {
        public ListNode reverseKGroup(ListNode head, int k) {
            ListNode dummy = new ListNode(0, head), groupPrev = dummy;
            while (true) {
                ListNode kth = groupPrev;
                for (int i = 0; i < k && kth != null; i++) kth = kth.next;
                if (kth == null) break;                         // fewer than k left
                ListNode groupNext = kth.next;
                ListNode prev = groupNext, cur = groupPrev.next;
                while (cur != groupNext) {                      // reverse the group
                    ListNode nx = cur.next; cur.next = prev; prev = cur; cur = nx;
                }
                ListNode oldHead = groupPrev.next;
                groupPrev.next = kth;                           // kth is the new group head
                groupPrev = oldHead;                            // old head is now the group tail
            }
            return dummy.next;
        }
    }
    ```

---

**Next:** [8 · Trees](08-trees.md)

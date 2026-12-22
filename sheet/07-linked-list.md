# 7 · Linked Lists

Linked list problems test pointer discipline more than cleverness. Three tools solve nearly all of them: a **dummy head** (no special case for the first node), **fast/slow pointers** (middle, cycles, k-th from end), and **in-place reversal**.

!!! quip "Commentary"
    Linked lists exist mainly so interviewers can watch you draw boxes and arrows with tremendous concentration.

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

!!! quip "Meanwhile"
    Lost a `next` pointer? It's not gone, it's just... unreachable. Like that one friend from college.

## Round 2: more practice

The problems above are the core. These widen your coverage: more variants of the same patterns, and more company favorites. Do them after the core set, or when a company you're targeting asks them often (see the [Company Question Bank](company-bank.md)).

### 10. Middle of the Linked List

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:middle-of-list" disabled> Done</label>
[LeetCode 876 ↗](https://leetcode.com/problems/middle-of-the-linked-list/) <span class="tag">🟢 Easy</span> <span class="tag">slow / fast pointers</span>
</div>

**Problem.** Return the middle node. With two middles, return the second.

**Example.** `1→2→3→4→5` → node `3` · `1→2→3→4→5→6` → node `4`

??? question "Hint 1"
    Can you find the middle in one pass without counting?

??? question "Hint 2"
    `fast` moves 2 steps for every 1 step of `slow`. When `fast` reaches the end, `slow` is in the middle.

??? tip "Approach"
    `while (fast != null && fast.next != null)`. This loop condition returns the *second* middle. For the *first* middle (what [Reorder List](#5-reorder-list) and [Palindrome](#11-palindrome-linked-list) need), use `fast.next != null && fast.next.next != null`.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="MiddleOfList.java"
    class Solution {
        public ListNode middleNode(ListNode head) {
            ListNode slow = head, fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            return slow;
        }
    }
    ```

---

### 11. Palindrome Linked List

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:palindrome-list" disabled> Done</label>
[LeetCode 234 ↗](https://leetcode.com/problems/palindrome-linked-list/) <span class="tag">🟢 Easy</span> <span class="tag">middle + reverse</span>
</div>

**Problem.** Is the list a palindrome? Aim for O(1) extra space.

**Example.** `1→2→2→1` → `true` · `1→2` → `false`

??? question "Hint 1"
    Copying to an array is O(n) space. How else could you read the second half backwards?

??? question "Hint 2"
    Find the middle, reverse the second half, then compare the two halves node by node.

??? tip "Approach"
    This combines the three basic list moves: find the middle, reverse, walk two lists together. Mention that a polite implementation reverses the second half back afterwards to restore the input.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="PalindromeLinkedList.java"
    class Solution {
        public boolean isPalindrome(ListNode head) {
            ListNode slow = head, fast = head;
            while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
            ListNode prev = null;                        // reverse second half
            while (slow != null) { ListNode nx = slow.next; slow.next = prev; prev = slow; slow = nx; }
            for (ListNode a = head, b = prev; b != null; a = a.next, b = b.next)
                if (a.val != b.val) return false;
            return true;
        }
    }
    ```

---

### 12. Intersection of Two Linked Lists

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:intersection-two-lists" disabled> Done</label>
[LeetCode 160 ↗](https://leetcode.com/problems/intersection-of-two-linked-lists/) <span class="tag">🟢 Easy</span> <span class="tag">switch heads</span>
</div>

**Problem.** Return the node where two singly linked lists merge, or `null`. O(1) space.

**Example.** `A: 4→1→8→4→5`, `B: 5→6→1→8→4→5` sharing the `8→4→5` tail → node `8`

??? question "Hint 1"
    If both lists had the same length before the merge point, walking them in step would meet at the merge.

??? question "Hint 2"
    Equalize the lengths without counting: when a pointer hits the end, jump it to the **other** list's head.

??? tip "Approach"
    Pointer `a` travels `lenA + lenB`, and `b` travels `lenB + lenA`, so they line up. They meet at the intersection or both become `null` at the same moment. Elegant, and interviewers love it, but explain *why* it works.

??? success "Java solution · O(m + n) time · O(1) space"
    ```java title="IntersectionTwoLists.java"
    class Solution {
        public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
            ListNode a = headA, b = headB;
            while (a != b) {
                a = a == null ? headB : a.next;
                b = b == null ? headA : b.next;
            }
            return a;
        }
    }
    ```

---

### 13. Linked List Cycle II

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:cycle-ii" disabled> Done</label>
[LeetCode 142 ↗](https://leetcode.com/problems/linked-list-cycle-ii/) <span class="tag">🟡 Medium</span> <span class="tag">Floyd: find cycle start</span>
</div>

**Problem.** Return the node where the cycle begins, or `null`. O(1) space.

**Example.** `3→2→0→-4→(back to 2)` → node `2`

??? question "Hint 1"
    First detect the cycle with slow/fast ([Linked List Cycle](#3-linked-list-cycle)). Then what?

??? question "Hint 2"
    Once they meet, put one pointer back at the head. Move both one step at a time; they meet at the cycle's start.

??? tip "Approach"
    The proof: let `a` = head-to-start distance, `b` = start-to-meeting distance, `c` = cycle length. Fast travelled twice as far as slow: `2(a + b) = a + b + kc`, so `a = kc − b`. Walking `a` steps from the meeting point lands exactly on the start. Be ready to explain that.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="LinkedListCycleII.java"
    class Solution {
        public ListNode detectCycle(ListNode head) {
            ListNode slow = head, fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if (slow == fast) {
                    for (ListNode p = head; ; p = p.next, slow = slow.next)
                        if (p == slow) return p;
                }
            }
            return null;
        }
    }
    ```

---

### 14. Rotate List

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:rotate-list" disabled> Done</label>
[LeetCode 61 ↗](https://leetcode.com/problems/rotate-list/) <span class="tag">🟡 Medium</span> <span class="tag">close into a ring, then cut</span>
</div>

**Problem.** Rotate the list to the right by `k` places.

**Example.** `1→2→3→4→5, k = 2` → `4→5→1→2→3`

??? question "Hint 1"
    `k` can be huge. What's the effective rotation?

??? question "Hint 2"
    Find the length and the tail. Link the tail to the head (a ring), then cut after node `len − k % len`.

??? tip "Approach"
    Making a ring turns the rotation into "pick where to break". The new head is the node after the cut. Handle an empty list and `k % len == 0` first.

??? success "Java solution · O(n) time · O(1) space"
    ```java title="RotateList.java"
    class Solution {
        public ListNode rotateRight(ListNode head, int k) {
            if (head == null || head.next == null) return head;
            int len = 1;
            ListNode tail = head;
            while (tail.next != null) { tail = tail.next; len++; }
            k %= len;
            if (k == 0) return head;
            tail.next = head;                            // make a ring
            ListNode newTail = head;
            for (int i = 0; i < len - k - 1; i++) newTail = newTail.next;
            ListNode newHead = newTail.next;
            newTail.next = null;
            return newHead;
        }
    }
    ```

---

### 15. Sort List

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ll:sort-list" disabled> Done</label>
[LeetCode 148 ↗](https://leetcode.com/problems/sort-list/) <span class="tag">🟡 Medium</span> <span class="tag">merge sort on a list</span>
</div>

**Problem.** Sort a linked list in O(n log n) time.

**Example.** `4→2→1→3` → `1→2→3→4`

??? question "Hint 1"
    Which O(n log n) sort doesn't need random access?

??? question "Hint 2"
    Merge sort. Split at the middle (slow/fast), sort both halves recursively, then [merge two sorted lists](#2-merge-two-sorted-lists).

??? tip "Approach"
    Split with the *first-middle* version of slow/fast so a 2-node list actually splits. The recursion uses O(log n) stack. A bottom-up merge sort gets O(1) space, which makes a good follow-up answer.

??? success "Java solution · O(n log n) time"
    ```java title="SortList.java"
    class Solution {
        public ListNode sortList(ListNode head) {
            if (head == null || head.next == null) return head;
            ListNode slow = head, fast = head.next;
            while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
            ListNode right = slow.next;
            slow.next = null;
            return merge(sortList(head), sortList(right));
        }
        private ListNode merge(ListNode a, ListNode b) {
            ListNode dummy = new ListNode(0), t = dummy;
            while (a != null && b != null) {
                if (a.val <= b.val) { t.next = a; a = a.next; } else { t.next = b; b = b.next; }
                t = t.next;
            }
            t.next = a != null ? a : b;
            return dummy.next;
        }
    }
    ```

!!! quip "Before you go"
    Linked lists in production: rare. Linked lists in interviews: relentless. Life isn't fair, but at least you have a dummy head.

---

**Next:** [8 · Trees](08-trees.md)

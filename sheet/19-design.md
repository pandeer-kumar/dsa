# 19 · Design & Practical Builds

"Implement a class with these methods" problems. They're common at every company and are **the main format** at Stripe, OpenAI, Anthropic and many startups, often as a multi-level problem where each level adds requirements to your own code. You're graded on correctness *and* on how easily your code absorbs the next requirement.

!!! quip "Commentary"
    Design problems: build an LRU cache, a hit counter and an in-memory database before lunch, and get paid for none of them.

Theory and templates: [Design pattern](../patterns/design.md) · [Company Guide](../playbook/companies.md)

<span data-sheet-page></span>

!!! focus "How to work a design problem"
    1. **Restate the API** and ask about edge cases (missing keys, duplicates, capacity 0, time going backwards).
    2. **Pick the data structures per operation:** write each method's required complexity, then choose maps/lists/heaps that meet all of them together.
    3. **Write small private helpers** so the next level only touches one place.
    4. **Test as you go:** a quick `main` with the examples, then edge cases.

---

### 1. LRU Cache

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:lru-cache" disabled> Done</label>
[LeetCode 146 ↗](https://leetcode.com/problems/lru-cache/) <span class="tag">🟡 Medium</span> <span class="tag">HashMap + doubly linked list</span> <span class="tag">top-asked</span>
</div>

**Problem.** `get(key)` and `put(key, value)` in O(1). When over capacity, evict the **least recently used** key. Both operations count as a use.

??? question "Hint 1"
    O(1) lookup needs a hash map. O(1) "move to most-recent" and "remove least-recent" need a list where you can unlink any node, i.e. a doubly linked list.

??? question "Hint 2"
    Map `key → node`. Keep sentinel `head` and `tail` nodes so insert/remove never hit null cases. Most recent goes right after `head`; evict from right before `tail`.

??? tip "Approach"
    Write `remove(node)` and `addFront(node)` first; `get` and `put` are just combinations of them. Mention that `LinkedHashMap(cap, 0.75f, true)` with `removeEldestEntry` does this in Java, but interviewers want the hand-built version.

    **Follow-ups:** thread safety (a lock, or striped locks per shard); TTL per entry; "LFU instead" (problem 2).

??? success "Java solution · O(1) per operation"
    ```java title="LRUCache.java"
    class LRUCache {
        private static class Node { int key, val; Node prev, next; Node(int k, int v) { key = k; val = v; } }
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
                remove(lru);
                map.remove(lru.key);
            }
            n = new Node(key, value);
            map.put(key, n);
            addFront(n);
        }
        private void remove(Node n) { n.prev.next = n.next; n.next.prev = n.prev; }
        private void addFront(Node n) { n.next = head.next; n.prev = head; head.next.prev = n; head.next = n; }
    }
    ```

---

### 2. LFU Cache

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:lfu-cache" disabled> Done</label>
[LeetCode 460 ↗](https://leetcode.com/problems/lfu-cache/) <span class="tag">🔴 Hard</span> <span class="tag">frequency buckets of LRU lists</span>
</div>

**Problem.** Evict the **least frequently used** key; break ties by least recently used. `get` and `put` in O(1).

??? question "Hint 1"
    Group keys by their use count. Within one count, you need LRU order, which is problem 1's list again.

??? question "Hint 2"
    `Map<count, LinkedHashSet<key>>` keeps insertion order per bucket. Track `minFreq`: it resets to 1 on every new insert, and increases only when its bucket empties during a touch.

??? tip "Approach"
    `touch(key)`: move the key from bucket `f` to bucket `f + 1`; if bucket `f` was the min and is now empty, `minFreq++`. Evict: the first key in bucket `minFreq`.

??? success "Java solution · O(1) per operation"
    ```java title="LFUCache.java"
    class LFUCache {
        private final int capacity;
        private int minFreq = 0;
        private final Map<Integer, Integer> vals = new HashMap<>(), freq = new HashMap<>();
        private final Map<Integer, LinkedHashSet<Integer>> buckets = new HashMap<>();

        public LFUCache(int capacity) { this.capacity = capacity; }

        public int get(int key) {
            if (!vals.containsKey(key)) return -1;
            touch(key);
            return vals.get(key);
        }
        public void put(int key, int value) {
            if (capacity == 0) return;
            if (vals.containsKey(key)) { vals.put(key, value); touch(key); return; }
            if (vals.size() == capacity) {
                LinkedHashSet<Integer> b = buckets.get(minFreq);
                int evict = b.iterator().next();
                b.remove(evict);
                vals.remove(evict); freq.remove(evict);
            }
            vals.put(key, value);
            freq.put(key, 1);
            buckets.computeIfAbsent(1, f -> new LinkedHashSet<>()).add(key);
            minFreq = 1;
        }
        private void touch(int key) {
            int f = freq.get(key);
            freq.put(key, f + 1);
            LinkedHashSet<Integer> b = buckets.get(f);
            b.remove(key);
            if (b.isEmpty() && f == minFreq) minFreq++;
            buckets.computeIfAbsent(f + 1, x -> new LinkedHashSet<>()).add(key);
        }
    }
    ```

---

### 3. Insert Delete GetRandom O(1)

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:randomized-set" disabled> Done</label>
[LeetCode 380 ↗](https://leetcode.com/problems/insert-delete-getrandom-o1/) <span class="tag">🟡 Medium</span> <span class="tag">array + index map, swap-remove</span>
</div>

**Problem.** A set with `insert`, `remove`, and `getRandom` (uniform), all average O(1).

??? question "Hint 1"
    Uniform random needs an **array** (pick a random index). O(1) membership needs a **map**.

??? question "Hint 2"
    Removing from the middle of an array is O(n), unless you swap the element with the last one and remove the last.

??? tip "Approach"
    `List<Integer> vals` + `Map<value, index>`. Remove: move the last value into the removed slot, update its index in the map, then delete the last slot. Order doesn't matter in a set, so the swap is allowed.

??? success "Java solution · O(1) average per operation"
    ```java title="RandomizedSet.java"
    class RandomizedSet {
        private final List<Integer> vals = new ArrayList<>();
        private final Map<Integer, Integer> index = new HashMap<>();
        private final Random rng = new Random();

        public boolean insert(int val) {
            if (index.containsKey(val)) return false;
            index.put(val, vals.size());
            vals.add(val);
            return true;
        }
        public boolean remove(int val) {
            Integer i = index.remove(val);
            if (i == null) return false;
            int last = vals.remove(vals.size() - 1);
            if (i < vals.size()) { vals.set(i, last); index.put(last, i); }   // fill the hole
            return true;
        }
        public int getRandom() { return vals.get(rng.nextInt(vals.size())); }
    }
    ```

---

### 4. Design Hit Counter

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:hit-counter" disabled> Done</label>
[LeetCode 362 ↗](https://leetcode.com/problems/design-hit-counter/) <span class="tag">🟡 Medium</span> <span class="tag">circular buckets</span>
</div>

**Problem.** `hit(timestamp)` and `getHits(timestamp)` = hits in the past 300 seconds (`(t - 300, t]`). Timestamps are in seconds and non-decreasing. (Premium.)

??? question "Hint 1"
    A queue of timestamps works, but memory grows with traffic.

??? question "Hint 2"
    Use 300 buckets indexed by `t % 300`, each storing which second it currently holds and its count. A bucket holding an old second is reset on reuse.

??? tip "Approach"
    Fixed memory regardless of traffic: the follow-up interviewers want ("what if there are millions of hits per second?"). For concurrency, mention per-bucket atomics or a lock. This is the core of a sliding-window rate limiter.

??? success "Java solution · O(1) hit · O(300) getHits"
    ```java title="HitCounter.java"
    class HitCounter {
        private static final int WINDOW = 300;
        private final int[] times = new int[WINDOW], counts = new int[WINDOW];

        public void hit(int timestamp) {
            int i = timestamp % WINDOW;
            if (times[i] != timestamp) { times[i] = timestamp; counts[i] = 0; }   // reuse stale bucket
            counts[i]++;
        }
        public int getHits(int timestamp) {
            int total = 0;
            for (int i = 0; i < WINDOW; i++)
                if (timestamp - times[i] < WINDOW) total += counts[i];
            return total;
        }
    }
    ```

---

### 5. Snapshot Array

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:snapshot-array" disabled> Done</label>
[LeetCode 1146 ↗](https://leetcode.com/problems/snapshot-array/) <span class="tag">🟡 Medium</span> <span class="tag">per-index history + floor lookup</span>
</div>

**Problem.** `set(index, val)`, `snap()` → returns snap id, `get(index, snapId)` → value at that snapshot. Many snaps, few changes.

??? question "Hint 1"
    Copying the array on each snap costs O(n) per snap. Only store **changes**.

??? question "Hint 2"
    Per index, a `TreeMap<snapId, value>` of changes. `get` = `floorEntry(snapId)`.

??? tip "Approach"
    Same "versioned value + floor query" idea as Time Based Key-Value Store. This is how real systems implement snapshots and MVCC.

??? success "Java solution · O(log s) per operation"
    ```java title="SnapshotArray.java"
    class SnapshotArray {
        private final TreeMap<Integer, Integer>[] history;
        private int snapId = 0;

        @SuppressWarnings("unchecked")
        public SnapshotArray(int length) {
            history = new TreeMap[length];
            for (int i = 0; i < length; i++) { history[i] = new TreeMap<>(); history[i].put(0, 0); }
        }
        public void set(int index, int val) { history[index].put(snapId, val); }
        public int snap() { return snapId++; }
        public int get(int index, int snapId) { return history[index].floorEntry(snapId).getValue(); }
    }
    ```

---

### 6. Flatten Nested List Iterator

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:nested-iterator" disabled> Done</label>
[LeetCode 341 ↗](https://leetcode.com/problems/flatten-nested-list-iterator/) <span class="tag">🟡 Medium</span> <span class="tag">lazy iterator with a stack</span>
</div>

**Problem.** Iterate over all integers in a nested list like `[[1,1],2,[1,1]]` with `next()` and `hasNext()`.

??? question "Hint 1"
    Flattening everything up front is easy, but uses O(n) memory and does all the work before the first `next()`.

??? question "Hint 2"
    Lazy version: a stack of iterators. `hasNext()` does the work: peek into the top iterator until it finds an integer, pushing nested lists' iterators and popping exhausted ones.

??? tip "Approach"
    Iterator problems are popular in practical rounds (OpenAI-style "build an iterator over X"). The rule: `hasNext()` must be idempotent (calling it twice doesn't skip anything), so buffer the next value.

??? success "Java solution · O(1) amortized per element"
    ```java title="NestedIterator.java"
    class NestedIterator implements Iterator<Integer> {
        private final Deque<Iterator<NestedInteger>> stack = new ArrayDeque<>();
        private Integer nextVal;

        public NestedIterator(List<NestedInteger> nestedList) { stack.push(nestedList.iterator()); }

        @Override public Integer next() {
            if (!hasNext()) throw new NoSuchElementException();
            Integer v = nextVal;
            nextVal = null;
            return v;
        }
        @Override public boolean hasNext() {
            while (nextVal == null && !stack.isEmpty()) {
                Iterator<NestedInteger> top = stack.peek();
                if (!top.hasNext()) { stack.pop(); continue; }
                NestedInteger ni = top.next();
                if (ni.isInteger()) nextVal = ni.getInteger();
                else stack.push(ni.getList().iterator());
            }
            return nextVal != null;
        }
    }
    ```

---

### 7. In-Memory Database (progressive, 4 levels)

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:in-memory-db" disabled> Done</label>
<span class="tag">🔴 Practical build</span> <span class="tag">multi-level OA format</span> <span class="tag">AI-lab style</span>
</div>

This is the **multi-level online assessment** shape that candidates commonly report for AI labs and fintech: one system, four levels, ~90 minutes, and every level's tests must pass before the next unlocks. The exact spec varies; this version covers the features people report most often. **Time yourself: 15 / 20 / 25 / 25 minutes per level.**

**Level 1 – records.** A record is a `key` holding `field → value` pairs (all strings).

- `set(ts, key, field, value)` – insert or overwrite.
- `get(ts, key, field)` → value, or `null`.
- `delete(ts, key, field)` → `true` if the field existed.

**Level 2 – scans.**

- `scan(ts, key)` → the key's fields as `"field(value)"`, sorted by field name.
- `scanByPrefix(ts, key, prefix)` → the same, only fields starting with `prefix`.

**Level 3 – TTL.**

- `setWithTtl(ts, key, field, value, ttl)` – the field exists during `[ts, ts + ttl)`.
- Every read and delete must ignore expired fields.

**Level 4 – backup & restore.**

- `backup(ts)` → saves the database; returns how many keys have at least one live field.
- `restore(ts, tsToRestore)` – restore the latest backup taken at or before `tsToRestore`. A restored field's **remaining** TTL (at backup time) continues from `ts`.

??? question "Hint 1: design for level 4 from level 1"
    Store each field as a small object `{value, expiresAt}` from the start, even before TTLs exist. Then levels 3 and 4 only add code; they don't rewrite it.

??? question "Hint 2: data structures"
    `Map<String, TreeMap<String, Entry>>`: a `TreeMap` gives the sorted scans for free. Backups: `TreeMap<Long, snapshot>` so restore is a `floorEntry`. In the snapshot, store the **remaining** TTL rather than the absolute expiry.

??? tip "Approach"
    - One private `live(ts, key)` helper returns the key's fields with expired entries removed. Every public method goes through it, so the TTL rule lives in exactly one place.
    - `scan` and `scanByPrefix` share one formatting helper.
    - Backup copies live entries as `{value, remainingTtl}`; restore rebuilds `expiresAt = ts + remaining`.

    What graders look for: no duplicated expiry logic, no level-specific hacks, and clean behavior on missing keys.

??? success "Java solution · O(log n) per point op, O(k) per scan"
    ```java title="InMemoryDB.java"
    class InMemoryDB {
        private static final long FOREVER = Long.MAX_VALUE;
        private record Entry(String value, long expiresAt) {
            boolean alive(long ts) { return ts < expiresAt; }
        }
        private record Saved(String value, long remaining) {}

        private final Map<String, TreeMap<String, Entry>> data = new HashMap<>();
        private final TreeMap<Long, Map<String, Map<String, Saved>>> backups = new TreeMap<>();

        // ---- Level 1 ----
        public void set(long ts, String key, String field, String value) { put(key, field, new Entry(value, FOREVER)); }

        public String get(long ts, String key, String field) {
            Entry e = live(ts, key).get(field);
            return e == null ? null : e.value();
        }
        public boolean delete(long ts, String key, String field) {
            return live(ts, key).remove(field) != null;
        }

        // ---- Level 2 ----
        public List<String> scan(long ts, String key) { return scanByPrefix(ts, key, ""); }

        public List<String> scanByPrefix(long ts, String key, String prefix) {
            List<String> out = new ArrayList<>();
            for (Map.Entry<String, Entry> e : live(ts, key).entrySet())
                if (e.getKey().startsWith(prefix)) out.add(e.getKey() + "(" + e.getValue().value() + ")");
            return out;
        }

        // ---- Level 3 ----
        public void setWithTtl(long ts, String key, String field, String value, long ttl) {
            put(key, field, new Entry(value, ts + ttl));
        }

        // ---- Level 4 ----
        public int backup(long ts) {
            Map<String, Map<String, Saved>> snap = new HashMap<>();
            for (String key : data.keySet()) {
                TreeMap<String, Entry> fields = live(ts, key);
                if (fields.isEmpty()) continue;
                Map<String, Saved> copy = new HashMap<>();
                for (Map.Entry<String, Entry> e : fields.entrySet()) {
                    long exp = e.getValue().expiresAt();
                    copy.put(e.getKey(), new Saved(e.getValue().value(), exp == FOREVER ? FOREVER : exp - ts));
                }
                snap.put(key, copy);
            }
            backups.put(ts, snap);
            return snap.size();
        }
        public void restore(long ts, long tsToRestore) {
            Map.Entry<Long, Map<String, Map<String, Saved>>> b = backups.floorEntry(tsToRestore);
            data.clear();
            if (b == null) return;
            for (var k : b.getValue().entrySet())
                for (var f : k.getValue().entrySet()) {
                    Saved s = f.getValue();
                    put(k.getKey(), f.getKey(), new Entry(s.value(), s.remaining() == FOREVER ? FOREVER : ts + s.remaining()));
                }
        }

        // ---- helpers: the only places that touch the maps directly ----
        private void put(String key, String field, Entry e) {
            data.computeIfAbsent(key, k -> new TreeMap<>()).put(field, e);
        }
        private TreeMap<String, Entry> live(long ts, String key) {
            TreeMap<String, Entry> fields = data.getOrDefault(key, new TreeMap<>());
            fields.values().removeIf(e -> !e.alive(ts));       // lazy expiry
            return fields;
        }
    }
    ```

    **Extensions to practice next (each ~15 min):** `compareAndSet` / `compareAndDelete`; per-key modification history ("value at time t"); "top-N keys by number of fields"; making it thread-safe.


---

!!! quip "Meanwhile"
    An LRU cache evicts things the way you clean your wardrobe: whatever you haven't touched the longest goes first.

## Round 2: more practice

The problems above are the core. These widen your coverage: more variants of the same patterns, and more company favorites. Do them after the core set, or when a company you're targeting asks them often (see the [Company Question Bank](company-bank.md)).

### 8. Design Circular Queue

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:circular-queue" disabled> Done</label>
[LeetCode 622 ↗](https://leetcode.com/problems/design-circular-queue/) <span class="tag">🟡 Medium</span> <span class="tag">ring buffer</span>
</div>

**Problem.** A fixed-capacity FIFO queue with `enQueue`, `deQueue`, `Front`, `Rear`, `isEmpty` and `isFull`, all O(1).

**Example.** `k = 3`: `enQueue(1,2,3)` → true ×3, `enQueue(4)` → false, `Rear()` → 3, `deQueue()` → true, `enQueue(4)` → true, `Rear()` → 4

??? question "Hint 1"
    An array plus a `head` index. Where's the tail?

??? question "Hint 2"
    `tail = (head + size) % k`. Keeping a `size` counter avoids the classic "is it full or empty?" ambiguity when `head == tail`.

??? tip "Approach"
    A ring buffer is the structure behind bounded queues, log buffers and rate-limiter windows. Follow-up: make it thread-safe. A lock with conditions for a blocking queue, or a lock-free single-producer/single-consumer buffer with atomic indices.

??? success "Java solution · O(1) per operation"
    ```java title="MyCircularQueue.java"
    class MyCircularQueue {
        private final int[] a;
        private int head = 0, size = 0;

        public MyCircularQueue(int k) { a = new int[k]; }

        public boolean enQueue(int value) {
            if (isFull()) return false;
            a[(head + size) % a.length] = value;
            size++;
            return true;
        }
        public boolean deQueue() {
            if (isEmpty()) return false;
            head = (head + 1) % a.length;
            size--;
            return true;
        }
        public int Front() { return isEmpty() ? -1 : a[head]; }
        public int Rear() { return isEmpty() ? -1 : a[(head + size - 1) % a.length]; }
        public boolean isEmpty() { return size == 0; }
        public boolean isFull() { return size == a.length; }
    }
    ```

---

### 9. Logger Rate Limiter

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:logger-rate-limiter" disabled> Done</label>
[LeetCode 359 ↗](https://leetcode.com/problems/logger-rate-limiter/) <span class="tag">🟢 Easy</span> <span class="tag">last-allowed timestamp</span>
</div>

**Problem.** `shouldPrintMessage(timestamp, message)` returns true if the same message wasn't printed in the last 10 seconds. Timestamps don't decrease.

**Example.** `(1,"foo")` → true, `(2,"bar")` → true, `(3,"foo")` → false, `(11,"foo")` → true

??? question "Hint 1"
    What's the only thing you need to remember per message?

??? question "Hint 2"
    The next time it's allowed: `map[message] = timestamp + 10` when you print it.

??? tip "Approach"
    A HashMap. Follow-ups that turn it into a real design question: memory grows forever (evict old entries with a queue, or keep two buckets and swap every 10 s), many threads (a `ConcurrentHashMap` with `compute`), many servers (a shared store with a TTL, such as Redis `SET NX EX`).

??? success "Java solution · O(1) per call"
    ```java title="Logger.java"
    class Logger {
        private final Map<String, Integer> nextAllowed = new HashMap<>();

        public boolean shouldPrintMessage(int timestamp, String message) {
            if (timestamp < nextAllowed.getOrDefault(message, 0)) return false;
            nextAllowed.put(message, timestamp + 10);
            return true;
        }
    }
    ```

---

### 10. Design Browser History

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:browser-history" disabled> Done</label>
[LeetCode 1472 ↗](https://leetcode.com/problems/design-browser-history/) <span class="tag">🟡 Medium</span> <span class="tag">array + cursor + logical end</span>
</div>

**Problem.** `visit(url)` clears forward history. `back(steps)` and `forward(steps)` move as far as possible and return the current URL.

**Example.** `homepage "a"`, `visit b, visit c`, `back(1)` → `"b"`, `visit d`, `forward(1)` → `"d"` (the forward history to c was cleared)

??? question "Hint 1"
    Two stacks work. Can one list do it with O(1) per operation?

??? question "Hint 2"
    A list, a `cur` index and an `end` index (the last valid page). `visit` overwrites at `cur + 1` and sets `end = cur`.

??? tip "Approach"
    Don't physically delete the forward history; just move `end`. `back` = `cur = max(0, cur − steps)`, `forward` = `cur = min(end, cur + steps)`. All O(1).

??? success "Java solution · O(1) per operation"
    ```java title="BrowserHistory.java"
    class BrowserHistory {
        private final List<String> pages = new ArrayList<>();
        private int cur = 0, end = 0;

        public BrowserHistory(String homepage) { pages.add(homepage); }

        public void visit(String url) {
            cur++;
            if (cur < pages.size()) pages.set(cur, url); else pages.add(url);
            end = cur;
        }
        public String back(int steps) { cur = Math.max(0, cur - steps); return pages.get(cur); }
        public String forward(int steps) { cur = Math.min(end, cur + steps); return pages.get(cur); }
    }
    ```

---

### 11. Design Underground System

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:underground-system" disabled> Done</label>
[LeetCode 1396 ↗](https://leetcode.com/problems/design-underground-system/) <span class="tag">🟡 Medium</span> <span class="tag">two maps</span> <span class="tag">Bloomberg / Amazon favorite</span>
</div>

**Problem.** `checkIn(id, station, t)`, `checkOut(id, station, t)` and `getAverageTime(start, end)`: the average trip time between two stations over all completed trips.

**Example.** Trips A→B taking 10 and 14 → `getAverageTime("A","B")` = `12.0`

??? question "Hint 1"
    What do you need to remember between a check-in and a check-out?

??? question "Hint 2"
    `checkIns[id] = (station, t)`, and per route `"start->end"`, a running `(totalTime, count)`.

??? tip "Approach"
    Store running sums, not trip lists, so the average is O(1) and memory is per route, not per trip. Use a separator that can't appear in station names, or a record key. Follow-ups: median instead of average (keep a sorted structure per route), and a sliding time window.

??? success "Java solution · O(1) per operation"
    ```java title="UndergroundSystem.java"
    class UndergroundSystem {
        private record CheckIn(String station, int t) {}
        private final Map<Integer, CheckIn> open = new HashMap<>();
        private final Map<String, long[]> stats = new HashMap<>();   // route -> {total, count}

        public void checkIn(int id, String stationName, int t) { open.put(id, new CheckIn(stationName, t)); }

        public void checkOut(int id, String stationName, int t) {
            CheckIn in = open.remove(id);
            long[] s = stats.computeIfAbsent(in.station() + "->" + stationName, k -> new long[2]);
            s[0] += t - in.t();
            s[1]++;
        }

        public double getAverageTime(String startStation, String endStation) {
            long[] s = stats.get(startStation + "->" + endStation);
            return (double) s[0] / s[1];
        }
    }
    ```

---

### 12. Design Tic-Tac-Toe

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:tic-tac-toe" disabled> Done</label>
[LeetCode 348 ↗](https://leetcode.com/problems/design-tic-tac-toe/) <span class="tag">🟡 Medium</span> <span class="tag">running line sums</span> <span class="tag">Microsoft favorite</span>
</div>

**Problem.** An `n × n` board. `move(row, col, player)` returns the winner (1 or 2) if this move completes a row, column or diagonal, else 0. Aim for O(1) per move.

**Example.** `n = 3`: player 1 fills `(0,0), (1,1), (2,2)` → the third move returns `1`

??? question "Hint 1"
    Scanning the row, column and diagonals is O(n) per move. Can you keep counts instead?

??? question "Hint 2"
    Player 1 adds +1 and player 2 adds −1 to `rows[r]`, `cols[c]`, `diag` (if `r == c`) and `anti` (if `r + c == n − 1`). A line wins when `|sum| == n`.

??? tip "Approach"
    The ±1 trick means one array per line type covers both players. O(n) memory instead of O(n²). It assumes valid moves. Mention you'd validate (in bounds, cell empty, game not over) in production code: Microsoft-style OO rounds look for that.

??? success "Java solution · O(1) per move"
    ```java title="TicTacToe.java"
    class TicTacToe {
        private final int n;
        private final int[] rows, cols;
        private int diag, anti;

        public TicTacToe(int n) { this.n = n; rows = new int[n]; cols = new int[n]; }

        public int move(int row, int col, int player) {
            int d = player == 1 ? 1 : -1;
            rows[row] += d; cols[col] += d;
            if (row == col) diag += d;
            if (row + col == n - 1) anti += d;
            if (Math.abs(rows[row]) == n || Math.abs(cols[col]) == n || Math.abs(diag) == n || Math.abs(anti) == n)
                return player;
            return 0;
        }
    }
    ```

---

### 13. Design Twitter

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:design-twitter" disabled> Done</label>
[LeetCode 355 ↗](https://leetcode.com/problems/design-twitter/) <span class="tag">🟡 Medium</span> <span class="tag">k-way merge of feeds</span>
</div>

**Problem.** `postTweet(user, tweetId)`, `getNewsFeed(user)` (the 10 most recent tweets from the user and everyone they follow), `follow` and `unfollow`.

**Example.** user 1 posts 5; 1 follows 2; 2 posts 6 → `getNewsFeed(1)` = `[6,5]`

??? question "Hint 1"
    Give every tweet a global, increasing timestamp. Each user's own tweets are then already sorted.

??? question "Hint 2"
    The feed is a **merge of k sorted lists** (the user's and each followee's). Use a max-heap and stop after 10.

??? tip "Approach"
    Each user's tweets go in a list, newest at the end. The heap holds one pointer per list: O(F + 10 log F) per feed request. The system-design follow-up: this is "fan-out on read". Talk about fan-out on write (precomputed feeds) and the hybrid used for celebrity accounts.

??? success "Java solution · O(F + 10 log F) per feed"
    ```java title="Twitter.java"
    class Twitter {
        private int clock = 0;
        private final Map<Integer, List<int[]>> tweets = new HashMap<>();   // user -> {time, id}
        private final Map<Integer, Set<Integer>> follows = new HashMap<>();

        public void postTweet(int userId, int tweetId) {
            tweets.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[]{clock++, tweetId});
        }

        public List<Integer> getNewsFeed(int userId) {
            Set<Integer> users = new HashSet<>(follows.getOrDefault(userId, Set.of()));
            users.add(userId);
            PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> b[0] - a[0]);   // {time, id, user, index}
            for (int u : users) {
                List<int[]> t = tweets.get(u);
                if (t != null && !t.isEmpty()) {
                    int i = t.size() - 1;
                    heap.add(new int[]{t.get(i)[0], t.get(i)[1], u, i});
                }
            }
            List<Integer> feed = new ArrayList<>();
            while (!heap.isEmpty() && feed.size() < 10) {
                int[] top = heap.poll();
                feed.add(top[1]);
                if (top[3] > 0) {
                    int[] prev = tweets.get(top[2]).get(top[3] - 1);
                    heap.add(new int[]{prev[0], prev[1], top[2], top[3] - 1});
                }
            }
            return feed;
        }

        public void follow(int followerId, int followeeId) {
            if (followerId != followeeId) follows.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
        }

        public void unfollow(int followerId, int followeeId) {
            Set<Integer> s = follows.get(followerId);
            if (s != null) s.remove(followeeId);
        }
    }
    ```

---

### 14. Design In-Memory File System

<div class="sheet-meta" markdown>
<label><input type="checkbox" class="sheet-done" data-id="ds:in-memory-file-system" disabled> Done</label>
[LeetCode 588 ↗](https://leetcode.com/problems/design-in-memory-file-system/) <span class="tag">🔴 Hard</span> <span class="tag">trie of path parts</span> <span class="tag">practical OO</span>
</div>

**Problem.** `ls(path)` (a file's own name, or a directory's sorted entries), `mkdir(path)` (creates parents too), `addContentToFile(path, content)` (creates or appends) and `readContentFromFile(path)`.

**Example.** `mkdir("/a/b/c")`, `addContentToFile("/a/b/c/d","hello")`, `ls("/")` → `["a"]`, `ls("/a/b/c/d")` → `["d"]`, `readContentFromFile("/a/b/c/d")` → `"hello"`

??? question "Hint 1"
    A path is a sequence of names, like the characters of a word. Which structure stores sequences that share prefixes?

??? question "Hint 2"
    A trie whose nodes are directories or files: `TreeMap<String, Node> children` (sorted for `ls`) plus a `StringBuilder content` for files.

??? tip "Approach"
    One helper `walk(path, create)` splits on `/` and descends, creating nodes when asked. Every operation is then 2–3 lines. This is the same skeleton as the multi-level OA builds ([In-Memory Database](#7-in-memory-database-progressive-4-levels)); natural follow-ups are `rm`, `mv`, size totals and permissions.

??? success "Java solution · O(path length + output) per operation"
    ```java title="FileSystem.java"
    class FileSystem {
        private static class Node {
            final TreeMap<String, Node> children = new TreeMap<>();
            StringBuilder content;                       // null for directories
        }
        private final Node root = new Node();

        public List<String> ls(String path) {
            Node n = walk(path, false);
            if (n.content != null) return List.of(path.substring(path.lastIndexOf('/') + 1));
            return new ArrayList<>(n.children.keySet());
        }

        public void mkdir(String path) { walk(path, true); }

        public void addContentToFile(String filePath, String content) {
            Node n = walk(filePath, true);
            if (n.content == null) n.content = new StringBuilder();
            n.content.append(content);
        }

        public String readContentFromFile(String filePath) { return walk(filePath, false).content.toString(); }

        private Node walk(String path, boolean create) {
            Node n = root;
            for (String part : path.split("/")) {
                if (part.isEmpty()) continue;
                Node next = n.children.get(part);
                if (next == null) {
                    if (!create) throw new IllegalArgumentException("no such path: " + path);
                    next = new Node();
                    n.children.put(part, next);
                }
                n = next;
            }
            return n;
        }
    }
    ```

!!! quip "Before you go"
    You've built more systems in this chapter than some startups ship in a year. Add a landing page and raise a seed round.

---

**Next:** [20 · Strings & Parsing](20-strings.md)

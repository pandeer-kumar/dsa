# 19 · Design & Practical Builds

"Implement a class with these methods" problems. They're common at every company and are **the main format** at Stripe, OpenAI, Anthropic and many startups, often as a multi-level problem where each level adds requirements to your own code. You're graded on correctness *and* on how easily your code absorbs the next requirement.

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

**Back to:** [Sheet overview](index.md) · **Then:** [AI-era interviews](../ai/index.md)

# Design & Implementation Problems

"Implement a class that supports these operations efficiently." This is **the most important format for Stripe, OpenAI and Anthropic**, and it shows up regularly at FAANG too. It tests whether you can write **clean, working, extensible** code, not just a clever algorithm.

!!! quip "Commentary"
    The interviewer says "implement a cache" and forty minutes later you're debating doubly linked lists like it's politics.

---

## How these interviews differ

- They're often **multi-part**: you build a basic version, then the interviewer adds requirements (TTL, undo, concurrency, persistence, pagination, ...). **Code that's easy to extend wins.**
- You may run code against tests in a real IDE or CoderPad. **Working code matters more than optimal complexity.**
- Clear naming, small methods, sensible data types and edge-case handling are graded.

## The approach

1. **Clarify the API.** Write out the method signatures and their exact semantics first. Ask: what if the key is missing? Duplicate inserts? What's the expected scale?
2. **Choose the data structures per operation.** Make a small table: operation → needed complexity → structure.
3. **Write the skeleton:** class, fields, method stubs.
4. **Implement the simplest correct version**, then optimize.
5. **Test** by writing a small `main` that exercises the methods, including edge cases.
6. **Anticipate the extension.** Keep the state in a shape that lets you add features (for example, store timestamps even if you don't need them yet).

### Operation → data structure table

| Requirement | Structure |
|---|---|
| O(1) get/put by key | `HashMap` |
| O(1) get + recency order | `HashMap` + doubly linked list (`LinkedHashMap`) |
| O(1) insert/delete/getRandom | `ArrayList` + `HashMap<value, index>` (swap with last on delete) |
| Ordered keys, range queries, floor/ceil | `TreeMap` |
| Get min/max repeatedly | `PriorityQueue` (+ lazy deletion) |
| Versioned values / time travel | `TreeMap<timestamp, value>` per key |
| Frequency buckets (LFU) | `HashMap<key, freq>` + `HashMap<freq, LinkedHashSet<key>>` + `minFreq` |
| Sliding time window counting | `ArrayDeque` of timestamps, or circular buckets |

---

## Classic implementations

### Time-based key-value store

```java
class TimeMap {
    private final Map<String, TreeMap<Integer, String>> store = new HashMap<>();

    public void set(String key, String value, int timestamp) {
        store.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
    }

    public String get(String key, int timestamp) {
        TreeMap<Integer, String> versions = store.get(key);
        if (versions == null) return "";
        Map.Entry<Integer, String> e = versions.floorEntry(timestamp);
        return e == null ? "" : e.getValue();
    }
}
```

### Insert Delete GetRandom O(1)

```java
class RandomizedSet {
    private final List<Integer> vals = new ArrayList<>();
    private final Map<Integer, Integer> idx = new HashMap<>();
    private final Random rnd = new Random();

    public boolean insert(int val) {
        if (idx.containsKey(val)) return false;
        idx.put(val, vals.size());
        vals.add(val);
        return true;
    }

    public boolean remove(int val) {
        Integer i = idx.get(val);
        if (i == null) return false;
        int last = vals.get(vals.size() - 1);
        vals.set(i, last);              // move last into the hole
        idx.put(last, i);
        vals.remove(vals.size() - 1);
        idx.remove(val);
        return true;
    }

    public int getRandom() { return vals.get(rnd.nextInt(vals.size())); }
}
```

### Rate limiter (sliding window log)

```java
class RateLimiter {
    private final int limit;
    private final long windowMs;
    private final Map<String, Deque<Long>> log = new HashMap<>();

    RateLimiter(int limit, long windowMs) { this.limit = limit; this.windowMs = windowMs; }

    public boolean allow(String clientId, long nowMs) {
        Deque<Long> q = log.computeIfAbsent(clientId, k -> new ArrayDeque<>());
        while (!q.isEmpty() && q.peekFirst() <= nowMs - windowMs) q.pollFirst();
        if (q.size() >= limit) return false;
        q.offerLast(nowMs);
        return true;
    }
}
```

Follow-ups to be ready for: memory per client (use a token bucket instead: two numbers per client), thread safety (`ConcurrentHashMap` + per-key locks or `synchronized`), distributed limits (Redis, approximate counters).

```java
// Token bucket: O(1) memory per client
class TokenBucket {
    private final double capacity, refillPerMs;
    private double tokens;
    private long last;

    TokenBucket(double capacity, double refillPerMs, long now) {
        this.capacity = capacity; this.refillPerMs = refillPerMs;
        this.tokens = capacity; this.last = now;
    }

    synchronized boolean allow(long now) {
        tokens = Math.min(capacity, tokens + (now - last) * refillPerMs);
        last = now;
        if (tokens < 1) return false;
        tokens -= 1;
        return true;
    }
}
```

### In-memory key-value store with transactions (a common practical question)

The kind of multi-part problem AI labs and fintech companies like: `set/get/delete`, then `begin/commit/rollback` with **nested** transactions.

```java
class KVStore {
    private final Map<String, String> data = new HashMap<>();
    // each open transaction records the ORIGINAL value of keys it touched (null = absent)
    private final Deque<Map<String, Optional<String>>> txns = new ArrayDeque<>();

    public String get(String key) { return data.get(key); }

    public void set(String key, String value) { record(key); data.put(key, value); }

    public void delete(String key) { record(key); data.remove(key); }

    public void begin() { txns.push(new HashMap<>()); }

    public boolean rollback() {
        if (txns.isEmpty()) return false;
        for (var e : txns.pop().entrySet()) {
            if (e.getValue().isPresent()) data.put(e.getKey(), e.getValue().get());
            else data.remove(e.getKey());
        }
        return true;
    }

    public boolean commit() {
        if (txns.isEmpty()) return false;
        Map<String, Optional<String>> top = txns.pop();
        if (!txns.isEmpty()) {                       // merge undo info into the parent
            Map<String, Optional<String>> parent = txns.peek();
            for (var e : top.entrySet()) parent.putIfAbsent(e.getKey(), e.getValue());
        }
        return true;
    }

    private void record(String key) {
        if (!txns.isEmpty()) txns.peek().putIfAbsent(key, Optional.ofNullable(data.get(key)));
    }
}
```

Possible follow-ups: `count(value)` in O(1) (keep a `Map<value, count>` and update it in `set`/`delete`), TTL per key (store the expiry and check it lazily on `get`), snapshots, persistence.

---

## Practical coding checklist (Stripe-style)

- [ ] Parse input robustly (split lines, trim, handle malformed rows)
- [ ] Model domain objects with small classes or records, not parallel arrays
- [ ] Handle money with `long` cents or `BigDecimal`, **never** `double`
- [ ] Deterministic ordering in output (sort before printing)
- [ ] Write a `main` with test cases and run it often
- [ ] Narrate trade-offs: *"I'll use a TreeMap here so the next part (range queries) stays easy."*

---

## Problem ladder

### 🟡 Core
- [Min Stack](https://leetcode.com/problems/min-stack/)
- [LRU Cache](https://leetcode.com/problems/lru-cache/)
- [Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/)
- [Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/)
- [Design Hit Counter](https://leetcode.com/problems/design-hit-counter/) (premium)
- [Logger Rate Limiter](https://leetcode.com/problems/logger-rate-limiter/) (premium)
- [Design Underground System](https://leetcode.com/problems/design-underground-system/)
- [Snapshot Array](https://leetcode.com/problems/snapshot-array/)
- [Design Browser History](https://leetcode.com/problems/design-browser-history/)
- [Design a Food Rating System](https://leetcode.com/problems/design-a-food-rating-system/)
- [Encode and Decode TinyURL](https://leetcode.com/problems/encode-and-decode-tinyurl/)

### 🔴 Stretch
- [LFU Cache](https://leetcode.com/problems/lfu-cache/)
- [All O'one Data Structure](https://leetcode.com/problems/all-oone-data-structure/)
- [Design In-Memory File System](https://leetcode.com/problems/design-in-memory-file-system/) (premium)
- [Design Search Autocomplete System](https://leetcode.com/problems/design-search-autocomplete-system/) (premium)
- [Stock Price Fluctuation](https://leetcode.com/problems/stock-price-fluctuation/)

### Build-from-scratch exercises (no LeetCode, time yourself at 45 min)
1. In-memory KV store with nested transactions + `count(value)`
2. Rate limiter: fixed window → sliding log → token bucket
3. A bank ledger: accounts, transfers, overdraft rules, transaction history, then scheduled payments
4. A tiny spreadsheet: cells with numbers or formulas (`=A1+B2`), recompute on change, detect cycles (topological sort)
5. An LRU cache with TTL expiry
6. A job scheduler: add jobs with priorities and dependencies, run them in a valid order
7. A text tokenizer / iterator: `next()` and `hasNext()` over nested lists (Flatten Nested List Iterator)

!!! quip "Before you go"
    Almost every design problem ends the same way: a HashMap holding hands with something else. Love is real.

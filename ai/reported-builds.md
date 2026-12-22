# Reported Practical Coding Problems

AI labs and AI-product companies lean on **practical, multi-part coding problems** rather than pure puzzles: build a class, then extend it as new requirements arrive. This page collects the ones candidates report most often in 2025–2026, each with a tested Java solution.

!!! quip "Commentary"
    Practical builds: the requirements arrive in levels like a video game, and the final boss is always "now make it thread-safe".

!!! warning "Candidate-reported"
    These come from third-party trackers and candidate write-ups ([sources](#sources)), not from the companies themselves. The exact wording and levels differ between reports. Practice the **shape** of the problem, not a memorized answer.

**How to use this page:** read the problem and the levels, close the page, and build level 1 in 20 minutes. Then add each level **without rewriting** what you already have. That's exactly what these rounds test. Only then open the solution.

| # | Problem | Reportedly asked at | Core skills |
|---|---|---|---|
| 1 | [Resumable iterator](#1-resumable-iterator) | OpenAI | Iterator protocol, immutable state snapshots, composition |
| 2 | [Spreadsheet with formulas](#2-spreadsheet-with-formulas) | OpenAI | Parsing, dependency graph, cycle detection, update propagation |
| 3 | [Banking system (4 levels)](#3-banking-system-4-levels) | Anthropic (OA), many CodeSignal-style OAs | Extensible class design, scheduled events, history |
| 4 | [Concurrent web crawler](#4-concurrent-web-crawler) | Anthropic | BFS, thread pools, concurrent sets |
| 5 | [Find duplicate files](#5-find-duplicate-files) | Anthropic | Hashing, filtering by size first, scale follow-ups |
| 6 | [Stack samples → trace events](#6-stack-samples-to-trace-events) | Anthropic | Diffing sequences, careful ordering |
| 7 | [Thread-safe rate limiter per key](#7-thread-safe-rate-limiter-per-key) | Anthropic | Sliding window, concurrency, memory bounds |
| 8 | [Task scheduler with dependencies](#8-task-scheduler-with-dependencies) | CodeSignal-style OAs, many companies | Topological sort, event simulation with heaps |

Also asked, and already on this site: [In-Memory Database, 4 levels](../sheet/19-design.md) (Anthropic's most reported), [Time-Based Key-Value Store](../sheet/06-binary-search.md) (OpenAI), [LRU Cache](../sheet/19-design.md), and the [agentic builds](agentic-coding.md) (agent loop, rate limiter with retries, RAG pieces).

---

## 1. Resumable iterator

**Problem.** Build an iterator you can **pause and resume**. `getState()` returns a snapshot. `setState(s)` jumps back to exactly that point, even after more items were consumed. Level 1 runs over a list. Level 2 runs over many "files" (lists of lines), skipping empty files, and the state must cover which file you're in. Level 3 (follow-up) asks for the same over 2D and 3D data.

??? question "Hint"
    The state must be an **immutable value** (a record), never a reference to the live iterator. For level 2, the state is `(fileIndex, lineIndex)`. On `setState`, rebuild the inner iterator for that file and position it.

??? tip "Approach"
    Define one interface `Resumable<T, S>` with `hasNext`, `next`, `getState` and `setState`. The list iterator's state is just an index. The multi-file iterator holds a current file index plus a list iterator for that file. `hasNext()` skips empty or finished files. 2D and 3D data are the same composition, one level deeper. Follow-ups they ask: make the state serializable (records of ints serialize easily), and what if a file changes between pause and resume (store a version or hash in the state and reject a mismatch).

??? success "Java solution"
    ```java title="ResumableIterators.java"
    class ResumableIterators {
        interface Resumable<T, S> extends Iterator<T> {
            S getState();
            void setState(S state);
        }

        /** Level 1: over a list. State = next index to read. */
        static class ListIter<T> implements Resumable<T, Integer> {
            private final List<T> items;
            private int i = 0;
            ListIter(List<T> items) { this.items = items; }
            public boolean hasNext() { return i < items.size(); }
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                return items.get(i++);
            }
            public Integer getState() { return i; }
            public void setState(Integer s) {
                if (s < 0 || s > items.size()) throw new IllegalArgumentException("bad state " + s);
                i = s;
            }
        }

        /** Level 2: over many files. State = (file, line). */
        record Pos(int file, int line) {}

        static class MultiFileIter<T> implements Resumable<T, Pos> {
            private final List<List<T>> files;
            private int file = 0;
            private ListIter<T> cur;
            MultiFileIter(List<List<T>> files) {
                this.files = files;
                cur = files.isEmpty() ? null : new ListIter<>(files.get(0));
            }
            public boolean hasNext() {
                while (cur != null && !cur.hasNext()) {           // skip empty / finished files
                    file++;
                    cur = file < files.size() ? new ListIter<>(files.get(file)) : null;
                }
                return cur != null;
            }
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                return cur.next();
            }
            public Pos getState() { return cur == null ? new Pos(files.size(), 0) : new Pos(file, cur.getState()); }
            public void setState(Pos s) {
                if (s.file() < 0 || s.file() > files.size()) throw new IllegalArgumentException("bad state " + s);
                file = s.file();
                cur = file < files.size() ? new ListIter<>(files.get(file)) : null;
                if (cur != null) cur.setState(s.line());
            }
        }
    }
    ```

---

## 2. Spreadsheet with formulas

**Problem.** `set(cell, raw)` where `raw` is a number (`"5"`) or a formula (`"=A1+B2-3"`, with only `+` and `-` of cell refs and integers). `get(cell)` returns the current value; an empty cell is 0. Level 2: `get` must be **O(1)**, so updates propagate to every cell that depends on the changed one. Level 3: reject a `set` that would create a **cycle**, leaving the sheet unchanged.

??? question "Hint 1"
    Keep two maps: `deps[c]` = the cells `c` reads, and `rdeps[c]` = the cells that read `c`. Propagation walks `rdeps`.

??? question "Hint 2"
    Recompute the affected cells in **topological order**, or a cell might be computed before one of its inputs. For the cycle check: before saving `c`'s new deps, see whether any of them can reach `c` by following `deps`.

??? tip "Approach"
    `set` parses the formula into terms, checks for a cycle with a DFS from each new dependency, swaps the dependency edges, then finds every transitive dependent of `c` with a BFS over `rdeps` and recomputes that set with Kahn's algorithm limited to the set. `get` is a map lookup. That's what an interviewer means by "efficient updates". The naive version (recompute on every `get`) is fine to mention first.

??? success "Java solution"
    ```java title="Spreadsheet.java"
    class Spreadsheet {
        private final Map<String, String> raw = new HashMap<>();
        private final Map<String, List<String[]>> terms = new HashMap<>();   // {sign, token}
        private final Map<String, Set<String>> deps = new HashMap<>(), rdeps = new HashMap<>();
        private final Map<String, Long> value = new HashMap<>();

        public long get(String cell) { return value.getOrDefault(cell, 0L); }

        public void set(String cell, String input) {
            List<String[]> parsed = parse(input);
            Set<String> newDeps = new HashSet<>();
            for (String[] t : parsed) if (isRef(t[1])) newDeps.add(t[1]);
            for (String d : newDeps)
                if (reaches(d, cell, new HashSet<>())) throw new IllegalArgumentException("cycle via " + d);

            for (String d : deps.getOrDefault(cell, Set.of())) rdeps.get(d).remove(cell);
            deps.put(cell, newDeps);
            for (String d : newDeps) rdeps.computeIfAbsent(d, k -> new HashSet<>()).add(cell);
            raw.put(cell, input);
            terms.put(cell, parsed);
            recomputeFrom(cell);
        }

        private static boolean isRef(String tok) { return tok.matches("[A-Z]+[0-9]+"); }

        private static List<String[]> parse(String input) {
            List<String[]> out = new ArrayList<>();
            if (!input.startsWith("=")) { out.add(new String[]{"+", input.trim()}); return out; }
            String s = input.substring(1).replace(" ", "");
            int i = 0; String sign = "+";
            while (i < s.length()) {
                char c = s.charAt(i);
                if (c == '+' || c == '-') { sign = String.valueOf(c); i++; continue; }
                int j = i;
                while (j < s.length() && s.charAt(j) != '+' && s.charAt(j) != '-') j++;
                String tok = s.substring(i, j);
                if (!isRef(tok) && !tok.matches("[0-9]+")) throw new IllegalArgumentException("bad token " + tok);
                out.add(new String[]{sign, tok});
                sign = "+"; i = j;
            }
            return out;
        }

        private boolean reaches(String from, String target, Set<String> seen) {
            if (from.equals(target)) return true;
            if (!seen.add(from)) return false;
            for (String d : deps.getOrDefault(from, Set.of())) if (reaches(d, target, seen)) return true;
            return false;
        }

        private void recomputeFrom(String start) {
            Set<String> affected = new HashSet<>(List.of(start));      // start + all dependents
            Deque<String> q = new ArrayDeque<>(List.of(start));
            while (!q.isEmpty())
                for (String r : rdeps.getOrDefault(q.poll(), Set.of())) if (affected.add(r)) q.add(r);

            Map<String, Integer> indeg = new HashMap<>();               // Kahn inside "affected"
            for (String c : affected) {
                int k = 0;
                for (String d : deps.getOrDefault(c, Set.of())) if (affected.contains(d)) k++;
                indeg.put(c, k);
            }
            Deque<String> ready = new ArrayDeque<>();
            for (var e : indeg.entrySet()) if (e.getValue() == 0) ready.add(e.getKey());
            while (!ready.isEmpty()) {
                String c = ready.poll();
                long v = 0;
                for (String[] t : terms.getOrDefault(c, List.of())) {
                    long x = isRef(t[1]) ? get(t[1]) : Long.parseLong(t[1]);
                    v += t[0].equals("-") ? -x : x;
                }
                value.put(c, v);
                for (String r : rdeps.getOrDefault(c, Set.of()))
                    if (affected.contains(r) && indeg.merge(r, -1, Integer::sum) == 0) ready.add(r);
            }
        }
    }
    ```

---

## 3. Banking system (4 levels)

**Problem.** The CodeSignal-style progressive question that reports tie to Anthropic's online assessment, also common elsewhere. Every operation takes a `timestamp`, and timestamps only increase.

| Level | Operations |
|---|---|
| 1 | `createAccount(ts, id)` → false if it exists · `deposit(ts, id, amount)` → new balance, or empty if no account · `transfer(ts, from, to, amount)` → `from`'s new balance, or empty if either account is missing, they're the same, or funds are short |
| 2 | `topSpenders(ts, n)` → the top `n` accounts by **total outgoing** (transfers out + payments), as `"id(total)"`, ties by id |
| 3 | `schedulePayment(ts, id, amount, delay)` → `"payment1"`, `"payment2"`, … due at `ts + delay` · `cancelPayment(ts, id, paymentId)` → true if it was pending and belongs to `id`. **Before any operation runs**, process every payment due at or before `ts`, in due order (ties: creation order). A payment with insufficient funds is skipped. |
| 4 | `mergeAccounts(ts, id1, id2)`: move `id2`'s balance, outgoing total and pending payments into `id1`, then delete `id2` · `getBalance(ts, id, timeAt)` → the balance at `timeAt`, or empty if the account didn't exist then |

??? question "Hint"
    Put a `processDue(ts)` call at the top of **every** public method from level 3 on. Keep the pending payments in a min-heap by `(due, seq)`. For level 4, keep a `TreeMap<Long, Long>` of balance history per account, and keep deleted accounts' histories with their deletion time.

??? tip "Approach"
    One `Account` object holds balance, outgoing total, history and creation time. Level 2 sorts the accounts with a comparator. Level 3 uses the heap plus a `cancelled` set (lazy deletion). Level 4 re-points `id2`'s pending payments to `id1` and records `id2`'s history plus its end time, so `getBalance` can answer for times before the merge. **What's being tested:** whether level 1 was structured so that levels 2–4 slot in without rewrites.

??? success "Java solution"
    ```java title="BankSystem.java"
    class BankSystem {
        static class Account {
            long balance, outgoing;
            final long created;
            final TreeMap<Long, Long> history = new TreeMap<>();
            Account(long ts) { created = ts; history.put(ts, 0L); }
            void set(long ts, long bal) { balance = bal; history.put(ts, bal); }
        }
        record Payment(String pid, String account, long amount, long due, long seq) {}
        record Closed(long created, long closedAt, TreeMap<Long, Long> history) {}

        private final Map<String, Account> accounts = new HashMap<>();
        private final Map<String, List<Closed>> closed = new HashMap<>();
        private final PriorityQueue<Payment> pending =
            new PriorityQueue<>(Comparator.comparingLong(Payment::due).thenComparingLong(Payment::seq));
        private final Map<String, Payment> byId = new HashMap<>();
        private final Set<String> cancelled = new HashSet<>();
        private long seq = 0;

        // ---------- level 1 ----------
        public boolean createAccount(long ts, String id) {
            processDue(ts);
            if (accounts.containsKey(id)) return false;
            accounts.put(id, new Account(ts));
            return true;
        }

        public Optional<Long> deposit(long ts, String id, long amount) {
            processDue(ts);
            Account a = accounts.get(id);
            if (a == null) return Optional.empty();
            a.set(ts, a.balance + amount);
            return Optional.of(a.balance);
        }

        public Optional<Long> transfer(long ts, String from, String to, long amount) {
            processDue(ts);
            Account a = accounts.get(from), b = accounts.get(to);
            if (a == null || b == null || from.equals(to) || a.balance < amount) return Optional.empty();
            a.set(ts, a.balance - amount);
            a.outgoing += amount;
            b.set(ts, b.balance + amount);
            return Optional.of(a.balance);
        }

        // ---------- level 2 ----------
        public List<String> topSpenders(long ts, int n) {
            processDue(ts);
            return accounts.entrySet().stream()
                .sorted((x, y) -> x.getValue().outgoing != y.getValue().outgoing
                        ? Long.compare(y.getValue().outgoing, x.getValue().outgoing)
                        : x.getKey().compareTo(y.getKey()))
                .limit(n)
                .map(e -> e.getKey() + "(" + e.getValue().outgoing + ")")
                .collect(Collectors.toList());
        }

        // ---------- level 3 ----------
        public Optional<String> schedulePayment(long ts, String id, long amount, long delay) {
            processDue(ts);
            if (!accounts.containsKey(id)) return Optional.empty();
            seq++;
            Payment p = new Payment("payment" + seq, id, amount, ts + delay, seq);
            pending.add(p);
            byId.put(p.pid(), p);
            return Optional.of(p.pid());
        }

        public boolean cancelPayment(long ts, String id, String pid) {
            processDue(ts);
            Payment p = byId.get(pid);
            if (p == null || !p.account().equals(id) || cancelled.contains(pid)) return false;
            cancelled.add(pid);
            byId.remove(pid);
            return true;
        }

        private void processDue(long ts) {
            while (!pending.isEmpty() && pending.peek().due() <= ts) {
                Payment p = pending.poll();
                if (cancelled.remove(p.pid())) continue;
                Payment live = byId.remove(p.pid());                // may have been re-pointed by a merge
                Account a = accounts.get(live.account());
                if (a == null || a.balance < live.amount()) continue;
                a.set(live.due(), a.balance - live.amount());
                a.outgoing += live.amount();
            }
        }

        // ---------- level 4 ----------
        public boolean mergeAccounts(long ts, String id1, String id2) {
            processDue(ts);
            Account a = accounts.get(id1), b = accounts.get(id2);
            if (a == null || b == null || id1.equals(id2)) return false;
            a.set(ts, a.balance + b.balance);
            a.outgoing += b.outgoing;
            for (var e : byId.entrySet())
                if (e.getValue().account().equals(id2)) {
                    Payment p = e.getValue();
                    e.setValue(new Payment(p.pid(), id1, p.amount(), p.due(), p.seq()));
                }
            closed.computeIfAbsent(id2, k -> new ArrayList<>()).add(new Closed(b.created, ts, b.history));
            accounts.remove(id2);
            return true;
        }

        public Optional<Long> getBalance(long ts, String id, long timeAt) {
            processDue(ts);
            Account a = accounts.get(id);
            if (a != null && timeAt >= a.created) return Optional.of(a.history.floorEntry(timeAt).getValue());
            for (Closed c : closed.getOrDefault(id, List.of()))
                if (timeAt >= c.created() && timeAt < c.closedAt())
                    return Optional.of(c.history().floorEntry(timeAt).getValue());
            return Optional.empty();
        }
    }
    ```

---

!!! quip "Meanwhile"
    Spreadsheet engine, done. Banking system, done. At this rate you'll have rebuilt half of enterprise software before the onsite.

## 4. Concurrent web crawler

**Problem.** Given a start URL and an `HtmlParser` whose `getUrls(url)` is slow (a network call), return every URL reachable from the start that has the **same hostname**. Use multiple threads. Each URL is fetched once.

??? question "Hint"
    The single-threaded version is plain BFS with a `seen` set. To parallelize, have **workers do only the slow fetch** and let one coordinator thread own the BFS, so you don't need a fragile "are all the workers idle?" check.

??? tip "Approach"
    Submit `getUrls` calls to a fixed thread pool and keep the `Future`s in a queue. The coordinator takes the oldest future, waits for it, and submits a new fetch for each unseen same-host URL. It stops when no futures are left. `seen` is only touched by the coordinator, but use a concurrent set anyway if workers might touch it in a variant. Follow-ups: politeness (a per-host rate limit), max depth or page count, robots.txt, retries, and a distributed version (a shared frontier queue plus a dedupe store).

??? success "Java solution"
    ```java title="WebCrawler.java"
    class WebCrawler {
        interface HtmlParser { List<String> getUrls(String url); }

        static String host(String url) {
            String s = url.substring(url.indexOf("//") + 2);
            int slash = s.indexOf('/');
            return slash < 0 ? s : s.substring(0, slash);
        }

        static List<String> crawl(String start, HtmlParser parser, int threads) throws Exception {
            String h = host(start);
            Set<String> seen = ConcurrentHashMap.newKeySet();
            seen.add(start);
            ExecutorService pool = Executors.newFixedThreadPool(threads);
            try {
                Deque<Future<List<String>>> inflight = new ArrayDeque<>();
                inflight.add(pool.submit(() -> parser.getUrls(start)));
                while (!inflight.isEmpty()) {
                    for (String u : inflight.poll().get())
                        if (host(u).equals(h) && seen.add(u)) inflight.add(pool.submit(() -> parser.getUrls(u)));
                }
            } finally {
                pool.shutdownNow();
            }
            List<String> out = new ArrayList<>(seen);
            Collections.sort(out);
            return out;
        }
    }
    ```

---

## 5. Find duplicate files

**Problem.** Given a file system, return groups of files with **identical content** (each group sorted, at least 2 files). Then the follow-ups: millions of files, files that are gigabytes each, limited memory.

??? question "Hint"
    Hashing every byte of every file is the slow part. Which cheap property must two duplicates share before you bother hashing them?

??? tip "Approach"
    A three-stage filter: (1) group by **size**, since files of different sizes can't be equal; (2) within a size group, group by a hash of the **first 4 KB**; (3) only then hash the **full content** (SHA-256). Most files drop out at stage 1. Follow-ups: stream the file in chunks rather than loading it whole, byte-compare after a hash match if a collision would be catastrophic, skip symlinks to avoid loops, and parallelize hashing per size group.

??? success "Java solution"
    ```java title="DuplicateFiles.java"
    import java.security.MessageDigest;

    class DuplicateFiles {
        /** files: path -> content. In real life you'd stream from disk. */
        static List<List<String>> find(Map<String, byte[]> files) throws Exception {
            Map<Integer, List<String>> bySize = new HashMap<>();
            for (var e : files.entrySet()) bySize.computeIfAbsent(e.getValue().length, k -> new ArrayList<>()).add(e.getKey());

            List<List<String>> out = new ArrayList<>();
            for (List<String> sameSize : bySize.values()) {
                if (sameSize.size() < 2) continue;
                Map<String, List<String>> byHead = group(sameSize, files, 4096);
                for (List<String> sameHead : byHead.values()) {
                    if (sameHead.size() < 2) continue;
                    for (List<String> same : group(sameHead, files, Integer.MAX_VALUE).values())
                        if (same.size() > 1) { Collections.sort(same); out.add(same); }
                }
            }
            out.sort(Comparator.comparing(g -> g.get(0)));
            return out;
        }

        private static Map<String, List<String>> group(List<String> paths, Map<String, byte[]> files, int limit)
                throws Exception {
            Map<String, List<String>> m = new HashMap<>();
            for (String p : paths) {
                byte[] b = files.get(p);
                MessageDigest md = MessageDigest.getInstance("SHA-256");
                md.update(b, 0, Math.min(limit, b.length));
                m.computeIfAbsent(HexFormat.of().formatHex(md.digest()), k -> new ArrayList<>()).add(p);
            }
            return m;
        }
    }
    ```

---

## 6. Stack samples to trace events

**Problem.** A sampling profiler records the call stack at moments in time: `(timestamp, [main, foo, bar])`, outermost frame first. Convert the samples into **start and end events** for a trace viewer. Between two samples, frames that disappeared have **ended** (innermost first), and new frames have **started** (outermost first). At the end, close everything still open at the last timestamp.

**Example.** Samples `(1, [a, b])`, `(2, [a, c])`, `(3, [a])` → `start a@1, start b@1, end b@2, start c@2, end c@3, end a@3`.

??? question "Hint"
    Compare each stack with the previous one **by position**, not by name: find the length of their common prefix. Recursion (`[f, f]` → `[f]`) breaks a name-based diff.

??? tip "Approach"
    For each sample, compute `k` = the common-prefix length with the previous stack. Emit `end` for the previous stack's frames from the top down to index `k`, then `start` for the new stack's frames from `k` upward. Follow-up asked in reports: **filter noise**, so a call only counts if it appears in at least `N` consecutive samples. Keep a pending start per depth and emit it only once it has survived `N` samples.

??? success "Java solution · O(total frames)"
    ```java title="StackTraceEvents.java"
    class StackTraceEvents {
        record Sample(long ts, List<String> stack) {}
        record Event(String kind, String name, long ts) {
            public String toString() { return kind + " " + name + "@" + ts; }
        }

        static List<Event> convert(List<Sample> samples) {
            List<Event> out = new ArrayList<>();
            List<String> prev = List.of();
            long lastTs = 0;
            for (Sample s : samples) {
                List<String> cur = s.stack();
                int k = 0;
                while (k < prev.size() && k < cur.size() && prev.get(k).equals(cur.get(k))) k++;
                for (int i = prev.size() - 1; i >= k; i--) out.add(new Event("end", prev.get(i), s.ts()));
                for (int i = k; i < cur.size(); i++) out.add(new Event("start", cur.get(i), s.ts()));
                prev = cur;
                lastTs = s.ts();
            }
            for (int i = prev.size() - 1; i >= 0; i--) out.add(new Event("end", prev.get(i), lastTs));
            return out;
        }
    }
    ```

---

## 7. Thread-safe rate limiter per key

**Problem.** `allow(key, nowMs)` returns true if this request is within the limit of `limit` requests per `windowMs` **for that key** (a user or an API key). It must be correct under many threads (one report: 10k requests per second across 100 keys), and memory must stay bounded.

??? question "Hint"
    A **sliding-window log** per key (a deque of timestamps) is exact. Lock **per key**, not globally, so different keys never block each other.

??? tip "Approach"
    `ConcurrentHashMap<String, Deque<Long>>` with `computeIfAbsent`, then `synchronized` on that key's deque. Evict timestamps older than `now − window`, and allow if `size < limit`. Memory per key is at most `limit` entries. Follow-ups: a token bucket uses O(1) memory per key ([Agentic Coding #2](agentic-coding.md)), evict idle keys with a sweeper, and for a distributed limiter use Redis with a Lua script or a sorted set per key.

??? success "Java solution"
    ```java title="KeyedRateLimiter.java"
    class KeyedRateLimiter {
        private final int limit;
        private final long windowMs;
        private final ConcurrentHashMap<String, Deque<Long>> logs = new ConcurrentHashMap<>();

        KeyedRateLimiter(int limit, long windowMs) { this.limit = limit; this.windowMs = windowMs; }

        public boolean allow(String key, long nowMs) {
            Deque<Long> log = logs.computeIfAbsent(key, k -> new ArrayDeque<>());
            synchronized (log) {
                while (!log.isEmpty() && log.peekFirst() <= nowMs - windowMs) log.pollFirst();
                if (log.size() >= limit) return false;
                log.addLast(nowMs);
                return true;
            }
        }
    }
    ```

---

## 8. Task scheduler with dependencies

**Problem.** Tasks have durations and dependencies (a task starts only after all its dependencies finish). Level 1: return a valid order, or report a cycle. Level 2: the earliest finish time with **unlimited** workers. Level 3: the finish time with **`k` workers**; when several tasks are ready, start the lowest id first.

??? question "Hint"
    Level 2 is the **longest path** in a DAG: `finish[t] = duration[t] + max(finish[dep])`, in topological order. Level 3 is an event simulation: a min-heap of running tasks by finish time, plus a ready queue.

??? tip "Approach"
    Kahn's algorithm gives the order and detects a cycle (fewer than `n` tasks processed). For `k` workers: put the ready tasks in a min-heap by id. While workers are free and tasks are ready, start them. Then jump time to the earliest finishing task, finish *every* task ending at that time, and release their dependents. Follow-ups: priorities, retries on failure, and a distributed version with a queue and leases.

??? success "Java solution · O((n + e) log n)"
    ```java title="DependencyScheduler.java"
    class DependencyScheduler {
        /** deps[i] = tasks that must finish before i. Returns a topological order, or empty if there's a cycle. */
        static List<Integer> order(int n, int[][] deps) {
            List<List<Integer>> next = new ArrayList<>();
            int[] indeg = new int[n];
            for (int i = 0; i < n; i++) next.add(new ArrayList<>());
            for (int i = 0; i < n; i++) for (int d : deps[i]) { next.get(d).add(i); indeg[i]++; }
            PriorityQueue<Integer> ready = new PriorityQueue<>();
            for (int i = 0; i < n; i++) if (indeg[i] == 0) ready.add(i);
            List<Integer> out = new ArrayList<>();
            while (!ready.isEmpty()) {
                int t = ready.poll(); out.add(t);
                for (int x : next.get(t)) if (--indeg[x] == 0) ready.add(x);
            }
            return out.size() == n ? out : List.of();
        }

        static long finishUnlimited(int[] dur, int[][] deps) {
            List<Integer> ord = order(dur.length, deps);
            if (ord.isEmpty() && dur.length > 0) throw new IllegalArgumentException("cycle");
            long[] fin = new long[dur.length];
            long best = 0;
            for (int t : ord) {
                long start = 0;
                for (int d : deps[t]) start = Math.max(start, fin[d]);
                fin[t] = start + dur[t];
                best = Math.max(best, fin[t]);
            }
            return best;
        }

        static long finishWithWorkers(int[] dur, int[][] deps, int k) {
            int n = dur.length;
            if (order(n, deps).isEmpty() && n > 0) throw new IllegalArgumentException("cycle");
            List<List<Integer>> next = new ArrayList<>();
            int[] indeg = new int[n];
            for (int i = 0; i < n; i++) next.add(new ArrayList<>());
            for (int i = 0; i < n; i++) for (int d : deps[i]) { next.get(d).add(i); indeg[i]++; }
            PriorityQueue<Integer> ready = new PriorityQueue<>();
            for (int i = 0; i < n; i++) if (indeg[i] == 0) ready.add(i);
            PriorityQueue<long[]> running = new PriorityQueue<>(Comparator.comparingLong((long[] a) -> a[0]));
            long time = 0;
            int done = 0;
            while (done < n) {
                while (running.size() < k && !ready.isEmpty()) {
                    int t = ready.poll();
                    running.add(new long[]{time + dur[t], t});
                }
                time = running.peek()[0];
                while (!running.isEmpty() && running.peek()[0] == time) {
                    int t = (int) running.poll()[1];
                    done++;
                    for (int x : next.get(t)) if (--indeg[x] == 0) ready.add(x);
                }
            }
            return time;
        }
    }
    ```

---

!!! quip "Before you go"
    Level 4 always adds a requirement that breaks your level-1 design. That isn't the interviewer being cruel; it's realistic product management.

## Sources

- [OpenAI Coding Interview: actual past questions](https://www.coditioning.com/blog/14/open-ai-swe-coding-interviewquestions-actual-questions-real-candidates) (Coditioning)
- [OpenAI coding interview](https://igotanoffer.com/en/advice/openai-coding-interview) (IGotAnOffer)
- [The 2026 OpenAI Coding Interview Question Bank](https://www.linkjob.ai/interview-questions/openai-coding-interview/) (LinkJob)
- [Anthropic Software Engineer Interview Guide (2026)](https://www.hellointerview.com/guides/anthropic/swe) (Hello Interview)
- [Anthropic Interview Questions & Trends 2026 Q4](https://www.1point3acres.com/interview/guides/anthropic-interview-trend-2026q4) (1Point3Acres)
- [Anthropic coding & algorithms questions](https://prachub.com/companies/anthropic/categories/coding-and-algorithms) (PracHub)
- [Anthropic Software Engineer Interview](https://igotanoffer.com/en/advice/anthropic-software-engineer-interview) (IGotAnOffer)

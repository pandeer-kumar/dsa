# Agentic Coding Exercises

AI-engineering coding rounds rarely ask you to call a real model API. They ask you to build the **plumbing around** the model: the loop, the retries, the context budget, retrieval, parsing, validation. These are ordinary data-structure problems in disguise, so your DSA skills transfer directly.

!!! quip "Commentary"
    These exercises are the unglamorous parts of an agent: loops, retries, budgets and parsers. The model is the exciting bit. Everything else is what pages you at 3 a.m.

Each exercise below is written like a practical round: a spec in levels, hints, a tested Java solution (no libraries), and the follow-ups interviewers ask. **Timebox each one to 30–45 minutes** and build it before opening the solution.

!!! tip "How these are graded"
    Correctness on the levels, then: clean separation of concerns, no duplicated logic, sensible handling of errors and edge cases, and being able to explain the trade-offs. Same as the [In-Memory Database](../sheet/19-design.md#7-in-memory-database-progressive-4-levels).

---

## 1. Agent loop with tools, step cap and loop detection

**Why it's asked:** it's the core of every agent, and it's commonly reported as a "build" or "debug this agent that never stops" exercise.

**Spec.** The model is an interface: given the conversation so far, it returns either a final text answer or one or more tool calls.

- **Level 1.** Run the loop: call the model; if it returns tool calls, execute each, append the results to the history, and call the model again. Return the final answer.
- **Level 2.** Stop after `maxSteps` model calls with stop reason `"max_steps"`.
- **Level 3.** Errors never crash the loop. An unknown tool or a tool that throws produces a tool result starting with `"error: "` that the model can see and react to.
- **Level 4.** Loop detection: if the same tool is called with the same arguments more than `maxRepeats` times, stop with reason `"loop_detected"`.

??? question "Hint 1"
    Keep the conversation as a list of messages with a role (`user`, `assistant`, `tool`). The model function reads the whole list each time, so appending results is how the model "sees" them.

??? question "Hint 2"
    For loop detection, a `Map<String, Integer>` keyed by `name + args` (with args in a canonical, sorted order) counts repeats. A `TreeMap` gives you sorted arguments for free.

??? success "Java solution"
    ```java title="AgentLoop.java"
    class AgentLoop {
        record Msg(String role, String content) {}
        record ToolCall(String name, Map<String, String> args) {}
        record Reply(String text, List<ToolCall> calls) {
            static Reply answer(String text) { return new Reply(text, List.of()); }
            static Reply call(String name, Map<String, String> args) { return new Reply(null, List.of(new ToolCall(name, args))); }
        }
        record Result(String answer, int steps, String stopReason) {}

        interface Model { Reply next(List<Msg> history); }
        interface Tool { String run(Map<String, String> args) throws Exception; }

        private final Model model;
        private final Map<String, Tool> tools;
        private final int maxSteps, maxRepeats;

        AgentLoop(Model model, Map<String, Tool> tools, int maxSteps, int maxRepeats) {
            this.model = model; this.tools = tools; this.maxSteps = maxSteps; this.maxRepeats = maxRepeats;
        }

        Result run(String task) {
            List<Msg> history = new ArrayList<>(List.of(new Msg("user", task)));
            Map<String, Integer> seen = new HashMap<>();
            for (int step = 1; step <= maxSteps; step++) {
                Reply reply = model.next(Collections.unmodifiableList(history));
                if (reply.calls().isEmpty()) return new Result(reply.text(), step, "done");
                for (ToolCall call : reply.calls()) {
                    String key = call.name() + new TreeMap<>(call.args());       // canonical argument order
                    if (seen.merge(key, 1, Integer::sum) > maxRepeats)
                        return new Result(null, step, "loop_detected");
                    history.add(new Msg("assistant", "call " + key));
                    history.add(new Msg("tool", execute(call)));
                }
            }
            return new Result(null, maxSteps, "max_steps");
        }

        private String execute(ToolCall call) {
            Tool tool = tools.get(call.name());
            if (tool == null) return "error: unknown tool '" + call.name() + "'. Available: " + new TreeSet<>(tools.keySet());
            try {
                return tool.run(call.args());
            } catch (Exception e) {
                return "error: " + call.name() + " failed: " + e.getMessage();   // the model sees this and can recover
            }
        }
    }
    ```

**Follow-ups they ask:** run independent tool calls in parallel (an `ExecutorService` with a per-call timeout); a token/cost budget instead of a step cap; human approval for tools marked dangerous; persisting the history so a crashed agent can resume; truncating huge tool results before appending them.

---

## 2. Rate limiter with retries, backoff and jitter

**Why it's asked:** every LLM application hits provider rate limits (HTTP 429) and transient errors. This tests concurrency-aware design and a classic algorithm.

**Spec.**

- **Level 1.** `TokenBucket(capacity, refillPerSecond, clock)`: `tryAcquire()` returns `true` and spends one token if available. Tokens refill continuously up to `capacity`. Inject the clock so it's testable.
- **Level 2.** `Retry.call(action, maxAttempts, baseDelayMs, maxDelayMs, sleeper, random)`: retry only **retryable** failures, waiting with exponential backoff and **full jitter**: `sleep(random(0, min(maxDelay, base × 2^attempt)))`. Non-retryable errors are thrown immediately. After the last attempt, throw the last error.
- **Level 3.** If the error carries a server-provided retry-after delay, wait at least that long.

??? question "Hint 1"
    Don't run a background thread to add tokens. On each call, compute how much time has passed since the last refill and add `elapsed × rate` tokens (capped at capacity). Store tokens as a `double`.

??? question "Hint 2"
    Why jitter? Without it, all clients that failed together retry together and hit the server again in lockstep (the "thundering herd").

??? success "Java solution"
    ```java title="TokenBucket.java"
    class TokenBucket {
        private final double capacity, refillPerNano;
        private final java.util.function.LongSupplier clock;   // nanoseconds
        private double tokens;
        private long last;

        TokenBucket(double capacity, double refillPerSecond, java.util.function.LongSupplier clockNanos) {
            this.capacity = capacity;
            this.refillPerNano = refillPerSecond / 1e9;
            this.clock = clockNanos;
            this.tokens = capacity;
            this.last = clockNanos.getAsLong();
        }

        synchronized boolean tryAcquire() {
            long now = clock.getAsLong();
            tokens = Math.min(capacity, tokens + (now - last) * refillPerNano);
            last = now;
            if (tokens < 1) return false;
            tokens -= 1;
            return true;
        }
    }
    ```

    ```java title="Retry.java"
    class Retry {
        /** An error worth retrying (429, 503, timeout), optionally with a server-provided delay. */
        static class RetryableException extends RuntimeException {
            final long retryAfterMs;
            RetryableException(String msg, long retryAfterMs) { super(msg); this.retryAfterMs = retryAfterMs; }
        }
        interface Sleeper { void sleep(long ms) throws InterruptedException; }

        static <T> T call(Callable<T> action, int maxAttempts, long baseDelayMs, long maxDelayMs,
                          Sleeper sleeper, Random random) throws Exception {
            for (int attempt = 0; ; attempt++) {
                try {
                    return action.call();
                } catch (RetryableException e) {
                    if (attempt + 1 >= maxAttempts) throw e;
                    long cap = Math.min(maxDelayMs, baseDelayMs << Math.min(attempt, 30));
                    long delay = (long) (random.nextDouble() * cap);              // full jitter
                    sleeper.sleep(Math.max(delay, e.retryAfterMs));               // honor retry-after
                }
                // any other exception propagates immediately: not retryable
            }
        }
    }
    ```

**Follow-ups they ask:** a limiter shared across many servers (Redis with an atomic script, or a central gateway); separate buckets for requests per minute and tokens per minute; a circuit breaker that stops calling a failing provider for a while; idempotency keys so retried writes don't happen twice.

---

## 3. Pack a conversation into a token budget

**Why it's asked:** context engineering in code. Agents must fit history into a fixed context window without breaking it.

**Spec.** Messages have a role, text, and an optional `group` id. Consecutive messages with the same group (a tool call and its result) must be kept or dropped **together**. Estimate tokens as `ceil(characters / 4)`.

`pack(messages, budget)` returns the messages to send, in original order:

1. Always keep the first message if it's a `system` message.
2. Then keep as many of the **most recent** units (single messages or groups) as fit.
3. If anything was dropped, insert a note `"[k earlier messages omitted]"` (role `system`) right after the system message. Count its tokens too.
4. If even the newest unit doesn't fit, return just the system message (and the note).

??? question "Hint 1"
    First split the non-system messages into **units** (a group or a single message). Then walk the units from newest to oldest.

??? question "Hint 2"
    Stop at the first unit that doesn't fit; don't skip it and take an older one, because that would leave a gap in the middle of the conversation. Reserve room for the omission note before you start.

??? success "Java solution"
    ```java title="ContextPacker.java"
    class ContextPacker {
        record Message(String role, String text, String group) {
            Message(String role, String text) { this(role, text, null); }
            int tokens() { return (text.length() + 3) / 4; }
        }

        static List<Message> pack(List<Message> msgs, int budget) {
            int start = 0;
            List<Message> out = new ArrayList<>();
            if (!msgs.isEmpty() && msgs.get(0).role().equals("system")) { out.add(msgs.get(0)); start = 1; budget -= msgs.get(0).tokens(); }

            List<List<Message>> units = new ArrayList<>();          // consecutive same-group messages stay together
            for (int i = start; i < msgs.size(); i++) {
                Message m = msgs.get(i);
                List<Message> last = units.isEmpty() ? null : units.get(units.size() - 1);
                if (last != null && m.group() != null && m.group().equals(last.get(0).group())) last.add(m);
                else units.add(new ArrayList<>(List.of(m)));
            }

            int all = units.stream().flatMap(List::stream).mapToInt(Message::tokens).sum();
            if (all <= budget) { units.forEach(out::addAll); return out; }      // everything fits

            int total = msgs.size() - start;
            Message noteTemplate = note(total);                       // worst-case-sized note
            int room = budget - noteTemplate.tokens();
            Deque<List<Message>> kept = new ArrayDeque<>();
            int keptCount = 0;
            for (int u = units.size() - 1; u >= 0; u--) {
                int cost = units.get(u).stream().mapToInt(Message::tokens).sum();
                if (cost > room) break;                              // never leave a gap
                room -= cost;
                kept.addFirst(units.get(u));
                keptCount += units.get(u).size();
            }
            if (keptCount < total) out.add(note(total - keptCount));
            for (List<Message> unit : kept) out.addAll(unit);
            return out;
        }

        private static Message note(int omitted) { return new Message("system", "[" + omitted + " earlier messages omitted]"); }
    }
    ```

**Follow-ups they ask:** replace dropped messages with a **summary** (from a model call) instead of a note; never drop the latest user message (error instead); a real tokenizer instead of the length heuristic; truncating a single huge tool result instead of dropping it; keeping pinned messages (task description, key decisions).

---

!!! quip "Meanwhile"
    When an API says "slow down", the correct response is backoff with jitter, not "but what if I asked again immediately, a thousand times?"

## 4. Retrieval: top-k cosine similarity, BM25, and recall@k

**Why it's asked:** RAG questions often become "implement the retrieval step and measure it." It's heaps, hashing and sorting.

**Spec.**

- **Level 1.** `topK(query, docs, k)`: indices of the `k` document vectors with the highest cosine similarity to `query`, best first, in O(n log k).
- **Level 2.** `Bm25(docs)` over tokenized documents, with `score(queryTerms, docIndex)` and `search(queryTerms, k)`. Use `k1 = 1.2`, `b = 0.75`, and `idf = ln(1 + (N − df + 0.5) / (df + 0.5))`.
- **Level 3.** Metrics: `recallAtK` and `mrr` over a set of queries with known relevant documents, and **reciprocal rank fusion** to merge two ranked lists (score = Σ 1 / (60 + rank)).

??? question "Hint 1"
    Top-k by score → a min-heap of size k (the [Heaps](../sheet/09-heaps.md) pattern). Normalize vectors once if you'll compare many times.

??? question "Hint 2"
    BM25 per term: `idf × tf × (k1 + 1) / (tf + k1 × (1 − b + b × docLen / avgDocLen))`, summed over the query terms. Precompute document frequencies and term counts per document.

??? success "Java solution"
    ```java title="VectorSearch.java"
    class VectorSearch {
        static double cosine(double[] a, double[] b) {
            double dot = 0, na = 0, nb = 0;
            for (int i = 0; i < a.length; i++) { dot += a[i] * b[i]; na += a[i] * a[i]; nb += b[i] * b[i]; }
            return (na == 0 || nb == 0) ? 0 : dot / (Math.sqrt(na) * Math.sqrt(nb));
        }

        /** Indices of the k most similar docs, best first. O(n·d + n log k). */
        static List<Integer> topK(double[] query, double[][] docs, int k) {
            PriorityQueue<double[]> heap = new PriorityQueue<>((x, y) -> Double.compare(x[0], y[0])); // {score, idx}
            for (int i = 0; i < docs.length; i++) {
                heap.offer(new double[]{cosine(query, docs[i]), i});
                if (heap.size() > k) heap.poll();                     // drop the weakest
            }
            List<Integer> res = new ArrayList<>();
            while (!heap.isEmpty()) res.add((int) heap.poll()[1]);
            Collections.reverse(res);
            return res;
        }
    }
    ```

    ```java title="Bm25.java"
    class Bm25 {
        private static final double K1 = 1.2, B = 0.75;
        private final List<Map<String, Integer>> termCounts = new ArrayList<>();
        private final Map<String, Integer> docFreq = new HashMap<>();
        private final int[] lengths;
        private final double avgLen;

        Bm25(List<List<String>> docs) {
            lengths = new int[docs.size()];
            long total = 0;
            for (int d = 0; d < docs.size(); d++) {
                Map<String, Integer> tf = new HashMap<>();
                for (String t : docs.get(d)) tf.merge(t, 1, Integer::sum);
                for (String t : tf.keySet()) docFreq.merge(t, 1, Integer::sum);
                termCounts.add(tf);
                lengths[d] = docs.get(d).size();
                total += lengths[d];
            }
            avgLen = docs.isEmpty() ? 0 : (double) total / docs.size();
        }

        double score(List<String> query, int d) {
            double s = 0;
            int n = lengths.length;
            for (String t : query) {
                int tf = termCounts.get(d).getOrDefault(t, 0);
                if (tf == 0) continue;
                int df = docFreq.get(t);
                double idf = Math.log(1 + (n - df + 0.5) / (df + 0.5));
                s += idf * tf * (K1 + 1) / (tf + K1 * (1 - B + B * lengths[d] / avgLen));
            }
            return s;
        }

        List<Integer> search(List<String> query, int k) {
            List<Integer> ids = new ArrayList<>();
            for (int d = 0; d < lengths.length; d++) if (score(query, d) > 0) ids.add(d);
            ids.sort((x, y) -> Double.compare(score(query, y), score(query, x)));
            return ids.subList(0, Math.min(k, ids.size()));
        }
    }
    ```

    ```java title="RetrievalMetrics.java"
    class RetrievalMetrics {
        /** Average over queries of |relevant ∩ top-k| / |relevant|. */
        static double recallAtK(List<List<Integer>> retrieved, List<Set<Integer>> relevant, int k) {
            double sum = 0;
            for (int q = 0; q < retrieved.size(); q++) {
                List<Integer> top = retrieved.get(q).subList(0, Math.min(k, retrieved.get(q).size()));
                long hits = top.stream().filter(relevant.get(q)::contains).count();
                sum += relevant.get(q).isEmpty() ? 0 : (double) hits / relevant.get(q).size();
            }
            return sum / retrieved.size();
        }

        /** Mean reciprocal rank of the first relevant result. */
        static double mrr(List<List<Integer>> retrieved, List<Set<Integer>> relevant) {
            double sum = 0;
            for (int q = 0; q < retrieved.size(); q++)
                for (int r = 0; r < retrieved.get(q).size(); r++)
                    if (relevant.get(q).contains(retrieved.get(q).get(r))) { sum += 1.0 / (r + 1); break; }
            return sum / retrieved.size();
        }

        /** Reciprocal rank fusion of several rankings (hybrid search). */
        static List<Integer> rrf(List<List<Integer>> rankings, int k) {
            Map<Integer, Double> score = new HashMap<>();
            for (List<Integer> ranking : rankings)
                for (int r = 0; r < ranking.size(); r++)
                    score.merge(ranking.get(r), 1.0 / (60 + r + 1), Double::sum);
            List<Integer> ids = new ArrayList<>(score.keySet());
            ids.sort((x, y) -> score.get(y).equals(score.get(x)) ? Integer.compare(x, y) : Double.compare(score.get(y), score.get(x)));
            return ids.subList(0, Math.min(k, ids.size()));
        }
    }
    ```

**Follow-ups they ask:** millions of vectors (approximate nearest neighbor indexes such as HNSW or IVF, and the recall-vs-latency trade-off); filtering by metadata or permissions before vs after search; caching query embeddings; why precision matters more than recall when the context window is small.

---

## 5. Chunk a document with overlap

**Why it's asked:** chunking quality drives RAG quality, and it's a good string-processing exercise with edge cases.

**Spec.**

- **Level 1.** `chunkWords(text, size, overlap)`: split into words; each chunk has at most `size` words; consecutive chunks share `overlap` words. Requires `0 ≤ overlap < size`.
- **Level 2.** `chunkSentences(text, maxWords, overlapWords)`: split into sentences (ending in `.`, `!` or `?`); pack **whole sentences** into chunks of at most `maxWords` words. The next chunk starts with the previous chunk's last sentences, up to `overlapWords` words. A single sentence longer than `maxWords` is split with Level 1.

??? question "Hint 1"
    Level 1 is a sliding window with step `size − overlap`. Stop once a window reaches the end, or you'll emit a final chunk that's entirely overlap.

??? question "Hint 2"
    Level 2: greedily add sentences until the next one doesn't fit, then emit. For the overlap, walk back over the emitted sentences while their total stays within `overlapWords`.

??? success "Java solution"
    ```java title="Chunker.java"
    class Chunker {
        static List<String> chunkWords(String text, int size, int overlap) {
            if (size <= 0 || overlap < 0 || overlap >= size) throw new IllegalArgumentException("need 0 <= overlap < size");
            String[] w = text.trim().isEmpty() ? new String[0] : text.trim().split("\\s+");
            List<String> chunks = new ArrayList<>();
            for (int start = 0; start < w.length; start += size - overlap) {
                int end = Math.min(w.length, start + size);
                chunks.add(String.join(" ", Arrays.copyOfRange(w, start, end)));
                if (end == w.length) break;                         // don't emit a pure-overlap tail
            }
            return chunks;
        }

        static List<String> chunkSentences(String text, int maxWords, int overlapWords) {
            List<String> sentences = new ArrayList<>();
            for (String s : text.trim().split("(?<=[.!?])\\s+")) if (!s.isBlank()) sentences.add(s.trim());

            List<String> chunks = new ArrayList<>();
            List<String> cur = new ArrayList<>();
            int curWords = 0;
            for (String s : sentences) {
                int n = words(s);
                if (n > maxWords) {                                  // oversized sentence: flush, then hard-split
                    if (!cur.isEmpty()) { chunks.add(String.join(" ", cur)); cur.clear(); curWords = 0; }
                    chunks.addAll(chunkWords(s, maxWords, Math.min(overlapWords, maxWords - 1)));
                    continue;
                }
                if (curWords + n > maxWords && !cur.isEmpty()) {
                    chunks.add(String.join(" ", cur));
                    List<String> carry = new ArrayList<>();          // overlap: trailing sentences that fit
                    int carryWords = 0;
                    for (int i = cur.size() - 1; i >= 0; i--) {
                        int cw = words(cur.get(i));
                        if (carryWords + cw > overlapWords || carryWords + cw + n > maxWords) break;
                        carry.add(0, cur.get(i));
                        carryWords += cw;
                    }
                    cur = carry;
                    curWords = carryWords;
                }
                cur.add(s);
                curWords += n;
            }
            if (!cur.isEmpty()) chunks.add(String.join(" ", cur));
            return chunks;
        }

        private static int words(String s) { return s.trim().isEmpty() ? 0 : s.trim().split("\\s+").length; }
    }
    ```

**Follow-ups they ask:** chunk by headings first (Markdown/HTML structure); keep code blocks and tables whole; attach metadata (source, section path, character offsets) to each chunk; measure chunk size choices with recall@k from exercise 4.

---

## 6. Parse a streaming (SSE) response

**Why it's asked:** model APIs stream tokens as server-sent events. Network chunks split anywhere, including in the middle of a line, and naive parsers break. It's a careful state-machine exercise.

**Spec.** `feed(chunk)` receives arbitrary pieces of a stream and returns the **complete** events parsed so far.

- Lines end with `\n` or `\r\n`. An **empty line** ends an event.
- `event: X` sets the event type (default `"message"`). `data: Y` appends a data line; multiple data lines are joined with `\n`. A single space after the colon is optional and removed.
- Lines starting with `:` are comments. Unknown fields are ignored. An empty line with no data dispatches nothing.
- **Level 2.** `TextAccumulator`: concatenate the `data` of every `delta` event into the full response text, and stop at an event with data `[DONE]`.

??? question "Hint 1"
    Buffer incoming text. Only process up to the last complete line; keep the remainder for the next `feed` call.

??? question "Hint 2"
    Keep the in-progress event (type + data lines) as fields, because an event can also span chunks.

??? success "Java solution"
    ```java title="SseParser.java"
    class SseParser {
        record Event(String type, String data) {}

        private final StringBuilder buffer = new StringBuilder();
        private String type = null;
        private final List<String> data = new ArrayList<>();

        List<Event> feed(String chunk) {
            buffer.append(chunk);
            List<Event> out = new ArrayList<>();
            int nl;
            while ((nl = buffer.indexOf("\n")) >= 0) {
                String line = buffer.substring(0, nl);
                buffer.delete(0, nl + 1);
                if (line.endsWith("\r")) line = line.substring(0, line.length() - 1);
                handle(line, out);
            }
            return out;
        }

        private void handle(String line, List<Event> out) {
            if (line.isEmpty()) {                                    // blank line: dispatch
                if (!data.isEmpty()) out.add(new Event(type == null ? "message" : type, String.join("\n", data)));
                type = null;
                data.clear();
                return;
            }
            if (line.startsWith(":")) return;                        // comment / keep-alive
            int colon = line.indexOf(':');
            String field = colon < 0 ? line : line.substring(0, colon);
            String value = colon < 0 ? "" : line.substring(colon + 1);
            if (value.startsWith(" ")) value = value.substring(1);
            switch (field) {
                case "event" -> type = value;
                case "data" -> data.add(value);
                default -> { }                                       // id, retry, unknown: ignored here
            }
        }
    }
    ```

    ```java title="TextAccumulator.java"
    class TextAccumulator {
        private final SseParser parser = new SseParser();
        private final StringBuilder text = new StringBuilder();
        private boolean done = false;

        /** Feed a network chunk; returns true once the stream has finished. */
        boolean feed(String chunk) {
            for (SseParser.Event e : parser.feed(chunk)) {
                if (done) break;
                if (e.data().equals("[DONE]")) done = true;
                else if (e.type().equals("delta")) text.append(e.data());
            }
            return done;
        }
        String text() { return text.toString(); }
    }
    ```

**Follow-ups they ask:** streamed **tool-call arguments** arrive as partial JSON fragments: accumulate per tool-call index and parse only when complete; handling a dropped connection (resume from the last event id); back-pressure when the consumer is slower than the stream.

---

## 7. Validate tool arguments against a schema

**Why it's asked:** models sometimes produce wrong or missing tool arguments. Good agents validate them and send back **actionable** errors so the model can correct itself.

**Spec.** A tool schema maps field names to a `Field(type, required, allowed, min, max)`, where `type` is `"string"`, `"integer"`, `"boolean"` or `"enum"`. Arguments arrive as `Map<String, Object>` (already-parsed JSON). `validate(schema, args)` returns a list of error strings (empty = valid), sorted by field name:

- missing required field → `"<f>: required"`
- wrong type → `"<f>: expected <type>, got <javaType>"`
- enum value not allowed → `"<f>: must be one of [a, b]"`
- integer out of range → `"<f>: must be between <min> and <max>"`
- unknown field → `"<f>: unknown field"`

Then `feedback(toolName, errors)` formats one message the agent loop can return as the tool result.

??? question "Hint 1"
    Loop over the **union** of schema fields and argument keys, sorted, so you catch both missing and unknown fields in one pass with deterministic output.

??? question "Hint 2"
    JSON numbers may arrive as `Integer` or `Long`. Treat both as integers.

??? success "Java solution"
    ```java title="ArgValidator.java"
    class ArgValidator {
        record Field(String type, boolean required, List<String> allowed, Long min, Long max) {
            static Field str(boolean required) { return new Field("string", required, null, null, null); }
            static Field integer(boolean required, long min, long max) { return new Field("integer", required, null, min, max); }
            static Field bool(boolean required) { return new Field("boolean", required, null, null, null); }
            static Field oneOf(boolean required, String... values) { return new Field("enum", required, List.of(values), null, null); }
        }

        static List<String> validate(Map<String, Field> schema, Map<String, Object> args) {
            List<String> errors = new ArrayList<>();
            TreeSet<String> names = new TreeSet<>(schema.keySet());
            names.addAll(args.keySet());
            for (String name : names) {
                Field f = schema.get(name);
                Object v = args.get(name);
                if (f == null) { errors.add(name + ": unknown field"); continue; }
                if (v == null) { if (f.required()) errors.add(name + ": required"); continue; }
                switch (f.type()) {
                    case "string" -> { if (!(v instanceof String)) errors.add(typeError(name, "string", v)); }
                    case "boolean" -> { if (!(v instanceof Boolean)) errors.add(typeError(name, "boolean", v)); }
                    case "enum" -> {
                        if (!(v instanceof String s)) errors.add(typeError(name, "string", v));
                        else if (!f.allowed().contains(s)) errors.add(name + ": must be one of " + f.allowed());
                    }
                    case "integer" -> {
                        if (!(v instanceof Integer || v instanceof Long)) { errors.add(typeError(name, "integer", v)); break; }
                        long x = ((Number) v).longValue();
                        if ((f.min() != null && x < f.min()) || (f.max() != null && x > f.max()))
                            errors.add(name + ": must be between " + f.min() + " and " + f.max());
                    }
                    default -> throw new IllegalArgumentException("unknown schema type " + f.type());
                }
            }
            return errors;
        }

        static String feedback(String tool, List<String> errors) {
            return errors.isEmpty() ? "ok"
                 : "error: invalid arguments for " + tool + ": " + String.join("; ", errors) + ". Fix these and call the tool again.";
        }

        private static String typeError(String name, String expected, Object v) {
            return name + ": expected " + expected + ", got " + v.getClass().getSimpleName();
        }
    }
    ```

**Follow-ups they ask:** nested objects and arrays (recursive validation with JSON-pointer paths like `items[2].qty`); coercion (accept `"5"` for an integer?) and why it's risky; limiting how many times the agent may retry invalid calls; generating the schema from a Java class.

!!! quip "Before you go"
    If your SSE parser handles split chunks correctly on the first try, buy a lottery ticket. Today is your day.

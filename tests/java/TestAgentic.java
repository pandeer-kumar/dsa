import java.util.*;
import static java.util.Arrays.asList;

class TestAgentic {
    static void run() throws Exception {
        // ---- 1. Agent loop ----
        Map<String, AgentLoop.Tool> tools = new HashMap<>();
        tools.put("add", a -> String.valueOf(Integer.parseInt(a.get("x")) + Integer.parseInt(a.get("y"))));
        tools.put("boom", a -> { throw new IllegalStateException("disk full"); });
        // Model: call add, then answer with the last tool result.
        AgentLoop.Model scripted = h -> {
            AgentLoop.Msg last = h.get(h.size() - 1);
            if (last.role().equals("user")) return AgentLoop.Reply.call("add", Map.of("x", "2", "y", "3"));
            return AgentLoop.Reply.answer("sum=" + last.content());
        };
        AgentLoop.Result r = new AgentLoop(scripted, tools, 5, 2).run("add 2 and 3");
        T.eq(r.answer(), "sum=5", "agent answer"); T.eq(r.steps(), 2, "agent steps"); T.eq(r.stopReason(), "done", "agent done");
        AgentLoop.Model errorAware = h -> {
            AgentLoop.Msg last = h.get(h.size() - 1);
            if (last.role().equals("user")) return AgentLoop.Reply.call("nope", Map.of());
            if (last.content().startsWith("error: unknown tool")) return AgentLoop.Reply.call("boom", Map.of());
            return AgentLoop.Reply.answer(last.content());
        };
        AgentLoop.Result r2 = new AgentLoop(errorAware, tools, 5, 2).run("x");
        T.eq(r2.answer(), "error: boom failed: disk full", "agent tool errors surfaced"); T.eq(r2.stopReason(), "done", "agent recovers");
        AgentLoop.Model stuck = h -> AgentLoop.Reply.call("add", Map.of("y", "1", "x", "1"));
        T.eq(new AgentLoop(stuck, tools, 10, 2).run("loop").stopReason(), "loop_detected", "agent loop detected");
        int[] n = {0};
        AgentLoop.Model wanders = h -> AgentLoop.Reply.call("add", Map.of("x", String.valueOf(n[0]++), "y", "0"));
        AgentLoop.Result r3 = new AgentLoop(wanders, tools, 4, 2).run("wander");
        T.eq(r3.stopReason(), "max_steps", "agent max steps"); T.eq(r3.steps(), 4, "agent max steps count");

        // ---- 2. Token bucket + retry ----
        long[] now = {0};
        TokenBucket tb = new TokenBucket(2, 1, () -> now[0]);
        T.eq(tb.tryAcquire(), true, "tb 1"); T.eq(tb.tryAcquire(), true, "tb 2"); T.eq(tb.tryAcquire(), false, "tb empty");
        now[0] += 500_000_000L; T.eq(tb.tryAcquire(), false, "tb half token");
        now[0] += 500_000_000L; T.eq(tb.tryAcquire(), true, "tb refilled");
        now[0] += 10_000_000_000L; T.eq(tb.tryAcquire(), true, "tb cap a"); T.eq(tb.tryAcquire(), true, "tb cap b"); T.eq(tb.tryAcquire(), false, "tb capped at 2");
        List<Long> sleeps = new ArrayList<>();
        int[] calls = {0};
        String ok = Retry.call(() -> { if (++calls[0] < 3) throw new Retry.RetryableException("429", 0); return "ok"; },
                               5, 100, 1000, sleeps::add, new Random(1));
        T.eq(ok, "ok", "retry success"); T.eq(calls[0], 3, "retry attempts"); T.eq(sleeps.size(), 2, "retry sleeps");
        T.ok(sleeps.get(0) <= 100 && sleeps.get(1) <= 200 && sleeps.get(0) >= 0, "retry jitter bounds");
        sleeps.clear(); calls[0] = 0;
        try { Retry.call(() -> { calls[0]++; throw new Retry.RetryableException("503", 0); }, 3, 100, 150, sleeps::add, new Random(2)); T.ok(false, "retry should throw"); }
        catch (Retry.RetryableException e) { T.eq(calls[0], 3, "retry gives up"); T.ok(sleeps.stream().allMatch(s -> s <= 150), "retry max delay"); }
        calls[0] = 0;
        try { Retry.call(() -> { calls[0]++; throw new IllegalArgumentException("bad"); }, 3, 100, 150, sleeps::add, new Random(2)); T.ok(false, "non-retryable should throw"); }
        catch (IllegalArgumentException e) { T.eq(calls[0], 1, "non-retryable not retried"); }
        sleeps.clear(); calls[0] = 0;
        Retry.call(() -> { if (++calls[0] < 2) throw new Retry.RetryableException("429", 5000); return 1; }, 3, 10, 20, sleeps::add, new Random(3));
        T.eq(sleeps, asList(5000L), "retry-after honored");

        // ---- 3. Context packer ----
        ContextPacker.Message sys = new ContextPacker.Message("system", "x".repeat(40));          // 10 tokens
        List<ContextPacker.Message> conv = asList(sys,
            new ContextPacker.Message("user", "u".repeat(40)),                                    // 10
            new ContextPacker.Message("assistant", "c".repeat(40), "t1"),                         // 10 \ group
            new ContextPacker.Message("tool", "r".repeat(80), "t1"),                              // 20 /
            new ContextPacker.Message("user", "v".repeat(40)));                                   // 10
        T.eq(ContextPacker.pack(conv, 1000), conv, "pack all fits");
        T.eq(ContextPacker.pack(conv, 60), conv, "pack exact fit, no note");
        List<ContextPacker.Message> p = ContextPacker.pack(conv, 59);
        T.eq(p.size(), 5, "pack size with note"); T.eq(p.get(1).text(), "[1 earlier messages omitted]", "pack note");
        T.eq(p.get(2).group(), "t1", "pack group kept"); T.eq(p.get(3).group(), "t1", "pack group whole");
        List<ContextPacker.Message> p2 = ContextPacker.pack(conv, 40);
        T.eq(p2.size(), 3, "pack drops group whole"); T.eq(p2.get(1).text(), "[3 earlier messages omitted]", "pack note 3"); T.eq(p2.get(2).text(), "v".repeat(40), "pack newest kept");
        T.eq(ContextPacker.pack(conv, 15).size(), 2, "pack nothing fits");

        // ---- 4. Retrieval ----
        double[][] docs = {{1, 0}, {0, 1}, {0.9, 0.1}, {-1, 0}};
        T.eq(VectorSearch.topK(new double[]{1, 0}, docs, 2), asList(0, 2), "topK");
        T.eq(VectorSearch.topK(new double[]{0, 1}, docs, 1), asList(1), "topK 1");
        T.near(VectorSearch.cosine(new double[]{1, 1}, new double[]{2, 2}), 1.0, "cosine");
        List<List<String>> corpus = asList(asList("the", "cat", "sat"), asList("the", "dog", "barked", "loudly"),
                                           asList("cat", "cat", "food"), asList("error", "code", "E42"));
        Bm25 bm = new Bm25(corpus);
        T.eq(bm.search(asList("cat"), 2), asList(2, 0), "bm25 tf");
        T.eq(bm.search(asList("E42"), 5), asList(3), "bm25 exact term");
        T.ok(bm.score(asList("the"), 0) < bm.score(asList("sat"), 0), "bm25 idf favors rare");   // df 2 vs df 1
        List<List<Integer>> got = asList(asList(3, 1, 2), asList(5, 6, 7));
        List<Set<Integer>> rel = asList(Set.of(1, 9), Set.of(7));
        T.near(RetrievalMetrics.recallAtK(got, rel, 2), (0.5 + 0) / 2, "recall@2");
        T.near(RetrievalMetrics.recallAtK(got, rel, 3), (0.5 + 1) / 2, "recall@3");
        T.near(RetrievalMetrics.mrr(got, rel), (0.5 + 1.0 / 3) / 2, "mrr");
        T.eq(RetrievalMetrics.rrf(asList(asList(1, 2, 3), asList(3, 1, 4)), 3), asList(1, 3, 2), "rrf");

        // ---- 5. Chunker ----
        T.eq(Chunker.chunkWords("a b c d e f g", 3, 1), asList("a b c", "c d e", "e f g"), "chunkWords");
        T.eq(Chunker.chunkWords("a b c d", 3, 1), asList("a b c", "c d"), "chunkWords tail");
        T.eq(Chunker.chunkWords("a b c", 3, 1), asList("a b c"), "chunkWords exact");
        T.eq(Chunker.chunkWords("   ", 3, 1), asList(), "chunkWords empty");
        String text = "One two three. Four five. Six seven eight nine. Ten.";
        T.eq(Chunker.chunkSentences(text, 6, 2), asList("One two three. Four five.", "Four five. Six seven eight nine.", "Ten."), "chunkSentences");
        T.eq(Chunker.chunkSentences("A b. C d. E f.", 4, 2), asList("A b. C d.", "C d. E f."), "chunkSentences overlap");
        T.eq(Chunker.chunkSentences("w1 w2 w3 w4 w5 w6 w7. Short one.", 4, 1), asList("w1 w2 w3 w4", "w4 w5 w6 w7.", "Short one."), "chunkSentences long sentence");

        // ---- 6. SSE ----
        SseParser sp = new SseParser();
        List<SseParser.Event> ev = new ArrayList<>();
        for (String c : asList("event: del", "ta\ndata: Hel", "lo\r\n\r", "\n: keep-alive\n\ndata: a\ndata:b\n", "\n", "data: x\n")) ev.addAll(sp.feed(c));
        T.eq(ev, asList(new SseParser.Event("delta", "Hello"), new SseParser.Event("message", "a\nb")), "sse split chunks");
        TextAccumulator acc = new TextAccumulator();
        String stream = "event: delta\ndata: Hi\n\nevent: delta\ndata:  there\n\nevent: ping\ndata: -\n\ndata: [DONE]\n\nevent: delta\ndata: ignored\n\n";
        boolean done = false;
        for (int i = 0; i < stream.length(); i += 7) done |= acc.feed(stream.substring(i, Math.min(stream.length(), i + 7)));
        T.eq(acc.text(), "Hi there", "accumulate deltas"); T.eq(done, true, "accumulate done");

        // ---- 7. Arg validator ----
        Map<String, ArgValidator.Field> schema = new HashMap<>();
        schema.put("city", ArgValidator.Field.str(true));
        schema.put("days", ArgValidator.Field.integer(false, 1, 14));
        schema.put("units", ArgValidator.Field.oneOf(false, "metric", "imperial"));
        schema.put("alerts", ArgValidator.Field.bool(false));
        T.eq(ArgValidator.validate(schema, Map.of("city", "Pune", "days", 3L, "units", "metric")), asList(), "args valid");
        T.eq(ArgValidator.validate(schema, Map.of("days", 30, "units", "kelvin", "alerts", "yes", "foo", 1)),
             asList("alerts: expected boolean, got String", "city: required", "days: must be between 1 and 14",
                    "foo: unknown field", "units: must be one of [metric, imperial]"), "args errors");
        T.eq(ArgValidator.validate(schema, Map.of("city", 5)), asList("city: expected string, got Integer"), "args type");
        T.eq(ArgValidator.feedback("weather", asList("city: required")), "error: invalid arguments for weather: city: required. Fix these and call the tool again.", "feedback");
        T.eq(ArgValidator.feedback("weather", asList()), "ok", "feedback ok");
    }
}

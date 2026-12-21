import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import static java.util.Arrays.asList;

/** Tests for ai/fde.md and ai/reported-builds.md. */
class TestPractical {
    static void run() throws Exception {
        // ---------- FDE 1: balanced sampling ----------
        List<BalancedSampler.Example> data = new ArrayList<>();
        String[] labels = {"pos", "neg", "pos", "neu", "pos", "pos", "neg", "pos"};
        for (int i = 0; i < labels.length; i++) data.add(new BalancedSampler.Example("t" + i, labels[i]));
        List<BalancedSampler.Example> s = BalancedSampler.sample(data, 2, 42);
        T.eq(s.size(), 5, "balanced size");
        Map<String, Integer> cnt = new HashMap<>();
        for (var e : s) cnt.merge(e.label(), 1, Integer::sum);
        T.eq(new TreeMap<>(cnt).toString(), "{neg=2, neu=1, pos=2}", "balanced per class");
        int lastPos = -1; boolean ordered = true;
        for (var e : s) if (e.label().equals("pos")) { int i = Integer.parseInt(e.text().substring(1)); ordered &= i > lastPos; lastPos = i; }
        T.ok(ordered, "balanced keeps order");
        T.eq(BalancedSampler.sample(data, 2, 42), s, "balanced deterministic");
        T.eq(BalancedSampler.balanceToSmallest(data, 7).size(), 3, "balance to smallest");

        // ---------- FDE 2: latency report ----------
        T.eq(LatencyReport.splitCsv("a,\"b \"\"q\"\" c\",d"), asList("a", "b \"q\" c", "d"), "csv quotes");
        List<Long> hundred = new ArrayList<>();
        for (long i = 1; i <= 100; i++) hundred.add(i);
        T.eq(LatencyReport.percentile(hundred, 0.95), 95L, "p95 of 1..100");
        int[] bad = new int[1];
        List<LatencyReport.Row> rep = LatencyReport.report(asList(
            "timestamp,endpoint,status,latency_ms", "1,/a,200,100", "2,/a,500,300", "3,\"/b,v2\",200,50",
            "4,/a,200,200", "garbage", "5,/b,200,abc", "6,/c,200,-5", ""), bad);
        T.eq(rep.toString(), "[Row[endpoint=/a, count=3, errors=1, p95=300], Row[endpoint=/b,v2, count=1, errors=0, p95=50]]", "report rows");
        T.eq(bad[0], 3, "report malformed");

        // ---------- FDE 3: dedupe ----------
        List<RecordDedup.Customer> cs = asList(
            new RecordDedup.Customer("1", "Ann", "Ann.Lee+promo@Gmail.com", "(555) 123-4567"),
            new RecordDedup.Customer("2", "Ann L", "annlee@gmail.com", null),
            new RecordDedup.Customer("3", "A. Lee", "x@corp.com", "+1 555 123 4567"),
            new RecordDedup.Customer("4", "Bob", "bob@corp.com", "123"),
            new RecordDedup.Customer("5", "Robert", "BOB@corp.com ", ""),
            new RecordDedup.Customer("6", "Zed", null, null));
        T.eq(RecordDedup.dedupe(cs), asList(asList("1", "2", "3"), asList("4", "5"), asList("6")), "dedupe");
        T.eq(RecordDedup.normEmail(" J.Doe+x@googlemail.com"), "jdoe@gmail.com", "normEmail");
        T.eq(RecordDedup.normPhone("123"), null, "normPhone short");

        // ---------- FDE 4: pagination ----------
        Map<String, Integer> calls = new HashMap<>();
        PaginatedFetcher.Api api = c -> {
            int n = calls.merge(c, 1, Integer::sum);
            switch (c) {
                case "": return new PaginatedFetcher.Page(asList(it("1"), it("2")), "c1");
                case "c1":
                    if (n == 1) throw new PaginatedFetcher.TransientException("503");
                    return new PaginatedFetcher.Page(asList(it("2"), it("3")), "c2");
                default: return new PaginatedFetcher.Page(asList(it("4")), null);
            }
        };
        T.eq(ids(PaginatedFetcher.fetchAll(api, 2, 10)), asList("1", "2", "3", "4"), "paginate dedupe+retry");
        PaginatedFetcher.Api loop = c -> new PaginatedFetcher.Page(asList(it(c.isEmpty() ? "x" : c)), c.isEmpty() ? "c1" : "");
        T.eq(ids(PaginatedFetcher.fetchAll(loop, 0, 100)), asList("x", "c1"), "paginate loop stop");
        AtomicInteger pc = new AtomicInteger();
        PaginatedFetcher.Api endless = c -> new PaginatedFetcher.Page(asList(it("p" + pc.get())), "p" + pc.incrementAndGet());
        T.eq(PaginatedFetcher.fetchAll(endless, 0, 5).size(), 5, "paginate max pages");
        boolean threw = false;
        try { PaginatedFetcher.fetchAll(c -> { throw new PaginatedFetcher.TransientException("down"); }, 2, 5); }
        catch (IllegalStateException e) { threw = true; }
        T.ok(threw, "paginate gives up");

        // ---------- 1. resumable iterator ----------
        var li = new ResumableIterators.ListIter<>(asList(1, 2, 3));
        T.eq(li.next(), 1, "iter next");
        Integer st = li.getState();
        li.next(); li.next();
        T.eq(li.hasNext(), false, "iter exhausted");
        li.setState(st);
        T.eq(li.next(), 2, "iter resume");
        var mf = new ResumableIterators.MultiFileIter<>(asList(asList("a", "b"), List.<String>of(), asList("c"), List.<String>of()));
        T.eq(mf.next(), "a", "multi first");
        var ps = mf.getState();
        T.eq(ps, new ResumableIterators.Pos(0, 1), "multi state");
        List<String> rest = new ArrayList<>();
        while (mf.hasNext()) rest.add(mf.next());
        T.eq(rest, asList("b", "c"), "multi rest");
        T.eq(mf.getState(), new ResumableIterators.Pos(4, 0), "multi end state");
        mf.setState(ps);
        rest.clear();
        while (mf.hasNext()) rest.add(mf.next());
        T.eq(rest, asList("b", "c"), "multi resume");
        mf.setState(new ResumableIterators.Pos(2, 0));
        T.eq(mf.next(), "c", "multi jump");
        T.eq(new ResumableIterators.MultiFileIter<String>(List.of()).hasNext(), false, "multi empty");

        // ---------- 2. spreadsheet ----------
        Spreadsheet sh = new Spreadsheet();
        sh.set("A1", "5"); sh.set("B1", "=A1+3"); sh.set("C1", "=B1 - A1 + 10");
        T.eq(sh.get("B1"), 8L, "sheet B1"); T.eq(sh.get("C1"), 13L, "sheet C1");
        sh.set("D1", "=B1+C1");
        T.eq(sh.get("D1"), 21L, "sheet D1");
        sh.set("A1", "0");
        T.eq(sh.get("B1") + "," + sh.get("C1") + "," + sh.get("D1"), "3,13,16", "sheet propagate");
        boolean cyc = false;
        try { sh.set("A1", "=D1"); } catch (IllegalArgumentException e) { cyc = true; }
        T.ok(cyc, "sheet cycle rejected");
        T.eq(sh.get("A1"), 0L, "sheet unchanged after cycle");
        sh.set("A1", "=Z9+7");
        T.eq(sh.get("D1"), 23L, "sheet empty ref = 0");
        sh.set("B1", "100");
        T.eq(sh.get("D1"), 203L, "sheet drop deps");
        boolean self = false;
        try { sh.set("E1", "=E1+1"); } catch (IllegalArgumentException e) { self = true; }
        T.ok(self, "sheet self cycle");

        // ---------- 3. bank ----------
        BankSystem b = new BankSystem();
        T.eq(b.createAccount(1, "a"), true, "bank create");
        T.eq(b.createAccount(2, "a"), false, "bank dup");
        b.createAccount(3, "b");
        T.eq(b.deposit(4, "a", 100), Optional.of(100L), "bank deposit");
        T.eq(b.deposit(5, "x", 5), Optional.empty(), "bank deposit missing");
        T.eq(b.transfer(6, "a", "b", 30), Optional.of(70L), "bank transfer");
        T.eq(b.transfer(7, "a", "b", 1000), Optional.empty(), "bank transfer short");
        T.eq(b.transfer(8, "a", "a", 1), Optional.empty(), "bank transfer self");
        T.eq(b.topSpenders(9, 2), asList("a(30)", "b(0)"), "bank top");
        T.eq(b.schedulePayment(10, "a", 20, 5), Optional.of("payment1"), "bank schedule");
        T.eq(b.schedulePayment(11, "b", 500, 1), Optional.of("payment2"), "bank schedule 2");
        T.eq(b.deposit(16, "b", 0), Optional.of(30L), "bank skipped payment");
        T.eq(b.topSpenders(17, 1), asList("a(50)"), "bank top after payment");
        b.schedulePayment(18, "a", 10, 10);
        T.eq(b.cancelPayment(19, "b", "payment3"), false, "bank cancel wrong owner");
        T.eq(b.cancelPayment(20, "a", "payment3"), true, "bank cancel");
        T.eq(b.cancelPayment(21, "a", "payment3"), false, "bank cancel twice");
        T.eq(b.schedulePayment(22, "b", 5, 10), Optional.of("payment4"), "bank schedule 4");
        T.eq(b.mergeAccounts(23, "a", "b"), true, "bank merge");
        T.eq(b.getBalance(24, "b", 20), Optional.of(30L), "bank history of merged");
        T.eq(b.getBalance(25, "b", 23), Optional.empty(), "bank merged gone");
        T.eq(b.getBalance(26, "a", 5), Optional.of(100L), "bank history");
        T.eq(b.getBalance(27, "a", 23), Optional.of(80L), "bank merged balance");
        T.eq(b.deposit(33, "a", 0), Optional.of(75L), "bank moved payment");
        T.eq(b.topSpenders(34, 5), asList("a(55)"), "bank top after merge");
        T.eq(b.getBalance(35, "a", 31), Optional.of(80L), "bank before payment");
        T.eq(b.getBalance(35, "a", 32), Optional.of(75L), "bank at payment");
        T.eq(b.getBalance(36, "zz", 1), Optional.empty(), "bank unknown");
        T.eq(b.getBalance(37, "a", 0), Optional.empty(), "bank before creation");

        // ---------- 4. crawler ----------
        Map<String, List<String>> web = new HashMap<>();
        web.put("http://a.com/", asList("http://a.com/x", "http://b.com/", "http://a.com/y"));
        web.put("http://a.com/x", asList("http://a.com/", "http://a.com/z"));
        web.put("http://a.com/y", asList());
        web.put("http://a.com/z", asList("http://a.com/x"));
        web.put("http://b.com/", asList("http://a.com/w"));
        ConcurrentHashMap<String, Integer> fetches = new ConcurrentHashMap<>();
        WebCrawler.HtmlParser parser = u -> {
            fetches.merge(u, 1, Integer::sum);
            try { Thread.sleep(3); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            return web.getOrDefault(u, List.of());
        };
        T.eq(WebCrawler.crawl("http://a.com/", parser, 4), asList("http://a.com/", "http://a.com/x", "http://a.com/y", "http://a.com/z"), "crawl");
        T.ok(fetches.values().stream().allMatch(v -> v == 1) && !fetches.containsKey("http://b.com/"), "crawl fetch once, same host");
        T.eq(WebCrawler.host("http://news.site.org/a/b"), "news.site.org", "crawl host");

        // ---------- 5. duplicate files ----------
        Map<String, byte[]> fs = new HashMap<>();
        fs.put("/a.txt", "hello".getBytes()); fs.put("/b/c.txt", "hello".getBytes());
        fs.put("/d.txt", "world".getBytes()); fs.put("/e.txt", "hellp".getBytes());
        fs.put("/f", new byte[0]); fs.put("/g", new byte[0]);
        byte[] big = new byte[5000]; Arrays.fill(big, (byte) 7);
        byte[] big2 = big.clone(); big2[4999] = 8;
        fs.put("/big1", big); fs.put("/big2", big2); fs.put("/big3", big.clone());
        T.eq(DuplicateFiles.find(fs), asList(asList("/a.txt", "/b/c.txt"), asList("/big1", "/big3"), asList("/f", "/g")), "dup files");

        // ---------- 6. stack samples ----------
        T.eq(StackTraceEvents.convert(asList(new StackTraceEvents.Sample(1, asList("a", "b")),
                new StackTraceEvents.Sample(2, asList("a", "c")), new StackTraceEvents.Sample(3, asList("a")))).toString(),
             "[start a@1, start b@1, end b@2, start c@2, end c@3, end a@3]", "trace events");
        T.eq(StackTraceEvents.convert(asList(new StackTraceEvents.Sample(1, asList("f")),
                new StackTraceEvents.Sample(2, asList("f", "f")), new StackTraceEvents.Sample(3, asList("f")))).toString(),
             "[start f@1, start f@2, end f@3, end f@3]", "trace recursion");
        T.eq(StackTraceEvents.convert(asList()).toString(), "[]", "trace empty");

        // ---------- 7. keyed rate limiter ----------
        KeyedRateLimiter rl = new KeyedRateLimiter(3, 1000);
        T.eq(rl.allow("k", 0) && rl.allow("k", 1) && rl.allow("k", 2), true, "rl first three");
        T.eq(rl.allow("k", 3), false, "rl over limit");
        T.eq(rl.allow("other", 3), true, "rl other key");
        T.eq(rl.allow("k", 1000), true, "rl window slides");
        T.eq(rl.allow("k", 1000), false, "rl full again");
        KeyedRateLimiter conc = new KeyedRateLimiter(50, 1000);
        AtomicInteger allowed = new AtomicInteger();
        ExecutorService pool = Executors.newFixedThreadPool(8);
        List<Future<?>> fs2 = new ArrayList<>();
        for (int t = 0; t < 8; t++) fs2.add(pool.submit(() -> { for (int i = 0; i < 100; i++) if (conc.allow("hot", 5000)) allowed.incrementAndGet(); }));
        for (Future<?> f : fs2) f.get();
        pool.shutdown();
        T.eq(allowed.get(), 50, "rl concurrent exact");

        // ---------- 8. task scheduler ----------
        int[] dur = {3, 2, 4, 1};
        int[][] deps = {{}, {0}, {0}, {1, 2}};
        T.eq(DependencyScheduler.order(4, deps), asList(0, 1, 2, 3), "sched order");
        T.eq(DependencyScheduler.finishUnlimited(dur, deps), 8L, "sched unlimited");
        T.eq(DependencyScheduler.finishWithWorkers(dur, deps, 1), 10L, "sched 1 worker");
        T.eq(DependencyScheduler.finishWithWorkers(dur, deps, 2), 8L, "sched 2 workers");
        T.eq(DependencyScheduler.order(2, new int[][]{{1}, {0}}), asList(), "sched cycle");
        T.eq(DependencyScheduler.finishWithWorkers(new int[]{5, 5, 5}, new int[][]{{}, {}, {}}, 2), 10L, "sched parallel");
    }

    static PaginatedFetcher.Item it(String id) { return new PaginatedFetcher.Item(id, "v" + id); }
    static List<String> ids(List<PaginatedFetcher.Item> items) {
        List<String> out = new ArrayList<>();
        for (var i : items) out.add(i.id());
        return out;
    }
}

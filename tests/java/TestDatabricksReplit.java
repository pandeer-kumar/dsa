import java.util.*;
import java.util.concurrent.*;
import static java.util.Arrays.asList;

/** Chapter 21: Databricks & Replit. */
class TestDatabricksReplit {
    static void run() throws Exception {
        // ---- Databricks: LeetCode-tagged ----
        T.eq(new IpToCidr().ipToCIDR("255.0.0.7", 10), asList("255.0.0.7/32", "255.0.0.8/29", "255.0.0.16/32"), "cidr");
        T.eq(new IpToCidr().ipToCIDR("117.145.102.62", 8), asList("117.145.102.62/31", "117.145.102.64/30", "117.145.102.68/31"), "cidr 2");
        T.eq(new IpToCidr().ipToCIDR("0.0.0.0", 1), asList("0.0.0.0/32"), "cidr zero");
        T.eq(new IpToCidr().ipToCIDR("0.0.0.0", 4), asList("0.0.0.0/30"), "cidr zero block");

        T.eq(new StepByStepDirections().getDirections(T.tree(5, 1, 2, 3, null, 6, 4), 3, 6), "UURL", "directions");
        T.eq(new StepByStepDirections().getDirections(T.tree(2, 1), 2, 1), "L", "directions down");
        T.eq(new StepByStepDirections().getDirections(T.tree(2, 1), 1, 2), "U", "directions up");

        T.eq(new LongestPalindromeTwoLetter().longestPalindrome(new String[]{"lc", "cl", "gg"}), 6, "pal2");
        T.eq(new LongestPalindromeTwoLetter().longestPalindrome(new String[]{"ab", "ty", "yt", "lc", "cl", "ab"}), 8, "pal2 b");
        T.eq(new LongestPalindromeTwoLetter().longestPalindrome(new String[]{"cc", "ll", "xx"}), 2, "pal2 center");
        T.eq(new LongestPalindromeTwoLetter().longestPalindrome(new String[]{"aa", "aa", "aa"}), 6, "pal2 doubles");

        int leaf = new ClosestLeaf().findClosestLeaf(T.tree(1, 3, 2), 1);
        T.ok(leaf == 2 || leaf == 3, "closest leaf tie");
        T.eq(new ClosestLeaf().findClosestLeaf(T.tree(1), 1), 1, "closest leaf root");
        T.eq(new ClosestLeaf().findClosestLeaf(T.tree(1, 2, 3, 4, null, null, null, 5, null, 6), 2), 3, "closest leaf up");

        RLEIterator rle = new RLEIterator(new int[]{3, 8, 0, 9, 2, 5});
        T.eq(asList(rle.next(2), rle.next(1), rle.next(1), rle.next(2)), asList(8, 8, 5, -1), "rle");
        int[] enc = {2, 1};
        new RLEIterator(enc).next(1);
        T.eq(enc, new int[]{2, 1}, "rle input untouched");

        T.eq(new ShortestPathObstacles().shortestPath(new int[][]{{0, 0, 0}, {1, 1, 0}, {0, 0, 0}, {0, 1, 1}, {0, 0, 0}}, 1), 6, "obstacles");
        T.eq(new ShortestPathObstacles().shortestPath(new int[][]{{0, 1, 1}, {1, 1, 1}, {1, 0, 0}}, 1), -1, "obstacles none");
        T.eq(new ShortestPathObstacles().shortestPath(new int[][]{{0}}, 0), 0, "obstacles single");
        T.eq(new ShortestPathObstacles().shortestPath(new int[][]{{0, 1, 0, 0, 0}, {0, 1, 0, 1, 0}, {0, 0, 0, 1, 0}}, 0), 10, "obstacles detour");

        CountIntervals ci = new CountIntervals();
        ci.add(2, 3); ci.add(7, 10);
        T.eq(ci.count(), 6, "countIntervals");
        ci.add(5, 8);
        T.eq(ci.count(), 8, "countIntervals merge");
        ci.add(1, 20);
        T.eq(ci.count(), 20, "countIntervals swallow");
        ci.add(4, 4);
        T.eq(ci.count(), 20, "countIntervals inside");

        RecentCounter rc = new RecentCounter();
        T.eq(asList(rc.ping(1), rc.ping(100), rc.ping(3001), rc.ping(3002)), asList(1, 2, 3, 3), "recentCounter");

        T.eq(new UniquePathsIII().uniquePathsIII(new int[][]{{1, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 2, -1}}), 2, "uniquePaths3");
        T.eq(new UniquePathsIII().uniquePathsIII(new int[][]{{1, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 2}}), 4, "uniquePaths3 b");
        T.eq(new UniquePathsIII().uniquePathsIII(new int[][]{{0, 1}, {2, 0}}), 0, "uniquePaths3 none");
        int[][] g = {{1, 2}};
        T.eq(new UniquePathsIII().uniquePathsIII(g), 1, "uniquePaths3 adjacent");
        T.eq(g, new int[][]{{1, 2}}, "uniquePaths3 restores grid");

        T.eq(new MinKnightMoves().minKnightMoves(2, 1), 1, "knight");
        T.eq(new MinKnightMoves().minKnightMoves(5, 5), 4, "knight 5,5");
        T.eq(new MinKnightMoves().minKnightMoves(1, 1), 2, "knight 1,1");
        T.eq(new MinKnightMoves().minKnightMoves(0, 0), 0, "knight origin");
        T.eq(new MinKnightMoves().minKnightMoves(-1, 0), 3, "knight -1,0");
        T.eq(new MinKnightMoves().minKnightMoves(2, 112), 56, "knight far");

        int[][] roads = {{0, 1, 10}, {1, 2, 10}, {2, 5, 10}, {0, 3, 1}, {3, 4, 10}, {4, 5, 15}};
        int[] fees = {5, 1, 2, 20, 20, 3};
        T.eq(new MinCostInTime().minCost(30, roads, fees), 11, "costInTime");
        T.eq(new MinCostInTime().minCost(29, roads, fees), 48, "costInTime tighter");
        T.eq(new MinCostInTime().minCost(25, roads, fees), -1, "costInTime impossible");

        Map<String, List<String>> web = new HashMap<>();
        web.put("http://news.yahoo.com/news/topics/", asList("http://news.yahoo.com/news", "http://news.google.com"));
        web.put("http://news.yahoo.com/news", asList("http://news.yahoo.com", "http://news.yahoo.com/news/topics/"));
        web.put("http://news.yahoo.com", asList("http://news.yahoo.com/us"));
        web.put("http://news.google.com", asList("http://news.yahoo.com/hidden"));
        HtmlParser parser = url -> {
            try { Thread.sleep(2); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            return web.getOrDefault(url, List.of());
        };
        List<String> crawled = new WebCrawlerMultithreaded().crawl("http://news.yahoo.com/news/topics/", parser);
        Collections.sort(crawled);
        T.eq(crawled, asList("http://news.yahoo.com", "http://news.yahoo.com/news", "http://news.yahoo.com/news/topics/", "http://news.yahoo.com/us"), "crawler");

        T.eq(new RemoveComments().removeComments(new String[]{"/*Test program */", "int main()", "{ ", "  // variable declaration ",
                "int a, b, c;", "/* This is a test", "   multiline  ", "   comment for ", "   testing */", "a = b + c;", "}"}),
             asList("int main()", "{ ", "  ", "int a, b, c;", "a = b + c;", "}"), "comments");
        T.eq(new RemoveComments().removeComments(new String[]{"a/*comment", "line", "more_comment*/b"}), asList("ab"), "comments join");
        T.eq(new RemoveComments().removeComments(new String[]{"a/*/b//*c", "blank", "d*/e"}), asList("ae"), "comments /*/");

        T.eq(new SparseMatrixMultiply().multiply(new int[][]{{1, 0, 0}, {-1, 0, 3}}, new int[][]{{7, 0, 0}, {0, 0, 0}, {0, 0, 1}}),
             new int[][]{{7, 0, 0}, {-7, 0, 3}}, "sparse");
        T.eq(new SparseMatrixMultiply().multiply(new int[][]{{0}}, new int[][]{{0}}), new int[][]{{0}}, "sparse zero");

        T.eq(new Skyline().getSkyline(new int[][]{{2, 9, 10}, {3, 7, 15}, {5, 12, 12}, {15, 20, 10}, {19, 24, 8}}),
             asList(asList(2, 10), asList(3, 15), asList(7, 12), asList(12, 0), asList(15, 10), asList(20, 8), asList(24, 0)), "skyline");
        T.eq(new Skyline().getSkyline(new int[][]{{0, 2, 3}, {2, 5, 3}}), asList(asList(0, 3), asList(5, 0)), "skyline flat");
        T.eq(new Skyline().getSkyline(new int[][]{{1, 2, 1}, {1, 2, 2}, {1, 2, 3}}), asList(asList(1, 3), asList(2, 0)), "skyline same x");

        Node[] bst = new Node[6];
        for (int i = 1; i <= 5; i++) bst[i] = new Node(i);
        bst[4].left = bst[2]; bst[4].right = bst[5]; bst[2].left = bst[1]; bst[2].right = bst[3];
        Node head = new BstToDll().treeToDoublyList(bst[4]);
        List<Integer> forward = new ArrayList<>();
        Node cur = head;
        for (int i = 0; i < 6; i++, cur = cur.right) forward.add(cur.val);
        T.eq(forward, asList(1, 2, 3, 4, 5, 1), "bstToDll forward");
        T.eq(asList(head.left.val, head.left.left.val), asList(5, 4), "bstToDll backward");
        T.eq(new BstToDll().treeToDoublyList(null), null, "bstToDll empty");

        T.eq(new VerticalTraversal().verticalTraversal(T.tree(3, 9, 20, null, null, 15, 7)), asList(asList(9), asList(3, 15), asList(20), asList(7)), "vertical987");
        T.eq(new VerticalTraversal().verticalTraversal(T.tree(1, 2, 3, 4, 5, 6, 7)), asList(asList(4), asList(2), asList(1, 5, 6), asList(3), asList(7)), "vertical987 tie");
        T.eq(new VerticalTraversal().verticalTraversal(T.tree(1, 2, 3, 4, 6, 5, 7)), asList(asList(4), asList(2), asList(1, 5, 6), asList(3), asList(7)), "vertical987 tie order");

        RandomizedCollection col = new RandomizedCollection();
        T.eq(asList(col.insert(1), col.insert(1), col.insert(2)), asList(true, false, true), "multiset insert");
        int ones = 0;
        for (int i = 0; i < 3000; i++) if (col.getRandom() == 1) ones++;
        T.ok(ones > 1700 && ones < 2300, "multiset random weighted (" + ones + ")");
        T.eq(asList(col.remove(1), col.remove(1), col.remove(1), col.remove(2), col.remove(2)), asList(true, true, false, true, false), "multiset remove");
        T.eq(col.insert(2), true, "multiset reinsert");
        RandomizedCollection big = new RandomizedCollection();
        Map<Integer, Integer> model = new HashMap<>();
        Random r = new Random(7);
        for (int i = 0; i < 5000; i++) {
            int v = r.nextInt(20);
            if (r.nextBoolean()) { T.ok(big.insert(v) == (model.getOrDefault(v, 0) == 0), "multiset model insert"); model.merge(v, 1, Integer::sum); }
            else { boolean had = model.getOrDefault(v, 0) > 0; T.ok(big.remove(v) == had, "multiset model remove"); if (had) model.merge(v, -1, Integer::sum); }
        }

        int[] inter = new IntersectArraysII().intersect(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4});
        Arrays.sort(inter);
        T.eq(inter, new int[]{4, 9}, "intersect2");
        T.eq(new IntersectArraysII().intersect(new int[]{1, 2, 2, 1}, new int[]{2, 2}), new int[]{2, 2}, "intersect2 dup");
        T.eq(new IntersectArraysII().intersect(new int[]{1}, new int[]{2}), new int[]{}, "intersect2 none");

        // ---- Databricks: custom rounds ----
        KVStoreWithLoad kv = new KVStoreWithLoad();
        kv.put("a", "1", 5);
        T.eq(asList(kv.get("a", 10), kv.get("b", 10), kv.get("a", 10)), asList("1", null, "1"), "kv get");
        kv.get("a", 200);
        T.near(kv.getLoad(250), 4 / 300.0, "kv getLoad");
        T.near(kv.putLoad(250), 1 / 300.0, "kv putLoad");
        T.near(kv.getLoad(400), 1 / 300.0, "kv getLoad expired");
        kv.get("a", 310);                                   // reuses the bucket of second 10
        T.near(kv.getLoad(310), 2 / 300.0, "kv bucket reuse");
        T.near(kv.putLoad(1000), 0, "kv putLoad idle");

        SnapshotSet<Integer> ss = new SnapshotSet<>();
        ss.add(1); ss.add(2);
        Iterator<Integer> it1 = ss.iterator();
        ss.remove(1); ss.add(3);
        Iterator<Integer> it2 = ss.iterator();
        ss.add(1); ss.remove(2);
        T.eq(drain(it1), asList(1, 2), "snapshot old");
        T.eq(drain(it2), asList(2, 3), "snapshot newer");
        T.eq(drain(ss.iterator()), asList(3, 1), "snapshot now");
        T.eq(asList(ss.contains(1), ss.contains(2), ss.add(3), ss.remove(9)), asList(true, false, false, false), "snapshot set ops");
        SnapshotSet<String> empty = new SnapshotSet<>();
        Iterator<String> e0 = empty.iterator();
        empty.add("x");
        T.eq(e0.hasNext(), false, "snapshot empty");
        try { e0.next(); T.ok(false, "snapshot next past end"); } catch (NoSuchElementException ex) { T.ok(true, "snapshot next past end"); }
        SnapshotSet<Integer> ss2 = new SnapshotSet<>();
        ss2.add(5); ss2.remove(5); ss2.add(5);
        T.eq(drain(ss2.iterator()), asList(5), "snapshot re-add before snapshot");

        Firewall fw = new Firewall();
        fw.addRule("DENY", "10.1.0.0/16");
        fw.addRule("ALLOW", "10.0.0.0/8");
        fw.addRule("ALLOW", "192.168.1.7");
        T.eq(asList(fw.isAllowed("10.1.2.3"), fw.isAllowed("10.2.3.4"), fw.isAllowed("8.8.8.8"),
                    fw.isAllowed("192.168.1.7"), fw.isAllowed("192.168.1.8")), asList(false, true, false, true, false), "firewall");
        fw.addRule("ALLOW", "0.0.0.0/0");
        T.eq(asList(fw.isAllowed("8.8.8.8"), fw.isAllowed("10.1.255.255"), fw.isAllowed("255.255.255.255")), asList(true, false, true), "firewall catch-all");
        Firewall fw2 = new Firewall();
        fw2.addRule("ALLOW", "1.2.3.0/24");
        fw2.addRule("DENY", "1.2.3.4/32");
        T.eq(fw2.isAllowed("1.2.3.4"), true, "firewall first match wins");

        ShiftDivide sd = new ShiftDivide();
        T.eq(sd.divide(17, 5), new int[]{3, 2}, "divide");
        T.eq(sd.divide(0, 7), new int[]{0, 0}, "divide zero");
        T.eq(sd.divide(Integer.MAX_VALUE, 1), new int[]{Integer.MAX_VALUE, 0}, "divide max");
        T.eq(sd.divide(Integer.MAX_VALUE, Integer.MAX_VALUE), new int[]{1, 0}, "divide self");
        Random rd = new Random(11);
        boolean allOk = true;
        for (int i = 0; i < 2000; i++) {
            int a = rd.nextInt(Integer.MAX_VALUE), b = 1 + rd.nextInt(i % 2 == 0 ? 1000 : Integer.MAX_VALUE - 1);
            int[] qr = sd.divide(a, b);
            allOk &= qr[0] == a / b && qr[1] == a % b;
        }
        T.ok(allOk, "divide random");

        List<List<String>> batches = Collections.synchronizedList(new ArrayList<>());
        BufferedLogger logger = new BufferedLogger(16, 10, batches::add);
        ExecutorService producers = Executors.newFixedThreadPool(4);
        for (int t = 0; t < 4; t++) {
            int id = t;
            producers.submit(() -> { for (int i = 0; i < 250; i++) logger.log(id + ":" + i); return null; });
        }
        producers.shutdown();
        T.ok(producers.awaitTermination(10, TimeUnit.SECONDS), "logger producers finish");
        logger.close();
        List<String> all = new ArrayList<>();
        boolean small = true;
        for (List<String> b : batches) { all.addAll(b); small &= b.size() <= 10 && !b.isEmpty(); }
        T.eq(all.size(), 1000, "logger delivers everything");
        T.ok(small, "logger batch size");
        boolean ordered = true;
        int[] lastSeen = {-1, -1, -1, -1};
        for (String m : all) {
            int id = m.charAt(0) - '0', n = Integer.parseInt(m.substring(2));
            ordered &= n == lastSeen[id] + 1;
            lastSeen[id] = n;
        }
        T.ok(ordered, "logger per-thread order");
        BufferedLogger quiet = new BufferedLogger(4, 4, batches::add);
        quiet.close();
        T.ok(true, "logger closes when idle");

        // ---- Replit ----
        OTApply ot = new OTApply();
        T.eq(ot.apply("abcdef", asList(OTApply.Op.skip(1), OTApply.Op.delete(2), OTApply.Op.insert("XY"), OTApply.Op.skip(1))), "aXYdef", "ot apply");
        T.eq(ot.apply("", asList(OTApply.Op.insert("hi"))), "hi", "ot empty doc");
        T.eq(ot.apply("abc", asList(OTApply.Op.skip(3), OTApply.Op.insert("!"))), "abc!", "ot insert at end");
        T.eq(ot.apply("abc", List.of()), "abc", "ot no-op");
        T.eq(asList(ot.isValid("abc", asList(OTApply.Op.skip(2), OTApply.Op.delete(2))), ot.isValid("abc", asList(OTApply.Op.skip(4))),
                    ot.isValid("abc", asList(OTApply.Op.delete(-1))), ot.isValid("abc", asList(OTApply.Op.delete(3)))),
             asList(false, false, false, true), "ot isValid");

        CompressEdits ce = new CompressEdits();
        T.eq(ce.compress("abc", asList(CompressEdits.Action.delete(1, 1), CompressEdits.Action.insert(1, "X"))),
             asList(OTApply.Op.skip(1), OTApply.Op.insert("X"), OTApply.Op.delete(1)), "compress swap");
        List<CompressEdits.Action> typing = new ArrayList<>();
        for (int i = 0; i < 5; i++) typing.add(CompressEdits.Action.insert(i, String.valueOf("hello".charAt(i))));
        T.eq(ce.compress("", typing), asList(OTApply.Op.insert("hello")), "compress typing");
        T.eq(ce.compress("abcd", asList(CompressEdits.Action.insert(4, "x"), CompressEdits.Action.delete(4, 1))), List.of(), "compress no-op");
        T.eq(ce.compress("abcd", asList(CompressEdits.Action.delete(3, 1), CompressEdits.Action.delete(0, 1))),
             asList(OTApply.Op.delete(1), OTApply.Op.skip(2), OTApply.Op.delete(1)), "compress deletes");

        Random rr = new Random(42);
        boolean compressOk = true, transformOk = true, transformTiesOk = true;
        OTTransform tf = new OTTransform();
        for (int round = 0; round < 400; round++) {
            String doc = randomText(rr, rr.nextInt(12));
            StringBuilder direct = new StringBuilder(doc);
            List<CompressEdits.Action> acts = new ArrayList<>();
            for (int k = rr.nextInt(8); k > 0; k--) {
                if (direct.length() == 0 || rr.nextBoolean()) {
                    int pos = rr.nextInt(direct.length() + 1);
                    String txt = randomText(rr, 1 + rr.nextInt(3));
                    acts.add(CompressEdits.Action.insert(pos, txt));
                    direct.insert(pos, txt);
                } else {
                    int pos = rr.nextInt(direct.length()), len = 1 + rr.nextInt(direct.length() - pos);
                    acts.add(CompressEdits.Action.delete(pos, len));
                    direct.delete(pos, pos + len);
                }
            }
            compressOk &= direct.toString().equals(ot.apply(doc, ce.compress(doc, acts)));

            List<OTApply.Op> a = randomOp(rr, doc.length()), b = randomOp(rr, doc.length());
            String viaA = ot.apply(ot.apply(doc, a), tf.transform(b, a, doc.length(), false));
            String viaB = ot.apply(ot.apply(doc, b), tf.transform(a, b, doc.length(), true));
            transformOk &= viaA != null && viaA.equals(viaB);
            List<OTApply.Op> ia = asList(OTApply.Op.insert("A")), ib = asList(OTApply.Op.insert("B"));
            transformTiesOk &= ot.apply(ot.apply(doc, ia), tf.transform(ib, ia, doc.length(), false))
                    .equals(ot.apply(ot.apply(doc, ib), tf.transform(ia, ib, doc.length(), true)));
        }
        T.ok(compressOk, "compress matches direct edits (random)");
        T.ok(transformOk, "transform converges (random)");
        T.ok(transformTiesOk, "transform converges on tied inserts");
        List<OTApply.Op> a = asList(OTApply.Op.skip(1), OTApply.Op.insert("X")), b = asList(OTApply.Op.delete(1));
        T.eq(tf.transform(a, b, 3, true), asList(OTApply.Op.insert("X"), OTApply.Op.skip(2)), "transform example a'");
        T.eq(tf.transform(b, a, 3, false), asList(OTApply.Op.delete(1), OTApply.Op.skip(3)), "transform example b'");
        T.eq(ot.apply(ot.apply("abc", b), tf.transform(a, b, 3, true)), "Xbc", "transform example result");

        TextEditor ed = new TextEditor();
        ed.addText("leetcode");
        T.eq(ed.deleteText(4), 4, "editor delete");
        ed.addText("practice");
        T.eq(asList(ed.cursorRight(3), ed.cursorLeft(8)), asList("etpractice", "leet"), "editor move");
        T.eq(ed.deleteText(10), 4, "editor delete clamp");
        T.eq(asList(ed.cursorLeft(2), ed.cursorRight(6)), asList("", "practi"), "editor edges");

        Allocator mem = new Allocator(10);
        T.eq(asList(mem.allocate(1, 1), mem.allocate(1, 2), mem.allocate(1, 3), mem.freeMemory(2), mem.allocate(3, 4),
                    mem.allocate(1, 1), mem.allocate(1, 1), mem.freeMemory(1), mem.allocate(10, 2), mem.freeMemory(7)),
             asList(0, 1, 2, 1, 3, 1, 6, 3, -1, 0), "allocator");

        TokenBucketLimiter tb = new TokenBucketLimiter(3, 1, 0);
        T.eq(asList(tb.tryAcquire(0), tb.tryAcquire(0), tb.tryAcquire(0), tb.tryAcquire(0)), asList(true, true, true, false), "bucket burst");
        T.eq(asList(tb.tryAcquire(999), tb.tryAcquire(1000), tb.tryAcquire(1000)), asList(false, true, false), "bucket refill exact");
        T.eq(asList(tb.tryAcquire(60_000), tb.tryAcquire(60_000), tb.tryAcquire(60_000), tb.tryAcquire(60_000)), asList(true, true, true, false), "bucket capped");
        T.eq(tb.tryAcquire(59_000), false, "bucket clock backwards");
        TokenBucketLimiter fast = new TokenBucketLimiter(1, 1000, 0);
        T.eq(asList(fast.tryAcquire(0), fast.tryAcquire(0), fast.tryAcquire(1)), asList(true, false, true), "bucket 1000/s");
    }

    static <E> List<E> drain(Iterator<E> it) {
        List<E> out = new ArrayList<>();
        while (it.hasNext()) out.add(it.next());
        return out;
    }

    static String randomText(Random r, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append((char) ('a' + r.nextInt(4)));
        return sb.toString();
    }

    /** A random valid operation over a document of length len. */
    static List<OTApply.Op> randomOp(Random r, int len) {
        List<OTApply.Op> ops = new ArrayList<>();
        int pos = 0;
        while (pos < len || (ops.size() < 3 && r.nextBoolean())) {
            int kind = r.nextInt(3);
            if (kind == 0 || pos == len) { ops.add(OTApply.Op.insert(randomText(r, 1 + r.nextInt(3)))); if (pos == len) break; continue; }
            int n = 1 + r.nextInt(len - pos);
            ops.add(kind == 1 ? OTApply.Op.skip(n) : OTApply.Op.delete(n));
            pos += n;
        }
        return ops;
    }
}

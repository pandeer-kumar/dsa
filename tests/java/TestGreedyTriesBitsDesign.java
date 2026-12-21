import java.util.*;
import static java.util.Arrays.asList;

class TestGreedyTriesBitsDesign {
    record NI(Integer v, List<NestedInteger> l) implements NestedInteger {
        public boolean isInteger() { return v != null; }
        public Integer getInteger() { return v; }
        public List<NestedInteger> getList() { return l; }
    }
    static NestedInteger i(int v) { return new NI(v, null); }
    static NestedInteger l(NestedInteger... xs) { return new NI(null, asList(xs)); }

    static void run() {
        T.eq(new MaximumSubarray().maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}), 6, "kadane");
        T.eq(new MaximumSubarray().maxSubArray(new int[]{-3, -1, -2}), -1, "kadane neg");
        T.eq(new JumpGame().canJump(new int[]{2, 3, 1, 1, 4}), true, "jump"); T.eq(new JumpGame().canJump(new int[]{3, 2, 1, 0, 4}), false, "jump no");
        T.eq(new JumpGameII().jump(new int[]{2, 3, 1, 1, 4}), 2, "jump2"); T.eq(new JumpGameII().jump(new int[]{0}), 0, "jump2 single");
        T.eq(new GasStation().canCompleteCircuit(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5, 1, 2}), 3, "gas");
        T.eq(new GasStation().canCompleteCircuit(new int[]{2, 3, 4}, new int[]{3, 4, 3}), -1, "gas none");
        T.eq(new HandOfStraights().isNStraightHand(new int[]{1, 2, 3, 6, 2, 3, 4, 7, 8}, 3), true, "hand");
        T.eq(new HandOfStraights().isNStraightHand(new int[]{1, 2, 3, 4, 5}, 4), false, "hand no");
        T.eq(new PartitionLabels().partitionLabels("ababcbacadefegdehijhklij"), asList(9, 7, 8), "labels");
        T.eq(new ValidParenthesisString().checkValidString("(*))"), true, "parenStar");
        T.eq(new ValidParenthesisString().checkValidString("(*)"), true, "parenStar 2");
        T.eq(new ValidParenthesisString().checkValidString("(("), false, "parenStar no");
        T.eq(new ValidParenthesisString().checkValidString("*)("), false, "parenStar order");

        Trie trie = new Trie(); trie.insert("apple");
        T.eq(trie.search("apple"), true, "trie"); T.eq(trie.search("app"), false, "trie prefix not word");
        T.eq(trie.startsWith("app"), true, "trie startsWith"); trie.insert("app"); T.eq(trie.search("app"), true, "trie app");
        WordDictionary wd = new WordDictionary(); wd.addWord("bad"); wd.addWord("dad"); wd.addWord("mad");
        T.eq(wd.search("pad"), false, "wd"); T.eq(wd.search("bad"), true, "wd 2"); T.eq(wd.search(".ad"), true, "wd dot"); T.eq(wd.search("b.."), true, "wd dots");
        T.eq(wd.search("b..."), false, "wd long");
        char[][] board = T.chars("oaan", "etae", "ihkr", "iflv");
        T.eq(new TreeSet<>(new WordSearchII().findWords(board, new String[]{"oath", "pea", "eat", "rain"})), new TreeSet<>(asList("eat", "oath")), "wordSearch2");
        T.eq(new WordSearchII().findWords(T.chars("ab", "cd"), new String[]{"abcb"}), asList(), "wordSearch2 none");

        T.eq(new SingleNumber().singleNumber(new int[]{4, 1, 2, 1, 2}), 4, "single");
        T.eq(new HammingWeight().hammingWeight(11), 3, "hamming"); T.eq(new HammingWeight().hammingWeight(-3), 31, "hamming neg");
        T.eq(new CountingBits().countBits(5), new int[]{0, 1, 1, 2, 1, 2}, "countBits");
        T.eq(new ReverseBits().reverseBits(43261596), 964176192, "reverseBits");
        T.eq(new ReverseBits().reverseBits(-3), -1073741825, "reverseBits neg");
        T.eq(new MissingNumber().missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1}), 8, "missing");
        T.eq(new SumTwoIntegers().getSum(2, 3), 5, "sum"); T.eq(new SumTwoIntegers().getSum(-2, 3), 1, "sum neg"); T.eq(new SumTwoIntegers().getSum(-7, -8), -15, "sum negs");
        T.near(new PowXN().myPow(2.0, 10), 1024.0, "pow"); T.near(new PowXN().myPow(2.0, -2), 0.25, "pow neg");
        T.near(new PowXN().myPow(1.0, Integer.MIN_VALUE), 1.0, "pow min"); T.near(new PowXN().myPow(2.1, 3), 9.261, "pow frac");
        int[][] img = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}; new RotateImage().rotate(img);
        T.eq(img, new int[][]{{7, 4, 1}, {8, 5, 2}, {9, 6, 3}}, "rotate");
        T.eq(new SpiralMatrix().spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}), asList(1, 2, 3, 6, 9, 8, 7, 4, 5), "spiral");
        T.eq(new SpiralMatrix().spiralOrder(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}}), asList(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7), "spiral rect");
        T.eq(new SpiralMatrix().spiralOrder(new int[][]{{1}, {2}, {3}}), asList(1, 2, 3), "spiral column");
        int[][] z = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}}; new SetMatrixZeroes().setZeroes(z);
        T.eq(z, new int[][]{{0, 0, 0, 0}, {0, 4, 5, 0}, {0, 3, 1, 0}}, "zeroes");
        int[][] z2 = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}}; new SetMatrixZeroes().setZeroes(z2);
        T.eq(z2, new int[][]{{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}, "zeroes 2");

        LRUCache lru = new LRUCache(2); lru.put(1, 1); lru.put(2, 2);
        T.eq(lru.get(1), 1, "lru"); lru.put(3, 3); T.eq(lru.get(2), -1, "lru evict"); lru.put(4, 4);
        T.eq(lru.get(1), -1, "lru evict 2"); T.eq(lru.get(3), 3, "lru 3"); T.eq(lru.get(4), 4, "lru 4");
        LRUCache lru2 = new LRUCache(2); lru2.put(2, 1); lru2.put(2, 2); T.eq(lru2.get(2), 2, "lru update"); lru2.put(1, 1); lru2.put(4, 1); T.eq(lru2.get(2), -1, "lru update evict");
        LFUCache lfu = new LFUCache(2); lfu.put(1, 1); lfu.put(2, 2); T.eq(lfu.get(1), 1, "lfu"); lfu.put(3, 3);
        T.eq(lfu.get(2), -1, "lfu evict"); T.eq(lfu.get(3), 3, "lfu 3"); lfu.put(4, 4);
        T.eq(lfu.get(1), -1, "lfu evict tie"); T.eq(lfu.get(3), 3, "lfu 3b"); T.eq(lfu.get(4), 4, "lfu 4");
        LFUCache lfu0 = new LFUCache(0); lfu0.put(0, 0); T.eq(lfu0.get(0), -1, "lfu cap 0");
        RandomizedSet rs = new RandomizedSet();
        T.eq(rs.insert(1), true, "rs insert"); T.eq(rs.remove(2), false, "rs remove missing"); T.eq(rs.insert(2), true, "rs insert 2");
        int pick = rs.getRandom(); T.ok(pick == 1 || pick == 2, "rs random"); T.eq(rs.remove(1), true, "rs remove"); T.eq(rs.insert(2), false, "rs dup");
        T.eq(rs.getRandom(), 2, "rs single");
        HitCounter hc = new HitCounter(); hc.hit(1); hc.hit(2); hc.hit(3);
        T.eq(hc.getHits(4), 3, "hits"); hc.hit(300); T.eq(hc.getHits(300), 4, "hits 300"); T.eq(hc.getHits(301), 3, "hits 301");
        hc.hit(601); T.eq(hc.getHits(601), 1, "hits reuse bucket");
        SnapshotArray sa = new SnapshotArray(3); sa.set(0, 5); T.eq(sa.snap(), 0, "snap id"); sa.set(0, 6);
        T.eq(sa.get(0, 0), 5, "snap get"); T.eq(sa.get(1, 0), 0, "snap default"); sa.snap(); T.eq(sa.get(0, 1), 6, "snap get 1");
        List<Integer> flat = new ArrayList<>();
        NestedIterator it = new NestedIterator(asList(l(i(1), i(1)), i(2), l(i(1), i(1))));
        while (it.hasNext()) flat.add(it.next());
        T.eq(flat, asList(1, 1, 2, 1, 1), "nested");
        NestedIterator it2 = new NestedIterator(asList(i(1), l(i(4), l(i(6))), l(), l(l())));
        flat.clear(); while (it2.hasNext()) { it2.hasNext(); flat.add(it2.next()); }
        T.eq(flat, asList(1, 4, 6), "nested deep + idempotent hasNext");

        InMemoryDB db = new InMemoryDB();
        db.set(1, "A", "b", "1"); db.set(2, "A", "a", "2"); db.set(3, "B", "x", "9");
        T.eq(db.get(4, "A", "b"), "1", "db get"); T.eq(db.get(4, "A", "zz"), null, "db get missing"); T.eq(db.get(4, "Q", "zz"), null, "db get missing key");
        T.eq(db.scan(5, "A"), asList("a(2)", "b(1)"), "db scan sorted");
        T.eq(db.delete(6, "A", "a"), true, "db delete"); T.eq(db.delete(6, "A", "a"), false, "db delete twice");
        db.set(7, "A", "bc", "3"); db.set(7, "A", "c", "4");
        T.eq(db.scanByPrefix(8, "A", "b"), asList("b(1)", "bc(3)"), "db prefix");
        db.setWithTtl(10, "T", "f", "v", 5);
        T.eq(db.get(14, "T", "f"), "v", "db ttl alive"); T.eq(db.get(15, "T", "f"), null, "db ttl expired"); T.eq(db.delete(16, "T", "f"), false, "db delete expired");
        db.setWithTtl(20, "T", "g", "w", 10);
        T.eq(db.backup(25), 3, "db backup count");            // A, B, T (g has 5 left)
        db.set(26, "A", "b", "changed"); db.delete(26, "B", "x");
        db.restore(100, 25);
        T.eq(db.get(100, "A", "b"), "1", "db restored value"); T.eq(db.get(100, "B", "x"), "9", "db restored deleted");
        T.eq(db.get(104, "T", "g"), "w", "db restored ttl alive"); T.eq(db.get(105, "T", "g"), null, "db restored ttl expires after remaining");
        db.restore(200, 10); T.eq(db.scan(200, "A"), asList(), "db restore before any backup");
    }
}

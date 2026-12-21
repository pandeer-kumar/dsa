import java.util.*;
import static java.util.Arrays.asList;

/** Round 2 problems: binary search, linked lists, trees, heaps, intervals. */
class TestRound2B {
    static void run() {
        // ---- binary search ----
        SearchInsertPosition sip = new SearchInsertPosition();
        T.eq(sip.searchInsert(new int[]{1, 3, 5, 6}, 5), 2, "insertPos");
        T.eq(sip.searchInsert(new int[]{1, 3, 5, 6}, 2), 1, "insertPos mid");
        T.eq(sip.searchInsert(new int[]{1, 3, 5, 6}, 7), 4, "insertPos end");
        T.eq(new FirstLastPosition().searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8), new int[]{3, 4}, "range");
        T.eq(new FirstLastPosition().searchRange(new int[]{5, 7, 7, 8, 8, 10}, 6), new int[]{-1, -1}, "range none");
        T.eq(new FirstLastPosition().searchRange(new int[]{}, 0), new int[]{-1, -1}, "range empty");
        T.eq(new FirstLastPosition().searchRange(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}, Integer.MAX_VALUE), new int[]{0, 1}, "range max");
        T.eq(new ShipWithinDays().shipWithinDays(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5), 15, "ship");
        T.eq(new ShipWithinDays().shipWithinDays(new int[]{3, 2, 2, 4, 1, 4}, 3), 6, "ship 2");
        T.eq(new ShipWithinDays().shipWithinDays(new int[]{1, 2, 3, 1, 1}, 4), 3, "ship 3");
        T.eq(new SingleElementSorted().singleNonDuplicate(new int[]{1, 1, 2, 3, 3, 4, 4, 8, 8}), 2, "single");
        T.eq(new SingleElementSorted().singleNonDuplicate(new int[]{3, 3, 7, 7, 10, 11, 11}), 10, "single 2");
        T.eq(new SingleElementSorted().singleNonDuplicate(new int[]{1}), 1, "single one");
        T.eq(new KClosestElements().findClosestElements(new int[]{1, 2, 3, 4, 5}, 4, 3), asList(1, 2, 3, 4), "kClosest");
        T.eq(new KClosestElements().findClosestElements(new int[]{1, 2, 3, 4, 5}, 4, -1), asList(1, 2, 3, 4), "kClosest left");
        T.eq(new KClosestElements().findClosestElements(new int[]{1, 1, 2, 3, 4, 5}, 2, 6), asList(4, 5), "kClosest right");
        T.eq(new KthSmallestMatrix().kthSmallest(new int[][]{{1, 5, 9}, {10, 11, 13}, {12, 13, 15}}, 8), 13, "kthMatrix");
        T.eq(new KthSmallestMatrix().kthSmallest(new int[][]{{-5}}, 1), -5, "kthMatrix 1");
        T.eq(new KthSmallestMatrix().kthSmallest(new int[][]{{1, 2}, {1, 3}}, 2), 1, "kthMatrix dup");

        // ---- linked lists ----
        T.eq(new MiddleOfList().middleNode(T.list(1, 2, 3, 4, 5)).val, 3, "middle odd");
        T.eq(new MiddleOfList().middleNode(T.list(1, 2, 3, 4, 5, 6)).val, 4, "middle even");
        T.eq(new PalindromeLinkedList().isPalindrome(T.list(1, 2, 2, 1)), true, "palList");
        T.eq(new PalindromeLinkedList().isPalindrome(T.list(1, 2, 3, 2, 1)), true, "palList odd");
        T.eq(new PalindromeLinkedList().isPalindrome(T.list(1, 2)), false, "palList no");
        ListNode shared = T.list(8, 4, 5);
        ListNode a = T.list(4, 1); a.next.next = shared;
        ListNode b = T.list(5, 6, 1); b.next.next.next = shared;
        T.eq(new IntersectionTwoLists().getIntersectionNode(a, b) == shared, true, "intersect");
        T.eq(new IntersectionTwoLists().getIntersectionNode(T.list(1, 2), T.list(3)), null, "intersect none");
        ListNode cyc = T.list(3, 2, 0, -4); cyc.next.next.next.next = cyc.next;
        T.eq(new LinkedListCycleII().detectCycle(cyc) == cyc.next, true, "cycle2");
        ListNode self = T.list(1); self.next = self;
        T.eq(new LinkedListCycleII().detectCycle(self) == self, true, "cycle2 self");
        T.eq(new LinkedListCycleII().detectCycle(T.list(1, 2)), null, "cycle2 none");
        T.eq(new RotateList().rotateRight(T.list(1, 2, 3, 4, 5), 2), T.list(4, 5, 1, 2, 3), "rotateList");
        T.eq(new RotateList().rotateRight(T.list(0, 1, 2), 4), T.list(2, 0, 1), "rotateList big k");
        T.eq(new RotateList().rotateRight(null, 1), null, "rotateList empty");
        T.eq(new SortList().sortList(T.list(4, 2, 1, 3)), T.list(1, 2, 3, 4), "sortList");
        T.eq(new SortList().sortList(T.list(-1, 5, 3, 4, 0)), T.list(-1, 0, 3, 4, 5), "sortList 2");

        // ---- trees ----
        T.eq(new SymmetricTree().isSymmetric(T.tree(1, 2, 2, 3, 4, 4, 3)), true, "symmetric");
        T.eq(new SymmetricTree().isSymmetric(T.tree(1, 2, 2, null, 3, null, 3)), false, "symmetric no");
        TreeNode bst = new SortedArrayToBST().sortedArrayToBST(new int[]{-10, -3, 0, 5, 9});
        List<Integer> inorder = new ArrayList<>(); inorderOf(bst, inorder);
        T.eq(inorder, asList(-10, -3, 0, 5, 9), "toBST inorder");
        T.ok(height(bst) <= 3, "toBST balanced");
        T.eq(new RangeSumBST().rangeSumBST(T.tree(10, 5, 15, 3, 7, null, 18), 7, 15), 32, "rangeSum");
        T.eq(new RangeSumBST().rangeSumBST(T.tree(10, 5, 15, 3, 7, 13, 18, 1, null, 6), 6, 10), 23, "rangeSum 2");
        T.eq(new ZigzagLevelOrder().zigzagLevelOrder(T.tree(3, 9, 20, null, null, 15, 7)), asList(asList(3), asList(20, 9), asList(15, 7)), "zigzag");
        T.eq(new ZigzagLevelOrder().zigzagLevelOrder(T.tree(1, 2, 3, 4, null, null, 5)), asList(asList(1), asList(3, 2), asList(4, 5)), "zigzag 2");
        TreeNode ps = T.tree(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1);
        T.eq(new PathSumII().pathSum(ps, 22), asList(asList(5, 4, 11, 2), asList(5, 8, 4, 5)), "pathSum2");
        T.eq(new PathSumIII().pathSum(T.tree(10, 5, -3, 3, 2, null, 11, 3, -2, null, 1), 8), 3, "pathSum3");
        T.eq(new PathSumIII().pathSum(ps, 22), 3, "pathSum3 b");
        T.eq(new PathSumIII().pathSum(T.tree(1000000000, 1000000000, null, 294967296, null, 1000000000, null, 1000000000, null, 1000000000), 0), 0, "pathSum3 overflow");
        TreeNode dk = T.tree(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        T.eq(T.sorted(new DistanceK().distanceK(dk, T.find(dk, 5), 2)), asList(1, 4, 7), "distanceK");
        T.eq(new DistanceK().distanceK(dk, T.find(dk, 5), 0), asList(5), "distanceK 0");
        T.eq(new DistanceK().distanceK(T.tree(1), T.tree(1), 3), asList(), "distanceK far");
        TreeNode fl = T.tree(1, 2, 5, 3, 4, null, 6); new FlattenTree().flatten(fl);
        T.eq(T.level(fl), "[1, null, 2, null, 3, null, 4, null, 5, null, 6]", "flatten");
        TreeNode del = new DeleteNodeBST().deleteNode(T.tree(5, 3, 6, 2, 4, null, 7), 3);
        List<Integer> din = new ArrayList<>(); inorderOf(del, din);
        T.eq(din, asList(2, 4, 5, 6, 7), "deleteBST");
        TreeNode del2 = new DeleteNodeBST().deleteNode(T.tree(5, 3, 6, 2, 4, null, 7), 5);
        List<Integer> din2 = new ArrayList<>(); inorderOf(del2, din2);
        T.eq(din2, asList(2, 3, 4, 6, 7), "deleteBST root");
        T.eq(new DeleteNodeBST().deleteNode(T.tree(5), 5), null, "deleteBST only");
        T.eq(T.level(new DeleteNodeBST().deleteNode(T.tree(5, 3, 6), 0)), "[5, 3, 6]", "deleteBST missing");
        BSTIterator it = new BSTIterator(T.tree(7, 3, 15, null, null, 9, 20));
        List<Integer> seq = new ArrayList<>();
        while (it.hasNext()) seq.add(it.next());
        T.eq(seq, asList(3, 7, 9, 15, 20), "bstIterator");

        // ---- heaps ----
        T.eq(new TopKFrequentWords().topKFrequent(new String[]{"i", "love", "leetcode", "i", "love", "coding"}, 2), asList("i", "love"), "topKWords");
        T.eq(new TopKFrequentWords().topKFrequent(new String[]{"the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"}, 4),
             asList("the", "is", "sunny", "day"), "topKWords 2");
        for (String s : new String[]{"aab", "aaabbc", "vvvlo", "a", "abcabc"}) {
            String r = new ReorganizeString().reorganizeString(s);
            boolean okAdj = r.length() == s.length();
            for (int i = 1; i < r.length(); i++) okAdj &= r.charAt(i) != r.charAt(i - 1);
            char[] x = r.toCharArray(), y = s.toCharArray(); Arrays.sort(x); Arrays.sort(y);
            T.ok(okAdj && Arrays.equals(x, y), "reorganize " + s);
        }
        T.eq(new ReorganizeString().reorganizeString("aaab"), "", "reorganize impossible");
        T.eq(new KPairsSmallestSums().kSmallestPairs(new int[]{1, 7, 11}, new int[]{2, 4, 6}, 3), asList(asList(1, 2), asList(1, 4), asList(1, 6)), "kPairs");
        T.eq(new KPairsSmallestSums().kSmallestPairs(new int[]{1, 2}, new int[]{3}, 3), asList(asList(1, 3), asList(2, 3)), "kPairs short");
        T.eq(new SingleThreadedCPU().getOrder(new int[][]{{1, 2}, {2, 4}, {3, 2}, {4, 1}}), new int[]{0, 2, 3, 1}, "cpu");
        T.eq(new SingleThreadedCPU().getOrder(new int[][]{{7, 10}, {7, 12}, {7, 5}, {7, 4}, {7, 2}}), new int[]{4, 3, 2, 0, 1}, "cpu same time");
        T.eq(new SingleThreadedCPU().getOrder(new int[][]{{5, 2}, {100, 1}}), new int[]{0, 1}, "cpu idle jump");
        T.eq(new IPO().findMaximizedCapital(2, 0, new int[]{1, 2, 3}, new int[]{0, 1, 1}), 4, "ipo");
        T.eq(new IPO().findMaximizedCapital(3, 0, new int[]{1, 2, 3}, new int[]{0, 1, 2}), 6, "ipo 2");
        T.eq(new IPO().findMaximizedCapital(1, 0, new int[]{5}, new int[]{1}), 0, "ipo none");

        // ---- intervals ----
        T.eq(new IntervalIntersections().intervalIntersection(new int[][]{{0, 2}, {5, 10}, {13, 23}, {24, 25}}, new int[][]{{1, 5}, {8, 12}, {15, 24}, {25, 26}}),
             new int[][]{{1, 2}, {5, 5}, {8, 10}, {15, 23}, {24, 24}, {25, 25}}, "intersections");
        T.eq(new MinArrowsBalloons().findMinArrowShots(new int[][]{{10, 16}, {2, 8}, {1, 6}, {7, 12}}), 2, "arrows");
        T.eq(new MinArrowsBalloons().findMinArrowShots(new int[][]{{1, 2}, {3, 4}, {5, 6}, {7, 8}}), 4, "arrows apart");
        T.eq(new MinArrowsBalloons().findMinArrowShots(new int[][]{{-2147483646, -2147483645}, {2147483646, 2147483647}}), 2, "arrows extremes");
        MyCalendar cal = new MyCalendar();
        T.eq(cal.book(10, 20) + "," + cal.book(15, 25) + "," + cal.book(20, 30) + "," + cal.book(5, 10) + "," + cal.book(5, 11), "true,false,true,true,false", "calendar");
        List<int[]> free = new EmployeeFreeTime().employeeFreeTime(asList(asList(new int[]{1, 2}, new int[]{5, 6}), asList(new int[]{1, 3}), asList(new int[]{4, 10})));
        T.eq(free.toArray(new int[0][]), new int[][]{{3, 4}}, "freeTime");
        List<int[]> free2 = new EmployeeFreeTime().employeeFreeTime(asList(asList(new int[]{1, 3}, new int[]{6, 7}), asList(new int[]{2, 4}), asList(new int[]{2, 5}, new int[]{9, 12})));
        T.eq(free2.toArray(new int[0][]), new int[][]{{5, 6}, {7, 9}}, "freeTime 2");
    }

    static void inorderOf(TreeNode n, List<Integer> out) {
        if (n == null) return;
        inorderOf(n.left, out); out.add(n.val); inorderOf(n.right, out);
    }
    static int height(TreeNode n) { return n == null ? 0 : 1 + Math.max(height(n.left), height(n.right)); }
}

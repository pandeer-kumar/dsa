import java.util.*;

class TestSearchLists {
    static void run() {
        T.eq(new BinarySearch().search(new int[]{-1, 0, 3, 5, 9, 12}, 9), 4, "bs");
        T.eq(new BinarySearch().search(new int[]{-1, 0, 3, 5, 9, 12}, 2), -1, "bs miss");
        T.eq(new BinarySearch().search(new int[]{5}, 5), 0, "bs single");
        int[][] mx = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        T.eq(new Search2DMatrix().searchMatrix(mx, 3), true, "2d"); T.eq(new Search2DMatrix().searchMatrix(mx, 13), false, "2d miss");
        T.eq(new KokoBananas().minEatingSpeed(new int[]{3, 6, 7, 11}, 8), 4, "koko");
        T.eq(new KokoBananas().minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5), 30, "koko 2");
        T.eq(new KokoBananas().minEatingSpeed(new int[]{1000000000}, 2), 500000000, "koko big");
        T.eq(new FindMinRotated().findMin(new int[]{4, 5, 6, 7, 0, 1, 2}), 0, "minRot");
        T.eq(new FindMinRotated().findMin(new int[]{11, 13, 15, 17}), 11, "minRot sorted");
        T.eq(new FindMinRotated().findMin(new int[]{2, 1}), 1, "minRot 2");
        T.eq(new SearchRotated().search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0), 4, "searchRot");
        T.eq(new SearchRotated().search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3), -1, "searchRot miss");
        T.eq(new SearchRotated().search(new int[]{3, 1}, 1), 1, "searchRot 2");
        int p = new FindPeak().findPeakElement(new int[]{1, 2, 1, 3, 5, 6, 4});
        T.ok(p == 1 || p == 5, "peak");
        TimeMap tm = new TimeMap(); tm.set("foo", "bar", 1);
        T.eq(tm.get("foo", 1), "bar", "timemap"); T.eq(tm.get("foo", 3), "bar", "timemap floor");
        tm.set("foo", "bar2", 4); T.eq(tm.get("foo", 4), "bar2", "timemap 4"); T.eq(tm.get("foo", 0), "", "timemap before"); T.eq(tm.get("x", 9), "", "timemap missing");
        T.eq(new SplitArrayLargestSum().splitArray(new int[]{7, 2, 5, 10, 8}, 2), 18, "split");
        T.eq(new SplitArrayLargestSum().splitArray(new int[]{1, 4, 4}, 3), 4, "split 2");
        T.near(new MedianTwoSortedArrays().findMedianSortedArrays(new int[]{1, 3}, new int[]{2}), 2.0, "median");
        T.near(new MedianTwoSortedArrays().findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4}), 2.5, "median 2");
        T.near(new MedianTwoSortedArrays().findMedianSortedArrays(new int[]{}, new int[]{1}), 1.0, "median empty");
        Random r = new Random(1);
        for (int t = 0; t < 300; t++) {
            int[] a = r.ints(r.nextInt(6), -20, 20).sorted().toArray(), b = r.ints(1 + r.nextInt(6), -20, 20).sorted().toArray();
            int[] all = new int[a.length + b.length]; System.arraycopy(a, 0, all, 0, a.length); System.arraycopy(b, 0, all, a.length, b.length); Arrays.sort(all);
            int n = all.length; double exp = n % 2 == 1 ? all[n / 2] : (all[n / 2 - 1] + all[n / 2]) / 2.0;
            T.near(new MedianTwoSortedArrays().findMedianSortedArrays(a, b), exp, "median random " + t);
        }

        T.eq(new ReverseList().reverseList(T.list(1, 2, 3, 4, 5)), T.list(5, 4, 3, 2, 1), "reverse");
        T.eq(new ReverseList().reverseList(null), null, "reverse null");
        T.eq(new MergeTwoLists().mergeTwoLists(T.list(1, 2, 4), T.list(1, 3, 4)), T.list(1, 1, 2, 3, 4, 4), "merge2");
        ListNode cyc = T.list(3, 2, 0, -4); cyc.next.next.next.next = cyc.next;
        T.eq(new LinkedListCycle().hasCycle(cyc), true, "cycle"); T.eq(new LinkedListCycle().hasCycle(T.list(1, 2)), false, "no cycle");
        T.eq(new RemoveNthFromEnd().removeNthFromEnd(T.list(1, 2, 3, 4, 5), 2), T.list(1, 2, 3, 5), "removeNth");
        T.eq(new RemoveNthFromEnd().removeNthFromEnd(T.list(1), 1), null, "removeNth only");
        ListNode ro = T.list(1, 2, 3, 4, 5); new ReorderList().reorderList(ro); T.eq(ro, T.list(1, 5, 2, 4, 3), "reorder odd");
        ListNode ro2 = T.list(1, 2, 3, 4); new ReorderList().reorderList(ro2); T.eq(ro2, T.list(1, 4, 2, 3), "reorder even");
        T.eq(new AddTwoNumbers().addTwoNumbers(T.list(2, 4, 3), T.list(5, 6, 4)), T.list(7, 0, 8), "add2");
        T.eq(new AddTwoNumbers().addTwoNumbers(T.list(9, 9, 9), T.list(1)), T.list(0, 0, 0, 1), "add2 carry");
        Node a = new Node(7), b = new Node(13), c = new Node(11); a.next = b; b.next = c; b.random = a; c.random = c;
        Node cp = new CopyRandomList().copyRandomList(a);
        T.ok(cp != a && cp.val == 7 && cp.next.val == 13 && cp.next.random == cp && cp.next.next.random == cp.next.next && cp.random == null, "copyRandom");
        T.eq(new MergeKLists().mergeKLists(new ListNode[]{T.list(1, 4, 5), T.list(1, 3, 4), T.list(2, 6), null}), T.list(1, 1, 2, 3, 4, 4, 5, 6), "mergeK");
        T.eq(new MergeKLists().mergeKLists(new ListNode[]{}), null, "mergeK empty");
        T.eq(new ReverseKGroup().reverseKGroup(T.list(1, 2, 3, 4, 5), 2), T.list(2, 1, 4, 3, 5), "kgroup 2");
        T.eq(new ReverseKGroup().reverseKGroup(T.list(1, 2, 3, 4, 5), 3), T.list(3, 2, 1, 4, 5), "kgroup 3");
        T.eq(new ReverseKGroup().reverseKGroup(T.list(1, 2, 3, 4), 4), T.list(4, 3, 2, 1), "kgroup all");
    }
}

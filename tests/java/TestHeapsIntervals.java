import java.util.*;

class TestHeapsIntervals {
    static void run() {
        KthLargest kl = new KthLargest(3, new int[]{4, 5, 8, 2});
        T.eq(kl.add(3), 4, "kthStream"); T.eq(kl.add(5), 5, "kthStream 2"); T.eq(kl.add(10), 5, "kthStream 3"); T.eq(kl.add(9), 8, "kthStream 4");
        T.eq(new LastStoneWeight().lastStoneWeight(new int[]{2, 7, 4, 1, 8, 1}), 1, "stones");
        int[][] kc = new KClosestPoints().kClosest(new int[][]{{3, 3}, {5, -1}, {-2, 4}}, 2);
        Arrays.sort(kc, (a, b) -> a[0] - b[0]);
        T.eq(kc, new int[][]{{-2, 4}, {3, 3}}, "kClosest");
        T.eq(new KthLargestArray().findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2), 5, "kthArray");
        T.eq(new KthLargestArray().findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4), 4, "kthArray dup");
        Random r = new Random(3);
        for (int t = 0; t < 200; t++) {
            int[] a = r.ints(1 + r.nextInt(30), -5, 5).toArray(); int k = 1 + r.nextInt(a.length);
            int[] s = T.sorted(a);
            T.eq(new KthLargestArray().findKthLargest(a.clone(), k), s[s.length - k], "kthArray random " + t);
        }
        T.eq(new TaskScheduler().leastInterval("AAABBB".toCharArray(), 2), 8, "tasks");
        T.eq(new TaskScheduler().leastInterval("ACABDB".toCharArray(), 1), 6, "tasks 2");
        T.eq(new TaskScheduler().leastInterval("AAABBB".toCharArray(), 3), 10, "tasks 3");
        MedianFinder mf = new MedianFinder(); mf.addNum(1); mf.addNum(2);
        T.near(mf.findMedian(), 1.5, "median"); mf.addNum(3); T.near(mf.findMedian(), 2.0, "median 2");
        MedianFinder mf2 = new MedianFinder(); for (int x : new int[]{5, 15, 1, 3}) mf2.addNum(x); T.near(mf2.findMedian(), 4.0, "median 3");

        T.eq(new MergeIntervals().merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}}), new int[][]{{1, 6}, {8, 10}, {15, 18}}, "merge");
        T.eq(new MergeIntervals().merge(new int[][]{{1, 4}, {2, 3}}), new int[][]{{1, 4}}, "merge contained");
        T.eq(new InsertInterval().insert(new int[][]{{1, 3}, {6, 9}}, new int[]{2, 5}), new int[][]{{1, 5}, {6, 9}}, "insert");
        T.eq(new InsertInterval().insert(new int[][]{{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}}, new int[]{4, 8}), new int[][]{{1, 2}, {3, 10}, {12, 16}}, "insert 2");
        T.eq(new InsertInterval().insert(new int[][]{}, new int[]{5, 7}), new int[][]{{5, 7}}, "insert empty");
        T.eq(new NonOverlappingIntervals().eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}}), 1, "nonOverlap");
        T.eq(new NonOverlappingIntervals().eraseOverlapIntervals(new int[][]{{1, 2}, {1, 2}, {1, 2}}), 2, "nonOverlap 2");
        T.eq(new MeetingRooms().canAttendMeetings(new int[][]{{0, 30}, {5, 10}, {15, 20}}), false, "rooms1");
        T.eq(new MeetingRooms().canAttendMeetings(new int[][]{{7, 10}, {2, 4}}), true, "rooms1 ok");
        T.eq(new MeetingRoomsII().minMeetingRooms(new int[][]{{0, 30}, {5, 10}, {15, 20}}), 2, "rooms2");
        T.eq(new MeetingRoomsII().minMeetingRooms(new int[][]{{1, 5}, {5, 10}}), 1, "rooms2 touch");
        T.eq(new MinIntervalQuery().minInterval(new int[][]{{1, 4}, {2, 4}, {3, 6}, {4, 4}}, new int[]{2, 3, 4, 5}), new int[]{3, 3, 1, 4}, "minIntervalQuery");
        T.eq(new MinIntervalQuery().minInterval(new int[][]{{2, 3}, {2, 5}, {1, 8}, {20, 25}}, new int[]{2, 19, 5, 22}), new int[]{2, -1, 4, 6}, "minIntervalQuery 2");
    }
}

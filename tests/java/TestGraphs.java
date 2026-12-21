import java.util.*;
import static java.util.Arrays.asList;

class TestGraphs {
    static void run() {
        T.eq(new NumberOfIslands().numIslands(T.chars("11110", "11010", "11000", "00000")), 1, "islands");
        T.eq(new NumberOfIslands().numIslands(T.chars("11000", "11000", "00100", "00011")), 3, "islands 3");
        T.eq(new MaxAreaOfIsland().maxAreaOfIsland(T.grid("0010000", "0111000", "0000011", "0000011")), 4, "maxArea");
        Node n1 = new Node(1), n2 = new Node(2), n3 = new Node(3), n4 = new Node(4);
        n1.neighbors.addAll(asList(n2, n4)); n2.neighbors.addAll(asList(n1, n3)); n3.neighbors.addAll(asList(n2, n4)); n4.neighbors.addAll(asList(n1, n3));
        Node c1 = new CloneGraph().cloneGraph(n1);
        T.ok(c1 != n1 && c1.val == 1 && c1.neighbors.size() == 2 && c1.neighbors.get(0).neighbors.get(0) == c1
             && c1.neighbors.get(1).val == 4 && c1.neighbors.get(1) != n4, "cloneGraph");
        T.eq(new RottingOranges().orangesRotting(T.grid("211", "110", "011")), 4, "rotting");
        T.eq(new RottingOranges().orangesRotting(T.grid("211", "011", "101")), -1, "rotting impossible");
        T.eq(new RottingOranges().orangesRotting(T.grid("02")), 0, "rotting none fresh");
        int[][] h = {{1, 2, 2, 3, 5}, {3, 2, 3, 4, 4}, {2, 4, 5, 3, 1}, {6, 7, 1, 4, 5}, {5, 1, 1, 2, 4}};
        T.eq(T.normKeepInner(new PacificAtlantic().pacificAtlantic(h)),
             T.normKeepInner(asList(asList(0, 4), asList(1, 3), asList(1, 4), asList(2, 2), asList(3, 0), asList(3, 1), asList(4, 0))), "pacAtl");
        char[][] b = T.chars("XXXX", "XOOX", "XXOX", "XOXX");
        new SurroundedRegions().solve(b);
        T.eq(b, T.chars("XXXX", "XXXX", "XXXX", "XOXX"), "surrounded");
        T.eq(new CourseSchedule().canFinish(2, new int[][]{{1, 0}}), true, "courses");
        T.eq(new CourseSchedule().canFinish(2, new int[][]{{1, 0}, {0, 1}}), false, "courses cycle");
        int[] order = new CourseScheduleII().findOrder(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}});
        T.eq(order.length, 4, "order len");
        int[] pos = new int[4]; for (int i = 0; i < 4; i++) pos[order[i]] = i;
        T.ok(pos[0] < pos[1] && pos[0] < pos[2] && pos[1] < pos[3] && pos[2] < pos[3], "order valid");
        T.eq(new CourseScheduleII().findOrder(2, new int[][]{{0, 1}, {1, 0}}), new int[0], "order cycle");
        T.eq(new ConnectedComponents().countComponents(5, new int[][]{{0, 1}, {1, 2}, {3, 4}}), 2, "components");
        T.eq(new ConnectedComponents().countComponents(5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}}), 1, "components 1");
        T.eq(new GraphValidTree().validTree(5, new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 4}}), true, "validTree");
        T.eq(new GraphValidTree().validTree(5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {1, 3}, {1, 4}}), false, "validTree cycle");
        T.eq(new GraphValidTree().validTree(4, new int[][]{{0, 1}, {2, 3}, {1, 2}}), true, "validTree chain");
        T.eq(new ShortestPathBinaryMatrix().shortestPathBinaryMatrix(new int[][]{{0, 0, 0}, {1, 1, 0}, {1, 1, 0}}), 4, "spbm");
        T.eq(new ShortestPathBinaryMatrix().shortestPathBinaryMatrix(new int[][]{{0, 1}, {1, 0}}), 2, "spbm diag");
        T.eq(new ShortestPathBinaryMatrix().shortestPathBinaryMatrix(new int[][]{{1, 0, 0}, {1, 1, 0}, {1, 1, 0}}), -1, "spbm blocked");
        T.eq(new ShortestPathBinaryMatrix().shortestPathBinaryMatrix(new int[][]{{0}}), 1, "spbm 1x1");
        T.eq(new WordLadder().ladderLength("hit", "cog", asList("hot", "dot", "dog", "lot", "log", "cog")), 5, "ladder");
        T.eq(new WordLadder().ladderLength("hit", "cog", asList("hot", "dot", "dog", "lot", "log")), 0, "ladder none");
    }
}

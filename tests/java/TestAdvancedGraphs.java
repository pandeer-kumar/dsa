import java.util.*;
import static java.util.Arrays.asList;

class TestAdvancedGraphs {
    static void run() {
        T.eq(new NetworkDelay().networkDelayTime(new int[][]{{2, 1, 1}, {2, 3, 1}, {3, 4, 1}}, 4, 2), 2, "delay");
        T.eq(new NetworkDelay().networkDelayTime(new int[][]{{1, 2, 1}}, 2, 2), -1, "delay unreachable");
        T.eq(new SwimInRisingWater().swimInWater(new int[][]{{0, 2}, {1, 3}}), 3, "swim");
        T.eq(new SwimInRisingWater().swimInWater(new int[][]{{0, 1, 2, 3, 4}, {24, 23, 22, 21, 5}, {12, 13, 14, 15, 16}, {11, 17, 18, 19, 20}, {10, 9, 8, 7, 6}}), 16, "swim 2");
        T.eq(new CheapestFlights().findCheapestPrice(4, new int[][]{{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}}, 0, 3, 1), 700, "flights");
        T.eq(new CheapestFlights().findCheapestPrice(3, new int[][]{{0, 1, 100}, {1, 2, 100}, {0, 2, 500}}, 0, 2, 1), 200, "flights 2");
        T.eq(new CheapestFlights().findCheapestPrice(3, new int[][]{{0, 1, 100}, {1, 2, 100}, {0, 2, 500}}, 0, 2, 0), 500, "flights 0 stops");
        T.eq(new MinCostConnectPoints().minCostConnectPoints(new int[][]{{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}}), 20, "mst");
        T.eq(new MinCostConnectPoints().minCostConnectPoints(new int[][]{{0, 0}}), 0, "mst single");
        T.eq(new RedundantConnection().findRedundantConnection(new int[][]{{1, 2}, {1, 3}, {2, 3}}), new int[]{2, 3}, "redundant");
        T.eq(new RedundantConnection().findRedundantConnection(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}), new int[]{1, 4}, "redundant 2");
        List<List<String>> acc = asList(
            asList("John", "johnsmith@mail.com", "john_newyork@mail.com"),
            asList("John", "johnsmith@mail.com", "john00@mail.com"),
            asList("Mary", "mary@mail.com"),
            asList("John", "johnnybravo@mail.com"));
        T.eq(T.normKeepInner(new AccountsMerge().accountsMerge(acc)), T.normKeepInner(asList(
            asList("John", "john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"),
            asList("Mary", "mary@mail.com"), asList("John", "johnnybravo@mail.com"))), "accounts");
        T.eq(new AlienDictionary().alienOrder(new String[]{"wrt", "wrf", "er", "ett", "rftt"}), "wertf", "alien");
        T.eq(new AlienDictionary().alienOrder(new String[]{"z", "x", "z"}), "", "alien cycle");
        T.eq(new AlienDictionary().alienOrder(new String[]{"abc", "ab"}), "", "alien prefix");
        T.eq(new AlienDictionary().alienOrder(new String[]{"z", "x"}), "zx", "alien simple");
    }
}

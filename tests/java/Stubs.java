import java.util.*;

// The node types LeetCode provides, so sheet solutions compile unchanged.
class TreeNode {
    int val; TreeNode left, right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) { this.val = val; this.left = left; this.right = right; }
}
class ListNode {
    int val; ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
/** LeetCode reuses the name Node: graph node (neighbors) and random-pointer list node (next, random). */
class Node {
    int val; Node next, random, left, right; List<Node> neighbors = new ArrayList<>();
    Node() {}
    Node(int val) { this.val = val; }
    Node(int val, List<Node> neighbors) { this.val = val; this.neighbors = neighbors; }
}
/** LeetCode's NestedInteger interface (Flatten Nested List Iterator). */
interface NestedInteger {
    boolean isInteger();
    Integer getInteger();
    List<NestedInteger> getList();
}
/** LeetCode's HtmlParser (Web Crawler Multithreaded). */
interface HtmlParser {
    List<String> getUrls(String url);
}

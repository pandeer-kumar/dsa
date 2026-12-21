import java.util.*;

/** Tiny assertion helpers shared by the sheet tests (no JUnit needed). */
final class T {
    static int pass = 0, fail = 0;
    static final List<String> failures = new ArrayList<>();

    static void section(String name) { System.out.println("-- " + name); }

    static void eq(Object actual, Object expected, String label) {
        if (show(actual).equals(show(expected))) pass++;
        else { fail++; failures.add(label + ": expected " + show(expected) + " but got " + show(actual)); }
    }
    static void ok(boolean cond, String label) { eq(cond, true, label); }
    static void near(double actual, double expected, String label) {
        if (Math.abs(actual - expected) < 1e-6) pass++; else eq(actual, expected, label);
    }

    static String show(Object o) {
        if (o == null) return "null";
        if (o instanceof int[] a) return Arrays.toString(a);
        if (o instanceof long[] a) return Arrays.toString(a);
        if (o instanceof char[] a) return Arrays.toString(a);
        if (o instanceof boolean[] a) return Arrays.toString(a);
        if (o instanceof double[] a) return Arrays.toString(a);
        if (o instanceof Object[] a) return Arrays.deepToString(a);
        if (o instanceof ListNode n) return show(toArr(n));
        return String.valueOf(o);
    }

    static void summary() {
        for (String f : failures) System.out.println("FAIL " + f);
        System.out.println(pass + " passed, " + fail + " failed");
        if (fail > 0) System.exit(1);
    }

    // ---- builders ----
    static ListNode list(int... v) {
        ListNode dummy = new ListNode(0), cur = dummy;
        for (int x : v) { cur.next = new ListNode(x); cur = cur.next; }
        return dummy.next;
    }
    static int[] toArr(ListNode n) {
        List<Integer> out = new ArrayList<>();
        for (int guard = 0; n != null && guard < 10_000; n = n.next, guard++) out.add(n.val);
        return out.stream().mapToInt(i -> i).toArray();
    }
    /** Level-order builder, LeetCode style: tree(3, 9, 20, null, null, 15, 7). */
    static TreeNode tree(Integer... v) {
        if (v.length == 0 || v[0] == null) return null;
        TreeNode root = new TreeNode(v[0]);
        Deque<TreeNode> q = new ArrayDeque<>(List.of(root));
        int i = 1;
        while (i < v.length) {
            TreeNode cur = q.poll();
            if (i < v.length && v[i] != null) { cur.left = new TreeNode(v[i]); q.add(cur.left); } i++;
            if (i < v.length && v[i] != null) { cur.right = new TreeNode(v[i]); q.add(cur.right); } i++;
        }
        return root;
    }
    static String level(TreeNode root) {               // serialize back to level order
        List<String> out = new ArrayList<>();
        Deque<TreeNode> q = new ArrayDeque<>(); q.add(root == null ? NIL : root);
        while (!q.isEmpty()) {
            TreeNode n = q.poll();
            if (n == NIL) { out.add("null"); continue; }
            out.add(String.valueOf(n.val));
            q.add(n.left == null ? NIL : n.left); q.add(n.right == null ? NIL : n.right);
        }
        while (!out.isEmpty() && out.get(out.size() - 1).equals("null")) out.remove(out.size() - 1);
        return out.toString();
    }
    private static final TreeNode NIL = new TreeNode(Integer.MIN_VALUE);
    static TreeNode find(TreeNode root, int val) {
        if (root == null || root.val == val) return root;
        TreeNode l = find(root.left, val);
        return l != null ? l : find(root.right, val);
    }

    /** Sort inner lists and the outer list, for answers "in any order". */
    static <E extends Comparable<E>> String norm(List<List<E>> lists) {
        List<String> parts = new ArrayList<>();
        for (List<E> l : lists) { List<E> c = new ArrayList<>(l); Collections.sort(c); parts.add(c.toString()); }
        Collections.sort(parts);
        return parts.toString();
    }
    static String normKeepInner(List<? extends List<?>> lists) {
        List<String> parts = new ArrayList<>();
        for (List<?> l : lists) parts.add(l.toString());
        Collections.sort(parts);
        return parts.toString();
    }
    static int[] sorted(int[] a) { int[] c = a.clone(); Arrays.sort(c); return c; }
    static <E extends Comparable<E>> List<E> sorted(List<E> a) { List<E> c = new ArrayList<>(a); Collections.sort(c); return c; }
    static int[][] grid(String... rows) {
        int[][] g = new int[rows.length][];
        for (int i = 0; i < rows.length; i++) g[i] = rows[i].chars().map(c -> c - '0').toArray();
        return g;
    }
    static char[][] chars(String... rows) {
        char[][] g = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray();
        return g;
    }
}

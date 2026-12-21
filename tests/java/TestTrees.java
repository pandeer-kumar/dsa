import java.util.*;
import static java.util.Arrays.asList;

class TestTrees {
    static void run() {
        T.eq(T.level(new InvertTree().invertTree(T.tree(4, 2, 7, 1, 3, 6, 9))), T.level(T.tree(4, 7, 2, 9, 6, 3, 1)), "invert");
        T.eq(new MaxDepth().maxDepth(T.tree(3, 9, 20, null, null, 15, 7)), 3, "depth");
        T.eq(new MaxDepth().maxDepth(null), 0, "depth null");
        T.eq(new SameTree().isSameTree(T.tree(1, 2, 3), T.tree(1, 2, 3)), true, "same");
        T.eq(new SameTree().isSameTree(T.tree(1, 2), T.tree(1, null, 2)), false, "same no");
        T.eq(new SubtreeOfAnother().isSubtree(T.tree(3, 4, 5, 1, 2), T.tree(4, 1, 2)), true, "subtree");
        T.eq(new SubtreeOfAnother().isSubtree(T.tree(3, 4, 5, 1, 2, null, null, null, null, 0), T.tree(4, 1, 2)), false, "subtree no");
        T.eq(new DiameterOfTree().diameterOfBinaryTree(T.tree(1, 2, 3, 4, 5)), 3, "diameter");
        T.eq(new BalancedTree().isBalanced(T.tree(3, 9, 20, null, null, 15, 7)), true, "balanced");
        T.eq(new BalancedTree().isBalanced(T.tree(1, 2, 2, 3, 3, null, null, 4, 4)), false, "balanced no");
        T.eq(new LevelOrder().levelOrder(T.tree(3, 9, 20, null, null, 15, 7)), asList(asList(3), asList(9, 20), asList(15, 7)), "levelOrder");
        T.eq(new RightSideView().rightSideView(T.tree(1, 2, 3, null, 5, null, 4)), asList(1, 3, 4), "rightView");
        T.eq(new RightSideView().rightSideView(T.tree(1, 2, 3, 4)), asList(1, 3, 4), "rightView left sticks out");
        TreeNode bst = T.tree(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        T.eq(new LcaBst().lowestCommonAncestor(bst, T.find(bst, 2), T.find(bst, 8)).val, 6, "lcaBst");
        T.eq(new LcaBst().lowestCommonAncestor(bst, T.find(bst, 2), T.find(bst, 4)).val, 2, "lcaBst self");
        T.eq(new ValidateBst().isValidBST(T.tree(2, 1, 3)), true, "bst");
        T.eq(new ValidateBst().isValidBST(T.tree(5, 1, 4, null, null, 3, 6)), false, "bst no");
        T.eq(new ValidateBst().isValidBST(T.tree(5, 4, 6, null, null, 3, 7)), false, "bst deep");
        T.eq(new ValidateBst().isValidBST(T.tree(Integer.MAX_VALUE)), true, "bst max");
        T.eq(new KthSmallestBst().kthSmallest(T.tree(5, 3, 6, 2, 4, null, null, 1), 3), 3, "kth");
        T.eq(new GoodNodes().goodNodes(T.tree(3, 1, 4, 3, null, 1, 5)), 4, "goodNodes");
        TreeNode t = T.tree(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        T.eq(new LcaBinaryTree().lowestCommonAncestor(t, T.find(t, 5), T.find(t, 1)).val, 3, "lca");
        T.eq(new LcaBinaryTree().lowestCommonAncestor(t, T.find(t, 5), T.find(t, 4)).val, 5, "lca self");
        T.eq(new VerticalOrder().verticalOrder(T.tree(3, 9, 20, null, null, 15, 7)), asList(asList(9), asList(3, 15), asList(20), asList(7)), "vertical");
        T.eq(new VerticalOrder().verticalOrder(T.tree(3, 9, 8, 4, 0, 1, 7)), asList(asList(4), asList(9), asList(3, 0, 1), asList(8), asList(7)), "vertical 2");
        T.eq(T.level(new BuildTreePreIn().buildTree(new int[]{3, 9, 20, 15, 7}, new int[]{9, 3, 15, 20, 7})), T.level(T.tree(3, 9, 20, null, null, 15, 7)), "buildTree");
        T.eq(new MaxPathSum().maxPathSum(T.tree(-10, 9, 20, null, null, 15, 7)), 42, "maxPath");
        T.eq(new MaxPathSum().maxPathSum(T.tree(-3)), -3, "maxPath neg");
        TreeCodec codec = new TreeCodec();
        TreeNode orig = T.tree(1, 2, 3, null, null, 4, 5, -6);
        T.eq(T.level(codec.deserialize(codec.serialize(orig))), T.level(orig), "codec");
        T.eq(codec.deserialize(codec.serialize(null)), null, "codec null");
    }
}

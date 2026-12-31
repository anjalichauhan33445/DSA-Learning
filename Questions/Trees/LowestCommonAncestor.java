
public class LowestCommonAncestor {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            val = x;
        }
    }

    static class Solution {

        TreeNode dfs(TreeNode root, TreeNode p, TreeNode q) {
            if (root == null) return null;

            if (root == p || root == q) return root;

            TreeNode left = dfs(root.left, p, q);
            TreeNode right = dfs(root.right, p, q);

            if (left == null) return right;
            else if (right == null) return left;
            else return root;
        }

        public TreeNode lowestCommonAncestor(
                TreeNode root, TreeNode p, TreeNode q) {
            return dfs(root, p, q);
        }
    }

    public static void main(String[] args) {

        /*
                  3
                 / \
                5   1
               / \ / \
              6  2 0  8
                / \
               7   4
        */

        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);

        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);

        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        TreeNode p = root.left;                  // Node 5
        TreeNode q = root.left.right.right;      // Node 4

        Solution sol = new Solution();

        TreeNode ans = sol.lowestCommonAncestor(root, p, q);

        System.out.println("Lowest Common Ancestor: " + ans.val);
    }
}

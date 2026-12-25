class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class MaxDepth {

    int fun(TreeNode root) {
        if (root == null) return 0;

        int lh = fun(root.left);
        int rh = fun(root.right);

        return Math.max(lh, rh) + 1;
    }

    public int maxDepth(TreeNode root) {
        return fun(root);
    }

    public static void main(String[] args) {

        /*
                 1
                / \
               2   3
              / \
             4   5
        */

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        MaxDepth obj = new MaxDepth();

        System.out.println("Maximum Depth: " + obj.maxDepth(root));
    }
}


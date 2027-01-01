
import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

class Pair {
    TreeNode node;
    long num;

    Pair(TreeNode node, long num) {
        this.node = node;
        this.num = num;
    }
}

public class MaxWidth {

    public static int widthOfBinaryTree(TreeNode root) {

        if (root == null) return 0;

        int ans = 0;

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));

        while (!q.isEmpty()) {

            int n = q.size();

            long first = 0;
            long last = 0;

            long minm = q.peek().num;

            for (int i = 0; i < n; i++) {

                Pair p = q.poll();

                long curr_id = p.num - minm;
                TreeNode node = p.node;

                if (i == 0) first = curr_id;
                if (i == n - 1) last = curr_id;

                if (node.left != null) {
                    q.add(new Pair(node.left, curr_id * 2 + 1));
                }

                if (node.right != null) {
                    q.add(new Pair(node.right, curr_id * 2 + 2));
                }
            }

            ans = Math.max(ans, (int)(last - first + 1));
        }

        return ans;
    }

    public static void main(String[] args) {

        // Creating the binary tree
        //
        //          1
        //        /   \
        //       3     2
        //      / \     \
        //     5   3     9

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(3);
        root.right = new TreeNode(2);

        root.left.left = new TreeNode(5);
        root.left.right = new TreeNode(3);

        root.right.right = new TreeNode(9);

        int result = widthOfBinaryTree(root);

        System.out.println("Maximum Width: " + result);
    }
}

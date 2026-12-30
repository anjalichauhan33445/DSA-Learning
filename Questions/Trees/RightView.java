
import java.util.ArrayList;

class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
}

class Solution {

    void fun(Node root, int level, ArrayList<Integer> ans) {
        if (root == null) return;
        if (level == ans.size()) {
            ans.add(root.data);
        }

        fun(root.right, level + 1, ans);

        fun(root.left, level + 1, ans);
    }

    public ArrayList<Integer> rightView(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        fun(root, 0, ans);
        return ans;
    }
}

public class RightView {

    public static void main(String[] args) {

        /*
                  1
                /   \
               2     3
                \     \
                 5     4
        */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.right = new Node(5);
        root.right.right = new Node(4);

        Solution sol = new Solution();

        ArrayList<Integer> result = sol.rightView(root);

        System.out.println("Right View: " + result);
    }
}

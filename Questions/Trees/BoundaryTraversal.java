
import java.util.*;
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}

class Solution {

    void left(Node root, ArrayList<Integer> res) {
        if (root == null) return;

        Node curr = root.left;

        while (curr != null) {
            if (!isLeaf(curr)) res.add(curr.data);

            if (curr.left != null) curr = curr.left;
            else curr = curr.right;
        }
    }

    void right(Node root, ArrayList<Integer> res) {
        if (root == null) return;

        Node curr = root.right;
        ArrayList<Integer> temp = new ArrayList<>();

        while (curr != null) {
            if (!isLeaf(curr)) temp.add(curr.data);

            if (curr.right != null) curr = curr.right;
            else curr = curr.left;
        }

        Collections.reverse(temp);
        res.addAll(temp);
    }

    boolean isLeaf(Node root) {
        if (root == null) return false;

        if (root.left == null && root.right == null)
            return true;

        return false;
    }

    void addLeaf(Node root, ArrayList<Integer> res) {
        if (isLeaf(root)) {
            res.add(root.data);
            return;
        }

        if (root.left != null) addLeaf(root.left, res);
        if (root.right != null) addLeaf(root.right, res);
    }

    public ArrayList<Integer> boundaryTraversal(Node root) {
        ArrayList<Integer> res = new ArrayList<>();

        if (root == null) return res;

        if (!isLeaf(root)) res.add(root.data);

        left(root, res);
        addLeaf(root, res);
        right(root, res);

        return res;
    }
}

public class BoundaryTraversal {
    public static void main(String[] args) {

        /*
                  1
                /   \
               2     3
              / \   / \
             4   5 6   7
                / \
               8   9
        */

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        root.left.right.left = new Node(8);
        root.left.right.right = new Node(9);

        Solution sol = new Solution();

        ArrayList<Integer> ans = sol.boundaryTraversal(root);

        System.out.println("Boundary Traversal: " + ans);
    }
}

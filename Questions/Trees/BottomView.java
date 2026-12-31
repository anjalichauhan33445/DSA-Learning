
import java.util.*;

class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}

class Pair {
    int hd;
    Node node;

    Pair(int hd, Node node) {
        this.hd = hd;
        this.node = node;
    }
}

class Solution {

    public ArrayList<Integer> bottomView(Node root) {

        Queue<Pair> q = new LinkedList<>();
        Map<Integer, Integer> map = new TreeMap<>();

        if (root == null) return new ArrayList<>();

        q.add(new Pair(0, root));

        while (!q.isEmpty()) {

            Pair curr = q.poll();

            int hd = curr.hd;
            Node node = curr.node;

            map.put(hd, node.data);

            if (node.left != null) {
                q.add(new Pair(hd - 1, node.left));
            }

            if (node.right != null) {
                q.add(new Pair(hd + 1, node.right));
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            ans.add(entry.getValue());
        }

        return ans;
    }
}

public class BottomView {

    public static void main(String[] args) {

        /*
                  1
                /   \
               2     3
                \   / \
                 4 5   6
                    \
                     7
        */

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.right = new Node(4);

        root.right.left = new Node(5);
        root.right.right = new Node(6);

        root.right.left.right = new Node(7);

        Solution sol = new Solution();

        ArrayList<Integer> result = sol.bottomView(root);

        System.out.println("Bottom View: " + result);
    }
}

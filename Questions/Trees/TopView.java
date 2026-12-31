
import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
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

    public ArrayList<Integer> topView(Node root) {

        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();

        if (root == null) return new ArrayList<>();

        q.add(new Pair(0, root));

        while (!q.isEmpty()) {

            Pair curr = q.poll();

            int hd = curr.hd;
            Node node = curr.node;

            if (!map.containsKey(hd)) {
                map.put(hd, node.data);
            }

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

public class TopView {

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

        ArrayList<Integer> result = sol.topView(root);

        System.out.println("Top View: " + result);
    }
}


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
    public ArrayList<ArrayList<Integer>> verticalOrder(Node root) {

        Queue<Pair> q = new LinkedList<>();
        Map<Integer, ArrayList<Integer>> map = new TreeMap<>();

        if (root == null) return new ArrayList<>();

        q.add(new Pair(0, root));

        while (!q.isEmpty()) {

            Pair curr = q.poll();
            Node node = curr.node;
            int hd = curr.hd;

            if (!map.containsKey(hd)) {
                ArrayList<Integer> temp = new ArrayList<>();
                temp.add(node.data);
                map.put(hd, temp);
            } else {
                map.get(hd).add(node.data);
            }

            if (node.left != null)
                q.add(new Pair(hd - 1, node.left));

            if (node.right != null)
                q.add(new Pair(hd + 1, node.right));
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (Map.Entry<Integer, ArrayList<Integer>> entry : map.entrySet()) {
            ans.add(entry.getValue());
        }

        return ans;
    }
}

public class VerticalOrder {
    public static void main(String[] args) {

        /*
                 1
               /   \
              2     3
             /       \
            4         6
        */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.right.right = new Node(6);

        Solution sol = new Solution();

        ArrayList<ArrayList<Integer>> result = sol.verticalOrder(root);

        System.out.println(result);
    }
}

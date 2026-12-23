
import java.util.*;

class Pair {
    long first;
    int second;

    Pair(long first, int second) {
        this.first = first;
        this.second = second;
    }
}

public class CountPaths {
    public static int countPaths(int n, int[][] roads) {

        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());

        for (int i = 0; i < roads.length; i++) {
            adj.get(roads[i][0]).add(
                new Pair(roads[i][2], roads[i][1])
            );

            adj.get(roads[i][1]).add(
                new Pair(roads[i][2], roads[i][0])
            );
        }

        PriorityQueue<Pair> pq =
            new PriorityQueue<>((x, y) ->
                Long.compare(x.first, y.first));

        long[] dist = new long[n];
        int[] ways = new int[n];

        Arrays.fill(dist, Long.MAX_VALUE);

        dist[0] = 0;
        ways[0] = 1;

        int mod = (int)1e9 + 7;

        pq.add(new Pair(0, 0));

        while (!pq.isEmpty()) {

            long dis = pq.peek().first;
            int node = pq.peek().second;
            pq.remove();

            if (dis > dist[node]) continue;

            for (Pair it : adj.get(node)) {

                int adjNode = it.second;
                long adjWt = it.first;
                if (dis + adjWt < dist[adjNode]) {
                    dist[adjNode] = dis + adjWt;
                    pq.add(new Pair(dis + adjWt, adjNode));
                    ways[adjNode] = ways[node];
                }

                else if (dis + adjWt == dist[adjNode]) {
                    ways[adjNode] =
                        (ways[adjNode] + ways[node])%mod;
                }
            }
        }

        return ways[n - 1];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] roads = new int[m][3];

        for (int i = 0; i < m; i++) {
            roads[i][0] = sc.nextInt();
            roads[i][1] = sc.nextInt();
            roads[i][2] = sc.nextInt();
        }

        System.out.println(countPaths(n, roads));

        sc.close();
    }
}

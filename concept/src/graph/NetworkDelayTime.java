package graph;


// Greedy Method -> Dijikstra Algorithm
// graph which are directed and weighted


import java.util.*;

public class NetworkDelayTime {
    public static int networkDelayTime(int[][] times, int N, int k) {
        // 1) Build adjacency list
        List<List<int[]>> adj = new ArrayList<>(N);
        for (int i = 0; i < N; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] t : times) {
            int u = t[0] - 1, v = t[1] - 1, w = t[2];
            adj.get(u).add(new int[]{v, w});
        }

        // 2) Distance array
        int[] dist = new int[N];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k - 1] = 0;

        // 3) Min‐heap on [distance, vertex]
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, k - 1});

        // 4) Dijkstra’s algorithm
        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int d = top[0], u = top[1];

            // Skip outdated entries
            if (d > dist[u]) {
                continue;
            }

            for (int[] edge : adj.get(u)) {
                int v = edge[0], w = edge[1];
                int nd = d + w;
                if (nd < dist[v]) {
                    dist[v] = nd;
                    pq.offer(new int[]{nd, v});
                }
            }
        }

        // 5) Compute result
        int ans = 0;
        for (int d : dist) {
            if (d == Integer.MAX_VALUE) {
                return -1;  // at least one node unreachable
            }
            ans = Math.max(ans, d);
        }
        return ans;
    }

    public static void main(String[] args) {
        int[][] times = {
                {1, 2, 9}, {1, 4, 2}, {2, 5, 1},
                {4, 2, 4}, {4, 5, 6}, {3, 2, 3},
                {5, 3, 7}, {3, 1, 5}
        };
        int N = 5, k = 1;
        int result = networkDelayTime(times, N, k);
        System.out.println("Network Delay Time: " + result);
        // expected output: 14
    }
}
package graph;

import java.util.Arrays;

public class BellmanFordAlgorithm {
    public static int networkDelayTime(int[][] times, int N, int k) {
        int[] dist = new int[N];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k - 1] = 0;

        for (int i = 0; i < N - 1; i++) {
            boolean updated = false;
            for (int[] edge : times) {
                int u = edge[0] - 1;
                int v = edge[1] - 1;
                int w = edge[2];

                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    updated = true;
                }
            }
            if (!updated) break;
        }

        int max = Arrays.stream(dist).max().getAsInt();
        return max == Integer.MAX_VALUE ? -1 : max;
    }

    public static void main(String[] args) {
        int[][] t = {
                {1, 4, 2}, {1, 2, 9}, {4, 2, -4}, {2, 5, -3},
                {4, 5, 6}, {3, 2, 3}, {5, 3, 7}, {3, 1, 5}
        };
        System.out.println(networkDelayTime(t, 5, 1));
    }

}

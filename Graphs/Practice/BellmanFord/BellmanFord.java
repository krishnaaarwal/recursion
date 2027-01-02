package Graphs.Practice.BellmanFord;

import java.util.Arrays;

public class BellmanFord {
    BellmanFord() {
        int n = 6;  //0 to 5
        int[][] graph = {
                new int[]{3, 2, 6},
                new int[]{5, 3, 1},
                new int[]{0, 1, 5},
                new int[]{1, 5, -3},
                new int[]{1, 2, -2},
                new int[]{3, 4, -2},
                new int[]{2, 4, 3},
        };
    }

    public int[] bellman(int n, int[][] graph){
        int[] dist = new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[0] = 0;

        for (int i = 0; i < n-1; i++) {
            for (int[] edge : graph){
                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                if (dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]) {
                    dist[v] = dist[u] + wt;
                }
            }
        }
        return dist;
    }

    public boolean hasNegativeCycle(int n,int[][] graph){
        int[] dist = bellman(n,graph);

        for (int[] edge : graph){
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            if (dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]) {
                return true;
            }
        }
        return false;
    }

}

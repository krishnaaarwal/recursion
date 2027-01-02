package Graphs.Practice.Dijkstra;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class NumberOfWaysToArriveAtDestination {
    private class Edge {
            int src;
            int dest;
            long dist;

            Edge(int src, int dest, long dist) {
                this.src = src;
                this.dest = dest;
                this.dist = dist;
            }
        }

        public int countPaths(int n, int[][] roads) {
            int MOD = 1_000_000_007;
            long[] dist = new long[n];
            Arrays.fill(dist, Long.MAX_VALUE);
            int[] ways = new int[n];

            PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1])); // {node, distance}
            ArrayList<Edge>[] graph = new ArrayList[n];

            for (int i = 0; i < n; i++) {
                graph[i] = new ArrayList<>();
            }

            for (int[] pair : roads) {
                graph[pair[0]].add(new Edge(pair[0], pair[1], pair[2]));
                graph[pair[1]].add(new Edge(pair[1], pair[0], pair[2])); // bi-directional
            }

            dist[0] = 0;
            ways[0] = 1;
            pq.offer(new long[]{0, 0});

            while (!pq.isEmpty()) {
                long[] polled = pq.poll();
                int node = (int) polled[0];
                long d = polled[1];

                if (d > dist[node]) continue; // skip stale entries

                for (Edge nbr : graph[node]) {
                    long newDist = d + nbr.dist;

                    if (newDist < dist[nbr.dest]) {
                        dist[nbr.dest] = newDist;
                        ways[nbr.dest] = ways[node];
                        pq.offer(new long[]{nbr.dest, newDist});
                    } else if (newDist == dist[nbr.dest]) {
                        ways[nbr.dest] = (ways[nbr.dest] + ways[node]) % MOD;
                    }
                }
            }

            return ways[n - 1];
        }
    }

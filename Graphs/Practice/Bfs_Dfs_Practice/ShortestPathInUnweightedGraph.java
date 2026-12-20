package Graphs.Practice.Bfs_Dfs_Practice;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

public class ShortestPathInUnweightedGraph {

    //TLE - around O(N!)
    public int shortestPathDfs(ArrayList<ArrayList<Integer>> adj, int src, int dest) {
        boolean[] visited = new boolean[adj.size()];
        int ans = dfs(adj, src, dest, visited, 0);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    private int dfs(ArrayList<ArrayList<Integer>> adj, int src, int dest, boolean[] visited, int dist) {
        if (src == dest) {
            return dist;
        }
        visited[src] = true;

        int path = Integer.MAX_VALUE;
        for (Integer e : adj.get(src)) {
            if (!visited[e]) {
                path = Math.min(path, dfs(adj, e, dest, visited, dist + 1));
            }
        }
        visited[src] = false;
        return path;
    }

    /*
    Here BFS IS BETTER -

    Because every edge has equal weight (1), no path of length 5 can ever sneak ahead of a path of length 2.
     The very first time you reach any node (including dest), you are guaranteed to have arrived via the shortest possible path.
      So you mark visited[nbr] = true permanently and never backtrack or re-explore it.


      ComplexityTime Complexity: $O(V + E)
      $Every vertex enters and leaves the queue at most once ($O(V)$).
      Each vertex's adjacency list is scanned at most once ($O(E)$ total across the whole run,
      so the nested loops add rather than multiply).Space Complexity: $O(V)$ for visited[] and the queue.
     */

    public int shortestPathBfs(ArrayList<ArrayList<Integer>> adj, int src, int dest) {
        if (src == dest) return 0;

        boolean[] visited = new boolean[adj.size()];
        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(src);
        visited[src] = true;
        int dist = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                int curr = queue.poll();

                for (int nbr : adj.get(curr)) {
                    if (nbr == dest) {
                        return dist + 1;
                    }
                    if (!visited[nbr]) {
                        visited[nbr] = true;
                        queue.offer(nbr);
                    }
                }
            }
            dist++;
        }

        return -1; // unreachable
    }
}

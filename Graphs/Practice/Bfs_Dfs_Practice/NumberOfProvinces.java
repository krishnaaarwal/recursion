package Graphs.Practice.Bfs_Dfs_Practice;

import java.util.LinkedList;
import java.util.Queue;

public class NumberOfProvinces {
        public int findCircleNum(int[][] isConnected) {
            int provinces = 0;
            int v = isConnected.length;

            boolean[] isVisited = new boolean[v];
            Queue<Integer> queue = new LinkedList<>();

            for (int i = 0; i < v; i++) {
                if (!isVisited[i]) {
                    traverse(i, isVisited, isConnected, queue);
                    provinces++;
                }
            }
            return provinces;
        }

        private void traverse(int vertex, boolean[] visited, int[][] connected, Queue<Integer> queue) {
            queue.offer(vertex);
            visited[vertex] = true;

            while (!queue.isEmpty()) {
                int current = queue.poll();

                for (int neighbour = 0; neighbour < connected[current].length; neighbour++) {
                    if (connected[current][neighbour] == 1 && !visited[neighbour]) {
                        queue.offer(neighbour);
                        visited[neighbour] = true;
                    }
                }
            }
        }
}

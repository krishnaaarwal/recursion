package Graphs.Practice.Dijkstra;

import java.util.Arrays;
import java.util.PriorityQueue;

/*
1631. Path With Minimum Effort

You are a hiker preparing for an upcoming hike. You are given heights, a 2D array of size rows x columns,
where heights[row][col] represents the height of cell (row, col). You are situated in the top-left cell, (0, 0),
and you hope to travel to the bottom-right cell, (rows-1, columns-1) (i.e., 0-indexed). You can move up, down, left, or right,
and you wish to find a route that requires the minimum effort.

A route's effort is the maximum absolute difference in heights between two consecutive cells of the route.

Return the minimum effort required to travel from the top-left cell to the bottom-right cell.
 */
public class PathWithMinimumEffort {
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        int[][] dist = new int[m][n];

        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int []> pq = new PriorityQueue<>(
                (p,q) -> Integer.compare(p[2],q[2])
        );

        dist[0][0] = 0;

        pq.offer(new int[]{
                0, 0, 0
        });

        while (!pq.isEmpty()){
            int[] current = pq.poll();

            int i = current[0];
            int j = current[1];
            int g = current[2];

            if (g > dist[i][j]) {
                continue;
            }

            //Right
            if(check(i,j+1,m,n)){
                int newG = Math.max(g , (Math.abs( heights[i][j] - heights[i][j+1] ) ) );

                if (newG < dist[i][j+1]) {
                    dist[i][j+1] = newG;

                    pq.offer(new int[]{
                            i, j+1, newG,
                    });
                }
            }

            //Down
            if(check(i+1,j,m,n)){
                int newG = Math.max(g , (Math.abs( heights[i][j] - heights[i+1][j] ) ) );

                if (newG < dist[i+1][j]) {
                    dist[i+1][j] = newG;

                    pq.offer(new int[]{
                            i+1, j, newG,
                    });
                }
            }

            //Left
            if(check(i,j-1,m,n)){
                int newG = Math.max(g , (Math.abs( heights[i][j] - heights[i][j-1] ) ) );

                if (newG < dist[i][j-1]) {
                    dist[i][j-1] = newG;

                    pq.offer(new int[]{
                            i, j-1, newG,
                    });
                }
            }

            //Top
            if(check(i-1,j,m,n)){
                int newG = Math.max(g , (Math.abs( heights[i][j] - heights[i-1][j] ) ) );

                if (newG < dist[i-1][j]) {
                    dist[i-1][j] = newG;

                    pq.offer(new int[]{
                            i-1, j, newG,
                    });
                }
            }
        }

        return dist[m-1][n-1];
    }

    private boolean check(int i, int j, int m,int n){
        if(i > -1 && j > -1 && i < m && j < n){
            return true;
        }
        return false;
    }

}

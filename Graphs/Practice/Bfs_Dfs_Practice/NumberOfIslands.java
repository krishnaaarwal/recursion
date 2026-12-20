package Graphs.Practice.Bfs_Dfs_Practice;

import java.util.LinkedList;
import java.util.Queue;

public class NumberOfIslands {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        Queue<int[]> queue = new LinkedList<>();
        int islands = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(grid[i][j] == '1' && !visited[i][j]){
                    bfs(grid,visited,queue,i,j);
                    islands++;
                }
            }
        }
        return islands;
    }

    private void bfs(char[][] grid, boolean[][] visited, Queue<int[]> queue,int i,int j) {
        visited[i][j] = true;
        queue.offer(new int[]{i,j});

        while (!queue.isEmpty()){
            int[] polled = queue.poll();
            explore(grid, visited, queue,polled[0],polled[1]);
        }
    }

    private void explore(char[][] grid,boolean[][] visited,Queue<int[]> queue,int r,int c){
        int m = grid.length;
        int n = grid[0].length;

        //Top 3 directions
        if(isValid(r-1,c-1,m,n) && grid[r-1][c-1] == '1' &&!visited[r-1][c-1]){
            int[] topLeft = new int[]{r-1,c-1};
            visited[r-1][c-1] = true;
            queue.offer(topLeft);
        }

        if(isValid(r-1,c,m,n) && grid[r-1][c] == '1' &&!visited[r-1][c]){
            int[] above = new int[]{r-1,c};
            visited[r-1][c] = true;
            queue.offer(above);
        }

        if(isValid(r-1,c+1,m,n) && grid[r-1][c+1] == '1' &&!visited[r-1][c+1]){
            int[] topRight = new int[]{r-1,c+1};
            visited[r-1][c+1] = true;
            queue.offer(topRight);
        }


        //Bottom 3 directions
        if(isValid(r+1,c-1,m,n) && grid[r+1][c-1] == '1' &&!visited[r+1][c-1]){
            int[] bottomLeft = new int[]{r+1,c-1};
            visited[r+1][c-1] = true;
            queue.offer(bottomLeft);
        }

        if(isValid(r+1,c,m,n) && grid[r+1][c] == '1' &&!visited[r+1][c]){
            int[] down = new int[]{r+1,c};
            visited[r+1][c] = true;
            queue.offer(down);
        }

        if(isValid(r+1,c+1,m,n) && grid[r+1][c+1] == '1' &&!visited[r+1][c+1]){
            int[] bottomRight = new int[]{r+1,c+1};
            visited[r+1][c+1] = true;
            queue.offer(bottomRight);
        }

        //Horizontal directions
        if(isValid(r,c-1,m,n) && grid[r][c-1] == '1' &&!visited[r][c-1]){
            int[] left = new int[]{r,c-1};
            visited[r][c-1] = true;
            queue.offer(left);
        }

        if(isValid(r,c+1,m,n) && grid[r][c+1] == '1' &&!visited[r][c+1]){
            int[] right = new int[]{r,c+1};
            visited[r][c+1] = true;
            queue.offer(right);
        }

    }

    private boolean isValid(int i,int j,int m,int n){
        if(i < m && j < n && !(i < 0) && !(j<0)){
            return true;
        }
        return false;
    }
}

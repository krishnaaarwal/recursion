package Graphs.Practice.MultiSourceBFS;

import java.util.ArrayDeque;
import java.util.Queue;

public class RottingTomatoes {
    public int tomatoesRotting(int[][] grid) {
        int time = 0;
        Queue<int[]> queue = new ArrayDeque<>();

        for(int i = 0;i < grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j] == 2){
                    queue.offer(new int[]{i,j});
                }
            }
        }

        while (!queue.isEmpty()){
            int size = queue.size();
            boolean rottedThisMinute = false;
            for (int i = 0; i < size; i++) {
                int[] current = queue.poll();
                int sr = current[0];
                int sc = current[1];
                grid[sr][sc] = 2;

                //Left
                if(check(grid,sr,sc-1) && grid[sr][sc-1] == 1){
                    grid[sr][sc-1] = 2;
                    int[] toOffer = new int[]{sr,sc-1};
                    queue.offer(toOffer);
                    rottedThisMinute = true;
                }
                //Right
                if(check(grid,sr,sc+1) && grid[sr][sc+1] == 1){
                    grid[sr][sc+1] = 2;
                    int[] toOffer = new int[]{sr,sc+1};
                    queue.offer(toOffer);
                    rottedThisMinute = true;
                }
                //Up
                if(check(grid,sr-1,sc) && grid[sr-1][sc] == 1){
                    grid[sr-1][sc] = 2;
                    int[] toOffer = new int[]{sr-1,sc};
                    queue.offer(toOffer);
                    rottedThisMinute = true;
                }
                //Down
                if(check(grid,sr+1,sc) && grid[sr+1][sc] == 1){
                    grid[sr+1][sc] = 2;
                    int[] toOffer = new int[]{sr+1,sc};
                    queue.offer(toOffer);
                    rottedThisMinute = true;
                }
            }
            if(rottedThisMinute){
                time++;
            }        }

        for(int i = 0;i < grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j] == 1){
                    return -1;
                }
            }
        }
        return time;
    }

    private boolean check(int[][]  grid,int sr,int sc){
        if(sr < 0 || sc < 0 || sr > grid.length - 1 || sc > grid[0].length - 1){
            return false;
        }
        return true;
    }
}

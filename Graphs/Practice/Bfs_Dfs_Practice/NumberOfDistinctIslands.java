package Graphs.Practice.Bfs_Dfs_Practice;

import java.util.ArrayList;
import java.util.HashSet;

public class NumberOfDistinctIslands {
    public int distinctIslands(ArrayList<String> grid) {
        int n = grid.size();
        int m = grid.get(0).length();

        boolean[][] visited = new boolean[n][m];
        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
               char c = grid.get(i).charAt(j);

               if(!visited[i][j] && c == 'L'){
                   StringBuilder path = new StringBuilder();
                   dfs(grid, visited, i, j, path, 'C');
                   set.add(path.toString()); // Add ONCE per island
               }
            }
        }
        return set.size();
    }

    private void dfs(ArrayList<String> grid, boolean[][] visited, int i, int j, StringBuilder path, char dir) {
        visited[i][j] = true;
        path.append(dir);

        // UP
        if (check(grid, i - 1, j) && !visited[i - 1][j] && grid.get(i - 1).charAt(j) == 'L') {
            dfs(grid, visited, i - 1, j, path, 'U');
        }
        // DOWN
        if (check(grid, i + 1, j) && !visited[i + 1][j] && grid.get(i + 1).charAt(j) == 'L') {
            dfs(grid, visited, i + 1, j, path, 'D');
        }
        // LEFT
        if (check(grid, i, j - 1) && !visited[i][j - 1] && grid.get(i).charAt(j - 1) == 'L') {
            dfs(grid, visited, i, j - 1, path, 'L');
        }
        // RIGHT
        if (check(grid, i, j + 1) && !visited[i][j + 1] && grid.get(i).charAt(j + 1) == 'L') {
            dfs(grid, visited, i, j + 1, path, 'R');
        }

        path.append('B');
    }

    private boolean check(ArrayList<String> grid,int i,int j){
        if(i < 0 || j < 0 || i >= grid.size() || j >= grid.get(i).length()){
            return false;
        }
        return true;
    }
}

package Graphs.Practice.Bfs_Dfs_Practice;

public class FloodFill {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int initial = image[sr][sc];
        int newColor = color;

        if (initial == color) {
            return image;
        }

        dfs(image,sr,sc,initial,newColor);

        return image;
    }

    private void dfs(int[][] image,int sr,int sc,int initial,int newColor){
        if(sr < 0 || sc < 0 || sr > image.length - 1 || sc > image[0].length - 1){
            return;
        }

        if(image[sr][sc] == initial){
          image[sr][sc] = newColor;

          //LEFT
          dfs(image, sr,sc - 1, initial, newColor);

          //RIGHT
          dfs(image, sr,sc + 1, initial, newColor);

          //UP
          dfs(image, sr - 1,sc, initial, newColor);

          //DOWN
          dfs(image, sr + 1,sc, initial, newColor);
        }
    }
}

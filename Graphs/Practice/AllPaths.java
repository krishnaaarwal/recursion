package Graphs.Practice;

import java.util.ArrayList;
import java.util.List;

public class AllPaths {
        public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
            List<List<Integer>> ans = new ArrayList<>();
            List<Integer> currentPath = new ArrayList<>();

            currentPath.add(0);
            dfs(graph, 0, graph.length - 1, currentPath, ans);

            return ans;
        }

        private void dfs(int[][] graph, int source, int destination, List<Integer> currentPath, List<List<Integer>> ans) {
            if (source == destination) {
                ans.add(new ArrayList<>(currentPath));
                return;
            }

            for (int nextNode : graph[source]) {
                currentPath.add(nextNode);
                dfs(graph, nextNode, destination, currentPath, ans);
                currentPath.remove(currentPath.size() - 1);
            }
        }

}

package Graphs.Practice.KahnAlgo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

public class ShortestPathInDAG {
        private class Edge{
            int source;
            int neighbour;
            int weight;

            Edge(int source,int neighbour,int weight){
                this.source = source;
                this.neighbour = neighbour;
                this.weight = weight;
            }
        }

        public ArrayList<Integer> shortestPath(int V, int[][] edges) {
            ArrayDeque<Integer> stack = new ArrayDeque<>();
            ArrayList<Edge>[] graph = new ArrayList[V];
            boolean[] visited = new boolean[V];

            for(int i = 0; i < V;i++){
                graph[i] = new ArrayList<>();
            }

            for(int[] pair : edges){
                Edge edge = new Edge(pair[0],pair[1],pair[2]);

                graph[pair[0]].add(edge);
            }

            topoSort(graph,stack,visited);

            int[] dist = new int[V];
            for(int i = 0;i < V;i++){
                dist[i] = Integer.MAX_VALUE;
            }

            dist[0] = 0;

            while(!stack.isEmpty()){
                int popped = stack.pop();  //The first element pop will always be source (if it is not dependent)

                for(Edge edge : graph[popped]){
                    if(dist[popped] != Integer.MAX_VALUE) {
                        if (dist[popped] + edge.weight < dist[edge.neighbour]) {
                            dist[edge.neighbour] = dist[popped] + edge.weight;
                        }
                    }
                }
            }

            ArrayList<Integer> ans = new ArrayList<>();
            for (int i = 0; i < dist.length; i++) {
                ans.add(dist[i] == Integer.MAX_VALUE ? -1 : dist[i]);
            }
            return ans;
        }

        private void topoSort(ArrayList<Edge>[] graph,ArrayDeque<Integer> stack,boolean[] visited){
            for(int i = 0;i < visited.length;i++){
                if(!visited[i]){
                    dfs(graph,stack,visited,i);
                }
            }
        }

        private void dfs(ArrayList<Edge>[] graph,ArrayDeque<Integer> stack,boolean[] visited,int i){
            visited[i] = true;
            for(Edge edge: graph[i]){
                if(!visited[edge.neighbour]){
                    dfs(graph,stack,visited,edge.neighbour);
                }
            }
            stack.push(i);
        }

}

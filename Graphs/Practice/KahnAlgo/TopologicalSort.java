package Graphs.Practice.KahnAlgo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

public class TopologicalSort {
    private class Edge{
        int source;
        int neighbour;

        Edge(int source,int neighbour){
            this.source = source;
            this.neighbour = neighbour;
        }
    }

    ArrayList<Edge>[] graph = new ArrayList[7];

    TopologicalSort(){
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0,3));

        graph[1].add(new Edge(1,2));

        graph[2].add(new Edge(2,3));

        graph[4].add(new Edge(4,3));
        graph[4].add(new Edge(4,5));
        graph[4].add(new Edge(4,6));

        graph[5].add(new Edge(5,6));
    }

    public void kahnAlgo(ArrayList<Edge>[] graph){
        int[] indegree = new int[graph.length];
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < graph.length; i++) {
            for (Edge edge : graph[i]){
                int vertex = edge.neighbour;

                indegree[vertex]++;
            }
        }

        for (int i = 0; i < indegree.length; i++) {
            if(indegree[i] == 0){
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()){
            int polled = queue.poll();

            for (Edge edge : graph[polled]){
                int nbr = edge.neighbour;
                indegree[nbr]--;

                if(indegree[nbr] == 0){
                    queue.offer(nbr);
                }
            }
            System.out.println(polled);
        }

    }

    public void topologicalSort(ArrayList<Edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < graph.length; i++) {
            if(!visited[i]){
                dfs(graph,visited,stack,i);
            }
        }

        while(!stack.isEmpty()){
            System.out.println(stack.pop());
        }
    }

    private void dfs(ArrayList<Edge>[] graph, boolean[] visited, ArrayDeque<Integer> stack, int i) {
        if(visited[i]){
            return;
        }

        visited[i] = true;

            for (Edge edge : graph[i]){
                dfs(graph,visited,stack, edge.neighbour);
            }

            stack.push(i);
    }

    public static void main(String[] args) {
        TopologicalSort topologicalSort = new TopologicalSort();
//        topologicalSort.topologicalSort(topologicalSort.graph);

        topologicalSort.kahnAlgo(topologicalSort.graph);
    }
}

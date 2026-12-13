package Graphs.Practice.Bipatite;
import Graphs.Practice.Cycle.DetectCycle;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

public class BipatiteGraph {
    private class Edge{
        int source;
        int neighbour;

        Edge(int source,int neighbour){
            this.source = source;
            this.neighbour = neighbour;
        }
    }

    int vertices = 9;

    ArrayList<Edge>[] graph;

    BipatiteGraph(){
        graph = new ArrayList[vertices];
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[1].add(new Edge(1,2));
        graph[1].add(new Edge(1,3));

        graph[2].add(new Edge(2,5));
        graph[2].add(new Edge(2,1));

        graph[3].add(new Edge(3,1));
        graph[3].add(new Edge(3,4));
        graph[3].add(new Edge(3,6));

        graph[4].add(new Edge(4,3));

        graph[5].add(new Edge(5,2));
        graph[5].add(new Edge(5,7));

        graph[6].add(new Edge(6,3));
        graph[6].add(new Edge(6,7));

        graph[7].add(new Edge(7,5));
        graph[7].add(new Edge(7,6));

    }

    public boolean isBipatiteWrapper(ArrayList<Edge>[] graph, int sourceVertex){
        int[] visited = new int[graph.length];

        for (int i = 0; i < graph.length; i++) {
            visited[i] = -1;
        }

        return isBipatiteDfs(graph, sourceVertex, 0, visited);
    }
    public boolean isBipatiteDfs(ArrayList<Edge>[] graph, int sourceVertex, int color, int[] visited){

        visited[sourceVertex] = color;

            for (Edge nbr : graph[sourceVertex]){
                int nbrVertex = nbr.neighbour;

                if (visited[nbrVertex] == -1) {
                    if (!isBipatiteDfs(graph, nbrVertex, 1 - color, visited)) {
                        return false;
                    }
                }else {
                    if(visited[nbrVertex] == visited[sourceVertex]){
                        return false;
                    }
                }
            }

        return true;
    }


    public boolean isBipatite(ArrayList<Edge>[] graph, int sourceVertex){
        Queue<Integer> queue = new ArrayDeque<>();
        int[] visited = new int[graph.length];

        for (int i = 0; i < graph.length; i++) {
            visited[i] = -1;
        }

        queue.offer(sourceVertex);
        visited[sourceVertex] = 0;

        while (!queue.isEmpty()){
            int polled = queue.poll();

            for (Edge nbr : graph[polled]){
                int nbrVertex = nbr.neighbour;

                if (visited[nbrVertex] == -1) {
                    visited[nbrVertex] = 1 - visited[polled];
                    queue.offer(nbrVertex);
                }else {
                    if(visited[nbrVertex] == visited[polled]){
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        BipatiteGraph bipatiteGraph = new BipatiteGraph();
        System.out.println(bipatiteGraph.isBipatiteWrapper(bipatiteGraph.graph,1));
    }

}

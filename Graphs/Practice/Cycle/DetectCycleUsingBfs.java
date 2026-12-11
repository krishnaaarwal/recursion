package Graphs.Practice.Cycle;

import java.awt.*;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

public class DetectCycleUsingBfs {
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

    DetectCycleUsingBfs(){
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

    public boolean isCycle(ArrayList<Edge>[] graph,int sourceVertex){
        Queue<int[]> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[graph.length];

        queue.offer(new int[]{sourceVertex,-1});
        visited[sourceVertex] = true;

        while (!queue.isEmpty()){
            int[] polled = queue.poll();
            int currentVertex = polled[0];
            int whereItCameFrom = polled[1];

            for (Edge nbr : graph[currentVertex]){
                int nbrVertex = nbr.neighbour;

                if (nbrVertex == whereItCameFrom) {
                    continue;
                }

                if(visited[nbrVertex]){
                    return true;
                }

                visited[nbrVertex] = true;
                queue.offer(new int[]{nbrVertex, currentVertex});

            }
        }
        return false;
    }

    public boolean isCycleDfs(ArrayList<Edge>[] graph,int sourceVertex){
        boolean[] visited  = new boolean[graph.length];
        return isCycleDfs(graph,sourceVertex,-1,visited);
    }

    public boolean isCycleDfs(ArrayList<Edge>[] graph,int sourceVertex,int whereItCameFrom, boolean[] visited ){

        visited[sourceVertex] = true;

            for (Edge nbr : graph[sourceVertex]){
                int nbrVertex = nbr.neighbour;

                if(!visited[nbrVertex]){
                    boolean cycle = isCycleDfs(graph,nbrVertex,sourceVertex,visited);
                    if(cycle)
                        return cycle;
                }else if (nbrVertex != whereItCameFrom) {
                    //Means visited is true but it is not parent. means it can be cycle
                    return true;
                }

            }

        return false;
    }


    public static void main(String[] args) {
        DetectCycleUsingBfs graph = new DetectCycleUsingBfs();
        System.out.println(graph.isCycle(graph.graph,1));

        System.out.println(graph.isCycleDfs(graph.graph,1));
    }
}

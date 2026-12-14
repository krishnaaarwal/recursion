package Graphs.Practice.Cycle;

import java.util.ArrayList;

public class DirectedGraphCycle {
    private class Edge{
        int source;
        int neighbour;

        Edge(int source,int neighbour){
            this.source = source;
            this.neighbour = neighbour;
        }
    }

    ArrayList<Edge>[] graph = new ArrayList[8];

    DirectedGraphCycle() {
        for (int i = 0; i < 8; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[1].add(new Edge(1,2));

        graph[2].add(new Edge(2,3));
        graph[2].add(new Edge(2,4));

        graph[5].add(new Edge(5,4));
        graph[5].add(new Edge(5,7));

        graph[6].add(new Edge(6,5));

        graph[7].add(new Edge(7,6));
    }
    
    public boolean isCycle(ArrayList<Edge>[] graph){
        boolean[] visited = new boolean[graph.length];
        boolean[] pathVisited = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if(!visited[i]){
                if(dfs(graph,i,visited,pathVisited)){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(ArrayList<Edge>[] graph,int source,boolean[] visited,boolean[] pathCovering){
        if(!visited[source]){
            visited[source] = true;
            pathCovering[source] = true;

            for (Edge nbr : graph[source]){
                int nbrVertex = nbr.neighbour;

                if(pathCovering[nbrVertex]){
                    return true;
                }

                if(!visited[nbrVertex]){
                    if(dfs(graph, nbrVertex, visited, pathCovering)){
                        return true;
                    }
                }
            }

            pathCovering[source] = false;
        }
        return false;
    }

    public static void main(String[] args) {
        DirectedGraphCycle directedGraphCycle = new DirectedGraphCycle();
        System.out.println(directedGraphCycle.isCycle(directedGraphCycle.graph));
    }
}

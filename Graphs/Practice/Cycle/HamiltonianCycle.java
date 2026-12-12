package Graphs.Practice.Cycle;

import java.util.ArrayList;

public class HamiltonianCycle {
    private class Edge{
        int source;
        int neighbour;

        Edge(int source,int neighbour){
            this.source = source;
            this.neighbour = neighbour;
        }
    }

    int vertices = 7;

    ArrayList<Edge>[] graph;

    HamiltonianCycle(){
        graph = new ArrayList[vertices];
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0,3));

        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,2));
        graph[1].add(new Edge(1,4));

        graph[2].add(new Edge(2,5));
        graph[2].add(new Edge(2,1));
        graph[2].add(new Edge(2,6));

        graph[3].add(new Edge(3,0));
        graph[3].add(new Edge(3,4));

        graph[4].add(new Edge(4,3));
        graph[4].add(new Edge(4,1));
        graph[4].add(new Edge(4,5));

        graph[5].add(new Edge(5,2));
        graph[5].add(new Edge(5,6));
        graph[5].add(new Edge(5,4));

        graph[6].add(new Edge(6,2));
        graph[6].add(new Edge(6,5));

    }

    public void hamiltonianPath(ArrayList<Edge>[] graph,int source,boolean[] visited, int count,String path){
        if(count == graph.length){
            System.out.println(path+source);
            return;
        }

        visited[source] = true;

        for(Edge edge : graph[source]){
            int nbr = edge.neighbour;

            if(!visited[nbr]) {
                hamiltonianPath(graph, nbr, visited, count + 1,path + source);
            }
        }

        visited[source] = false;
    }

    public boolean hamiltonianCycle(ArrayList<Edge>[] graph,int source,boolean[] visited, int count,String path,int start){
        if(count == graph.length){

            for(Edge edge : graph[source]){
                int nbr = edge.neighbour;

                if(nbr == start) {
                    System.out.println(path+source + nbr);
                    return true;
                }
            }
            return false;
        }

        visited[source] = true;

        boolean cycle = false;

        for(Edge edge : graph[source]){
            int nbr = edge.neighbour;

            if(!visited[nbr]) {
                cycle =  hamiltonianCycle(graph, nbr, visited, count + 1,path + source,start);
            }
        }

        visited[source] = false;

        return cycle;
    }

    public static void main(String[] args) {
        HamiltonianCycle hamiltonianCycle = new HamiltonianCycle();
        ArrayList<Edge>[] graph = hamiltonianCycle.graph;

        boolean[] visited = new boolean[graph.length];
        hamiltonianCycle.hamiltonianPath(graph,0,visited,1,"");

        System.out.println(hamiltonianCycle.hamiltonianCycle(graph,0,visited,1,"",0));
    }
}

package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Graph {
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

    int vertices = 7;
    ArrayList<Edge>[] graph;

    Graph(){
        graph = new ArrayList[vertices];

        for (int i = 0; i < vertices; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0,1,10));
        graph[0].add(new Edge(0,3,40));

        graph[1].add(new Edge(1,0,10));
        graph[1].add(new Edge(1,2,10));

        graph[2].add(new Edge(2,1,10));
        graph[2].add(new Edge(2,3,10));

        graph[3].add(new Edge(3,0,40));
        graph[3].add(new Edge(3,2,10));
        graph[3].add(new Edge(3,4,2));

        graph[4].add(new Edge(4,3,2));
        graph[4].add(new Edge(4,5,3));
        graph[4].add(new Edge(4,6,8));

        graph[5].add(new Edge(5,4,3));
        graph[5].add(new Edge(5,6,3));

        graph[6].add(new Edge(6,5,3));
        graph[6].add(new Edge(6,4,8));
    }

    //BFS TRAVERSAL
    public void bfs(Integer source,ArrayList<Edge>[] graph){
        Queue<Integer> queue = new LinkedList<>();
        int[] visited = new int[vertices+1];
        StringBuilder traversal = new StringBuilder();

        queue.offer(source);
        visited[source] = 1;

        while(!queue.isEmpty()){
            int polled = queue.poll();
            traversal.append(polled + "->");

            ArrayList<Edge> neighbours = graph[polled];

            for (Edge edge : neighbours){
                int neighbour = edge.neighbour;

                if(visited[neighbour] == 0){
                    queue.offer(neighbour);
                    visited[neighbour] = 1;
                }
            }
        }
        traversal.delete(traversal.length()-2,traversal.length()); //Excluded range
        System.out.println(traversal);
    }

    public static void main(String[] args) {
        Graph graph = new Graph();
        graph.bfs(1,graph.graph);
    }
}

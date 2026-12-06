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
    int vertices2 = 9;

    ArrayList<Edge>[] graph;
    ArrayList<Edge>[] graph1;

    Graph(){
        graph = new ArrayList[vertices];
        graph1 = new ArrayList[vertices2];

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

        for (int i = 0; i < vertices2; i++) {
            graph1[i] = new ArrayList<Edge>();
        }

        graph1[1].add(new Edge(1,2,1));
        graph1[1].add(new Edge(1,3,1));

        graph1[2].add(new Edge(2,5,1));
        graph1[2].add(new Edge(2,6,1));
        graph1[2].add(new Edge(2,1,1));

        graph1[3].add(new Edge(3,1,1));
        graph1[3].add(new Edge(3,7,1));
        graph1[3].add(new Edge(3,4,1));

        graph1[4].add(new Edge(4,3,1));
        graph1[4].add(new Edge(4,8,1));

        graph1[5].add(new Edge(5,2,1));

        graph1[6].add(new Edge(6,2,1));

        graph1[7].add(new Edge(7,3,1));
        graph1[7].add(new Edge(7,8,1));

        graph1[8].add(new Edge(8,4,1));
        graph1[8].add(new Edge(8,7,1));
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

    //DFS TRAVERSAL
    public ArrayList<Integer> dfs(Integer source, ArrayList<Edge>[] graph){
        int[] visited = new int[vertices2+1];
        ArrayList<Integer> ans = new ArrayList<>();

        return dfsHelper(source,graph,visited,ans);
    }

    private ArrayList<Integer> dfsHelper(int vertex, ArrayList<Graph.Edge>[] graph, int[] visited, ArrayList<Integer> ans){
        if(visited[vertex] == 1){
            return ans;
        }

        ans.add(vertex);
        visited[vertex] = 1;

        ArrayList<Edge> neighbours = graph[vertex];

        for(Edge edge : neighbours){
            Integer neighbour = edge.neighbour;
            dfsHelper(neighbour,graph,visited,ans);
        }

        return ans;
    }

    public static void main(String[] args) {
        Graph graph = new Graph();
        graph.bfs(1,graph.graph);

        Graph graph1 = new Graph();
        System.out.println(graph1.dfs(1,graph.graph1));
    }
}

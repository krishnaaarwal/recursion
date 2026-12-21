package Graphs.Practice.Dijkstra;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra {
    private class Edge{
        int source;
        int destination;
        int weight;

        Edge(int source,int destination,int weight){
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    ArrayList<Edge>[] graph = new ArrayList[7];

    Dijkstra(){
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0,1,10));
        graph[0].add(new Edge(0,3,40));

        graph[1].add(new Edge(1,2,10));
        graph[1].add(new Edge(1,0,10));

        graph[2].add(new Edge(2,3,10));
        graph[2].add(new Edge(2,1,10));

        graph[3].add(new Edge(3,2,10));
        graph[3].add(new Edge(3,0,40));
        graph[3].add(new Edge(3,4,2));

        graph[4].add(new Edge(4,3,2));
        graph[4].add(new Edge(4,5,3));
        graph[4].add(new Edge(4,6,8));

        graph[5].add(new Edge(5,4,3));
        graph[5].add(new Edge(5,6,3));

        graph[6].add(new Edge(6,4,8));
        graph[6].add(new Edge(6,5,3));
    }

    private class Node{
        int source;
        List<Integer> path;
        int weight;

        Node(int source,List<Integer> path,int weight){
            this.source = source;
            this.path = path;
            this.weight = weight;
        }
    }

    public List<Integer> dijkstra(ArrayList<Edge>[] graph, int s,int dest){
        boolean[] visited = new boolean[graph.length];
        PriorityQueue<Node> pq= new PriorityQueue<>(
                (a,b) -> Integer.compare(a.weight,b.weight)
        );

        ArrayList<Integer> init = new ArrayList<>();
        init.add(s);

        Node node = new Node(s,init,0);
        pq.offer(node);

        return travel(graph,s,dest,visited,pq);
    }

    private List<Integer> travel(ArrayList<Edge>[] graph, int s, int dest, boolean[] visited, PriorityQueue<Node> pq) {
        while (!pq.isEmpty()) {
            Node polled = pq.poll();

            if (visited[polled.source]) {
                continue;
            }
            visited[polled.source] = true;

            if (polled.source == dest) {
                return polled.path;
            }

            for (Edge edge : graph[polled.source]) {
                if (!visited[edge.destination]) {
                    List<Integer> newPath = new ArrayList<>(polled.path);
                    newPath.add(edge.destination);
                    pq.offer(new Node(edge.destination, newPath, polled.weight + edge.weight));
                }
            }
        }

        return new ArrayList<>();
    }

    public static void main(String[] args) {
        Dijkstra dijkstra = new Dijkstra();
        System.out.println(dijkstra.dijkstra(dijkstra.graph, 0,6));
    }
}

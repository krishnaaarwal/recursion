package Graphs.Practice.Dijkstra;

import java.util.*;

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

    public int[] dijkstra(ArrayList<Edge>[] graph, int s,int dest,int[] dist){
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (p,q) -> {
                    if(p[0] != q[0]){
                        return Integer.compare(p[0], q[0]);
                    }else {
                        return Integer.compare(p[1],q[1]);
                    }
                }
        );
        dist[s] = 0;
        pq.offer(new int[]{0,s});

        while (!pq.isEmpty()){
            int[] polled = pq.poll();
            int d = polled[0];
            int node = polled[1];

            if (d > dist[node]) continue;

            for (Edge edge : graph[node]){
                int nbr = edge.destination;

                if(dist[nbr] > edge.weight + d){
                    dist[nbr] = edge.weight + d;

                    pq.offer(new int[]{edge.weight + d,nbr});
                }
            }
        }
        return dist;
    }

    public List<Integer> dijkstraPath(ArrayList<Edge>[] graph, int s, int dest) {
        int n = graph.length;
        int[] dist = new int[n];
        int[] parent = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (p, q) -> Integer.compare(p[0], q[0])
        );

        dist[s] = 0;
        pq.offer(new int[]{0, s});

        while (!pq.isEmpty()) {
            int[] polled = pq.poll();
            int d = polled[0];
            int node = polled[1];

            if (d > dist[node]) continue;

            for (Edge edge : graph[node]) {
                int nbr = edge.destination;
                int newDist = d + edge.weight;

                if (newDist < dist[nbr]) {
                    dist[nbr] = newDist;
                    parent[nbr] = node; // remember where the better distance came from
                    pq.offer(new int[]{newDist, nbr});
                }
            }
        }

        // Reconstruct path from dest -> s
        List<Integer> path = new ArrayList<>();
        if (dist[dest] == Integer.MAX_VALUE) {
            return path; // unreachable
        }

        for (int curr = dest; curr != -1; curr = parent[curr]) {
            path.add(curr);
        }

        Collections.reverse(path);
        return path;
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
        int[] dist = new int[dijkstra.graph.length];
        for (int i = 0; i < dist.length; i++) {
            dist[i] = Integer.MAX_VALUE;
        }

        int[] ans = dijkstra.dijkstra(dijkstra.graph, 0,6,dist);
        System.out.println(Arrays.toString(ans));

        System.out.println(dijkstra.dijkstraPath(dijkstra.graph, 0,6));
        System.out.println(dijkstra.dijkstra(dijkstra.graph, 0,6));
    }
}

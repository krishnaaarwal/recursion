package Graphs.Practice.Dijkstra;

import java.util.ArrayDeque;
import java.util.Queue;

public class MinimumMultiplicationsToReachEnd {
    public int minSteps(int[] arr, int start, int end) {
        int step = 0;
        if(start == end){
            return step;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[1000];
        queue.offer(start);

        while (!queue.isEmpty()){
            int size = queue.size();

            for(int i = 0;i < size;i++){
                int polled = queue.poll();

                for (int j = 0;j < arr.length;j++){
                    int operation = (polled * arr[j]) % 1000;

                    if(operation == end){
                        return step+1;
                    }

                    if(!visited[operation]) {
                        visited[operation] = true;
                        queue.offer(operation);
                    }
                }
            }
            step++;
        }

        return -1;
    }
}

package Practice.HeapsPractice.HeapScheduling;

import java.util.Collections;
import java.util.PriorityQueue;

public class RefuelingStops {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        int stops = 0;
        int i = 0;

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        int maxReach = startFuel;

        while (maxReach < target) {

            while (i < stations.length && stations[i][0] <= maxReach){
                maxHeap.offer(stations[i][1]);
                i++;
            }

            if (maxHeap.isEmpty()) return -1;

            maxReach += maxHeap.poll();
            stops++;

        }


        return stops;
    }
}

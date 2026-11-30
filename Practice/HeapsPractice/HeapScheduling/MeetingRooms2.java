package Practice.HeapsPractice.HeapScheduling;

import java.util.List;
import java.util.PriorityQueue;

/*
Meeting Rooms II
Medium Topics Company Tags
Hints

Given an array of meeting time interval objects consisting of start and end times [[start_1,end_1],[start_2,end_2],...] (start_i < end_i), find the minimum number of rooms required to schedule all meetings without any conflicts.

Note: (0,8),(8,10) is NOT considered a conflict at 8.

Example 1:

Input: intervals = [(0,40),(5,10),(15,20)]

Output: 2

Explanation:
room1: (0,40)
room2: (5,10),(15,20)

Example 2:

Input: intervals = [(4,9)]

Output: 1

Constraints:

    0 <= intervals.length <= 100,000
    0 <= intervals[i].start < intervals[i].end <= 1,000,000

 */
public class MeetingRooms2 {

    public class Interval {
        public int start, end;

        public Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    public int minMeetingRooms(List<Interval> intervals) {
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));
        PriorityQueue<Interval> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.end,b.end));

        for (Interval interval : intervals){
            if(!pq.isEmpty()){
                Interval top = pq.peek();

                if(top.end <= interval.start){
                    pq.poll();
                }
            }
            pq.offer(interval);
        }

        return pq.size();
    }
}

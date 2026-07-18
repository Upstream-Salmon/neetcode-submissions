/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
     public int minMeetingRooms(List<Interval> intervals) {
        if (intervals == null || intervals.isEmpty())
            return 0;
        Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(intervals.get(0).end);
        for (int i = 1; i < intervals.size(); i++) {
            Interval curr = intervals.get(i);
            if (curr.start >= minHeap.peek()) {
                minHeap.poll();
            }
            minHeap.offer(curr.end);
        }
        return minHeap.size();
    }
}

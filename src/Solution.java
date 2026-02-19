
import java.util.LinkedList;

public class Solution {

    public int[][] insert(int[][] intervals, int[] newInterval) {
        int newStart = newInterval[0];
        int newEnd = newInterval[1];

        int left = 0;
        int right = intervals.length;

        LinkedList<int[]> output = new LinkedList<>();
        while (left < right && newStart > intervals[left][0]) {
            output.add(intervals[left]);
            left++;
        }
        int[] interval = new int[2];

        if (output.isEmpty() || output.getLast()[1] < newStart) {
            // no overlap, add interval
            output.add(newInterval);
        } else {
            // Overlap exists
            interval = output.removeLast();
            interval[1] = Math.max(interval[1], newEnd);
            output.add(interval);
        }
        // We may have to merge so take care of this here
        while (left < right) {
            interval = intervals[left];
            left++;
            int start = interval[0], end = interval[1];

            if (output.getLast()[1] < start) {
                output.add(interval);
            }

            else {
                interval = output.removeLast();
                interval[1] = Math.max(interval[1], end);
                output.add(interval);
            }
        }
        return output.toArray(new int[output.size()][2]);
    }

}

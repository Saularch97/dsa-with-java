package array;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class MergeInterval {

    public int[][] insert1(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        List<int[]> res = new ArrayList<>();

        int i = 0;
        
        while (i < n && intervals[i][1] < newInterval[0]) {
            res.add(intervals[i]);
            i++;
        }

        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }

        res.add(newInterval);

        while (i < n) {
            res.add(intervals[i]);
            i++;
        }

        return res.toArray(new int[res.size()][]);
    }

    public int[][] insert2(int[][] intervals, int[] newInterval) {
        List<int[]> res = new ArrayList<>();

        for (int[] interval : intervals) {

            // [[1, 2], [5, 6]]
            // [7, 8]

            //  the first case is if the new interval comes before the intervals
            if (newInterval[1] < interval[0]) {
                res.add(newInterval);

            } else if (newInterval[0] > interval[1]) {
                // the next case is if the interval comes after
                newInterval = interval;
                res.add(interval);
            } else {
                // if the interval does not come before nor after, that implies that the interval collides
                newInterval[0] = Math.min(newInterval[0], interval[0]);
                newInterval[1] = Math.max(newInterval[1], interval[1]);
            }
        }

        res.add(newInterval);
        return res.toArray(new int[res.size()][]);
    }
}

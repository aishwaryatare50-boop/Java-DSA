/*
You are given an array of non-overlapping intervals intervals where intervals[i] = [starti, endi] represent the start and the end of the ith interval and intervals is sorted in ascending order by starti. You are also given an interval newInterval = [start, end] that represents the start and end of another interval.

Two intervals are considered overlapping if they share at least one point.

Insert newInterval into intervals such that intervals is still sorted in ascending order by starti and intervals still does not have any overlapping intervals (merge overlapping intervals if necessary).

Return intervals after the insertion.

Note that you don't need to modify intervals in-place. You can make a new array and return it.

Example 1:
Input: intervals = [[1,3],[6,9]], newInterval = [2,5]
Output: [[1,5],[6,9]]
Example 2:

Input: intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
Output: [[1,2],[3,10],[12,16]]
Explanation: Because the new interval [4,8] overlaps with [3,5],[6,7],[8,10].

Constraints:
0 <= intervals.length <= 10^4
intervals[i].length == 2
0 <= starti <= endi <= 10^5
intervals is sorted by start in ascending order.
newInterval.length == 2
0 <= start <= end <= 10^5
*/

package Striver_A_to_Z_DSA.GreedyAlgorithms;

import java.util.ArrayList;

public class InsertInterval {
    public static void main(String[] args) {
        int[][] intervals = new int[][]{{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        int[] newInterval = new int[]{4, 8};

        ArrayList<Integer[]> list = new ArrayList<>();

        int i = 0;

        // left
        while(i < intervals.length && intervals[i][1] < newInterval[0]) {
            list.add(new Integer[] {intervals[i][0], intervals[i][1]});
            i++;
        }

        // overlapping
        while(i < intervals.length && intervals[i][0] <= newInterval[1]) { // we are only checking start of the interval because we have already checked the end of the interval in the previous while loop
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        list.add(new Integer[] {newInterval[0], newInterval[1]});

        // right
        while(i < intervals.length) {
            list.add(new Integer[] {intervals[i][0], intervals[i][1]});
            i++;
        }

        int[][] ans = new int[list.size()][2];

        for(int j=0; j<ans.length; j++) {
            Integer[] interval = list.get(j);

            ans[j][0] = interval[0];
            ans[j][1] = interval[1];
        }

        for(int j=0; j<ans.length; j++) {
            System.out.println("[" + ans[j][0] + ", " + ans[j][1] + "]");
        }
    }    
}
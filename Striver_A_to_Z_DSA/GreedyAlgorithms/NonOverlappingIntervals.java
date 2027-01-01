/*
Given an array of intervals intervals where intervals[i] = [starti, endi], return the minimum number of intervals you need to remove to make the rest of the intervals non-overlapping.
Note that intervals which only touch at a point are non-overlapping. For example, [1, 2] and [2, 3] are non-overlapping.

Example 1:
Input: intervals = [[1,2],[2,3],[3,4],[1,3]]
Output: 1
Explanation: [1,3] can be removed and the rest of the intervals are non-overlapping.

Example 2:
Input: intervals = [[1,2],[1,2],[1,2]]
Output: 2
Explanation: You need to remove two [1,2] to make the rest of the intervals non-overlapping.

Example 3:
Input: intervals = [[1,2],[2,3]]
Output: 0
Explanation: You don't need to remove any of the intervals since they're already non-overlapping.

Constraints:
1 <= intervals.length <= 10^5
intervals[i].length == 2
-5 * 10^4 <= starti < endi <= 5 * 10^4
*/

package Striver_A_to_Z_DSA.GreedyAlgorithms;

import java.util.Arrays;
import java.util.ArrayList;

public class NonOverlappingIntervals {
    public static void main(String[] args) {
        int[][] intervals = new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}};
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        ArrayList<Integer[]> list = new ArrayList<>();

        int count = 1;
        int freeTime = intervals[0][1];
        list.add(new Integer[]{intervals[0][0], intervals[0][1]});

        for(int i=1; i<intervals.length; i++) {
            if(intervals[i][0] >= freeTime) {
                count++;
                freeTime = intervals[i][1];
                list.add(new Integer[]{intervals[i][0], intervals[i][1]});
            }
        }

        // Time Complexity: O(nlogn) for sorting the intervals and O(n) for iterating through the intervals, so overall O(nlogn).
        // Space Complexity: O(n) for storing the non-overlapping intervals in the list.
        System.out.println("Minimum number of intervals to remove: " + (intervals.length - count));
        System.out.println("Non-overlapping intervals: ");
        for(Integer[] interval : list) {
            System.out.print(Arrays.toString(interval) + " ");
        }
    }    
}
/*
Given one meeting room and N meetings represented by two arrays, start and end, where start[i] represents the start time of the ith meeting and end[i] represents the end time of the ith meeting, determine the maximum number of meetings that can be accommodated in the meeting room if only one meeting can be held at a time. A meeting starting at the same time another meeting ends is considered overlapping.

Example 1:
Input : Start = [1, 3, 0, 5, 8, 5] , End = [2, 4, 6, 7, 9, 9]
Output : 4
Explanation : The meetings that can be accommodated in meeting room are (1,2) , (3,4) , (5,7) , (8,9).

Example 2:
Input : Start = [10, 12, 20] , End = [20, 25, 30]
Output : 1
Explanation : Given the start and end time, only one meeting can be held in meeting room.

Constraints
1 <= N <= 10^5
0 <= start[i] < end[i] <= 10^5
*/

package Striver_A_to_Z_DSA.GreedyAlgorithms;

import java.util.Arrays;
import java.util.LinkedList;

public class NMeetingsInOneRoom {

    static class Meeting {
        int start;
        int end;
        int id;

        Meeting(int start, int end, int id) {
            this.start = start;
            this.end = end;
            this.id = id;
        }
    }

    public static void main(String[] args) {
        int[] start = {0, 3, 1, 5, 5, 8};
        int[] end = {5, 4, 2, 9, 7, 9};

        Meeting[] meetings = new Meeting[start.length];

        for(int i=0; i<meetings.length; i++) {
            meetings[i] = new Meeting(start[i], end[i], i + 1);
        }

        Arrays.sort(meetings, (a, b) -> Integer.compare(a.end, b.end));

        LinkedList<Integer> order = new LinkedList<>();
        order.add(meetings[0].id);
        int noOfMeetings = 1;
        int freeTime = meetings[0].end;
        
        for(int meeting=1; meeting < meetings.length; meeting++) {
            if(meetings[meeting].start > freeTime) {
                noOfMeetings++;
                freeTime = meetings[meeting].end;
                order.add(meetings[meeting].id);
            }
        }

        // Time Complexity = O(NlogN + N)
        // Space Complexity = O(N)
        System.out.println("Order: " + order);
        System.out.println("Number of meetings: " + noOfMeetings);

    }    
}
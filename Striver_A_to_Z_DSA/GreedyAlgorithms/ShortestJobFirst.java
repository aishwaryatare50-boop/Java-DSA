/*
A software engineer is tasked with using the shortest job first (SJF) policy to calculate the average waiting time for each process. The shortest job first also known as shortest job next (SJN) scheduling policy selects the waiting process with the least execution time to run next.

You are given an array of integers bt of size n representing the burst times (execution times) of n processes.

Your task is to calculate the average waiting time for all processes when scheduled using the SJF policy. The waiting time of a process is the total time a process has to wait before its execution starts, which is the sum of burst times of all previously executed processes.

Return the floor of the average waiting time, i.e., the largest whole number less than or equal to the actual average.
*/

package Striver_A_to_Z_DSA.GreedyAlgorithms;

import java.util.Arrays;

public class ShortestJobFirst {
    public static void main(String[] args) {
        int[] burstTimes = {1, 4, 3, 7, 10};
        Arrays.sort(burstTimes);

        // Time Complexity = O(NlogN)
        // Space Complexity = O(1)
        // if we only want average waiting time, we can just sum burst time of all processes and divide it by total number of processes and solve it in linear time, but if we want order sorting is required. Also if arrival time was different we needed sorting only.
        int timer = 0;
        int waitingTime = 0;

        for(int bt : burstTimes) {
            waitingTime += timer;
            timer += bt;
        }

        int avgWaitingTime = waitingTime / burstTimes.length;

        System.out.println(avgWaitingTime);
    }    
}
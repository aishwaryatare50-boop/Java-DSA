/*
You are given a 0-indexed array of integers nums of length n. You are initially positioned at index 0.
Each element nums[i] represents the maximum length of a forward jump from index i. In other words, if you are at index i, you can jump to any index (i + j) where:
0 <= j <= nums[i] and
i + j < n
Return the minimum number of jumps to reach index n - 1. The test cases are generated such that you can reach index n - 1.

Example 1:
Input: nums = [2,3,1,1,4]
Output: 2
Explanation: The minimum number of jumps to reach the last index is 2. Jump 1 step from index 0 to 1, then 3 steps to the last index.

Example 2:
Input: nums = [2,3,0,1,4]
Output: 2

Constraints:
1 <= nums.length <= 104
0 <= nums[i] <= 1000
It's guaranteed that you can reach nums[n - 1].
*/

package Striver_A_to_Z_DSA.GreedyAlgorithms;

public class JumpGame2 {

    // Brute Approach
    // Time Complexity = O(N ^ N)
    // Space Complexity = O(1) // O(N) for recursive stack space
    public static int jumpGame2BruteApproach(int index, int jumps, int[] arr) {
        if(index >= arr.length - 1) return jumps;

        int mini = Integer.MAX_VALUE;

        for(int i=1; i<=arr[index]; i++) {
            mini = Math.min(mini, jumpGame2BruteApproach(index + i, jumps + 1, arr));
        }

        return mini;
    }

    // Better Approach using Dynamic Programming
    // Time Complexity = O(N^2)
    // Space Complexity = O(N^2) // O(N) for recursive stack space
    // public static int jumpGame2BetterApproach(int index, int jumps, int[] arr) {

    // }

    
    // Optimal Approach
    // Time Complexity = O(N)
    // Space Complexity = O(1)
    public static int jumpGame2OptimalApproach(int[] arr) {
        int jumps = 0;
        int left = 0;
        int right = 0;
         
        while(right < arr.length - 1) {
            int farthest = 0;

            for(int i=left; i<= right; i++) {
                farthest = Math.max(farthest, i + arr[i]);
            }

            jumps++;
            left = right + 1;
            right = farthest;
        }

        return jumps;
    }


    public static void main(String[] args) {
        int[] nums = new int[]{2, 3, 1, 1, 4};

        System.out.println(jumpGame2BruteApproach(0, 0, nums));

        System.out.println(jumpGame2OptimalApproach(nums));
    }   
}
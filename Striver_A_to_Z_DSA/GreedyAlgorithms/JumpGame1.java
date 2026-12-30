/*
You are given an integer array nums. You are initially positioned at the array's first index, and each element in the array represents your maximum jump length at that position.

Return true if you can reach the last index, or false otherwise.

Example 1:
Input: nums = [2,3,1,1,4]
Output: true
Explanation: Jump 1 step from index 0 to 1, then 3 steps to the last index.

Example 2:
Input: nums = [3,2,1,0,4]
Output: false
Explanation: You will always arrive at index 3 no matter what. Its maximum jump length is 0, which makes it impossible to reach the last index.

Constraints:

1 <= nums.length <= 104
0 <= nums[i] <= 105
*/

package Striver_A_to_Z_DSA.GreedyAlgorithms;

public class JumpGame1 {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 3, 1, 1, 4};

        // Time Complexity = O(N)
        // Space Complexity = O(1)
        boolean isPossible = true;
        int maxIndexPossible = 0;

        for(int i=0; i<nums.length; i++) {
            if(i > maxIndexPossible) {
                isPossible = false;
                break;
            }

            int currentPossible = nums[i] + i;

            if(currentPossible > maxIndexPossible) {
                maxIndexPossible = currentPossible;

                if(maxIndexPossible >= nums.length) break;
            } 
        }

        System.out.println(isPossible);
    }
}
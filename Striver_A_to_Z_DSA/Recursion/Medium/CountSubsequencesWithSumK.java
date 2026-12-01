/*
 Count all subsequences with sum K
Given an array nums and an integer k.Return the number of non-empty subsequences of nums such that the sum of all elements in the subsequence is equal to k.

Example 1:
Input : nums = [4, 9, 2, 5, 1] , k = 10

Output : 2

Explanation : The possible subsets with sum k are [9, 1] , [4, 5, 1].

Example 2:
Input : nums = [4, 2, 10, 5, 1, 3] , k = 5

Output : 3

Explanation : The possible subsets with sum k are [4, 1] , [2, 3] , [5].

Constraints:
1 <= nums.length <= 20
1 <= nums[i] <= 100
1 <= k <= 2000
*/

package Striver_A_to_Z_DSA.Recursion.Medium;

public class CountSubsequencesWithSumK {

    public static int countSubsequencesHelper(int[] nums, int idx, int sum, int k) {
        if(idx == nums.length) {
            if(sum == k) return 1;

            return 0;
        }

        return countSubsequencesHelper(nums, idx + 1, sum + nums[idx], k) + countSubsequencesHelper(nums, idx + 1, sum, k);
    }

    public static int countSubsequences(int[] nums, int k) {
        return countSubsequencesHelper(nums, 0, 0, k);
    }

    public static void main(String[] args) {
        int[] nums = {4, 9, 2, 5, 1};
        int k = 10;

        System.out.println(countSubsequences(nums, k));
    }
}
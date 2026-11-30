/*
Given an array nums and an integer k. Return true if there exist subsequences such that the sum of all elements in subsequences is equal to k else false.

Example 1:
Input : nums = [1, 2, 3, 4, 5] , k = 8

Output : Yes

Explanation : The subsequences like [1, 2, 5] , [1, 3, 4] , [3, 5] sum up to 8.

Example 2:
Input : nums = [4, 3, 9, 2] , k = 10

Output : No

Explanation : No subsequence can sum up to 10.

Constraints:
1 <= nums.length <= 20
1 <= nums[i] <= 100
1 <= k <= 2000

*/

package Striver_A_to_Z_DSA.Recursion.Medium;

import java.util.Scanner;

public class CheckIfASubsequenceExistsWithSumK {

    public static boolean helper(int[] nums, int idx, int sum, int k) {
        if(idx == nums.length) {
            if(sum == k) return true;

            return false;
        }

        return helper(nums, idx + 1, sum + nums[idx], k) || helper(nums, idx + 1, sum, k);
    }

    public static boolean existsSubsequenceWithSumK(int[] arr, int k) {
        return helper(arr, 0, 0, k);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i=0; i<size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter k: ");
        int k = sc.nextInt();

        System.out.println(existsSubsequenceWithSumK(arr, k));

        sc.close();
    }
}
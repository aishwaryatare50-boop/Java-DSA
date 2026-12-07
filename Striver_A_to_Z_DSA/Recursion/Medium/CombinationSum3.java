package Striver_A_to_Z_DSA.Recursion.Medium;

/*
Find all valid combinations of k numbers that sum up to n such that the following conditions are true:

Only numbers 1 through 9 are used.
Each number is used at most once.
Return a list of all possible valid combinations. The list must not contain the same combination twice, and the combinations may be returned in any order.
*/

import java.util.ArrayList;

public class CombinationSum3 {

    public static void combinationSum3Helper(int k, int num, int n, ArrayList<Integer> list, ArrayList<ArrayList<Integer>> ans) {
        if(k == 0) {
            if(n == 0) {
                ans.add(new ArrayList<>(list));
            }
            return;
        }

        if(num > 9 || num < 0) return;

        // to be
        list.add(num);
        combinationSum3Helper(k - 1, num + 1, n - num, list, ans);

        // not to be
        list.removeLast();
        combinationSum3Helper(k, num + 1, n, list, ans);
    }

    // Time Complexity = O(2^9) = O(512)
    // Space Complexity = O(9) // recursion stack
    public static ArrayList<ArrayList<Integer>> combinationSum3(int k, int n) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        if(k > n || n > 45) return ans;
        combinationSum3Helper(k, 1, n, new ArrayList<>(), ans);

        return ans;
    }

    public static void main(String[] args) {
        int k = 3;
        int n = 7;
        System.out.println(combinationSum3(k, n));
    }
}
package Striver_A_to_Z_DSA.Recursion.Medium;

import java.util.ArrayList;

public class CombinationSum {

    public static void combinationSumHelper(int[] candidates, int idx, int target, ArrayList<Integer> list, ArrayList<ArrayList<Integer>> ans) {
        if(target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        if(target < 0 || idx == candidates.length) return;

        // to be
        list.add(candidates[idx]);
        combinationSumHelper(candidates, idx, target - candidates[idx], list, ans);

        // not to be
        list.removeLast();
        combinationSumHelper(candidates, idx + 1, target, list, ans);
    }

    // Time Complexity: O(2^t * k) where t is the target and k is the average length of each combination.
    // Space Complexity: O(k * x) where k is the average length of each combination and x is the number of combinations. // Ignoring the space used by the recursion stack.
    public static ArrayList<ArrayList<Integer>> combinationSum(int[] candidates, int target) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();
        combinationSumHelper(candidates, 0, target, list, ans);

        return ans;
    }

    public static void main(String[] args) {
        int[] candidates = {2, 3, 6, 7, 1, 4};
        int target = 7;
        System.out.println(combinationSum(candidates, target));
    }    
}
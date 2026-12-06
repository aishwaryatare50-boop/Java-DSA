package Striver_A_to_Z_DSA.Recursion.Medium;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Arrays;

public class CombinationSum2 {

    public static void combinationSum2BruteHelper(int[] candidates, int target, int idx, ArrayList<Integer> list, HashSet<ArrayList<Integer>> set, ArrayList<ArrayList<Integer>> ans) {
        if(target == 0) {
            ArrayList<Integer> temp = new ArrayList<>(list);
            if(!set.contains(temp)) {
                ans.add(temp);
                set.add(temp);
            }
            return;
        }

        if(target < 0 || idx == candidates.length) return;

        // to be
        list.add(candidates[idx]);
        combinationSum2BruteHelper(candidates, target - candidates[idx], idx + 1, list, set, ans);

        // not to be
        list.removeLast();
        combinationSum2BruteHelper(candidates, target, idx + 1, list, set, ans);
    }

    // Time Complexity: O(2^t * k * log n) where t is the target, n is length of array, and k is the average length of each combination.
    // Space Complexity: O(k * x + n) where k is the average length of each combination, n is length of array, and x is the number of combinations. // Ignoring the space used by the recursion stack.
    public static ArrayList<ArrayList<Integer>> combinationSum2Brute(int[] candidates, int target) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        HashSet<ArrayList<Integer>> set = new HashSet<>();
        Arrays.sort(candidates);

        combinationSum2BruteHelper(candidates, target, 0, new ArrayList<>(), set, ans);

        return ans;
    }


    // Approach - 2
    // Time Complexity = O(n * 2^n) where n is the length of the array
    // Space Complexity = O(N) where N is the length of the array
    public static void combinationSum2Approach2Helper(int[] candidates, int target, int idx, ArrayList<Integer> list, ArrayList<ArrayList<Integer>> ans) {
        if(target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        if(target < 0 || idx == candidates.length) return;

        // to be
        list.add(candidates[idx]);
        combinationSum2Approach2Helper(candidates, target - candidates[idx], idx + 1, list,ans);

        // not to be
        list.removeLast();

        while(idx < candidates.length - 1 && candidates[idx] == candidates[idx + 1]) idx++;
        
        combinationSum2Approach2Helper(candidates, target, idx + 1, list,ans);
    }


    public static ArrayList<ArrayList<Integer>> combinationSum2Approach2(int[] candidates, int target) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);

        combinationSum2Approach2Helper(candidates, target, 0, new ArrayList<>(), ans);

        return ans;
    }


    // Approach 3
    // Time Complexity = O(n * 2^n) where n is the length of the array
    // Space Complexity = O(N) where N is the length of the array
    public static ArrayList<ArrayList<Integer>> combinationSum2Approach3(int[] candidates, int target) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);

        combinationSum2Approach3Helper(candidates, target, 0, new ArrayList<>(), ans);

        return ans;
    }

    public static void combinationSum2Approach3Helper(int[] candidates, int target, int idx, ArrayList<Integer> list, ArrayList<ArrayList<Integer>> ans) {
        if(target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        for(int i=idx; i<candidates.length; i++) {
            if(i > idx && candidates[i] == candidates[i-1]) continue;
            if(candidates[i] > target) break;

            list.add(candidates[i]);
            combinationSum2Approach3Helper(candidates, target - candidates[i], i + 1, list, ans);
            list.removeLast();
        }
    }

    public static void main(String[] args) {
        int[] candidates = {2, 3, 6, 7, 1, 4};
        int target = 7;
        System.out.println(combinationSum2Brute(candidates, target));
        System.out.println(combinationSum2Approach2(candidates, target));
        System.out.println(combinationSum2Approach3(candidates, target));
    }    
}
package Striver_A_to_Z_DSA.BitManipulation;

import java.util.ArrayList;

public class PowerSet {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        int n = nums.length;
        int subsets = 1 << n;
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        // Time Complexity = O(n * 2^n)
        // Space Complexity = O(2^n * n)
        for(int num = 0; num<subsets; num++) {
            ArrayList<Integer> temp = new ArrayList<>();
            for(int i=0; i<n; i++) {
                if((num & (1 << i)) != 0) {
                    temp.add(nums[i]);
                }
            }
            ans.add(temp);
        }

        System.out.println(ans);
    }    
}
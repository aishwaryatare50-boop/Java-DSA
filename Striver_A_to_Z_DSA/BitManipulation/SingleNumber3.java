package Striver_A_to_Z_DSA.BitManipulation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SingleNumber3 {

    // Brute Approach
    // Time Complexity = O(n)
    // Space complexity = O(n)
    public static ArrayList<Integer> singleNumberApproach1(int[] arr) {
        ArrayList<Integer> ans = new ArrayList<>(2);
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int n : arr) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> e : map.entrySet()) {
            if(e.getValue() == 1) {
                ans.add(e.getKey());
            }
        }

        return ans;
    }


    // Optimal Approach
    // Time Complexity = O(n)
    // Space complexity = O(1)
    public static ArrayList<Integer> singleNumberApproach2(int[] arr) {
        long xor = 0;

        for(int n : arr) {
            xor = xor ^ n;
        }

        int num = (int)((xor & (xor - 1)) ^ xor);
        int bucket1 = 0;
        int bucket2 = 0;

        for(int n : arr) {
            if((n & num) != 0) {
                bucket1 = bucket1 ^ n;
            } else {
                bucket2 = bucket2 ^ n;
            }
        }

        return new ArrayList<>(List.of(bucket1, bucket2));
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 1, 3, 2, 5};

        System.out.println(singleNumberApproach1(nums));
        System.out.println(singleNumberApproach2(nums));
    }    
}
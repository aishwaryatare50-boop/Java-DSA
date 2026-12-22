package Striver_A_to_Z_DSA.BitManipulation;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class SingleNumber2 {

    // Brute Approach
    // Time Complexity = O(n)
    // Space Complexity = O(n)
    public static int singleNumberApproach1(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int n : arr) {
            map.put(n , map.getOrDefault(n, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> e : map.entrySet()) {
            if(e.getValue() == 1) {
                return e.getKey();
            }
        }

        return -1;
    }


    // Approach - 2
    // Time Complexity = O(32 * n)
    // Space Complexity = O(1)
    public static int singleNumberApproach2(int[] arr) {
        int ans = 0;

        for(int i=0; i<32; i++) {
            int countSetBits = 0;

            for(int num : arr) {
                if((num & (1 << i)) != 0) {
                    countSetBits++;
                }
            }

            if(countSetBits % 3 != 0) {
                ans = ans | (1 << i);
            }
        }

        return ans;
    }


    // Approach - 3
    // Time Complexity = O(nlogn)
    // Space Complexity = O(1)
    public static int singleNumberApproach3(int[] arr) {
        Arrays.sort(arr);

        for(int i=1; i<arr.length; i+=3) {
            if(arr[i] != arr[i-1]) return arr[i-1];
        }

        return arr[arr.length - 1];
    }


    // Optimal Approach
    // Time Complexity = O(n)
    // Space Complexity = O(1)
    public static int singleNumberApproach4(int[] arr) {
        int ones = 0;
        int twos = 0;

        for(int num : arr) {
            ones = (ones ^ num) & (~twos);
            twos = (twos ^ num) & (~ones);
        }

        return ones;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 1, 2, 2, 2, 3, 4, 4, 4};

        System.out.println(singleNumberApproach1(arr));
        System.out.println(singleNumberApproach2(arr));
        System.out.println(singleNumberApproach3(arr));
        System.out.println(singleNumberApproach4(arr));
    }    
}
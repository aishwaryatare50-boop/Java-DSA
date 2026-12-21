package Striver_A_to_Z_DSA.BitManipulation;

/*
Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.

You must implement a solution with a linear runtime complexity and use only constant extra space.
*/

public class SingleNumber1 {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 2, 1, 3, 3, 4, 4, 5, 5, 6, 7, 6, 7};

        int xor = 0;

        for(int num : nums) {
            xor = xor ^ num;
        }

        System.out.println(xor);
    }    
}
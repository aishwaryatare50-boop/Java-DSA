package Striver_A_to_Z_DSA.BitManipulation;

public class RemoveTheLastSetBit_Rightmost {
    public static void main(String[] args) {

        // Time Complexity = O(1)
        // Space Complexity = O(1)
        int num = 84;

        System.out.println(num & (num - 1));
    }    
}
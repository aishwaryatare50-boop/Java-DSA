package Striver_A_to_Z_DSA.BitManipulation;

public class MinimumBitFlipsToConvertNumber {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 7;

        int temp = num1 ^ num2;
        int count = 0;

        // Time Complexity = O(num1 ^ num2)
        // Space Complexity = O(1)
        while(temp != 0) {
            temp = temp & (temp - 1);
            count++;
        }

        System.out.println(count);
    }    
}
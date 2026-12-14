package Striver_A_to_Z_DSA.BitManipulation;

import java.util.LinkedList;

public class ConvertDecimalToBinary {

    public static String convertDecimalToBinary1(int n) {
        String binary = "";

        while(n != 0) {
            int rem = n % 2;
            binary = rem + binary;
            n /= 2;
        }

        return binary;
    }

    public static int convertDecimalToBinary2(int n) {
        int binary = 0;
        int pow = 1;

        while(n != 0) {
            int rem = n % 2;
            binary = rem * pow + binary;
            pow *= 10;
            n /= 2;
        }

        return binary;
    }

    public static LinkedList<Integer> convertDecimalToBinary3(int n) {
        LinkedList<Integer> binary = new LinkedList<>();

        while(n != 0) {
            int rem = n % 2;
            binary.addFirst(rem);
            n /= 2;
        }

        return binary;
    }

    public static void main(String[] args) {

        // Time Complexity = O(logn)
        // Space Complexity = O(1) // O(logn) for returning answer

        System.out.println(convertDecimalToBinary1(13));

        System.out.println(convertDecimalToBinary2(13));

        System.out.println(convertDecimalToBinary3(13));
    }    
}
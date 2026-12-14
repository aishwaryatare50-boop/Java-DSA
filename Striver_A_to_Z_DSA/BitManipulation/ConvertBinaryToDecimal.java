package Striver_A_to_Z_DSA.BitManipulation;

import java.util.ArrayList;
import java.util.List;

public class ConvertBinaryToDecimal {

    public static int convertBinaryToDecimal1(int n) {
        int decimal = 0;
        int pow = 1;

        while(n != 0) {
            int rem = n % 10;
            decimal += rem * pow;
            pow *= 2;
            n /= 10;
        }

        return  decimal;
    }

    public static int convertBinaryToDecimal2(String binary) {
        int decimal = 0;
        int pow = 1;
        int n = binary.length() - 1;

        for(int i=n; i>=0; i--) {
            int bit = binary.charAt(i) - '0';
            decimal += bit * pow;
            pow *= 2;
        }

        return decimal;
    }

    public static int convertBinaryToDecimal3(ArrayList<Integer> binary) {
        int decimal = 0;
        int pow = 1;
        int n = binary.size() - 1;

        for(int i=n; i>=0; i--) {
            int bit = binary.get(i);
            decimal += bit * pow;
            pow *= 2;
        }

        return decimal;
    }

    public static void main(String[] args) {

        // Time Complexity = O(n), here n is length of binary number or string or list
        // Space Complexity = O(1)
        System.out.println(convertBinaryToDecimal1(1101));

        System.out.println(convertBinaryToDecimal2("1101"));

        ArrayList<Integer> binary = new ArrayList<>(List.of(1, 1, 0, 1));
        System.out.println(convertBinaryToDecimal3(binary));
    }    
}
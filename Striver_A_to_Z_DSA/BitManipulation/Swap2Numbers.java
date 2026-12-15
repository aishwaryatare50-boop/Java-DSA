package Striver_A_to_Z_DSA.BitManipulation;

public class Swap2Numbers {

    public static void print(int a, int b) {
        System.out.println("a = " + a + "  b = " + b);
    }

    public static void main(String[] args) {

        int a = 4;
        int b = 5;
        print(a, b);

        // Approach 1 - using temporary variable
        int temp = a;
        a = b;
        b = temp;
        print(a, b);
        // Best Approach


        a = 4;
        b = 5;
        print(a, b);
        // Approach 2 - using addition and subtraction
        a = a + b;
        b = a - b;
        a = a - b;
        print(a, b);
        // May cause overflow in certain cases


        a = 4;
        b = 5;
        print(a, b);
        // Approach 3 - using XOR
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        print(a, b);
        // When both numbers are same both are set as zero
    }    
}
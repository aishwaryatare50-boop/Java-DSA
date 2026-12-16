package Striver_A_to_Z_DSA.BitManipulation;

public class CountTheNumberOfSetBits {

    // Time Complexity = O(logn), where n is the length of number, O(31) in worst case which is as good as constant
    // Space Complexity = O(1)
    public static int countSetBits1(int n) {
        int count = 0;

        while(n != 0) {
            // if(n % 2 == 1) count++;
            // if((n & 1) == 1) count++;
            // n /= 2;
            count += n & 1;
            n = n >> 1;
        }

        return count;
    }


    // Time Complexity = O(n), where n is the number of set bits,  O(31) in worst case which is as good as constant
    // Space Complexity = O(1)
    public static int countSetBits2(int n) {
        int count = 0;

        while(n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println(countSetBits1(13));
        System.out.println(countSetBits2(13));
    }    
}
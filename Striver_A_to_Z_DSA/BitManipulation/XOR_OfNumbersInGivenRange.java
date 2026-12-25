package Striver_A_to_Z_DSA.BitManipulation;

public class XOR_OfNumbersInGivenRange {

    // Brute Approach
    // Time Complexity = O(n)
    // Space Complexity = O(1)
    public static int xorApproach1(int n) {
        int xor = 0;
        for(int i=1; i<=n; i++) {
            xor = xor ^ i;
        }

        return xor;
    }

    // Brute Approach
    // Time Complexity = O(right - left + 1)
    // Space Complexity = O(1)
    public static int xorApproach3(int left, int right) {
        int xor = 0;
        for(int i=left; i<=right; i++) {
            xor = xor ^ i;
        }

        return xor;
    }

    // Optimal Approach
    // Time Complexity = O(1)
    // Space Complexity = O(1)
    public static int xorApproach2(int n) {
        if(n % 4 == 1) {
            return 1;
        } else if(n % 4 == 2) {
            return n + 1;
        } else if(n % 4 == 3) {
            return 0;
        } else {
            return n;
        }
    }


    // Optimal Approach
    // Time Complexity = O(1)
    // Space Complexity = O(1)
    public static int xorApproach4(int left, int right) {
        return xorApproach2(left - 1) ^ xorApproach2(right);
    }

    public static void main(String[] args) {
        int n = Integer.MAX_VALUE - 1;

        //System.out.println(xorApproach1(n));
        System.out.println(xorApproach2(n));

        System.out.println(xorApproach3(56, 78));
        System.out.println(xorApproach4(56, 78));
    }    
}
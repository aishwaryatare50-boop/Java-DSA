package Striver_A_to_Z_DSA.BitManipulation;

public class DivideTwoIntegers {

    // Brute Approach
    // Time Complexity = O(dividend)
    // Space Complexity = O(1)
    public static int divideTwoIntegersBruteApproach(int dividend, int divisor) {
        int sum = 0;
        int count = 0;

        boolean sign = true; // positive

        if((dividend >= 0 && divisor < 0) || (dividend < 0 && divisor > 0)) sign = false; // negative

        dividend = Math.abs(dividend);
        divisor = Math.abs(divisor);

        while(sum + divisor <= dividend) {
            count++;
            sum += divisor;
        }

        return sign ? count : ~count + 1;
    }


    // Optimal Approach
    // Time Complexity = O(log2(N))^2
    // Space Complexity = O(1)
    public static int divideTwoIntegersOptimalApproach(int dividend, int divisor) {
        if(dividend == divisor) return 1;

        boolean sign = true; // positive

        if((dividend >= 0 && divisor < 0) || (dividend < 0 && divisor > 0)) sign = false; // negative

        long numerator = Math.abs((long)dividend);
        long denominator = Math.abs((long)divisor);
        long ans = 0;

        while(numerator >= denominator) {
            int counter = 0;
            
            while(numerator >= (denominator << (counter + 1))) { // denominator * 2 ^ (counter + 1)
                counter++;
            }

            ans += 1L << counter; // 2  ^ (counter)
            numerator = numerator - (denominator << counter);
        }

        if(ans >= Integer.MAX_VALUE && sign) {
            return Integer.MAX_VALUE;
        }

        if(ans >= Integer.MAX_VALUE && !sign) {
            return Integer.MIN_VALUE;
        }

        return sign ? (int)ans : ~(int)ans + 1;
    }


    public static void main(String[] args) {
        int num1 = 67868;
        int num2 = -56;

        System.out.println(divideTwoIntegersBruteApproach(num1, num2));
        System.out.println(divideTwoIntegersOptimalApproach(num1, num2));
    }    
}
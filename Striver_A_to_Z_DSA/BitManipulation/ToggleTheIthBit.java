package Striver_A_to_Z_DSA.BitManipulation;

public class ToggleTheIthBit {
    public static void main(String[] args) {
        // Time Complexity = O(1)
        // Space Complexity = O(1)

        // Approach - 1
        int num = 13;
        int i = 2;
        // first check it the bit is 0 or 1
        int bitmask = 1 << i;
        int newNum = 0;
        
        if((num & bitmask) != 0) {
            bitmask = ~(bitmask);
            newNum = num & bitmask;
        } else {
            newNum = num | bitmask;
        }

        System.out.println(newNum);

        // Approach - 2
        System.out.println(num ^ (1 << i));
    }    
}
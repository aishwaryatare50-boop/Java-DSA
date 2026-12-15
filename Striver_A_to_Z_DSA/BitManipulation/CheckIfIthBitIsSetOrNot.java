package Striver_A_to_Z_DSA.BitManipulation;

public class CheckIfIthBitIsSetOrNot {

    // Approach 1 - using binary left shift operator
    // we will be using a bitmask and i is zero based index from right to left not general left tot right
    public static boolean isIthBitSet1(int num, int i) {
        int bitmask = 1 << i;
        
        return (bitmask & num) != 0;
    }

    // Approach 2 - using binary right shift operator
    public static boolean isIthBitSet2(int num, int i) {
        int bitmask = num >> i;

        return  (bitmask & 1) == 1;
    }

    public static void main(String[] args) {
        int num = 13;

        // Time Complexity = O(1), binary operations are very fast
        // Space Complexity = O(1)
        System.out.println(isIthBitSet1(num, 2));
        System.out.println(isIthBitSet2(num, 2));
    }
}
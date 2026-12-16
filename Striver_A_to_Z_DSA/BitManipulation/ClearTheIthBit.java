package Striver_A_to_Z_DSA.BitManipulation;

public class ClearTheIthBit {
    public static void main(String[] args) {
        // Time Complexity = O(1)
        // Space Complexity = O(1)

        int num = 9;
        int i = 3;

        int bitmask = ~(1 << i);
        int newNum = num & bitmask;

        System.out.println(newNum);
    }
}
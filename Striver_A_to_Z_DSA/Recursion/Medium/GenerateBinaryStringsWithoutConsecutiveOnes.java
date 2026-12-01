package Striver_A_to_Z_DSA.Recursion.Medium;

import java.util.ArrayList;

public class GenerateBinaryStringsWithoutConsecutiveOnes {

    public static void generateBinaryStringsHelper(int n, String str, boolean one, ArrayList<String> list) {
        if(n == 0) {
            list.add(str);
            return;
        }

        generateBinaryStringsHelper(n - 1, str + "0", false, list);

        if(!one) {
            generateBinaryStringsHelper(n - 1, str + "1", true, list);
        }
    }

    public static ArrayList<String> generateBinaryStrings(int n) {
        ArrayList<String> list = new ArrayList<>();
        generateBinaryStringsHelper(n, "", false, list);
        return list;
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println(generateBinaryStrings(n));
    }    
}
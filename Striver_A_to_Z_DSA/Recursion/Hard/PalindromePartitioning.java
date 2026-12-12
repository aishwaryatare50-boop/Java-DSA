package Striver_A_to_Z_DSA.Recursion.Hard;

import java.util.ArrayList;

public class PalindromePartitioning {

    public static void partitionHelper(int idx, String str, ArrayList<String> list, ArrayList<ArrayList<String>> ans) {
        if(idx == str.length()) {
            ans.add(new ArrayList<>(list));
            return;
        }

        for(int i=idx; i<str.length(); i++) {
            String sub = str.substring(idx, i+1);
            if(isPalindrome(sub)) {
                list.add(sub);
                partitionHelper(i+1, str, list, ans);
                list.removeLast();
            }
        }
    }

    public static boolean isPalindrome(String str) {
        int n = str.length();

        for(int i=0; i<n/2; i++) {
            if(str.charAt(i) != str.charAt(n-i-1)) return false;
        }

        return true;
    }

    // Time Complexity = O(n^2 * 2^n)
    // Space Complexity = O(n * 2 ^ n)
    public static ArrayList<ArrayList<String>> partition(String str) {
        ArrayList<ArrayList<String>> ans = new ArrayList<>();
        partitionHelper(0, str, new ArrayList<>(), ans);

        return ans;
    }

    public static void main(String[] args) {
        String str = "abbaa";
        System.out.println(partition(str));
    }    
}
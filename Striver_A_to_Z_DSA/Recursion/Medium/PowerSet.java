package Striver_A_to_Z_DSA.Recursion.Medium;

import java.util.ArrayList;
import java.util.Scanner;

public class PowerSet {

    public static void helper(ArrayList<Integer> list, int idx, ArrayList<Integer> subset, ArrayList<ArrayList<Integer>> allSubsets) {
        if(idx == list.size()) {
            allSubsets.add(new ArrayList<>(subset));
            return;
        }

        // to be
        subset.add(list.get(idx));
        helper(list, idx + 1, subset, allSubsets);

        // not to be
        subset.removeLast();
        helper(list, idx + 1, subset, allSubsets);
    }

    public static ArrayList<ArrayList<Integer>> subsets(int[] arr) {
        ArrayList<ArrayList<Integer>> allSubsets = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();

        for(int n : arr) {
            list.add(n);
        }

        helper(list, 0, new ArrayList<>(), allSubsets);

        return allSubsets;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array (1 - 10): ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i=0; i<size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(subsets(arr));

        sc.close();
    }    
}
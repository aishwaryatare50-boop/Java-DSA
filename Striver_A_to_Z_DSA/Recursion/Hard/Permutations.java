package Striver_A_to_Z_DSA.Recursion.Hard;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Arrays;

public class Permutations {

    // Approach 1
    // Time Complexity = O(n * n!)
    // Space Complexity = O(n) // O(n) additional for recursion stack space
    public static ArrayList<ArrayList<Integer>> permutation1(int[] arr) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>(arr.length);
        for(int n : arr) {
            list.add(n);
        }

        permutation1Helper(list, new ArrayList<>(), ans);

        return ans;
    }

    public static void permutation1Helper(ArrayList<Integer> list, ArrayList<Integer> permutation, ArrayList<ArrayList<Integer>> ans) {
        if(list.size() == 0) {
            ans.add(new ArrayList<>(permutation));
            return;
        }

        for(int i=0; i<list.size(); i++) {
            int ele = list.get(i);
            permutation.add(ele);
            list.remove(i);
            permutation1Helper(list, permutation, ans);
            permutation.removeLast();
            list.add(i, ele);
        }
    }

    // Approach 3
    // Time Complexity = O(n * n!)
    // Space Complexity = O(n) // O(n) additional for recursion stack space
    public static ArrayList<ArrayList<Integer>> permutation3(int[] arr) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        permutation3Helper(arr, 0, ans);

        return ans;
    }

    public static void permutation3Helper(int[] arr, int idx, ArrayList<ArrayList<Integer>> ans) {
        if(idx == arr.length) {
            ArrayList<Integer> permuation = new ArrayList<>(arr.length);
            for(int n : arr) {
                permuation.add(n);
            }
            ans.add(permuation);
            return;
        }

        for(int i=idx; i<arr.length; i++) {
            swap(arr, idx, i);
            permutation3Helper(arr, idx + 1, ans);
            swap(arr, i, idx);
        }
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


    // WITH DUPLICATES

    // Approach 2
    // Time Complexity = O(n * n!)
    // Space Complexity = O(n) // O(n) additional for recursion stack space
    public static ArrayList<ArrayList<Integer>> permutation2(int[] arr) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>(arr.length);
        HashSet<ArrayList<Integer>> set = new HashSet<>();
        for(int n : arr) {
            list.add(n);
        }

        permutation2Helper(list, new ArrayList<>(), ans, set);

        return ans;
    }

    public static void permutation2Helper(ArrayList<Integer> list, ArrayList<Integer> permutation, ArrayList<ArrayList<Integer>> ans, HashSet<ArrayList<Integer>> set) {
        if(list.size() == 0) {
            if(!set.contains(permutation)) {
                ans.add(new ArrayList<>(permutation));
                set.add(new ArrayList<>(permutation));
            }
            return;
        }

        for(int i=0; i<list.size(); i++) {
            int ele = list.get(i);
            permutation.add(ele);
            list.remove(i);
            permutation2Helper(list, permutation, ans, set);
            permutation.removeLast();
            list.add(i, ele);
        }
    }

    // Approach 4
    // Time Complexity = O(n * n!)
    // Space Complexity = O(n) // O(n) additional for recursion stack space
    public static ArrayList<ArrayList<Integer>> permutation4(int[] arr) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);
        permutation4Helper(arr, 0, ans);

        return ans;
    }

    public static void permutation4Helper(int[] arr, int idx, ArrayList<ArrayList<Integer>> ans) {
        if(idx == arr.length) {
            ArrayList<Integer> permuation = new ArrayList<>(arr.length);
            for(int n : arr) {
                permuation.add(n);
            }
            ans.add(permuation);
            return;
        }

        for(int i=idx; i<arr.length; i++) {
            if(i > idx && arr[i] == arr[idx]) continue;
            swap(arr, idx, i);
            permutation4Helper(arr, idx + 1, ans);
            swap(arr, i, idx);
        }
    }



    public static void main(String[] args) {
        int[] arr = {1, 2, 3};

        // with duplicates
        System.out.println(permutation1(arr));
        System.out.println(permutation3(arr));

        // without duplicates
        arr = new int[] {1, 1, 2, 3};
        System.out.println(permutation2(arr));
        System.out.println(permutation4(arr));
    }    
}
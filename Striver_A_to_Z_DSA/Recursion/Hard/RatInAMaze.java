/*
Given an n x n binary matrix maze, a rat starts at cell (0, 0) and must reach cell (n - 1, n - 1).

A cell with value 1 is open, and a cell with value 0 is blocked. Return all possible path strings using moves D, L, R, and U. A cell cannot appear more than once in a single path. If no path exists, return an empty list.
*/

package Striver_A_to_Z_DSA.Recursion.Hard;

import java.util.ArrayList;

public class RatInAMaze {

    // Time Complexity = O(n * 4^n)
    // Space Complexity = O(4^n)
    public static void pathsHelper(int row, int col, StringBuilder path, int[][] maze, ArrayList<String> ans) {
        if(row == -1 || col == -1 || row == maze.length || col == maze[0].length) return;

        if(maze[row][col] != 1) return;

        if(row == maze.length - 1 && col == maze[0].length - 1) {
            ans.add(path.toString());
            return;
        }

        // already visited
        maze[row][col] = 2;

        // top
        path.append('T');
        pathsHelper(row - 1, col, path, maze, ans);
        path.deleteCharAt(path.length() - 1);

        // bottom
        path.append('B');
        pathsHelper(row + 1, col, path, maze, ans);
        path.deleteCharAt(path.length() - 1);

        // right
        path.append('R');
        pathsHelper(row, col + 1, path, maze, ans);
        path.deleteCharAt(path.length() - 1);

        // left
        path.append('L');
        pathsHelper(row, col - 1, path, maze, ans);
        path.deleteCharAt(path.length() - 1);

        // restore to not visited during backtraking
        maze[row][col] = 1;
    }

    public static ArrayList<String> paths(int[][] maze) {
        ArrayList<String> ans = new ArrayList<>();
        pathsHelper(0, 0, new StringBuilder(), maze, ans);

        return ans;
    }

    public static void main(String[] args) {
        int[][] maze = {
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {1, 1, 0, 0},
            {0, 1, 1, 1}
        };

        System.out.println(paths(maze));
    }
}
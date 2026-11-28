/*
You are given an m x n integer array grid where grid[i][j] could be:

1 representing the starting square. There is exactly one starting square.
2 representing the ending square. There is exactly one ending square.
0 representing empty squares we can walk over.
-1 representing obstacles that we cannot walk over.
Return the number of 4-directional walks from the starting square to the ending square, that walk over every non-obstacle square exactly once.
*/

package Striver_A_to_Z_DSA.Recursion.Hard;

public class UniquePaths3 {

    public static int helper(int[][] grid, int row, int col, int countZero) {
        if(row == -1 || row == grid.length || col == -1 || col == grid[0].length) {
            return 0;
        }

        if(grid[row][col] == 2) {
            if(countZero == 0) return 1;
            return 0;
        } else if(grid[row][col] == -1 || grid[row][col] == 3) {
            return 0;
        }

        if(grid[row][col] != 1) {
            countZero--;
        }

        grid[row][col] = 3;

        int left = helper(grid, row, col - 1, countZero);
        int right = helper(grid, row, col + 1, countZero);
        int top = helper(grid, row - 1, col, countZero);
        int bottom = helper(grid, row + 1, col, countZero);
        
        grid[row][col] = 0;
        countZero++;

        return left + right + top + bottom;
    }

    public static int countPaths(int[][] grid) {
        int countZero = 0;
        int startRow = 0;
        int startCol = 0;

        for(int i=0; i<grid.length; i++) {
            for(int j=0; j<grid[0].length; j++) {
                if(grid[i][j] == 1) {
                    startRow = i;
                    startCol = j;
                }

                if(grid[i][j] == 0) countZero++;
            }
        }

        return helper(grid, startRow, startCol, countZero);
    }

    public static void main(String[] args) {
        int[][] grid = new int[][]{{1, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 2}};

        System.out.println(countPaths(grid));
    }
}
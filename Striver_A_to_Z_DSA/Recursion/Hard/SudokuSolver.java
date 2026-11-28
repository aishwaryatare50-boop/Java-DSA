package Striver_A_to_Z_DSA.Recursion.Hard;

public class SudokuSolver {

    public static boolean isSafe(char[][] board, int row, int col, int num) {
        // horizontal and vertical check
        for(int i=0; i<board.length; i++) {
            if(board[row][i] == (char)(num + '0')) return false;

            if(board[i][col] == (char)(num + '0')) return false;
        }

        // grid
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        for(int i=startRow; i<startRow + 3; i++) {
            for(int j=startCol; j<startCol + 3; j++) {
                if(board[i][j] == (char)(num + '0')) return false;
            }
        }

        return true;
    }

    public static boolean helper(char[][] board, int row, int col) {
        if(row == board.length) return true;

        int newRow = 0;
        int newCol = 0;

        if(col + 1 == board.length) {
            newRow = row + 1;
            newCol = 0;
        } else {
            newRow = row;
            newCol = col + 1;
        }

        if(board[row][col] != '.') {
            if(helper(board, newRow, newCol)) {
                return true;
            }
        } else {
            for(int i=1; i<=9; i++) {
                if(isSafe(board, row, col, i)) {
                    board[row][col] = (char)(i + '0');
                    if(helper(board, newRow, newCol)) {
                        return true;
                    }
                    board[row][col] = '.';
                }
            }
        }


        return false;
    }

    public static void sudokuSolver(char[][] board) {
        helper(board, 0, 0);
    }

    public static void main(String[] args) {
        char[][] board = new char[][]{{'5', '3', '.', '.', '7', '.', '.', '.', '.'}, {'6', '.', '.', '1', '9', '5', '.', '.', '.'}, {'.', '9', '8', '.', '.', '.', '.', '6', '.'}, {'8', '.', '.', '.', '6', '.', '.', '.', '3'}, {'4', '.', '.', '8', '.', '3', '.', '.', '1'}, {'7', '.', '.', '.', '2', '.', '.', '.', '6'}, {'.', '6', '.', '.', '.', '.', '2', '8', '.'}, {'.', '.', '.', '4', '1', '9', '.', '.', '5'}, {'.', '.', '.', '.', '8', '.', '.', '7', '9'}};

        sudokuSolver(board);

        for(int i=0; i<board.length; i++) {
            for(int j=0; j<board[0].length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }    
}
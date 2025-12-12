package Backtracking;

public class SudokuSolver {
//    public static boolean solve(char[][] board) {
//        for (int i=0;i<9;i++) {
//            for (int j=0;j<9;j++) {
//                if (board[i][j]=='.') {
//                    for (char c='1';c<='9';c++) {
//                        if (valid(board,i,j,c)) {
//                            board[i][j]=c;
//                            if (solve(board)) return true;
//                            else board[i][j]='.';
//                        }
//                    }
//                    return false;
//                }
//            }
//        }
//        return true;
//    }
//    public static boolean valid(char[][] board,int row,int col,int c) {
//        for (int i=0;i<9;i++) {
//            if (c==board[row][i]) return false;
//            if (c==board[i][col]) return false;
//        }
//        int gridRowStart=3*(row/3);
//        int gridColStart=3*(col/3);
//        for (int i=gridRowStart;i<gridRowStart+3;i++) {
//            for (int j=gridColStart;j<gridColStart+3;j++) {
//                if (c==board[i][j]) return false;
//            }
//        }
//        return true;
//    }

    public static boolean solve(char[][] board,int i,int j) {
        if (j==board.length) {
            i++;j=0;
        }
        if (i==board.length && j==0) return true;
        if (board[i][j]!='.') return solve(board,i,j+1);
        else {
            for (char c='1';c<='9';c++) {
                if (valid(board,i,j,c)) {
                    board[i][j]=c;
                    if (solve(board,i,j+1)) return true;
                    board[i][j]='.';
                }
            }
        }
        return false;
    }
    public static boolean valid(char[][] board,int row,int col,int c) {
        for (int i=0;i<9;i++) {
            if (i!=col && c==board[row][i]) return false;
            if (i!=row && c==board[i][col]) return false;
            int gridRowStart=3*(row/3)+i/3;
            int gridColStart=3*(col/3)+i%3;
            if (i!=row && i!=col && c==board[gridRowStart][gridColStart]) return false;
        }
        return true;
    }
    public void solveSudoku(char[][] board) {
        solve(board,0,0);
    }

    public static void main(String[] args) {
        char[][] board = {{'5','3','.','.','7','.','.','.','.'},
                {'6','.','.','1','9','5','.','.','.'},
                {'.','9','8','.','.','.','.','6','.'},
                {'8','.','.','.','6','.','.','.','3'},
                {'4','.','.','8','.','3','.','.','1'},
                {'7','.','.','.','2','.','.','.','6'},
                {'.','6','.','.','.','.','2','8','.'},
                {'.','.','.','4','1','9','.','.','5'},
                {'.','.','.','.','8','.','.','7','9'}};
        solve(board,0,0);
        for (char[] row:board) {
            for (char col:row) System.out.print(col+" ");
            System.out.println();
        }
    }
}

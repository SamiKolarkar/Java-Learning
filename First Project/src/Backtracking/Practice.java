package Backtracking;

import java.util.ArrayList;

public class Practice {


    /// RAT IN A MAZE
//    public static void findPath(ArrayList<String> ans,int[][] maze,boolean[][] visited,int i,int j,String temp) {
//        if (i== maze.length-1 && j== maze.length-1) {
//            ans.add(temp);
//            return;
//        }
//        if (i<0 || j<0 || i>= maze.length || j>= maze.length) return;
//        if (maze[i][j]==0 || visited[i][j]) return;
//
//        visited[i][j]=true;
//        findPath(ans, maze, visited, i+1, j, temp+'D');
//        visited[i][j]=false;
//
//        visited[i][j]=true;
//        findPath(ans, maze, visited, i, j+1, temp+'R');
//        visited[i][j]=false;
//
//        visited[i][j]=true;
//        findPath(ans, maze, visited, i-1, j, temp+'U');
//        visited[i][j]=false;
//
//        visited[i][j]=true;
//        findPath(ans, maze, visited, i, j-1, temp+'L');
//        visited[i][j]=false;
//    }
//    public static void main(String[] args) {
//        ArrayList<String> ans=new ArrayList<>();
//        int[][] maze={{1,0,0,0},{1,1,0,0},{1,1,0,0},{0,1,1,1}};
//        boolean[][] visited=new boolean[maze.length][maze.length];
//        findPath(ans,maze,visited,0,0,"");
//        System.out.println(ans);
//    }


    /// SUDOKU SOLVER
    public static boolean solve(char[][] board) {
        for (int i=0;i< board.length;i++) {
            for (int j=0;j< board.length;j++) {
                if (board[i][j]!='.') {
                    for (char c='1';c<='9';c++) {
                        if (valid(board,i,j,c)) {
                            board[i][j]=c;
                            if (solve(board)) return true;
                            else board[i][j]='.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean valid(char[][] board,int row,int col,char c) {
        for (int i=0;i<board.length;i++) {
            if (board[row][i]==c) return false;
            if (board[i][col]==c) return false;
        }
        int gridRowStart=(row/3)*3;
        int gridColStart=(col/3)*3;
        for (int i=gridRowStart;i<gridRowStart+3;i++) {
            for (int j=gridColStart;j<gridColStart+3;j++) {
                if (board[i][j]==c) return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        char[][] board={{},{},{},{},{},{},{},{},{}};
        solve(board);
        for (char[] row:board) {
            for (char ele:row) System.out.print(ele+" ");
            System.out.println();
        }
    }
}

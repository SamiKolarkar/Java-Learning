package Backtracking;

import java.util.ArrayList;
import java.util.List;

public class N_QueensRevision {
    public static boolean valid(int row,int col,char[][] board) {
        for (int i=0;i<board.length;i++) {
            if (board[i][col]=='Q') return false;
        }
        int i=row,j=col;
        while (i>=0 && j>=0) {
            if (board[i][j]=='Q') return false;
            i--;j--;
        }
        i=row; j=col;
        while (i>=0 && j<=board.length-1) {
            if (board[i][j]=='Q') return false;
            i--;j++;
        }
        return true;
    }
    public static boolean placeQueens(int i, int n, ArrayList<List<String>> ans,char[][] board) {
        if (i==n) {
            ArrayList<String> copy = new ArrayList<>();
            for (int row = 0; row < n; row++) {
                String stemp = "";
                for (int col = 0; col < n; col++) stemp += board[row][col];
                copy.add(stemp);
            }
            ans.add(copy);
            return false;
        }
        for (int j=0;j<n;j++) {
            if (valid(i,j,board)) {
                board[i][j]='Q';
                if (!placeQueens(i+1,n,ans,board)) board[i][j]='.';
            }
        }
        return false;
    }
    public static void main(String[] args) {
        ArrayList<List<String>> ans=new ArrayList<>();
        int n=5;
        char[][] board=new char[n][n];
        for (int i=0;i<n;i++) for (int j=0;j<n;j++) board[i][j]='.';
        placeQueens(0,n,ans,board);
        for (List<String> arr:ans) {
            System.out.println("\n------\n");
            for (String ele:arr) System.out.println(ele);
        }
        System.out.println("\n------\n");
    }
}

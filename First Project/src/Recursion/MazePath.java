package Recursion;

import java.util.Scanner;

public class MazePath {
    public static int maze(int row,int col,int m,int n) {
        if (row==m || col==n) return 1;
        // if (row==m || col==n) return 1;
        // if (row>m || col>n) return 1;
        return maze(row+1,col,m,n) + maze(row,col+1,m,n);
    }
    public static int maze2(int m,int n) {
        if (m==1 || n==1) return 1;
        return maze2(m-1,n) + maze2(m,n-1);
    }
    public static void main(String[] args) {
        System.out.print(">Enter n: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print(">Enter m:");
        int m=sc.nextInt();
        //System.out.println(maze(1,1,m,n));
        System.out.println(maze2(m,n));
    }
}

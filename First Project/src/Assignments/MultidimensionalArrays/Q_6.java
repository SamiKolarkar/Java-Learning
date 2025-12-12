package Assignments.MultidimensionalArrays;

import java.util.Scanner;

public class Q_6 {
    public static void main(String[] args) {
        System.out.print(">Enter the size of the array : ");
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[][] arr=new int[size][size];
        for (int i=0;i<size;i++) {
            for (int j=0;j<size;j++) {
                arr[i][j]=sc.nextInt();
            }
        }
        for (int i=0;i<size;i++) {
            for (int j=0;j<size;j++) {
                if (i==size/2 || j==size/2) System.out.print(arr[i][j]+" ");
                else System.out.print(" "+" ");
            }
            System.out.println();
        }
    }
}

package Assignments.PatternPrinting;

import java.util.Scanner;

public class Q_18 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1;i<n;i++) {
            for (int j=1;j<=(2*n-1)/2;j++) {
                if (i+j==n+1) System.out.print("*"+" ");
                else System.out.print(" "+" ");
            }
            for (int j=1;j<=n;j++) {
                if (i==j) System.out.print("*"+" ");
                else System.out.print(" "+" ");
            }
            System.out.println();
        }
        for (int i=1;i<=n;i++) {
            for (int j=1;j<=2*n-1;j++) {
                if (i==j || i+j==2*n) System.out.print("*"+" ");
                else System.out.print(" "+" ");
            }
            System.out.println();
        }
    }
}

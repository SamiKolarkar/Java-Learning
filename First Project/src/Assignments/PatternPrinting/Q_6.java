package Assignments.PatternPrinting;

import java.util.Scanner;

public class Q_6 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1;i<=n;i++) {
            if (i==1 || i==n) {
                for (int j=1;j<=n+2;j++) {
                    System.out.print("*");
                }
            } else {
                for (int j=1;j<=n-2;j++) {
                    System.out.print("*"+" ");
                }
            }
            System.out.println();
        }
    }
}

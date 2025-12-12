package Assignments.PatternPrinting;

import java.util.Scanner;

public class Q_22 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1;i<=2*n-1;i++) {
            System.out.print("*"+" ");
        }
        System.out.println();
        for (int i=1;i<=n-1;i++) {
            for (int j=n-i;j>=1;j--) {
                System.out.print("*"+" ");
            }
            for (int j=1;j<=2*i-1;j++) {
                System.out.print(" "+" ");
            }
            for (int j=n-i;j>=1;j--) {
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        for (int i=1;i<=n-1;i++) {
            for (int j=1;j<=i;j++) {
                System.out.print("*"+" ");
            }
            for (int j=2*(n-i)-2;j>=0;j--) {
                System.out.print(" "+" ");
            }
            for (int j=1;j<=i;j++) {
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        for (int i=1;i<=2*n-1;i++) {
            System.out.print("*"+" ");
        }
        System.out.println();
    }
}

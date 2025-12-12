package Assignments.PatternPrinting;

import java.util.Scanner;

public class Q_5 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1;i<=2*n-1;i++) {
            if (i<=n) {
                for (int j=1;j<=i;j++) {
                    System.out.print("*"+" ");
                }
            }
            else {
                for (int j=1;j<=2*n-i;j++) {
                    System.out.print("*"+" ");
                }
            }
            System.out.println();
        }
    }
}

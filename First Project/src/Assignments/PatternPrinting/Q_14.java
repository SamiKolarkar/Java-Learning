package Assignments.PatternPrinting;

import java.util.Scanner;

public class Q_14 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1;i<=n;i++) {
            for (int j=n-i;j>=1;j--) {
                System.out.print(" "+" ");
            }
            for (int j=i;j>=1;j--) {
                System.out.print((char)(j+64)+" ");
            }
            for (int j=2;j<=i;j++) {
                System.out.print((char)(j+64)+" ");
            }
            System.out.println();
        }
    }
}

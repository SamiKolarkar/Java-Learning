package Assignments.PatternPrinting;

import java.util.Scanner;

public class Q_7 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=2;i<=n;i++) {
            for (int j=1;j<=n;j++) {
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}

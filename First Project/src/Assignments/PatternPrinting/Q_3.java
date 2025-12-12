package Assignments.PatternPrinting;

import java.util.Scanner;

public class Q_3 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1;i<=n;i++) {
            for (int j=1;j<=i;i++) {
                System.out.print((char)j+" ");
            }
            System.out.println();
        }
    }
}

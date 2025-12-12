package Assignments.PatternPrinting;

import java.util.Scanner;

public class Q_4 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1;i<=n;i++) {
            for (int j=1;j<=i;i++) {
                if (i%2==0) System.out.print((char)j+" ");
                else System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}

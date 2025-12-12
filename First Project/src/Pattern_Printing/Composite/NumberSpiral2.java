package Pattern_Printing.Composite;

import java.util.Scanner;

public class NumberSpiral2 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=n;i>=1;i--) {
            for (int j=n;j>=1;j--) {
                System.out.print(Math.max(i,j)+" ");
            }
            for (int j=2;j<=n;j++) {
                System.out.print(Math.max(i,j)+" ");
            }
            System.out.println();
        }
        for (int i=2;i<=n;i++) {
            for (int j=n;j>=1;j--) {
                System.out.print(Math.max(i,j)+" ");
            }
            for (int j=2;j<=n;j++) {
                System.out.print(Math.max(i,j)+" ");
            }
            System.out.println();
        }
    }
}

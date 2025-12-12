package Pattern_Printing.Composite;

import java.util.Scanner;

public class NumberPyramid {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1;i<=n;i++) {
            for (int j=1;j<=n-i;j++) {
                System.out.print(" "+" ");
            }
            for (int j=1;j<=i;j++) {
                System.out.print(j+" ");
            }
            for (int j=i-1;j>=1;j--) {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}

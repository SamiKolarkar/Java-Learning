package Pattern_Printing.Composite;

import java.util.Scanner;

public class NumberBridge {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
//        for (int i=1;i<=2*n-1;i++) {
//            System.out.print(i+" ");
//        }
//        System.out.println();
//        for (int i=1;i<=n-1;i++) {
//            for (int j=1;j<=n-i;j++) {
//                System.out.print(j+" ");
//            }
//            for (int j=1;j<=2*i-1;j++) {
//                System.out.print(" "+" ");
//            }
//            for (int j=i+n;j<=2*n-1;j++) {
//                System.out.print(j+" ");
//            }
//            System.out.println();
//        }
        for (int i=1;i<=2*n-1;i++) {
            System.out.print(i+" ");
        }
        System.out.println();
        n--;
        int nsp=1;
        for (int i=1;i<=n;i++) {
            int a=1;
            for (int j=1;j<=n-i+1;j++) {
                System.out.print(a++ +" ");
            }
            for (int j=1;j<=nsp;j++) {
                System.out.print(" "+" ");
                a++;
            }
            nsp+=2;
            for (int j=5;j<=n+5-i;j++) {
                System.out.print(a++ + " ");
            }
            System.out.println();
        }
    }
}

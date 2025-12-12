package Pattern_Printing.Composite;

import java.util.Scanner;

public class StarPyramid {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
//        for (int i=1;i<=n;i++) {
//            for (int j=1;j<=n-i;j++) {
//                System.out.print(" "+" ");
//            }
//            for (int j=1;j<=2*i-1;j++) {
//                System.out.print("*"+" ");
//            }
//            System.out.println();
//        }
        int spc=n-1,str=1;
        for (int i=1;i<=n;i++) {
            for (int j=1;j<=spc;j++) {
                System.out.print(" "+" ");
            }
            for (int j=1;j<=str;j++) {
                System.out.print("*"+" ");
            }
            System.out.println();
            spc--;
            str+=2;
        }
    }
}

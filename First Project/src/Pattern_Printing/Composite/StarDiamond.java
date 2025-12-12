package Pattern_Printing.Composite;

import java.util.Scanner;

public class StarDiamond {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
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
        spc+=2;str-=4;
        for (int i=1;i<=n-1;i++) {
            for (int j=1;j<=spc;j++) {
                System.out.print(" "+" ");
            }
            for (int j=str;j>=1;j--) {
                System.out.print("*"+" ");
            }
            System.out.println();
            spc++;
            str-=2;
        }
    }
}

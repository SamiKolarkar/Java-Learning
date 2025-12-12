package Recursion;

import java.util.Scanner;

public class HCFRecursion {
    public static void printHCF(int a,int b,int i,int ans){
        if (i==Math.min(a,b)) {
            System.out.println(ans);
            return;
        }
        if (a%i==0 && b%i==0) printHCF(a,b,i+1,i);
        else printHCF(a,b,i+1,ans);
    }
    public static int HCF2(int a,int b) {
        if (b%a==0) return a;
        return HCF2(b%a,a);
    }
    public static void main(String[] args) {
        System.out.print(">Enter the first number: ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.print(">Enter thr second number: ");
        int b=sc.nextInt();
        System.out.println(HCF2(a,b));
    }
}

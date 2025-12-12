package Assignments.Recursion.Assignment1;

import java.util.Scanner;

public class Q1 {
//    public static int sumOdd(int a,int b) {
//        if (a>b) return 0;
//        if (b%2==0) return sumOdd(a,b-1);
//        else return b+sumOdd(a,b-2);
//    }
    public static void sumOdd2(int s,int a,int b) {
        if (a>b) {
            System.out.println(s);
            return;
        }
        if (a%2==0) sumOdd2(s,a+1,b);
        else sumOdd2(s+a,a+2,b);
    }
    public static void main(String[] args) {
        System.out.print(">Enter the first number: ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.print(">Enter the second number: ");
        int b=sc.nextInt();
        sumOdd2(0,a,b);
    }
}

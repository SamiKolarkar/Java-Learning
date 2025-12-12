package Assignments.Methods;

import java.util.Scanner;

public class Q_3 {
    public static void main(String[] args) {
        System.out.print(">Enter the first number : ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.print(">Enter the second number : ");
        int b=sc.nextInt();
        print_odd_in_range(a,b);
    }
    static void print_odd_in_range(int a,int b) {
        for (int i=a;i<b;i++) {
            if (i%2!=0) System.out.print(i+" ");
        }
    }
}

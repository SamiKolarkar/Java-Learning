package Recursion;

import java.util.Scanner;

public class PrintNto1 {
    public static void print(int n) {
        if (n==0) return; // base case
        System.out.println(n); // work
        print(n-1); // call
    }
    public static void main(String[] args) {
        System.out.print(">Enter the number: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        print(n);
    }
}

package Recursion;

import java.util.Scanner;

public class Print1toNAfterCall {
    public static void print(int n) {
        if (n==0) return; // base case
        print(n-1); // work
        System.out.println(n); // call
    }
    public static void main(String[] args) {
        System.out.print(">Enter the number: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        print(n);
    }
}

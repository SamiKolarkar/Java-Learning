package Recursion;

import java.util.Scanner;

public class SumReturnType {
    public static int sum(int n) {
        if (n==0 || n==1) return n; // base case
        return n+sum(n-1); // call
    }
    public static void main(String[] args) {
        System.out.print(">Enter the number: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(sum(n));
    }
}

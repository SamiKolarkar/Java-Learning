package Recursion;

import java.util.Scanner;

public class Print1toN {
    public static void print(int x,int n) {
        if (x>n) return; // base case
        System.out.println(x); // call
        print(x+1,n); // work
    }
    public static void main(String[] args) {
        System.out.print(">Enter the number: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        print(1,n);
    }
}

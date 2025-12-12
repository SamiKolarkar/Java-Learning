package Assignments.Recursion.Assignment1;

import java.util.Scanner;

public class Q2 {
    public static int StairPath(int n) {
        if (n==3) return 4;
        if (n<=2) return n;
        return StairPath(n-1)+StairPath(n-2)+StairPath(n-3);
    }
    public static void main(String[] args) {
        System.out.print(">Enter the number: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(StairPath(n));
    }
}
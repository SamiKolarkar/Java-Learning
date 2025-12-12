package Assignments.Recursion.Assignment1;

import java.util.Scanner;

public class Q3 {
    public static boolean CheckPower(int n) {
        if (n==1) return true;
        if (n%2==0) return CheckPower(n/2);
        else return false;
    }
    public static void main(String[] args) {
        System.out.print(">Enter the number: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(CheckPower(n));
    }
}

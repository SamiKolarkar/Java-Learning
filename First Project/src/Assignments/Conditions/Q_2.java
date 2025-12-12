package Assignments.Conditions;

import java.util.Scanner;

public class Q_2 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(abs(n));
    }
    public static int abs(int n) {
        if (n>=0) return n;
        else return -n;
    }
}

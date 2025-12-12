package Assignments.Methods;

import java.util.Scanner;

public class Q_1 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        print_squares(n);
    }
    public static void print_squares(int n) {
        for (int i=1;i<=n;i++) {
            System.out.print(i*i+" ");
        }
    }
}

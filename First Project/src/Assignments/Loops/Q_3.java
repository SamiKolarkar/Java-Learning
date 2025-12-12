package Assignments.Loops;

import java.util.Scanner;

public class Q_3 {
    public static void main(String[] args) {
        System.out.print(">Enter the first number : ");
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        System.out.print(">Enter the second number : ");
        int num2=sc.nextInt();
        int gcd=0;
        for (int i=1;i<=num1;i++) {
            if (num1%i==0 && num2 % i==0) gcd=i;
        }
        System.out.println(gcd);
    }
}

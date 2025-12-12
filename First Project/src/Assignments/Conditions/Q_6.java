package Assignments.Conditions;

import java.util.Scanner;

public class Q_6 {
    public static void main(String[] args) {
        System.out.print(">Enter the sides of the triangle : ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt(),b= sc.nextInt(),c=sc.nextInt();
        if (a==b) {
            if (a==c) System.out.println(">The given triangle is Equilateral triangle.");
            else System.out.println(">The given triangle is Isosceles triangle.");
        } else {
            if (b==c) System.out.println(">The given triangle is Isosceles triangle.");
            else System.out.println(">The given triangle is Scalene triangle.");
        }
    }
}

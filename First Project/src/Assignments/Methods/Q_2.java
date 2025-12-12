package Assignments.Methods;

import java.util.Scanner;

public class Q_2 {
    public static void main(String[] args) {
        System.out.print(">Enter the radius : ");
        Scanner sc=new Scanner(System.in);
        double r= sc.nextDouble();
        System.out.println(area(r));
    }
    public static double area(double r) {
        return 3.14*r*r;
    }
}

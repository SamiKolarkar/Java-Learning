package Assignments.Conditions;

import java.util.Scanner;

public class Q_4 {
    public static void main(String[] args) {
        System.out.print(">Enter the year : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n%4==0) {
            if (n%100!=0) System.out.println(">Leap year.");
            else System.out.println(">Not a leap year");
        } else System.out.println(">Not a leap year");
    }
}

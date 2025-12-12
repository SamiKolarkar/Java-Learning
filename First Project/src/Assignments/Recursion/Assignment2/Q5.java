package Assignments.Recursion.Assignment2;

import java.util.Scanner;

public class Q5 {
    public static void ReverseNumber(int num,int reverse) {
        if (num==0) {
            System.out.println(reverse);
            return;
        }
        ReverseNumber(num/10,reverse*10+num%10);
    }
    public static void main(String[] args) {
        System.out.print(">Enter the number: ");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        ReverseNumber(num,0);
    }
}

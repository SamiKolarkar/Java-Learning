package Recursion;

import java.util.Scanner;

public class PowerLinear {
    public static int power(int a,int b) {
        if (a==0 && b==0) {
            System.out.println(">Not defined!!");
            return -1;
        }
        if (b==0) return 1;
        return a*power(a,b-1);
    }
    public static void main(String[] args) {
        System.out.print(">Enter the number: ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.print(">Enter the power: ");
        int b=sc.nextInt();
        System.out.println(">"+a+" raised to power "+b+" is "+power(a,b));
    }
}

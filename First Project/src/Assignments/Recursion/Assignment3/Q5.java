package Assignments.Recursion.Assignment3;

import java.util.Scanner;

public class Q5 {
    public static void convert(int num,String s,int n) {
        if (num<=0) {
            System.out.println(">The binary number is : "+0);
            return;
        } else if (n==0) {
            System.out.println(">The binary number is : "+s);
            return;
        }
        if (n%2==0) convert(num,"0"+s,n/2);
        else convert(num,"1"+s,n/2);
    }
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        convert(num,"",num);
    }
}

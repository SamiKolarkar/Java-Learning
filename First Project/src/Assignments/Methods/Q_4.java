package Assignments.Methods;

import java.util.Scanner;

public class Q_4 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        System.out.println(count(num));
        System.out.println(num*num);
    }
    static int count(int num) {
        int digits=0;
        while (num!=0) {
            digits++;
            num=num/10;
        }
        return digits;
    }
}

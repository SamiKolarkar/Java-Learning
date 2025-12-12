package Assignments.Loops;

import java.util.Scanner;

public class Q_4 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        String x=sc.next();
        boolean check=true;
//        for (int i=0;i<=x.length()/2;i++) {
//            if (x[i]!=x[x.length()-i-1]) {
//                check=false;
//            }
//        }
        if (check) System.out.println(">Not a palindrome");
        else System.out.println(">Is a palindrome");
    }
}

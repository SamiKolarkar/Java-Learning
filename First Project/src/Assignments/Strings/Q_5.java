package Assignments.Strings;

import java.util.Scanner;

public class Q_5 {
    public static void main(String[] args) {
        System.out.print(">Enter the string having length less than 10 : ");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int num=0;
        if (s.length()<10) {
            for (int i=0;i<s.length();i++) {
                num=num*10+s.charAt(i)-48;
            }
            System.out.println(num);
        } else {
            System.out.println(">Invalid string.");
        }
    }
}

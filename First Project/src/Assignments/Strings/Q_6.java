package Assignments.Strings;

import java.util.Scanner;

public class Q_6 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String reverse="";
        for (int i=s.length()-1;i>=0;i--) {
            reverse+=s.charAt(i);
        }
        s=s.concat(reverse);
        System.out.println(s);
    }
}

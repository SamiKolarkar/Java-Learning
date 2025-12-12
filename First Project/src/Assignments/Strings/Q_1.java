package Assignments.Strings;

import java.util.Scanner;

public class Q_1 {
    public static void main(String[] args) {
        System.out.print(">Enter the string : ");
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        StringBuilder sb=new StringBuilder();
        for (int i=0;i<str.length();i++) {
            if (i%2==0) sb.append(str.charAt(i));
            else sb.append('#');
        }
        str=sb.toString();
        System.out.println(str);
    }
}

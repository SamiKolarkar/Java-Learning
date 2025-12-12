package Assignments.Strings;

import java.util.Scanner;

public class Q_4 {
    public static String reverse(String s) {
        StringBuilder sb = new StringBuilder(s);
        int i=0,j=sb.length()-1;
        while (i<j) {
            char temp=sb.charAt(i);
            sb.setCharAt(i,sb.charAt(j));
            sb.setCharAt(j,temp);
            i++;j--;
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        System.out.print(">Enter the string of even length : ");
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int n=str.length();
        if (n%2!=0) System.out.println(">Please enter a even length string.");
        else {
            String newString=str.substring(0,n/2)+reverse(str.substring(n/2,n));
            System.out.println(newString);
        }
    }
}

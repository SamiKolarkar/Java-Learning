package Assignments.Strings;

import java.util.Scanner;

public class Q_3 {
    public static void main(String[] args) {
        System.out.print(">Enter the string : ");
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        boolean bool=true;
        int i=0,j=str.length()-1;
        while (i<j) {
            if (str.charAt(i)!=str.charAt(j)) {
                bool=false;
                break;
            } i++;j--;
        } if (bool) System.out.println(">The given string is a palindrome.");
        else System.out.println(">The given string is not a palindrome.");
    }
}
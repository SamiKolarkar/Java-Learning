package JavaPOE;

import java.util.Scanner;

public class CheckPalindrome {
    public static void main(String[] args) {
        System.out.print(">Enter the string : ");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        // Using String
        int i=0,j=s.length()-1;
        boolean check=true;
        while (i<=j) {
            if (s.charAt(i)!=s.charAt(j)) {
                check=false;
                break;
            } i++;j--;
        }
        if (check) System.out.println(">The given string is a Palindrome.");
        else System.out.println(">The given string is not a Palindrome.");

        // Using StringBuffer
        StringBuffer sb=new StringBuffer(s);
        String newS=sb.reverse().toString();
        if (s.equals(newS)) System.out.println(">The given string is a Palindrome.");
        else System.out.println(">The given string is not a Palindrome.");
    }
}

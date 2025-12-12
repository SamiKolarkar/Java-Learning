package strings;

import java.util.Scanner;

public class InputLengthGreaterThan5AndReverseFrom2To5 {
    public static String reversesubstring(String s,int i,int j) {
        StringBuilder sb=new StringBuilder(s);
        while (i<j) {
            char temp=sb.charAt(i);
            sb.setCharAt(i,sb.charAt(j));
            sb.setCharAt(j,temp);
            i++;j--;
        }
        String newString=sb.toString();
        return newString;
    }
    public static void main(String[] args) {
        System.out.print(">Enter the string : ");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        if (s.length()<5) System.out.println(">Please enter a string having length greater than 5.");
        else {
            String reversedString=reversesubstring(s,2,5);
            System.out.println(reversedString);
        }
    }
}
